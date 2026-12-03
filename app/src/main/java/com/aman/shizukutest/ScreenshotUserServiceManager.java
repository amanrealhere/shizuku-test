package com.aman.shizukutest;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Toast;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import rikka.shizuku.Shizuku;

/**
 * Owns the app process's single Shizuku UserService connection.
 *
 * MainActivity and FloatingOverlayService share this instance. The connection
 * deliberately outlives either component and is released only when the app
 * process itself exits. Screenshot entry points reuse the same AIDL binder.
 */
public final class ScreenshotUserServiceManager {

    private static final String TAG = "ScreenshotUserService";
    private static volatile ScreenshotUserServiceManager instance;

    public interface Listener {
        void onUserServiceConnected(IScreenshotUserService service);
        void onUserServiceDisconnected();
    }

    private final Context appContext;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final CopyOnWriteArrayList<Listener> listeners =
            new CopyOnWriteArrayList<>();
    private final ExecutorService diagnosticExecutor =
            Executors.newSingleThreadExecutor();
    private final List<PendingDiagnostic> pendingDiagnostics = new ArrayList<>();

    private static final class PendingDiagnostic {
        final String event;
        final String details;
        PendingDiagnostic(String event, String details) {
            this.event = event;
            this.details = details;
        }
    }

    private final Shizuku.UserServiceArgs userServiceArgs =
            new Shizuku.UserServiceArgs(
                    new ComponentName(
                            "com.aman.shizukutest",
                            ScreenshotUserService.class.getName()
                    )
            )
                    .daemon(false)
                    .processNameSuffix("screenshot")
                    .tag("ScreenshotUserService");

    private volatile IScreenshotUserService service;
    private boolean binding;
    private boolean connectionLost;
    private long lastBindStartedNanos;
    private long lastBindStartedAtMillis;
    private long lastConnectedNanos;
    private long connectionGeneration;

    private final ServiceConnection serviceConnection =
            new ServiceConnection() {
                @Override
                public void onServiceConnected(ComponentName name, IBinder binder) {
                    IScreenshotUserService connected =
                            IScreenshotUserService.Stub.asInterface(binder);
                    long generation;
                    synchronized (ScreenshotUserServiceManager.this) {
                        service = connected;
                        binding = false;
                        connectionLost = false;
                        lastConnectedNanos = SystemClock.elapsedRealtimeNanos();
                        connectionGeneration++;
                        generation = connectionGeneration;
                    }
                    Toast.makeText(appContext,
                            "Screenshot service connected",
                            Toast.LENGTH_SHORT).show();
                    Log.i(TAG, "UserService connected; generation=" + generation
                            + "; component=" + name);
                    flushPendingDiagnostics(connected);
                    recordConnectionEvent(connected, "USER_SERVICE_BIND_SUCCEEDED",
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
                    }
                    Log.w(TAG, "UserService connection lost; component=" + name);
                    queueDiagnosticEvent("USER_SERVICE_CONNECTION_LOST",
                            "component=" + name + "; connectionGeneration=" + connectionGeneration);
                    notifyDisconnected();
                }

                @Override
                public void onBindingDied(ComponentName name) {
                    handleDeadConnection("onBindingDied", name);
                }

                @Override
                public void onNullBinding(ComponentName name) {
                    handleDeadConnection("onNullBinding", name);
                }
            };

    private final Shizuku.OnBinderReceivedListener binderReceivedListener =
            () -> mainHandler.post(this::ensureConnected);

    private final Shizuku.OnBinderDeadListener binderDeadListener =
            () -> mainHandler.post(() -> {
                synchronized (ScreenshotUserServiceManager.this) {
                    service = null;
                    binding = false;
                    connectionLost = true;
                }
                Log.w(TAG, "Shizuku binder died; UserService will be rebound when Shizuku returns.");
                queueDiagnosticEvent("SHIZUKU_BINDER_DIED",
                        "connectionGeneration=" + connectionGeneration);
                notifyDisconnected();
            });

    private ScreenshotUserServiceManager(Context context) {
        appContext = context.getApplicationContext();
        Shizuku.addBinderReceivedListener(binderReceivedListener);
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
        IScreenshotUserService current = getService();
        if (current != null) {
            mainHandler.post(() -> {
                if (listeners.contains(listener)) {
                    listener.onUserServiceConnected(current);
                }
            });
        }
    }

    public void removeListener(Listener listener) {
        if (listener != null) listeners.remove(listener);
    }

    public IScreenshotUserService getService() {
        IScreenshotUserService current = service;
        if (current != null) {
            try {
                if (current.asBinder() != null && current.asBinder().isBinderAlive()) {
                    return current;
                }
            } catch (Exception ignored) {
                // Treat an unusable binder as a lost connection.
            }
            synchronized (this) {
                if (service == current) {
                    service = null;
                    binding = false;
                    connectionLost = true;
                }
            }
        }
        return null;
    }

    public boolean isBinding() {
        synchronized (this) {
            return binding;
        }
    }

    public long getLastBindStartedNanos() {
        synchronized (this) {
            return lastBindStartedNanos;
        }
    }

    public long getLastConnectedNanos() {
        synchronized (this) {
            return lastConnectedNanos;
        }
    }

