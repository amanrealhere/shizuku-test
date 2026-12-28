package com.aman.shizukutest;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import rikka.shizuku.Shizuku;

/**
 * Process-wide owner of the app's Shizuku UserService connection.
 *
 * The Activity and foreground overlay service observe this manager. Neither
 * component owns, binds, or unbinds the remote service itself.
 *
 * UserServiceArgs.daemon(false) ties the remote UserService lifetime to this
 * app process. The foreground overlay service can keep that process running
 * after the Activity task is removed, but Android may still terminate the
 * process and Shizuku itself can restart. Those cases are handled as
 * disconnections followed by a new binding attempt.
 */
public final class ScreenshotUserServiceManager {
    private static final String TAG = "ScreenshotUserService";
    private static final long RECONNECT_DELAY_MS = 750L;
    private static final long MAX_RECONNECT_DELAY_MS = 30_000L;
    private static final long BIND_TIMEOUT_MS = 15_000L;
    private static final int MAX_PENDING_DIAGNOSTICS = 256;
    private static volatile ScreenshotUserServiceManager instance;

    public interface Listener {
        void onUserServiceConnected(IScreenshotUserService service);
        void onUserServiceDisconnected();
        default void onConnectionStateChanged(ConnectionSnapshot snapshot) {}
    }

    public static final class ConnectionSnapshot {
        private final String state;
        private final String message;
        private final String error;
        private final boolean shizukuAvailable;
        private final boolean permissionGranted;
        private final boolean connected;
        private final boolean binding;
        private final long generation;
        private final long changedAtMillis;

        private ConnectionSnapshot(String state, String message, String error,
                                   boolean shizukuAvailable, boolean permissionGranted,
                                   boolean connected, boolean binding, long generation) {
            this.state = state;
            this.message = message;
            this.error = error == null ? "" : error;
            this.shizukuAvailable = shizukuAvailable;
            this.permissionGranted = permissionGranted;
            this.connected = connected;
            this.binding = binding;
            this.generation = generation;
            this.changedAtMillis = System.currentTimeMillis();
        }

        public String getState() { return state; }
        public String getMessage() { return message; }
        public String getError() { return error; }
        public boolean isShizukuAvailable() { return shizukuAvailable; }
        public boolean isPermissionGranted() { return permissionGranted; }
        public boolean isConnected() { return connected; }
        public boolean isBinding() { return binding; }
        public long getGeneration() { return generation; }
        public long getChangedAtMillis() { return changedAtMillis; }
    }

    private static final class PendingDiagnostic {
        final String event;
        final String details;
        PendingDiagnostic(String event, String details) {
            this.event = event;
            this.details = details;
        }
    }

    private final Context appContext;
    private final IScreenshotAppBridge appBridge;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final CopyOnWriteArrayList<Listener> listeners = new CopyOnWriteArrayList<>();
    private ExecutorService diagnosticExecutor = Executors.newSingleThreadExecutor();
    private final List<PendingDiagnostic> pendingDiagnostics = new ArrayList<>();
    private static final String PREF_DIAGNOSTIC_LOGGING_ENABLED = "diagnostic_logging_enabled";

    private final Shizuku.UserServiceArgs userServiceArgs =
            new Shizuku.UserServiceArgs(new ComponentName(
                    "com.aman.shizukutest", ScreenshotUserService.class.getName()))
                    .daemon(false)
                    .version(6)
                    .processNameSuffix("screenshot")
                    .tag("ScreenshotUserService");

    private volatile IScreenshotUserService service;
    private volatile ConnectionSnapshot snapshot = new ConnectionSnapshot(
            "CHECKING", "Checking Shizuku availability…", "",
            false, false, false, false, 0L);
    private boolean binding;
    private boolean connectionLost;
    private long lastBindStartedNanos;
    private long lastBindStartedAtMillis;
    private long lastConnectedNanos;
    private long connectionGeneration;
    private long bindAttemptGeneration;
    private Runnable bindTimeoutRunnable;
    private Runnable reconnectRunnable;
    private int reconnectAttempts;
    private long lastReconnectToastAtMillis = -5_000L;