    private long getLastBindDurationMillis() {
        synchronized (this) {
            if (lastBindStartedNanos <= 0L || lastConnectedNanos < lastBindStartedNanos) {
                return -1L;
            }
            return (lastConnectedNanos - lastBindStartedNanos) / 1_000_000L;
        }
    }

    /**
     * Starts one binding attempt only when no usable connection or attempt exists.
     * Calls from background threads are marshalled to the main thread.
     */
    public void ensureConnected() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            mainHandler.post(this::ensureConnected);
            return;
        }

        synchronized (this) {
            if (getService() != null || binding) return;

            if (!Shizuku.pingBinder()) {
                queueDiagnosticEvent("USER_SERVICE_BIND_BLOCKED",
                        "reason=SHIZUKU_BINDER_UNAVAILABLE");
                Log.w(TAG, "Cannot bind UserService: Shizuku binder unavailable.");
                return;
            }

            try {
                if (Shizuku.checkSelfPermission()
                        != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    queueDiagnosticEvent("USER_SERVICE_BIND_BLOCKED",
                            "reason=SHIZUKU_PERMISSION_NOT_GRANTED");
                    Log.w(TAG, "Cannot bind UserService: Shizuku permission not granted.");
                    return;
                }
            } catch (Exception e) {
                queueDiagnosticEvent("USER_SERVICE_BIND_BLOCKED",
                        "reason=PERMISSION_CHECK_FAILED; errorType="
                                + e.getClass().getSimpleName());
                Log.w(TAG, "Could not check Shizuku permission.", e);
                return;
            }

            if (connectionLost) {
                try {
                    // Detach a dead Shizuku connection before reusing its stable tag.
                    Shizuku.unbindUserService(userServiceArgs, serviceConnection, false);
                } catch (Exception e) {
                    Log.w(TAG, "Could not clear the stale UserService binding.", e);
                }
                connectionLost = false;
            }

            binding = true;
            lastBindStartedNanos = SystemClock.elapsedRealtimeNanos();
            lastBindStartedAtMillis = System.currentTimeMillis();
        }

        queueDiagnosticEvent("USER_SERVICE_BIND_REQUESTED",
                "serviceTag=ScreenshotUserService; processSuffix=screenshot"
                        + "; attemptStartedAtMillis=" + lastBindStartedAtMillis
                        + "; attemptStartedElapsedRealtimeNanos=" + lastBindStartedNanos);
        Toast.makeText(appContext,
                "Connecting to screenshot service…",
                Toast.LENGTH_SHORT).show();
        Log.i(TAG, "Starting UserService bind; serviceTag=ScreenshotUserService");

        try {
            Shizuku.bindUserService(userServiceArgs, serviceConnection);
        } catch (Exception e) {
            synchronized (this) {
                binding = false;
                connectionLost = true;
            }
            queueDiagnosticEvent("USER_SERVICE_BIND_FAILED",
                    "errorType=" + e.getClass().getSimpleName()
                            + "; errorMessage=" + safeMessage(e));
            Toast.makeText(appContext,
                    "Screenshot service connection failed: " + safeMessage(e),
                    Toast.LENGTH_LONG).show();
            Log.e(TAG, "UserService bind failed.", e);
        }
    }

    private void handleDeadConnection(String callback, ComponentName name) {
        synchronized (this) {
            service = null;
            binding = false;
            connectionLost = true;
        }
        Log.w(TAG, "UserService binding is no longer usable: " + callback
                + "; component=" + name);
        queueDiagnosticEvent("USER_SERVICE_BINDING_INVALIDATED",
                "callback=" + callback + "; component=" + name);
        notifyDisconnected();
    }

    private void notifyConnected(IScreenshotUserService connected) {
        mainHandler.post(() -> {
            for (Listener listener : listeners) {
                try {
                    listener.onUserServiceConnected(connected);
                } catch (Exception e) {
                    Log.e(TAG, "UserService connected listener failed.", e);
                }
            }
        });
    }

    private void notifyDisconnected() {
        mainHandler.post(() -> {
            for (Listener listener : listeners) {
                try {
                    listener.onUserServiceDisconnected();
                } catch (Exception e) {
                    Log.e(TAG, "UserService disconnected listener failed.", e);
                }
            }
        });
    }

    private void queueDiagnosticEvent(String event, String details) {
        IScreenshotUserService current = getService();
        if (current == null) {
            synchronized (this) {
                pendingDiagnostics.add(new PendingDiagnostic(event, details));
            }
            return;
        }
        recordConnectionEvent(current, event, details);
    }

    private void flushPendingDiagnostics(IScreenshotUserService remote) {
        List<PendingDiagnostic> queued;
        synchronized (this) {
            queued = new ArrayList<>(pendingDiagnostics);
            pendingDiagnostics.clear();
        }
        for (PendingDiagnostic event : queued) {
            recordConnectionEvent(remote, event.event, event.details);
        }
    }

    private void recordConnectionEvent(IScreenshotUserService remote,
                                       String event, String details) {
        diagnosticExecutor.execute(() -> {
            try {
                String result = remote.recordDiagnosticEvent(null, event, details);
                if (result == null || !result.startsWith("EVENT_LOG_SUCCESS")) {
                    Log.w(TAG, "Could not persist " + event + ": " + result);
                }
            } catch (Exception e) {
                Log.w(TAG, "Could not persist " + event, e);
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