    private final ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder binder) {
            IScreenshotUserService connected = IScreenshotUserService.Stub.asInterface(binder);
            if (connected == null || connected.asBinder() == null
                    || !connected.asBinder().isBinderAlive()) {
                handleDeadConnection("INVALID_SERVICE_BINDER", name,
                        "Shizuku returned a null or dead UserService binder.");
                return;
            }

            long generation;
            synchronized (ScreenshotUserServiceManager.this) {
                service = connected;
                binding = false;
                connectionLost = false;
                reconnectAttempts = 0;
                cancelBindTimeoutLocked();
                cancelReconnectLocked();
                lastConnectedNanos = SystemClock.elapsedRealtimeNanos();
                connectionGeneration++;
                generation = connectionGeneration;
            }

            publishState("CONNECTED", "Screenshot service connected.", "",
                    true, true, true, false);
            Toast.makeText(appContext, "Screenshot service connected",
                    Toast.LENGTH_SHORT).show();
            Log.i(TAG, "UserService connected; generation=" + generation
                    + "; component=" + name);
            flushPendingDiagnostics(connected);
            recordConnectionEvent(connected, null, "USER_SERVICE_BIND_SUCCEEDED",
                    "serviceTag=ScreenshotUserService; processSuffix=screenshot"
                            + "; connectionGeneration=" + generation
                            + "; bindDurationMs=" + getLastBindDurationMillis());
            notifyConnected(connected);
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            synchronized (ScreenshotUserServiceManager.this) {
                service = null;
                binding = false;
                connectionLost = true;
                cancelBindTimeoutLocked();
            }
            publishState("RECONNECTING", "Screenshot service disconnected. Reconnecting…",
                    "The UserService Binder connection was lost.", true, true, false, false);
            showReconnectToast("Screenshot service disconnected. Reconnecting…");
            queueDiagnosticEvent("USER_SERVICE_CONNECTION_LOST",
                    "component=" + name + "; connectionGeneration=" + connectionGeneration);
            Log.w(TAG, "UserService connection lost; component=" + name);
            notifyDisconnected();
            scheduleReconnect();
        }

        @Override
        public void onBindingDied(ComponentName name) {
            handleDeadConnection("onBindingDied", name,
                    "Android reported that the UserService binding died.");
        }

        @Override
        public void onNullBinding(ComponentName name) {
            handleDeadConnection("onNullBinding", name,
                    "Shizuku returned a null binding for the UserService.");
        }
    };

    private final Shizuku.OnBinderReceivedListener binderReceivedListener =
            () -> mainHandler.post(this::ensureConnected);

    private final Shizuku.OnBinderDeadListener binderDeadListener = () -> mainHandler.post(() -> {
        synchronized (ScreenshotUserServiceManager.this) {
            service = null;
            binding = false;
            connectionLost = true;
            cancelBindTimeoutLocked();
        }
        publishState("SHIZUKU_UNAVAILABLE",
                "Shizuku stopped or restarted. Waiting for it to become available.",
                "The Shizuku server Binder died.", false, false, false, false);
        showReconnectToast("Shizuku stopped or restarted. Waiting for it to return…");
        queueDiagnosticEvent("SHIZUKU_BINDER_DIED",
                "connectionGeneration=" + connectionGeneration);
        notifyDisconnected();
    });

    private ScreenshotUserServiceManager(Context context) {
        appContext = context.getApplicationContext();
        appBridge = new IScreenshotAppBridge.Stub() {
            @Override
            public String getApplicationLabel(String packageName) throws RemoteException {
                if (packageName == null || packageName.trim().isEmpty()) return "";
                try {
                    PackageManager packageManager = appContext.getPackageManager();
                    ApplicationInfo info = packageManager.getApplicationInfo(packageName, 0);
                    CharSequence label = packageManager.getApplicationLabel(info);
                    return label == null || label.toString().trim().isEmpty()
                            ? null : label.toString();
                } catch (PackageManager.NameNotFoundException | SecurityException e) {
                    Log.w(TAG, "Could not resolve foreground app label for " + packageName, e);
                    throw new RemoteException("PackageManager label lookup failed for "
                            + packageName + ": " + e.getClass().getSimpleName()
                            + ": " + safeMessage(e));
                }
            }
        };
        // Sticky delivery also covers the case where Shizuku was already
        // running before this process created the manager.
        Shizuku.addBinderReceivedListenerSticky(binderReceivedListener);
        Shizuku.addBinderDeadListener(binderDeadListener);
    }

    public static ScreenshotUserServiceManager get(Context context) {
        ScreenshotUserServiceManager current = instance;
        if (current == null) {
            synchronized (ScreenshotUserServiceManager.class) {
                current = instance;
                if (current == null) {
                    current = new ScreenshotUserServiceManager(context);
                    instance = current;
                }
            }
        }
        return current;
    }

    public void addListener(Listener listener) {
        if (listener == null) return;
        listeners.addIfAbsent(listener);
        mainHandler.post(() -> {
            if (!listeners.contains(listener)) return;
            listener.onConnectionStateChanged(snapshot);
            IScreenshotUserService current = getService();
            if (current != null) listener.onUserServiceConnected(current);
        });
    }

    public void removeListener(Listener listener) {
        if (listener != null) listeners.remove(listener);
    }

    public ConnectionSnapshot getSnapshot() {
        return snapshot;
    }

    /** Binder callback executed in the app process, where PackageManager is valid. */
    public IScreenshotAppBridge getAppBridge() {
        return appBridge;
    }

    public boolean isConnected() {
        return getService() != null;
    }

    public IScreenshotUserService getService() {
        IScreenshotUserService current = service;
        if (current == null) return null;
        try {
            IBinder binder = current.asBinder();
            if (binder != null && binder.isBinderAlive()) return current;
        } catch (Exception ignored) {
            // Convert an unusable binder into a normal disconnected state.
        }

        boolean changed = false;
        synchronized (this) {
            if (service == current) {
                service = null;
                binding = false;
                connectionLost = true;
                cancelBindTimeoutLocked();
                changed = true;
            }
        }
        if (changed) {
            publishState("RECONNECTING", "Screenshot service connection was lost. Reconnecting…",
                    "The UserService Binder is no longer alive.", true, true, false, false);
            showReconnectToast("Screenshot service connection was lost. Reconnecting…");
            queueDiagnosticEvent("USER_SERVICE_BINDER_UNUSABLE",
                    "connectionGeneration=" + connectionGeneration);
            notifyDisconnected();
            scheduleReconnect();
        }
        return null;
    }

    /**
     * Invalidates only the proxy that failed. A stale request cannot tear down a
     * newer connection that may already have replaced it.
     */
    public void handleRemoteFailure(IScreenshotUserService failedService, Throwable error) {
        boolean dead = error instanceof DeadObjectException;
        try {
            dead = dead || failedService == null || failedService.asBinder() == null
                    || !failedService.asBinder().isBinderAlive();
        } catch (Exception ignored) {
            dead = true;
        }
        if (!dead) return;

        boolean changed = false;
        synchronized (this) {
            if (service == failedService) {
                service = null;
                binding = false;
                connectionLost = true;
                cancelBindTimeoutLocked();
                changed = true;
            }
        }
        if (!changed) return;
        publishState("RECONNECTING", "Screenshot service stopped responding. Reconnecting…",
                error == null ? "The UserService Binder died." : safeMessage(error),
                true, true, false, false);
        showReconnectToast("Screenshot service stopped responding. Reconnecting…");
        queueDiagnosticEvent("USER_SERVICE_REMOTE_CALL_DIED",
                "errorType=" + (error == null ? "Unknown" : error.getClass().getSimpleName())
                        + "; connectionGeneration=" + connectionGeneration);
        notifyDisconnected();
        scheduleReconnect();
    }

    public boolean isBinding() {
        synchronized (this) { return binding; }
    }

    public long getLastBindStartedNanos() {
        synchronized (this) { return lastBindStartedNanos; }
    }

    public long getLastConnectedNanos() {
        synchronized (this) { return lastConnectedNanos; }
    }

    private long getLastBindDurationMillis() {
        synchronized (this) {
            if (lastBindStartedNanos <= 0L || lastConnectedNanos < lastBindStartedNanos) return -1L;
            return (lastConnectedNanos - lastBindStartedNanos) / 1_000_000L;
        }
    }

    /** One lifecycle refresh, not a polling loop. Call on process/activity start or resume. */
    public void refreshAvailability() {
        ensureConnected();
    }

    /** Start one binding attempt only when Shizuku and its permission are ready. */
    public void ensureConnected() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            mainHandler.post(this::ensureConnected);
            return;
        }

        if (getService() != null) return;
        synchronized (this) {
            if (binding) return;
        }

        final boolean shizukuReady;
        try {
            shizukuReady = Shizuku.pingBinder();
        } catch (Exception e) {
            publishState("FAILED", "Could not check Shizuku availability.",
                    e.getClass().getSimpleName() + ": " + safeMessage(e),
                    false, false, false, false);
            Toast.makeText(appContext, "Could not check Shizuku: " + safeMessage(e),
                    Toast.LENGTH_LONG).show();
            queueDiagnosticEvent("USER_SERVICE_AVAILABILITY_CHECK_FAILED",
                    "errorType=" + e.getClass().getSimpleName()
                            + "; errorMessage=" + safeMessage(e));
            return;
        }

        if (!shizukuReady) {
            if (!"SHIZUKU_UNAVAILABLE".equals(snapshot.getState())) {
                Toast.makeText(appContext, "Shizuku is not running", Toast.LENGTH_LONG).show();
            }
            publishState("SHIZUKU_UNAVAILABLE", "Shizuku is not running. Start Shizuku to enable screenshots.",
                    "Shizuku's server Binder is unavailable.", false, false, false, false);
            queueDiagnosticEvent("USER_SERVICE_BIND_BLOCKED",
                    "reason=SHIZUKU_BINDER_UNAVAILABLE");
            return;
        }

        final boolean permissionGranted;
        try {
            permissionGranted = Shizuku.checkSelfPermission()
                    == android.content.pm.PackageManager.PERMISSION_GRANTED;
        } catch (Exception e) {
            publishState("FAILED", "Could not check Shizuku authorization.",
                    e.getClass().getSimpleName() + ": " + safeMessage(e),
                    true, false, false, false);
            Toast.makeText(appContext, "Could not check Shizuku authorization: " + safeMessage(e),
                    Toast.LENGTH_LONG).show();
            queueDiagnosticEvent("USER_SERVICE_PERMISSION_CHECK_FAILED",
                    "errorType=" + e.getClass().getSimpleName()
                            + "; errorMessage=" + safeMessage(e));
            return;
        }

        if (!permissionGranted) {
            if (!"PERMISSION_REQUIRED".equals(snapshot.getState())) {
                Toast.makeText(appContext, "Authorize Screenshot in Shizuku",
                        Toast.LENGTH_LONG).show();
            }
            publishState("PERMISSION_REQUIRED", "Authorize Screenshot in Shizuku to enable capture.",
                    "Shizuku permission has not been granted to this app.",
                    true, false, false, false);
            queueDiagnosticEvent("USER_SERVICE_BIND_BLOCKED",
                    "reason=SHIZUKU_PERMISSION_NOT_GRANTED");
            return;
        }

        synchronized (this) {
            if (service != null || binding) return;
            if (connectionLost) {
                try {
                    // Remove the stale callback registration without killing the
                    // UserService process; the new bind reuses the stable service tag.
                    Shizuku.unbindUserService(userServiceArgs, serviceConnection, false);
                } catch (Exception e) {
                    Log.w(TAG, "Could not clear stale UserService binding.", e);
                    queueDiagnosticEvent("USER_SERVICE_STALE_BINDING_CLEANUP_FAILED",
                            "errorType=" + e.getClass().getSimpleName()
                                    + "; errorMessage=" + safeMessage(e));
                }
                connectionLost = false;
            }
            binding = true;
            bindAttemptGeneration++;
            lastBindStartedNanos = SystemClock.elapsedRealtimeNanos();
            lastBindStartedAtMillis = System.currentTimeMillis();
            final long attempt = bindAttemptGeneration;
            bindTimeoutRunnable = () -> handleBindTimeout(attempt);
            mainHandler.postDelayed(bindTimeoutRunnable, BIND_TIMEOUT_MS);
        }

        publishState("CONNECTING", "Connecting to Shizuku screenshot service…", "",
                true, true, false, true);
        queueDiagnosticEvent("USER_SERVICE_BIND_REQUESTED",
                "serviceTag=ScreenshotUserService; processSuffix=screenshot; userServiceVersion=2"
                        + "; attemptStartedAtMillis=" + lastBindStartedAtMillis
                        + "; attemptStartedElapsedRealtimeNanos=" + lastBindStartedNanos);
        Toast.makeText(appContext, "Connecting to screenshot service…",
                Toast.LENGTH_SHORT).show();
        Log.i(TAG, "Starting UserService bind; serviceTag=ScreenshotUserService");

        try {
            Shizuku.bindUserService(userServiceArgs, serviceConnection);
        } catch (Exception e) {
            synchronized (this) {
                binding = false;
                connectionLost = true;
                cancelBindTimeoutLocked();
            }
            String error = e.getClass().getSimpleName() + ": " + safeMessage(e);
            publishState("FAILED", "Screenshot service connection failed.", error,
                    true, true, false, false);
            queueDiagnosticEvent("USER_SERVICE_BIND_FAILED",
                    "errorType=" + e.getClass().getSimpleName()
                            + "; errorMessage=" + safeMessage(e)
                            + "; errorStackTrace=" + Log.getStackTraceString(e));
            Toast.makeText(appContext, "Screenshot service connection failed: "
                    + safeMessage(e), Toast.LENGTH_LONG).show();
            Log.e(TAG, "UserService bind failed.", e);
            scheduleReconnect();
        }
    }

    /** Queue a diagnostic even while Shizuku is unavailable; flush after reconnect. */
    public void recordDiagnosticEvent(String captureId, String event, String details) {
        queueDiagnosticEvent(captureId, event, details);
    }

    private void handleBindTimeout(long attempt) {
        synchronized (this) {
            if (!binding || attempt != bindAttemptGeneration) return;
            binding = false;
            connectionLost = true;
            bindTimeoutRunnable = null;
        }
        String error = "No UserService onServiceConnected callback arrived within "
                + BIND_TIMEOUT_MS + " ms.";
        publishState("FAILED", "Screenshot service connection timed out.", error,
                true, true, false, false);
        queueDiagnosticEvent("USER_SERVICE_BIND_TIMEOUT",
                "timeoutMillis=" + BIND_TIMEOUT_MS + "; connectionGeneration=" + connectionGeneration);
        Toast.makeText(appContext, "Screenshot service connection timed out. Reconnecting…",
                Toast.LENGTH_LONG).show();
        Log.e(TAG, error);
        scheduleReconnect();
    }

    private void cancelBindTimeoutLocked() {
        if (bindTimeoutRunnable != null) {
            mainHandler.removeCallbacks(bindTimeoutRunnable);
            bindTimeoutRunnable = null;
        }
    }

    private void handleDeadConnection(String callback, ComponentName name, String reason) {
        synchronized (this) {
            service = null;
            binding = false;
            connectionLost = true;
            cancelBindTimeoutLocked();
        }
        publishState("RECONNECTING", "Screenshot service connection was invalidated. Reconnecting…",
                reason, true, true, false, false);
        showReconnectToast("Screenshot service connection was invalidated. Reconnecting…");
        queueDiagnosticEvent("USER_SERVICE_BINDING_INVALIDATED",
                "callback=" + callback + "; component=" + name + "; reason=" + reason);
        Log.w(TAG, "UserService binding invalidated: " + callback + "; component=" + name);
        notifyDisconnected();
        scheduleReconnect();
    }

    private void scheduleReconnect() {
        synchronized (this) {
            if (reconnectRunnable != null) return;
            int attempt = Math.min(reconnectAttempts++, 6);
            long delay = Math.min(MAX_RECONNECT_DELAY_MS,
                    RECONNECT_DELAY_MS * (1L << attempt));
            reconnectRunnable = () -> {
                synchronized (ScreenshotUserServiceManager.this) {
                    reconnectRunnable = null;
                }
                ConnectionSnapshot current = snapshot;
                if (!current.isConnected() && current.isShizukuAvailable()
                        && current.isPermissionGranted()) ensureConnected();
            };
            mainHandler.postDelayed(reconnectRunnable, delay);
        }
    }

    private void showReconnectToast(String message) {
        long now = SystemClock.elapsedRealtime();
        synchronized (this) {
            if (now - lastReconnectToastAtMillis < 5_000L) return;
            lastReconnectToastAtMillis = now;
        }
        mainHandler.post(() -> Toast.makeText(appContext, message, Toast.LENGTH_LONG).show());
    }

    private void cancelReconnectLocked() {
        if (reconnectRunnable != null) {
            mainHandler.removeCallbacks(reconnectRunnable);
            reconnectRunnable = null;
        }
    }

    private void publishState(String state, String message, String error,
                              boolean shizukuAvailable, boolean permissionGranted,
                              boolean connected, boolean isBinding) {
        ConnectionSnapshot next;
        synchronized (this) {
            next = new ConnectionSnapshot(state, message, error,
                    shizukuAvailable, permissionGranted, connected, isBinding,
                    connectionGeneration);
            snapshot = next;
        }
        mainHandler.post(() -> {
            for (Listener listener : listeners) {
                try {
                    listener.onConnectionStateChanged(next);
                } catch (Exception e) {
                    Log.e(TAG, "Connection-state listener failed.", e);
                }
            }
        });
    }

    private void notifyConnected(IScreenshotUserService connected) {
        mainHandler.post(() -> {
            for (Listener listener : listeners) {
                try { listener.onUserServiceConnected(connected); }
                catch (Exception e) { Log.e(TAG, "Connected listener failed.", e); }
            }
        });
    }

    private void notifyDisconnected() {
        mainHandler.post(() -> {
            for (Listener listener : listeners) {
                try { listener.onUserServiceDisconnected(); }
                catch (Exception e) { Log.e(TAG, "Disconnected listener failed.", e); }
            }
        });
    }

    private void queueDiagnosticEvent(String event, String details) {
        IScreenshotUserService current = getService();
        if (current == null) {
            recordConnectionEvent(null, null, event, details);
            return;
        }
        recordConnectionEvent(current, null, event, details);
    }

    private void queueDiagnosticEvent(String captureId, String event, String details) {
        IScreenshotUserService current = getService();
        if (current == null) {
            recordConnectionEvent(null, captureId, event, details);
            return;
        }
        recordConnectionEvent(current, captureId, event, details);
    }

    public synchronized void clearPendingDiagnostics() {
        synchronized (pendingDiagnostics) {
            pendingDiagnostics.clear();
        }
        diagnosticExecutor.shutdownNow();
        diagnosticExecutor = Executors.newSingleThreadExecutor();
    }

    private void flushPendingDiagnostics(IScreenshotUserService remote) {
        List<PendingDiagnostic> queued;
        synchronized (pendingDiagnostics) {
            queued = new ArrayList<>(pendingDiagnostics);
            pendingDiagnostics.clear();
        }
        for (PendingDiagnostic event : queued) {
            recordConnectionEvent(remote, null, event.event, event.details);
        }
    }

    /**
     * Persist through the UserService first. ReportStorage owns the only
     * app-process fallback and gates it on MANAGE_EXTERNAL_STORAGE.
     */
    private synchronized void recordConnectionEvent(IScreenshotUserService remote, String captureId,
                                       String event, String details) {
        if (!appContext.getSharedPreferences(FloatingOverlayService.PREFS_NAME, Context.MODE_PRIVATE)
                .getBoolean(PREF_DIAGNOSTIC_LOGGING_ENABLED, true)) return;
        diagnosticExecutor.execute(() -> {
            try {
                String result = ReportStorage.recordDiagnosticEvent(
                        remote, captureId, event, details);
                if (result != null && result.startsWith("EVENT_LOG_SUCCESS_FALLBACK")) {
                    mainHandler.post(() -> Toast.makeText(appContext,
                            "Shizuku storage unavailable. Used all-files access for diagnostics.",
                            Toast.LENGTH_LONG).show());
                } else if (result == null || !result.startsWith("EVENT_LOG_SUCCESS")) {
                    Log.w(TAG, "Could not persist " + event + ": " + result);
                    mainHandler.post(() -> Toast.makeText(appContext,
                            "Could not persist diagnostic event. Check Shizuku and all-files access.",
                            Toast.LENGTH_LONG).show());
                }
            } catch (Exception e) {
                boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                Log.w(TAG, "Could not persist " + event, e);
                // Keep the event in memory so a later UserService connection can
                // still persist it. It cannot be written to disk without either
                // Shizuku or all-files access.
                synchronized (pendingDiagnostics) {
                    if (pendingDiagnostics.size() >= MAX_PENDING_DIAGNOSTICS) {
                        pendingDiagnostics.remove(0);
                    }
                    pendingDiagnostics.add(new PendingDiagnostic(event,
                            (captureId == null ? "" : "captureId=" + captureId + "; ")
                                    + details));
                }
                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(appContext,
                            "Attempted diagnostic storage with all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    Toast.makeText(appContext,
                            "Diagnostic could not be saved: Shizuku and all-files access are unavailable.",
                            Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private static String safeMessage(Throwable error) {
        String message = error == null ? null : error.getMessage();
        return message == null || message.trim().isEmpty()
                ? (error == null ? "Unknown error" : error.getClass().getSimpleName())
                : message;
    }
}
