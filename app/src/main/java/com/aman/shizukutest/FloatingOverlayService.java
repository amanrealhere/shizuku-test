package com.aman.shizukutest;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.ClipData;
import android.net.Uri;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StyleSpan;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import rikka.shizuku.Shizuku;

public class FloatingOverlayService extends Service {

    private static final String TAG = "FloatingOverlay";

    public static final String PREFS_NAME = "floating_overlay";
    public static final String KEY_COMPRESSION_LEVEL = "compression_level";
    public static final String KEY_OVERLAY_ENABLED = "overlay_enabled";

    public static final String ACTION_STOP =
            "com.aman.shizukutest.action.STOP_OVERLAY";

    public static final String ACTION_REPORT_UPDATED =
            "com.aman.shizukutest.action.REPORT_UPDATED";
    public static final String ACTION_DELETE_SCREENSHOT =
            "com.aman.shizukutest.action.DELETE_SCREENSHOT";
    public static final String ACTION_REQUEST_DELETE_CONFIRMATION =
            "com.aman.shizukutest.action.REQUEST_DELETE_CONFIRMATION";
    public static final String ACTION_CANCEL_DELETE_CONFIRMATION =
            "com.aman.shizukutest.action.CANCEL_DELETE_CONFIRMATION";
    private static final String EXTRA_SCREENSHOT_PATH = "screenshot_path";
    public static final String EXTRA_SCREENSHOT_ABSOLUTE_PATH =
            "com.aman.shizukutest.extra.SCREENSHOT_ABSOLUTE_PATH";
    private static final String EXTRA_SCREENSHOT_DIRECTORY = "screenshot_directory";
    public static final String EXTRA_LATEST_SCREENSHOT_PATH = "latest_screenshot_path";
    public static final String EXTRA_LATEST_SCREENSHOT_DIRECTORY = "latest_screenshot_directory";
    public static final String EXTRA_LATEST_SCREENSHOT_CAPTURE_ID = "latest_screenshot_capture_id";
    private static final String PREF_LATEST_SCREENSHOT_PATH = "latest_notification_screenshot_path";
    private static final String PREF_LATEST_SCREENSHOT_DIRECTORY = "latest_notification_screenshot_directory";
    private static final String PREF_LATEST_SCREENSHOT_CAPTURE_ID = "latest_notification_screenshot_capture_id";

    private static final String CHANNEL_ID =
            "floating_screenshot_service";

    private static final int NOTIFICATION_ID = 4101;
    private static final int BUTTON_SIZE_DP = 46;
    private static final int SNAP_DURATION_MS = 180;
    private static final long DOUBLE_TAP_WINDOW_MS = 200L;
    private static final String KEY_TIMER_END = "assistant_timer_end_elapsed";
    private static final String KEY_TIMER_START = "assistant_timer_start_elapsed";
    private static final String KEY_TIMER_DURATION = "assistant_timer_duration_seconds";
    private static final String KEY_TIMER_WALL_START = "assistant_timer_wall_start";

    private static final long CAPTURE_BIND_TIMEOUT_MS = 15000L;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private final ExecutorService captureExecutor =
            Executors.newSingleThreadExecutor();

    // Thumbnail decoding and compression must never hold up a screenshot capture.
    private final ExecutorService previewExecutor =
            Executors.newSingleThreadExecutor();

    private WindowManager windowManager;
    private ImageView floatingButton;
    private boolean overlayAdded;
    private final Runnable idleDimRunnable = () -> {
        if (floatingButton != null && overlayAdded) floatingButton.animate().alpha(0.52f).setDuration(350).start();
    };
    private WindowManager.LayoutParams buttonParams;

    private boolean captureInProgress;
    private boolean screenshotDeleteInProgress;
    private String pendingDeleteConfirmationPath;
    private String pendingDeleteConfirmationDirectory;
    private String latestScreenshotPath;
    private String latestScreenshotDirectory;
    private String latestScreenshotCaptureId;
    private Uri latestScreenshotMediaStoreUri;
    private Bitmap latestScreenshotPreviewBitmap;

    private FloatingAssistantMenu assistantMenu;
    private Runnable pendingSingleTap;
    private long assistantTimerEndElapsedRealtime;
    private long assistantTimerStartedElapsedRealtime;
    private int assistantTimerDurationSeconds;
    private boolean pendingTimerCapture;
    private int pendingTimerDurationSeconds;
    private long pendingTimerStartedElapsedRealtime;
    private String activeCaptureSource = "Floating Overlay";
    private int activeTimerDurationSeconds;
    private long activeTimerElapsedMillis;
    private long activeTimerStartedElapsedRealtime;
    private String activeCaptureCategoryId = "";
    private String activeCaptureCategoryName = "";
    private String activeCaptureCategoryPath = CaptureCategoryStore.DEFAULT_DIRECTORY;
    private String pendingTimerCategoryId = "";
    private String pendingTimerCategoryName = "";
    private String pendingTimerCategoryPath = CaptureCategoryStore.DEFAULT_DIRECTORY;
    private String assistantTimerCategoryId = "";
    private String assistantTimerCategoryName = "";
    private String assistantTimerCategoryPath = CaptureCategoryStore.DEFAULT_DIRECTORY;
    private static final String KEY_TIMER_CATEGORY_ID = "assistant_timer_category_id";
    private static final String KEY_TIMER_CATEGORY_NAME = "assistant_timer_category_name";
    private static final String KEY_TIMER_CATEGORY_PATH = "assistant_timer_category_path";

    private final Runnable assistantTimerTick = this::updateAssistantTimer;

    private ScreenshotUserServiceManager userServiceManager;
    private final CaptureCategoryStore.Listener categoryListener = snapshot -> {
        FloatingAssistantMenu menu = assistantMenu;
        if (menu != null) menu.updateCategoryState(snapshot);
    };

    private final ScreenshotUserServiceManager.Listener userServiceListener =
            new ScreenshotUserServiceManager.Listener() {
                @Override
                public void onUserServiceConnected(IScreenshotUserService service) {
                    loadLatestScreenshotPreview(service);
                    updateNotification("Floating screenshot button is active.");
                }

                @Override
                public void onUserServiceDisconnected() {
                    updateNotification("Screenshot service disconnected. Reconnecting…");
                }

                @Override
                public void onConnectionStateChanged(ScreenshotUserServiceManager.ConnectionSnapshot snapshot) {
                    if (!snapshot.isConnected()) updateNotification("Screenshot service unavailable. Check Shizuku.");
                }
            };

    @Override
    public void onCreate() {
        super.onCreate();

        windowManager =
                (WindowManager) getSystemService(WINDOW_SERVICE);

        createNotificationChannel();

        android.content.SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        latestScreenshotPath = preferences.getString(PREF_LATEST_SCREENSHOT_PATH, null);
        latestScreenshotDirectory = preferences.getString(PREF_LATEST_SCREENSHOT_DIRECTORY, null);
        latestScreenshotCaptureId = preferences.getString(PREF_LATEST_SCREENSHOT_CAPTURE_ID, null);
        userServiceManager = ScreenshotUserServiceManager.get(this);
        userServiceManager.addListener(userServiceListener);
        CaptureCategoryStore.addListener(this, categoryListener);
        scanScreenshotIntoMediaStore(latestScreenshotPath);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        String action = intent == null ? null : intent.getAction();

        if (ACTION_REQUEST_DELETE_CONFIRMATION.equals(action)
                || ACTION_DELETE_SCREENSHOT.equals(action)
                || ACTION_CANCEL_DELETE_CONFIRMATION.equals(action)) {
            String actionPath = intent == null ? null
                    : intent.getStringExtra(EXTRA_SCREENSHOT_PATH);
            String actionDirectory = intent == null ? null
                    : intent.getStringExtra(EXTRA_SCREENSHOT_DIRECTORY);
            if (!screenshotDeleteInProgress
                    && actionPath != null && actionDirectory != null
                    && actionPath.equals(latestScreenshotPath)
                    && actionDirectory.equals(latestScreenshotDirectory)) {
                // Preserve the confirmation presentation while Android restores
                // the foreground service to handle Yes, No, or the initial tap.
                pendingDeleteConfirmationPath = actionPath;
                pendingDeleteConfirmationDirectory = actionDirectory;
            }
            try {
                // A notification action can recreate the service after process death.
                // Re-enter foreground state before handling the action.
                startAsForegroundService();
            } catch (Exception e) {
                Log.e(TAG, "Could not restore foreground state for screenshot notification action", e);
                stopSelf();
                return START_NOT_STICKY;
            }
            if (ACTION_REQUEST_DELETE_CONFIRMATION.equals(action)) {
                handleRequestDeleteConfirmation(intent);
            } else if (ACTION_CANCEL_DELETE_CONFIRMATION.equals(action)) {
                handleCancelDeleteConfirmation(intent);
            } else {
                handleDeleteScreenshot(intent);
            }
            return START_STICKY;
        }

        if (intent != null
                && intent.hasExtra(EXTRA_LATEST_SCREENSHOT_PATH)
                && intent.hasExtra(EXTRA_LATEST_SCREENSHOT_DIRECTORY)) {
            String incomingPath = intent.getStringExtra(EXTRA_LATEST_SCREENSHOT_PATH);
            String incomingDirectory = intent.getStringExtra(EXTRA_LATEST_SCREENSHOT_DIRECTORY);
            String incomingCaptureId = intent.getStringExtra(EXTRA_LATEST_SCREENSHOT_CAPTURE_ID);
            if (incomingPath != null && !incomingPath.isEmpty()
                    && incomingDirectory != null && !incomingDirectory.isEmpty()) {
                boolean screenshotChanged = !incomingPath.equals(latestScreenshotPath)
                        || !incomingDirectory.equals(latestScreenshotDirectory)
                        || (incomingCaptureId != null
                        && !incomingCaptureId.equals(latestScreenshotCaptureId));
                latestScreenshotPath = incomingPath;
                latestScreenshotDirectory = incomingDirectory;
                latestScreenshotCaptureId = incomingCaptureId;
                if (screenshotChanged) {
                    latestScreenshotMediaStoreUri = null;
                    latestScreenshotPreviewBitmap = null;
                    pendingDeleteConfirmationPath = null;
                    pendingDeleteConfirmationDirectory = null;
                }
                android.content.SharedPreferences.Editor latestEditor =
                        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
                                .putString(PREF_LATEST_SCREENSHOT_PATH, incomingPath)
                                .putString(PREF_LATEST_SCREENSHOT_DIRECTORY, incomingDirectory);
                if (incomingCaptureId == null || incomingCaptureId.isEmpty()) {
                    latestEditor.remove(PREF_LATEST_SCREENSHOT_CAPTURE_ID);
                } else {
                    latestEditor.putString(PREF_LATEST_SCREENSHOT_CAPTURE_ID, incomingCaptureId);
                }
                latestEditor.apply();
                if (screenshotChanged) scanScreenshotIntoMediaStore(incomingPath);
            }
        }

        if (ACTION_STOP.equals(action)) {
            cancelAssistantTimer();
            dismissAssistantMenu();
            hideOverlay();
            stopForeground(true);
            stopSelf();
            return START_NOT_STICKY;
        }

        // A sticky service can be recreated by Android after process death.
        // Honor the saved switch state before recreating the floating control.
        if (!getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
                .getBoolean(KEY_OVERLAY_ENABLED, true)) {
            cancelAssistantTimer();
            dismissAssistantMenu();
            hideOverlay();
            stopForeground(true);
            stopSelf();
            return START_NOT_STICKY;
        }

        try {
            startAsForegroundService();
        } catch (Exception e) {
            Log.e(TAG, "Could not enter foreground state", e);
            stopSelf();
            return START_NOT_STICKY;
        }

        userServiceManager.ensureConnected();
        loadLatestScreenshotPreview(userServiceManager.getService());

        if (!Settings.canDrawOverlays(this)) {
            updateNotification("Overlay permission is unavailable.");
            hideOverlay();
            stopForeground(true);
            stopSelf();
            return START_NOT_STICKY;
        }

        showOverlay();
        restoreAssistantTimer();

        return START_STICKY;
    }

    private void startAsForegroundService() {

        Notification notification = pendingDeleteConfirmationPath != null
                && pendingDeleteConfirmationDirectory != null
                ? buildDeleteConfirmationNotification()
                : buildNotification("Floating screenshot button is active.");

        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(
                    NOTIFICATION_ID,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            );
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT < 26) {
            return;
        }

        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Floating screenshot button",
                NotificationManager.IMPORTANCE_LOW
        );

        channel.setDescription(
                "Keeps the floating screenshot button available."
        );
        channel.setShowBadge(false);
        channel.enableVibration(false);
        channel.setSound(null, null);

        NotificationManager manager =
                getSystemService(NotificationManager.class);

        if (manager != null) {
            manager.createNotificationChannel(channel);
        }
    }

    private PendingIntent createStopPendingIntent() {

        Intent stopIntent =
                new Intent(this, FloatingOverlayService.class);

        stopIntent.setAction(ACTION_STOP);

        int flags = PendingIntent.FLAG_UPDATE_CURRENT
                | PendingIntent.FLAG_IMMUTABLE;

        if (Build.VERSION.SDK_INT >= 26) {
            return PendingIntent.getForegroundService(
                    this, 4102, stopIntent, flags);
        }

        return PendingIntent.getService(
                this, 4102, stopIntent, flags);
    }

    private PendingIntent createDeleteScreenshotPendingIntent() {
        Intent deleteIntent = new Intent(this, FloatingOverlayService.class)
                .setAction(ACTION_REQUEST_DELETE_CONFIRMATION)
                .putExtra(EXTRA_SCREENSHOT_PATH, latestScreenshotPath)
                .putExtra(EXTRA_SCREENSHOT_DIRECTORY, latestScreenshotDirectory);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;
        if (Build.VERSION.SDK_INT >= 26) {
            return PendingIntent.getForegroundService(this, 4103, deleteIntent, flags);
        }
        return PendingIntent.getService(this, 4103, deleteIntent, flags);
    }

    private PendingIntent createConfirmDeleteScreenshotPendingIntent() {
        Intent confirmIntent = new Intent(this, FloatingOverlayService.class)
                .setAction(ACTION_DELETE_SCREENSHOT)
                .putExtra(EXTRA_SCREENSHOT_PATH, pendingDeleteConfirmationPath)
                .putExtra(EXTRA_SCREENSHOT_DIRECTORY, pendingDeleteConfirmationDirectory);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;
        if (Build.VERSION.SDK_INT >= 26) {
            return PendingIntent.getForegroundService(this, 4105, confirmIntent, flags);
        }
        return PendingIntent.getService(this, 4105, confirmIntent, flags);
    }

    private PendingIntent createCancelDeleteConfirmationPendingIntent() {
        Intent cancelIntent = new Intent(this, FloatingOverlayService.class)
                .setAction(ACTION_CANCEL_DELETE_CONFIRMATION)
                .putExtra(EXTRA_SCREENSHOT_PATH, pendingDeleteConfirmationPath)
                .putExtra(EXTRA_SCREENSHOT_DIRECTORY, pendingDeleteConfirmationDirectory);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;
        if (Build.VERSION.SDK_INT >= 26) {
            return PendingIntent.getForegroundService(this, 4106, cancelIntent, flags);
        }
        return PendingIntent.getService(this, 4106, cancelIntent, flags);
    }

    /**
     * Indexes the current screenshot with Android's media scanner. Its callback
     * supplies the MediaStore content URI used by other apps to open the image.
     * This also lets file managers with their own storage access resolve the
     * image's original filesystem location and browse its containing directory.
     */
    private void scanScreenshotIntoMediaStore(String screenshotPath) {
        if (screenshotPath == null || screenshotPath.isEmpty()) return;
        java.io.File screenshot = new java.io.File(screenshotPath);
        if (!screenshot.isFile()) return;
        MediaScannerConnection.scanFile(
                this,
                new String[]{screenshotPath},
                new String[]{"image/png"},
                (scannedPath, mediaStoreUri) -> {
                    if (mediaStoreUri == null) {
                        Log.w(TAG, "Media scanner did not return a content URI for " + screenshotPath);
                        return;
                    }
                    mainHandler.post(() -> {
                        if (scannedPath != null && scannedPath.equals(latestScreenshotPath)) {
                            latestScreenshotMediaStoreUri = mediaStoreUri;
                            updateNotification(null);
                        }
                    });
                }
        );
    }

    /**
     * Opens only the current screenshot through Android's standard app chooser.
     * Prefer the MediaStore content URI returned by Android's media scanner, as
     * used by common file managers. Keep FileProvider as a fallback until indexing
     * completes. Grant temporary read access to the selected image, and include
     * the absolute path as metadata for receiving apps that can use it. No write
     * permission is granted.
     */
    private PendingIntent createScreenshotOpenPendingIntent() {
        if (latestScreenshotPath == null || latestScreenshotDirectory == null) return null;
        try {
            java.io.File requested = new java.io.File(latestScreenshotPath);
            java.io.File screenshot = requested.getCanonicalFile();
            java.io.File directory = new java.io.File(latestScreenshotDirectory).getCanonicalFile();
            if (!requested.isAbsolute()
                    || !screenshot.getAbsolutePath().equals(requested.getAbsolutePath())
                    || screenshot.getParentFile() == null
                    || !directory.equals(screenshot.getParentFile())
                    || !screenshot.isFile()
                    || screenshot.length() <= 8L
                    || !screenshot.getName().matches(
                            "Screenshot_[0-9]{8}_[0-9]{6}_[0-9]{3}_.+\\.png|Screenshot_capture_[0-9a-fA-F-]{36}\\.png")) {
                return null;
            }
            Uri uri = latestScreenshotMediaStoreUri;
            if (uri == null) {
                uri = FileProvider.getUriForFile(
                        this, getPackageName() + ".fileprovider", screenshot);
            }
            Intent viewIntent = new Intent(Intent.ACTION_VIEW)
                    .setDataAndType(uri, "image/png")
                    .putExtra("AbsolutePath", screenshot.getAbsolutePath())
                    .putExtra(EXTRA_SCREENSHOT_ABSOLUTE_PATH, screenshot.getAbsolutePath())
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            viewIntent.setClipData(ClipData.newRawUri("Screenshot", uri));
            Intent chooser = Intent.createChooser(viewIntent, "Open screenshot with");
            chooser.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            return PendingIntent.getActivity(this, 4104, chooser,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        } catch (Exception e) {
            Log.w(TAG, "Could not prepare screenshot open chooser", e);
            return null;
        }
    }

    private Notification.Builder createNotificationBuilder(
            String title, String message) {
        PendingIntent openPendingIntent = createScreenshotOpenPendingIntent();
        if (openPendingIntent == null) {
            Intent openIntent = new Intent(this, MainActivity.class);
            openIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            openPendingIntent = PendingIntent.getActivity(
                    this, 4101, openIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        }
        Notification.Builder builder;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(this, CHANNEL_ID);
        } else {
            builder = new Notification.Builder(this);
            builder.setPriority(Notification.PRIORITY_LOW);
        }
        CharSequence styledTitle = title == null || title.isEmpty()
                ? null : new SpannableString(title);
        if (styledTitle instanceof SpannableString) {
            ((SpannableString) styledTitle).setSpan(
                    new StyleSpan(Typeface.BOLD), 0, styledTitle.length(),
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        builder.setSmallIcon(R.drawable.ic_screenshot_camera)
                .setContentTitle(styledTitle)
                .setContentText(message == null || message.isEmpty() ? null : message)
                .setContentIntent(openPendingIntent)
                .setOngoing(true)
                .setOnlyAlertOnce(true);

        Bitmap preview = latestScreenshotPreviewBitmap;
        if (preview != null && !preview.isRecycled()) {
            builder.setLargeIcon(preview);
            Notification.BigPictureStyle style = new Notification.BigPictureStyle()
                    .bigPicture(preview).bigLargeIcon((Bitmap) null);
            if (message != null && !message.isEmpty()) style.setSummaryText(message);
            builder.setStyle(style);
        }
        return builder;
    }

    private String latestScreenshotNotificationTitle() {
        if (latestScreenshotPath == null || latestScreenshotPath.isEmpty()) return null;
        String name = new java.io.File(latestScreenshotPath).getName();
        if (name.toLowerCase(Locale.US).endsWith(".png")) {
            name = name.substring(0, name.length() - 4);
        }
        return name;
    }

    private Notification buildNotification(String message) {
        String title = latestScreenshotNotificationTitle();
        String content = message;
        if (title != null && (content == null
                || "Screenshot saved.".equals(content)
                || "Floating screenshot button is active.".equals(content)
                || content.startsWith("Latest screenshot:"))) {
            content = null;
        }
        Notification.Builder builder = createNotificationBuilder(title, content);
        if (latestScreenshotPath != null && !latestScreenshotPath.isEmpty()
                && latestScreenshotDirectory != null && !latestScreenshotDirectory.isEmpty()) {
            builder.addAction(android.R.drawable.ic_menu_delete,
                    "Delete screenshot", createDeleteScreenshotPendingIntent());
        }
        builder.addAction(R.drawable.ic_screenshot_camera,
                "Stop overlay", createStopPendingIntent());
        return builder.build();
    }

    private Notification buildDeleteConfirmationNotification() {
        Notification.Builder builder = createNotificationBuilder(
                "Delete screenshot?",
                "Do you actually want to delete this screenshot?");
        builder.addAction(android.R.drawable.ic_menu_delete,
                "Yes", createConfirmDeleteScreenshotPendingIntent());
        builder.addAction(android.R.drawable.ic_menu_close_clear_cancel,
                "No", createCancelDeleteConfirmationPendingIntent());
        return builder.build();
    }

    private void updateNotification(String message) {
        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (manager != null) {
            Notification notification = pendingDeleteConfirmationPath != null
                    && pendingDeleteConfirmationDirectory != null
                    ? buildDeleteConfirmationNotification()
                    : buildNotification(message);
            manager.notify(NOTIFICATION_ID, notification);
        }
    }

    private void loadLatestScreenshotPreview(IScreenshotUserService remote) {
        loadLatestScreenshotPreview(remote, latestScreenshotCaptureId);
    }

    private void loadLatestScreenshotPreview(
            IScreenshotUserService remote, String captureId) {
        final String path = latestScreenshotPath;
        final String directory = latestScreenshotDirectory;
        if (path == null || directory == null) return;
        previewExecutor.execute(() -> {
            long startedNanos = SystemClock.elapsedRealtimeNanos();
            Bitmap preview = null;
            try {
                if (remote == null) {
                    throw new IllegalStateException("Shizuku screenshot service is unavailable");
                }
                preview = remote.readScreenshotThumbnail(path, directory);
            } catch (Exception e) {
                Log.w(TAG, "Could not reload latest screenshot preview", e);
            }
            final Bitmap result = preview;
            final double processingDurationMs =
                    (SystemClock.elapsedRealtimeNanos() - startedNanos) / 1_000_000.0;
            mainHandler.post(() -> {
                if (path.equals(latestScreenshotPath)
                        && directory.equals(latestScreenshotDirectory)
                        && (captureId == null || captureId.equals(latestScreenshotCaptureId))) {
                    latestScreenshotPreviewBitmap = result;
                    updateNotification(null);
                } else if (result != null && !result.isRecycled()) {
                    result.recycle();
                }
            });
            if (captureId != null && !captureId.isEmpty()) {
                try {
                    String updateResult = ReportStorage.updateCaptureThumbnailDuration(
                            remote, captureId, processingDurationMs);
                    if (updateResult == null
                            || !updateResult.startsWith("THUMBNAIL_DURATION_UPDATE_SUCCESS")) {
                        Log.w(TAG, "Could not record thumbnail generation time: " + updateResult);
                    } else {
                        sendBroadcast(new Intent(ACTION_REPORT_UPDATED)
                                .setPackage(getPackageName()));
                    }
                } catch (Exception reportError) {
                    Log.w(TAG, "Could not update capture report with thumbnail generation time",
                            reportError);
                }
            }
        });
    }

    private void handleRequestDeleteConfirmation(Intent intent) {
        final String path = intent == null ? null
                : intent.getStringExtra(EXTRA_SCREENSHOT_PATH);
        final String directory = intent == null ? null
                : intent.getStringExtra(EXTRA_SCREENSHOT_DIRECTORY);
        if (screenshotDeleteInProgress) return;
        if (path == null || directory == null || !path.equals(latestScreenshotPath)
                || !directory.equals(latestScreenshotDirectory)) {
            pendingDeleteConfirmationPath = null;
            pendingDeleteConfirmationDirectory = null;
            Toast.makeText(this, "That screenshot is no longer the latest item.",
                    Toast.LENGTH_SHORT).show();
            updateNotification("Screenshot is no longer available.");
            return;
        }
        // This action only changes the notification. No filesystem operation is
        // attempted until the user explicitly selects Yes.
        pendingDeleteConfirmationPath = path;
        pendingDeleteConfirmationDirectory = directory;
        updateNotification("Do you actually want to delete this screenshot?");
    }

    private void handleCancelDeleteConfirmation(Intent intent) {
        final String path = intent == null ? null
                : intent.getStringExtra(EXTRA_SCREENSHOT_PATH);
        final String directory = intent == null ? null
                : intent.getStringExtra(EXTRA_SCREENSHOT_DIRECTORY);
        if (path == null || directory == null
                || !path.equals(pendingDeleteConfirmationPath)
                || !directory.equals(pendingDeleteConfirmationDirectory)) {
            return;
        }
        pendingDeleteConfirmationPath = null;
        pendingDeleteConfirmationDirectory = null;
        if (!path.equals(latestScreenshotPath)
                || !directory.equals(latestScreenshotDirectory)) {
            updateNotification("Screenshot is no longer available.");
            return;
        }
        updateNotification(null);
        if (latestScreenshotPreviewBitmap == null) {
            loadLatestScreenshotPreview(userServiceManager.getService());
        }
    }

    private void handleDeleteScreenshot(Intent intent) {
        final String path = intent == null ? null
                : intent.getStringExtra(EXTRA_SCREENSHOT_PATH);
        final String directory = intent == null ? null
                : intent.getStringExtra(EXTRA_SCREENSHOT_DIRECTORY);
        if (screenshotDeleteInProgress) return;
        if (path == null || directory == null || !path.equals(latestScreenshotPath)
                || !directory.equals(latestScreenshotDirectory)) {
            pendingDeleteConfirmationPath = null;
            pendingDeleteConfirmationDirectory = null;
            Toast.makeText(this, "That screenshot is no longer the latest item.",
                    Toast.LENGTH_SHORT).show();
            updateNotification("Screenshot is no longer available.");
            return;
        }
        final IScreenshotUserService remote = userServiceManager.getService();
        if (remote == null) {
            userServiceManager.ensureConnected();
            pendingDeleteConfirmationPath = path;
            pendingDeleteConfirmationDirectory = directory;
            updateNotification("Do you actually want to delete this screenshot?");
            Toast.makeText(this, "Cannot delete: Shizuku screenshot service is unavailable.",
                    Toast.LENGTH_LONG).show();
            return;
        }
        screenshotDeleteInProgress = true;
        pendingDeleteConfirmationPath = null;
        pendingDeleteConfirmationDirectory = null;
        updateNotification("Deleting screenshot…");
        captureExecutor.execute(() -> {
            String result;
            try { result = remote.deleteScreenshot(path, directory); }
            catch (Exception e) {
                result = "SCREENSHOT_DELETE_FAILED\n"
                        + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
                Log.e(TAG, "Screenshot deletion failed", e);
            }
            final String deleteResult = result;
            mainHandler.post(() -> {
                screenshotDeleteInProgress = false;
                if ("SCREENSHOT_DELETE_SUCCESS".equals(deleteResult)
                        || "SCREENSHOT_DELETE_NOT_FOUND".equals(deleteResult)) {
                    boolean deleted = "SCREENSHOT_DELETE_SUCCESS".equals(deleteResult);
                    if (path.equals(latestScreenshotPath)) {
                        pendingDeleteConfirmationPath = null;
                        pendingDeleteConfirmationDirectory = null;
                        latestScreenshotPath = null;
                        latestScreenshotDirectory = null;
                        latestScreenshotCaptureId = null;
                        latestScreenshotMediaStoreUri = null;
                        latestScreenshotPreviewBitmap = null;
                        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
                                .remove(PREF_LATEST_SCREENSHOT_PATH)
                                .remove(PREF_LATEST_SCREENSHOT_DIRECTORY)
                                .remove(PREF_LATEST_SCREENSHOT_CAPTURE_ID).apply();
                    }
                    String toastMessage = deleted
                            ? "Screenshot deleted:\n" + path
                            : "Screenshot was already missing:\n" + path;
                    Toast.makeText(this, toastMessage, Toast.LENGTH_LONG).show();
                    updateNotification(deleted ? "Screenshot deleted."
                            : "Screenshot is no longer available.");
                } else {
                    Log.w(TAG, "Screenshot deletion was not completed: " + deleteResult);
                    Toast.makeText(this, buildScreenshotDeleteFailureMessage(deleteResult, path),
                            Toast.LENGTH_LONG).show();
                    updateNotification("Screenshot deletion was not completed.");
                }
            });
        });
    }

    private String buildScreenshotDeleteFailureMessage(String result, String path) {
        String raw = result == null ? "null" : result;
        int newline = raw.indexOf('\n');
        String code = (newline >= 0 ? raw.substring(0, newline) : raw).trim();
        String detail = newline >= 0 ? raw.substring(newline + 1).trim() : "";
        String reason;
        switch (code) {
            case "SCREENSHOT_DELETE_PERMISSION_DENIED":
                reason = "Deletion was denied by filesystem permissions or access controls.";
                break;
            case "SCREENSHOT_DELETE_DIRECTORY_MISSING":
                reason = "The screenshot's category folder no longer exists.";
                break;
            case "SCREENSHOT_DELETE_NOT_REGULAR_FILE":
            case "SCREENSHOT_DELETE_INVALID_TARGET":
            case "SCREENSHOT_DELETE_INVALID_REQUEST":
                reason = "The target failed safety validation. Nothing was deleted.";
                break;
            case "SCREENSHOT_DELETE_INVALID_FILE":
                reason = "The target is not a valid screenshot file. Nothing was deleted.";
                break;
            case "SCREENSHOT_DELETE_BLOCKED":
            case "SCREENSHOT_DELETE_FAILED":
                reason = "Android could not remove the file. Check storage access, whether the folder or filesystem is read-only, and whether another app is using the file.";
                break;
            case "SCREENSHOT_DELETE_VERIFY_FAILED":
                reason = "The delete operation returned success, but the file is still present.";
                break;
            case "SCREENSHOT_DELETE_REJECTED":
                reason = "The screenshot target was rejected by the safety checks.";
                break;
            default:
                reason = "Screenshot deletion could not be completed.";
                break;
        }
        StringBuilder message = new StringBuilder(reason)
                .append("\nCode: ").append(code.isEmpty() ? "UNKNOWN" : code);
        if (!detail.isEmpty()) message.append("\nDetails: ").append(detail);
        if (path != null && !path.isEmpty()) message.append("\nPath: ").append(path);
        return message.toString();
    }

    private int dp(float value) {
        return Math.round(
                value * getResources().getDisplayMetrics().density);
    }

    private void getDisplaySize(Point out) {
        windowManager.getDefaultDisplay().getRealSize(out);
    }

    private void showOverlay() {

        if (!Settings.canDrawOverlays(this)
                || captureInProgress
                || overlayAdded) {
            return;
        }

        if (floatingButton == null) {
            createOverlayButton();
        }

        Point displaySize = new Point();
        getDisplaySize(displaySize);

        int buttonSize = dp(BUTTON_SIZE_DP);

        android.content.SharedPreferences preferences =
                getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        if (preferences.contains("button_x")) {
            buttonParams.x = preferences.getInt("button_x", 0);
            buttonParams.y = preferences.getInt("button_y", dp(120));
        } else {
            buttonParams.x =
                    Math.max(0, displaySize.x - buttonSize - dp(12));

            buttonParams.y =
                    Math.max(dp(80), displaySize.y / 3);
        }

        clampPosition(displaySize);

        try {
            windowManager.addView(floatingButton, buttonParams);
            overlayAdded = true;
            mainHandler.removeCallbacks(idleDimRunnable);
            mainHandler.postDelayed(idleDimRunnable, 2200L);
        } catch (Exception e) {
            Log.e(TAG, "Could not add floating button", e);
        }
    }

    private void createOverlayButton() {

        // Translucent graphite glass keeps the underlying app visible.
        // Android's public blur-behind API blurs the entire display, not just
        // this small overlay, so avoid enabling it for a floating camera button.
        GradientDrawable background = new GradientDrawable();
        background.setShape(GradientDrawable.OVAL);
        background.setColor(0xB3262B33);
        background.setStroke(dp(1), 0x66FFFFFF);

        RippleDrawable ripple = new RippleDrawable(
                ColorStateList.valueOf(0x33FFFFFF),
                background,
                null
        );

        ImageView button = new ImageView(this);

        button.setImageResource(R.drawable.ic_screenshot_camera);
        button.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        button.setPadding(dp(1), dp(1), dp(1), dp(1));
        button.setBackground(ripple);
        button.setElevation(dp(8));
        button.setAlpha(0.84f);
        button.setContentDescription("Take screenshot");

        floatingButton = button;

        int windowType =
                Build.VERSION.SDK_INT >= 26
                        ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                        : WindowManager.LayoutParams.TYPE_PHONE;

        // Match the original split-touch setup from commit 52496e0.
        // FLAG_NOT_FOCUSABLE also implies FLAG_NOT_TOUCH_MODAL; SPLIT_TOUCH lets
        // Android assign a second pointer to this overlay as a separate window.
        // The app under the first finger must itself support split touch.
        final int overlayWindowFlags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                | WindowManager.LayoutParams.FLAG_SPLIT_TOUCH;

        buttonParams = new WindowManager.LayoutParams(
                dp(BUTTON_SIZE_DP),
                dp(BUTTON_SIZE_DP),
                windowType,
                overlayWindowFlags,
                PixelFormat.TRANSLUCENT
        );

        buttonParams.gravity = Gravity.TOP | Gravity.START;

        button.setOnTouchListener(new View.OnTouchListener() {

            private int initialX;
            private int initialY;
            private float initialTouchX;
            private float initialTouchY;
            private boolean moved;

            private final int touchSlop =
                    ViewConfiguration.get(
                            FloatingOverlayService.this
                    ).getScaledTouchSlop();

            @Override
            public boolean onTouch(View view, MotionEvent event) {

                switch (event.getActionMasked()) {

                    case MotionEvent.ACTION_DOWN:

                        initialX = buttonParams.x;
                        initialY = buttonParams.y;

                        initialTouchX = event.getRawX();
                        initialTouchY = event.getRawY();

                        moved = false;

                        mainHandler.removeCallbacks(idleDimRunnable);
                        view.animate().alpha(0.84f).setDuration(120).start();
                        view.setPressed(true);

                        view.animate()
                                .scaleX(0.88f)
                                .scaleY(0.88f)
                                .rotation(-5f)
                                .setDuration(100)
                                .start();

                        return true;

                    case MotionEvent.ACTION_MOVE: {

                        float dx = event.getRawX() - initialTouchX;
                        float dy = event.getRawY() - initialTouchY;

                        if (!moved
                                && (Math.abs(dx) > touchSlop
                                || Math.abs(dy) > touchSlop)) {
                            moved = true;
                            view.setPressed(false);
                        }

                        if (moved) {

                            buttonParams.x = initialX + Math.round(dx);
                            buttonParams.y = initialY + Math.round(dy);

                            Point displaySize = new Point();
                            getDisplaySize(displaySize);
                            clampPosition(displaySize);

                            updateOverlayPosition();
                        }

                        return true;
                    }

                    case MotionEvent.ACTION_UP:

                        view.setPressed(false);

                        view.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .rotation(0f)
                                .setDuration(180)
                                .setInterpolator(new android.view.animation.OvershootInterpolator(1.15f))
                                .start();

                        mainHandler.removeCallbacks(idleDimRunnable);
                        mainHandler.postDelayed(idleDimRunnable, 2200L);

                        if (moved) {
                            snapToNearestEdge();
                        } else {
                            // The double-tap recognizer owns the only intentional
                            // tap delay. Do not add another dispatch delay here.
                            handleOverlayTap();
                        }

                        return true;

                    case MotionEvent.ACTION_CANCEL:

                        view.setPressed(false);

                        view.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100)
                                .start();

                        mainHandler.removeCallbacks(idleDimRunnable);
                        mainHandler.postDelayed(idleDimRunnable, 2200L);
                        if (moved) {
                            snapToNearestEdge();
                        }

                        return true;

                    default:
                        return true;
                }
            }
        });
    }

    private void clampPosition(Point displaySize) {

        if (buttonParams == null) {
            return;
        }

        int width = dp(BUTTON_SIZE_DP);
        int height = dp(BUTTON_SIZE_DP);

        buttonParams.x = Math.max(
                0,
                Math.min(buttonParams.x, displaySize.x - width)
        );

        buttonParams.y = Math.max(
                0,
                Math.min(buttonParams.y, displaySize.y - height)
        );
    }

    private void updateOverlayPosition() {

        if (!overlayAdded || floatingButton == null) {
            return;
        }

        try {
            windowManager.updateViewLayout(
                    floatingButton,
                    buttonParams
            );
        } catch (Exception e) {
            Log.w(TAG, "Overlay position update failed", e);
        }
    }

    private void snapToNearestEdge() {

        if (!overlayAdded || buttonParams == null) {
            return;
        }

        Point displaySize = new Point();
        getDisplaySize(displaySize);

        int buttonWidth = dp(BUTTON_SIZE_DP);

        int targetX =
                buttonParams.x + buttonWidth / 2 < displaySize.x / 2
                        ? 0
                        : displaySize.x - buttonWidth;

        int startX = buttonParams.x;

        ValueAnimator animator =
                ValueAnimator.ofInt(startX, targetX);

        animator.setDuration(SNAP_DURATION_MS);
        animator.setInterpolator(new DecelerateInterpolator());

        animator.addUpdateListener(animation -> {
            buttonParams.x = (Integer) animation.getAnimatedValue();
            updateOverlayPosition();
        });

        animator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                persistButtonPosition();
            }
        });

        animator.start();
    }

    private void persistButtonPosition() {

        if (buttonParams == null) {
            return;
        }

        getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
                .edit()
                .putInt("button_x", buttonParams.x)
                .putInt("button_y", buttonParams.y)
                .apply();
    }

    private void handleOverlayTap() {

        if (captureInProgress || !overlayAdded) {
            return;
        }

        if (pendingSingleTap != null) {
            mainHandler.removeCallbacks(pendingSingleTap);
            pendingSingleTap = null;
            toggleAssistantMenu();
            return;
        }

        pendingSingleTap = () -> {
            pendingSingleTap = null;
            performOverlayClick();
        };

        mainHandler.postDelayed(pendingSingleTap, DOUBLE_TAP_WINDOW_MS);
    }

    private void toggleAssistantMenu() {

        if (assistantMenu != null && assistantMenu.isVisible()) {
            dismissAssistantMenu();
            return;
        }

        if (assistantMenu == null) {
            assistantMenu = new FloatingAssistantMenu(
                    this,
                    windowManager,
                    seconds -> {
                        if (seconds == 0 || assistantTimerEndElapsedRealtime > 0) {
                            cancelAssistantTimer();
                        } else {
                            startAssistantTimer(seconds);
                        }
                        return kotlin.Unit.INSTANCE;
                    },
                    () -> {
                        dismissAssistantMenu();
                        performOverlayClick();
                        return kotlin.Unit.INSTANCE;
                    },
                    categoryId -> {
                        CaptureCategoryStore.setActive(this, categoryId, (selected, error) -> {
                            if (error != null) {
                                Toast.makeText(this, error, Toast.LENGTH_LONG).show();
                                return;
                            }
                            String categoryName = selected == null ? "Default" : selected.name;
                            String categoryPath = selected == null
                                    ? CaptureCategoryStore.DEFAULT_DIRECTORY : selected.path;
                            Toast.makeText(this, "Category: " + categoryName, Toast.LENGTH_SHORT).show();
                            if (userServiceManager != null) {
                                userServiceManager.recordDiagnosticEvent(null, "OVERLAY_CATEGORY_SELECTED",
                                        "categoryId=" + (selected == null ? "" : selected.id)
                                                + "; categoryName=" + categoryName
                                                + "; categoryPath=" + categoryPath);
                            }
                        });
                        return kotlin.Unit.INSTANCE;
                    },
                    () -> {
                        dismissAssistantMenu();
                        return kotlin.Unit.INSTANCE;
                    });
        }

        if (buttonParams == null) return;

        Point displaySize = new Point();
        getDisplaySize(displaySize);

        long remaining = Math.max(
                0L, assistantTimerEndElapsedRealtime - SystemClock.elapsedRealtime());
        int secondsRemaining = (int) ((remaining + 999L) / 1000L);

        try {
            assistantMenu.show(
                    buttonParams.x,
                    buttonParams.y,
                    displaySize.x,
                    displaySize.y,
                    assistantTimerEndElapsedRealtime > 0,
                    secondsRemaining);
        } catch (Exception e) {
            Log.e(TAG, "Could not show assistant menu", e);
            dismissAssistantMenu();
        }
    }

    private void dismissAssistantMenu() {
        FloatingAssistantMenu current = assistantMenu;
        assistantMenu = null;
        if (current != null) {
            current.dismiss();
        }
    }

    private void startAssistantTimer(int seconds) {

        if (seconds < 1 || seconds > 999) return;

        mainHandler.removeCallbacks(assistantTimerTick);

        CaptureCategoryStore.Category timerCategory = CaptureCategoryStore.getActive(this);
        assistantTimerCategoryId = timerCategory == null ? "" : timerCategory.id;
        assistantTimerCategoryName = timerCategory == null ? "Default" : timerCategory.name;
        assistantTimerCategoryPath = timerCategory == null
                ? CaptureCategoryStore.DEFAULT_DIRECTORY : timerCategory.path;

        long now = SystemClock.elapsedRealtime();
        assistantTimerStartedElapsedRealtime = now;
        assistantTimerDurationSeconds = seconds;
        assistantTimerEndElapsedRealtime = now + seconds * 1000L;

        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
                .putLong(KEY_TIMER_END, assistantTimerEndElapsedRealtime)
                .putLong(KEY_TIMER_START, assistantTimerStartedElapsedRealtime)
                .putLong(KEY_TIMER_WALL_START, System.currentTimeMillis())
                .putInt(KEY_TIMER_DURATION, assistantTimerDurationSeconds)
                .putString(KEY_TIMER_CATEGORY_ID, assistantTimerCategoryId)
                .putString(KEY_TIMER_CATEGORY_NAME, assistantTimerCategoryName)
                .putString(KEY_TIMER_CATEGORY_PATH, assistantTimerCategoryPath)
                .apply();

        updateAssistantTimer();
    }

    private void restoreAssistantTimer() {

        android.content.SharedPreferences preferences =
                getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        long end = preferences.getLong(KEY_TIMER_END, 0L);
        long start = preferences.getLong(KEY_TIMER_START, 0L);
        long wallStart = preferences.getLong(KEY_TIMER_WALL_START, 0L);
        int duration = preferences.getInt(KEY_TIMER_DURATION, 0);
        assistantTimerCategoryId = preferences.getString(KEY_TIMER_CATEGORY_ID, "");
        assistantTimerCategoryName = preferences.getString(KEY_TIMER_CATEGORY_NAME, "Default");
        assistantTimerCategoryPath = preferences.getString(
                KEY_TIMER_CATEGORY_PATH, CaptureCategoryStore.DEFAULT_DIRECTORY);

        long elapsedRealtimeDelta = SystemClock.elapsedRealtime() - start;
        long wallClockDelta = System.currentTimeMillis() - wallStart;
        boolean sameBoot = wallStart > 0
                && Math.abs(wallClockDelta - elapsedRealtimeDelta) <= 60000L;

        if (sameBoot && start > 0 && duration >= 1 && duration <= 999) {
            assistantTimerEndElapsedRealtime = end;
            assistantTimerStartedElapsedRealtime = start;
            assistantTimerDurationSeconds = duration;

            if (end <= SystemClock.elapsedRealtime()) {
                handleAssistantTimerExpired();
            } else {
                updateAssistantTimer();
            }
        } else {
            clearAssistantTimerState();
        }
    }

    private void cancelAssistantTimer() {

        mainHandler.removeCallbacks(assistantTimerTick);
        clearAssistantTimerState();

        if (assistantMenu != null) {
            assistantMenu.updateTimerState(false, 0);
        }
    }

    private void clearAssistantTimerState() {

        assistantTimerEndElapsedRealtime = 0L;
        assistantTimerStartedElapsedRealtime = 0L;
        assistantTimerDurationSeconds = 0;

        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
                .remove(KEY_TIMER_END)
                .remove(KEY_TIMER_START)
                .remove(KEY_TIMER_WALL_START)
                .remove(KEY_TIMER_DURATION)
                .remove(KEY_TIMER_CATEGORY_ID)
                .remove(KEY_TIMER_CATEGORY_NAME)
                .remove(KEY_TIMER_CATEGORY_PATH)
                .apply();
    }

    private void updateAssistantTimer() {

        if (assistantTimerEndElapsedRealtime <= 0) return;

        long remainingMillis =
                assistantTimerEndElapsedRealtime - SystemClock.elapsedRealtime();

        if (remainingMillis <= 0) {
            handleAssistantTimerExpired();
            return;
        }

        int secondsRemaining = (int) ((remainingMillis + 999L) / 1000L);

        if (assistantMenu != null) {
            assistantMenu.updateTimerState(true, secondsRemaining);
        }

        mainHandler.removeCallbacks(assistantTimerTick);
        mainHandler.postDelayed(
                assistantTimerTick,
                Math.min(250L, remainingMillis));
    }

    private void handleAssistantTimerExpired() {

        mainHandler.removeCallbacks(assistantTimerTick);

        final int configuredSeconds = assistantTimerDurationSeconds;
        final long timerStartedAt = assistantTimerStartedElapsedRealtime;

        clearAssistantTimerState();

        if (assistantMenu != null) {
            assistantMenu.updateTimerState(false, 0);
        }

        if (captureInProgress) {
            pendingTimerCapture = true;
            pendingTimerDurationSeconds = configuredSeconds;
            pendingTimerStartedElapsedRealtime = timerStartedAt;
            pendingTimerCategoryId = assistantTimerCategoryId;
            pendingTimerCategoryName = assistantTimerCategoryName;
            pendingTimerCategoryPath = assistantTimerCategoryPath;
            return;
        }

        hideOverlay();
        mainHandler.postDelayed(
                () -> startCaptureFromOverlay(
                        "Assistant Timer",
                        configuredSeconds,
                        SystemClock.elapsedRealtime() - timerStartedAt,
                        assistantTimerCategoryId,
                        assistantTimerCategoryName,
                        assistantTimerCategoryPath),
                100L);
    }

    private void startQueuedTimerCapture() {

        if (!pendingTimerCapture || captureInProgress) return;

        int duration = pendingTimerDurationSeconds;
        long timerStartedAt = pendingTimerStartedElapsedRealtime;

        pendingTimerCapture = false;
        pendingTimerDurationSeconds = 0;
        pendingTimerStartedElapsedRealtime = 0L;
        String categoryId = pendingTimerCategoryId;
        String categoryName = pendingTimerCategoryName;
        String categoryPath = pendingTimerCategoryPath;
        pendingTimerCategoryId = "";
        pendingTimerCategoryName = "";
        pendingTimerCategoryPath = CaptureCategoryStore.DEFAULT_DIRECTORY;

        hideOverlay();
        mainHandler.postDelayed(
                () -> startCaptureFromOverlay(
                        "Assistant Timer",
                        duration,
                        SystemClock.elapsedRealtime() - timerStartedAt,
                        categoryId, categoryName, categoryPath),
                100L);
    }

    private void performOverlayClick() {

        if (captureInProgress || !overlayAdded || floatingButton == null) {
            return;
        }

        final String categoryId = CaptureCategoryStore.getActiveId(this);
        final String categoryName = CaptureCategoryStore.getActiveName(this);
        final String categoryPath = CaptureCategoryStore.getActivePath(this);

        // Remove the overlay before capture so it cannot appear in the
        // screenshot. Wait only briefly for WindowManager's removal to reach
        // the display; the previous shrink animation plus 100 ms pause added
        // latency without contributing to gesture recognition.
        hideOverlay();
        mainHandler.postDelayed(
                () -> startCaptureFromOverlay("Floating Overlay", 0, 0L,
                        categoryId, categoryName, categoryPath),
                32L);
    }

    private void hideOverlay() {

        if (!overlayAdded || floatingButton == null) {
            return;
        }

        try {
            windowManager.removeView(floatingButton);
        } catch (Exception e) {
            Log.w(TAG, "Could not remove floating button", e);
        }

        overlayAdded = false;
    }

    private void startCaptureFromOverlay(
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis) {
        startCaptureFromOverlay(source, timerDurationSeconds, timerElapsedMillis,
                CaptureCategoryStore.getActiveId(this),
                CaptureCategoryStore.getActiveName(this),
                CaptureCategoryStore.getActivePath(this));
    }

    private void startCaptureFromOverlay(
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis,
            String categoryId,
            String categoryName,
            String categoryPath) {

        if (captureInProgress) {
            if ("Assistant Timer".equals(source)) {
                pendingTimerCapture = true;
                pendingTimerDurationSeconds = timerDurationSeconds;
                pendingTimerStartedElapsedRealtime =
                        SystemClock.elapsedRealtime() - timerElapsedMillis;
                pendingTimerCategoryId = categoryId == null ? "" : categoryId;
                pendingTimerCategoryName = categoryName == null ? "" : categoryName;
                pendingTimerCategoryPath = categoryPath == null
                        ? CaptureCategoryStore.DEFAULT_DIRECTORY : categoryPath;
            }
            return;
        }

        final long captureRequestedNanos = SystemClock.elapsedRealtimeNanos();
        activeCaptureSource = source == null ? "Floating Overlay" : source;
        activeTimerDurationSeconds = timerDurationSeconds;
        activeTimerElapsedMillis = timerElapsedMillis;
        activeCaptureCategoryId = categoryId == null ? "" : categoryId;
        activeCaptureCategoryName = categoryName == null ? "" : categoryName;
        activeCaptureCategoryPath = categoryPath == null || categoryPath.isEmpty()
                ? CaptureCategoryStore.DEFAULT_DIRECTORY : categoryPath;
        activeTimerStartedElapsedRealtime = "Assistant Timer".equals(activeCaptureSource)
                ? SystemClock.elapsedRealtime() - timerElapsedMillis : 0L;

        final IScreenshotUserService remote = userServiceManager.getService();
        if (remote == null) {
            ScreenshotUserServiceManager.ConnectionSnapshot snapshot = userServiceManager.getSnapshot();
            String detail = snapshot.getMessage();
            if (!snapshot.getError().isEmpty()) detail += " " + snapshot.getError();
            String reasonCode = "USER_SERVICE_" + snapshot.getState();
            persistPreCaptureFailure(reasonCode, detail, activeCaptureSource,
                    activeTimerDurationSeconds, activeTimerElapsedMillis);
            userServiceManager.recordDiagnosticEvent(null, "OVERLAY_CAPTURE_BLOCKED",
                    "reasonCode=" + reasonCode + "; state=" + snapshot.getState()
                            + "; message=" + detail);
            Toast.makeText(this, "Cannot capture: " + detail, Toast.LENGTH_LONG).show();
            updateNotification("Screenshot service unavailable. Check Shizuku.");
            showOverlay();
            // Reconnect in the background, but do not hold this capture request
            // open. The user can try again once the manager reports CONNECTED.
            userServiceManager.ensureConnected();
            return;
        }

        captureInProgress = true;
        updateNotification("Capturing screenshot…");
        final String captureSource = activeCaptureSource;
        final int timerDuration = activeTimerDurationSeconds;
        final long timerStartedAt = activeTimerStartedElapsedRealtime;
        final String categoryIdSnapshot = activeCaptureCategoryId;
        final String categoryNameSnapshot = activeCaptureCategoryName;
        final String categoryPathSnapshot = activeCaptureCategoryPath;
        captureExecutor.execute(() -> performCapture(remote, captureSource,
                timerDuration, timerStartedAt, categoryIdSnapshot,
                categoryNameSnapshot, categoryPathSnapshot, captureRequestedNanos));
    }

    private void persistPreCaptureFailure(
            String reasonCode,
            String reason) {
        persistPreCaptureFailure(
                reasonCode,
                reason,
                activeCaptureSource,
                activeTimerDurationSeconds,
                activeTimerElapsedMillis);
    }

    private void persistPreCaptureFailure(
            String reasonCode,
            String reason,
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis) {

        final String captureId = UUID.randomUUID().toString();
        final long createdAtMillis = System.currentTimeMillis();

        final int compressionLevel = Math.max(0, Math.min(9,
                getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
                        .getInt(KEY_COMPRESSION_LEVEL, 1)));
        final String categoryId = activeCaptureCategoryId;
        final String categoryName = activeCaptureCategoryName;
        final String categoryPath = activeCaptureCategoryPath;

        final String report =
                "===== FLOATING SCREENSHOT REPORT =====\n"
                + "Capture ID: " + captureId + "\n"
                + "Created: " + createdAtMillis + "\n"
                + "Source: " + source + "\n"
                + "Category: " + (categoryName.isEmpty() ? "Default" : categoryName) + "\n"
                + "Category path: " + categoryPath + "\n"
                + ("Assistant Timer".equals(source)
                ? "Timer triggered: true\nConfigured timer duration: "
                        + timerDurationSeconds + " seconds\nTimer elapsed before capture: "
                        + timerElapsedMillis + " ms\n"
                : "Timer triggered: false\n")
                + "Status: FAILED\n"
                + "Screenshot: unavailable\n"
                + "Compression level: " + compressionLevel + "\n"
                + "Failure reason: " + reasonCode + "\n"
                + "Details: " + reason + "\n"
                + "Screenshot was not attempted because the Shizuku "
                + "UserService was unavailable.\n"
                + "======================================";

        captureExecutor.execute(() -> {
            try {
                String result = ReportStorage.saveReport(
                        null,
                        captureId,
                        createdAtMillis,
                        "FAILED",
                        null,
                        compressionLevel,
                        report,
                        source + ":" + reasonCode,
                        categoryId,
                        categoryName,
                        categoryPath);

                Log.i(TAG, "Pre-capture failure report: " + result);
                if (result != null && result.startsWith("REPORT_SAVE_SUCCESS_FALLBACK")) {
                    mainHandler.post(() -> Toast.makeText(this,
                            "Shizuku report storage unavailable. Used all-files access instead.",
                            Toast.LENGTH_LONG).show());
                } else if (result == null || !result.startsWith("REPORT_SAVE_SUCCESS")) {
                    mainHandler.post(() -> Toast.makeText(this,
                            "Could not save the pre-capture failure report: " + result,
                            Toast.LENGTH_LONG).show());
                }

            } catch (Exception e) {
                boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                if (userServiceManager != null) {
                    userServiceManager.recordDiagnosticEvent(captureId,
                            "OVERLAY_FAILURE_REPORT_PERSISTENCE_FAILED",
                            Log.getStackTraceString(e));
                }
                Log.e(TAG,
                        "Could not persist pre-capture failure report", e);
                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(this,
                            "Attempted report storage with all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    Toast.makeText(this,
                            "Could not save the failure report: " + safeErrorMessage(e),
                            Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private static String safeErrorMessage(Throwable error) {
        if (error == null) return "Unknown error";
        String message = error.getMessage();
        return message == null || message.trim().isEmpty()
                ? "No error message provided" : message;
    }

    private void recordCaptureEvent(IScreenshotUserService remote, String captureId,
                                    String event, String details) {
        try {
            String result = ReportStorage.recordDiagnosticEvent(
                    remote, captureId, event, details);
            if (result != null && result.startsWith("EVENT_LOG_SUCCESS_FALLBACK")) {
                mainHandler.post(() -> Toast.makeText(this,
                        "Shizuku diagnostic storage unavailable. Used all-files access instead.",
                        Toast.LENGTH_LONG).show());
            } else if (result == null || !result.startsWith("EVENT_LOG_SUCCESS")) {
                Log.w(TAG, "Could not persist " + event + ": " + result);
                mainHandler.post(() -> Toast.makeText(this,
                        "Could not persist overlay diagnostic event: " + event,
                        Toast.LENGTH_LONG).show());
            }
        } catch (Exception e) {
            boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
            Log.w(TAG, "Diagnostic event persistence failed: " + event, e);
            if (userServiceManager != null) {
                userServiceManager.recordDiagnosticEvent(captureId, event,
                        (details == null ? "" : details + "; ")
                                + "overlayDiagnosticWriteFailure=" + safeErrorMessage(e));
            }
            mainHandler.post(() -> {
                if (fallbackUsed) Toast.makeText(this,
                        "Attempted overlay diagnostics with all-files access after Shizuku failed.",
                        Toast.LENGTH_LONG).show();
                Toast.makeText(this,
                        "Could not save overlay diagnostic event: " + safeErrorMessage(e),
                        Toast.LENGTH_LONG).show();
            });
        }
    }

    private void performCapture(
            IScreenshotUserService remote,
            String source,
            int timerDurationSeconds,
            long timerStartedAtElapsedRealtime,
            String categoryId,
            String categoryName,
            String categoryPath,
            long captureRequestedNanos) {

        final long timerElapsedMillis = "Assistant Timer".equals(source)
                && timerStartedAtElapsedRealtime > 0
                ? SystemClock.elapsedRealtime() - timerStartedAtElapsedRealtime
                : 0L;

        final String captureId = UUID.randomUUID().toString();
        final long createdAtMillis = System.currentTimeMillis();

        final long startedNanos = captureRequestedNanos > 0L
                ? captureRequestedNanos : SystemClock.elapsedRealtimeNanos();
        recordCaptureEvent(remote, captureId, "OVERLAY_CAPTURE_STARTED",
                "source=" + source + "; compressionLevel will be read from preferences"
                        + "; categoryId=" + categoryId + "; categoryName=" + categoryName
                        + "; categoryPath=" + categoryPath
                        + "; timerDurationSeconds=" + timerDurationSeconds
                        + "; timerElapsedMillis=" + timerElapsedMillis);

        int compressionLevel = getSharedPreferences(
                PREFS_NAME, MODE_PRIVATE
        ).getInt(KEY_COMPRESSION_LEVEL, 1);

        compressionLevel =
                Math.max(0, Math.min(9, compressionLevel));

        String result;
        String screenshotPath = null;
        String status = "FAILED";

        try {

            result = remote.captureScreenshot(
                    categoryPath,
                    compressionLevel,
                    captureId,
                    createdAtMillis,
                    source,
                    timerDurationSeconds,
                    timerElapsedMillis,
                    categoryId,
                    categoryName,
                    categoryPath,
                    userServiceManager.getAppBridge()
            );

            if (result == null) {
                throw new IllegalStateException(
                        "Screenshot service returned null");
            }
            recordCaptureEvent(remote, captureId, "OVERLAY_CAPTURE_IPC_RETURNED",
                    "result=" + (result.startsWith("SUCCESS") ? "SUCCESS" : "FAILURE")
                            + "; durationMs=" + ((SystemClock.elapsedRealtimeNanos() - startedNanos) / 1_000_000.0)
                            + "; resultLengthChars=" + result.length());

            if (result.startsWith("SUCCESS\n")) {
                status = "SUCCESS";
                screenshotPath = reportValue(result, "CAPTURE_PATH");
                String finalizationStatus =
                        reportValue(result, "CAPTURE_FINALIZATION_STATUS");
                String xmpStatus =
                        reportValue(result, "XMP_VERIFICATION_STATUS");

                if (screenshotPath != null && !screenshotPath.isEmpty()) {
                    recordCaptureEvent(remote, captureId, "OVERLAY_CAPTURE_PIPELINE_COMPLETED",
                            "finalPath=" + screenshotPath
                                    + "; finalizationStatus=" + finalizationStatus
                                    + "; xmpStatus=" + xmpStatus);
                } else {
                    screenshotPath = null;
                    recordCaptureEvent(remote, captureId, "OVERLAY_CAPTURE_FINAL_PATH_MISSING",
                            "The UserService reported capture success without a final path.");
                    result += "\nFinalization warning: the final screenshot path was not returned.";
                }
            } else {
                status = result.startsWith("RAW_CAPTURE_INTERRUPTED")
                        ? "INTERRUPTED" : "FAILED";
            }

        } catch (Exception e) {
            status = "FAILED";
            recordCaptureEvent(remote, captureId, "OVERLAY_CAPTURE_EXCEPTION",
                    Log.getStackTraceString(e));
            result = "FLOATING_CAPTURE_FAILED\n"
                    + e.getClass().getSimpleName()
                    + ": " + (safeErrorMessage(e));
        }

        long durationNanos =
                SystemClock.elapsedRealtimeNanos() - startedNanos;

        String report =
                "===== FLOATING SCREENSHOT REPORT =====\n"
                        + "Capture ID: " + captureId + "\n"
                        + "Created: " + createdAtMillis + "\n"
                        + "Source: " + source + "\n"
                        + ("Assistant Timer".equals(source)
                        ? "Timer triggered: true\nConfigured timer duration: "
                                + timerDurationSeconds + " seconds\nTimer elapsed before capture: "
                                + timerElapsedMillis + " ms\n"
                        : "Timer triggered: false\n")
                        + "Status: " + status + "\n"
                        + "Screenshot: "
                        + (screenshotPath == null
                        ? "unavailable" : screenshotPath) + "\n"
                        + "Compression level: " + compressionLevel + "\n"
                        + "Floating capture duration: "
                        + String.format(
                                Locale.US,
                                "%.3f",
                                durationNanos / 1_000_000.0
                        ) + " ms\n\n"
                        + "USER SERVICE RESULT\n"
                        + result
                        + "\n======================================";

        try {

            String saveResult = ReportStorage.saveReport(
                    remote,
                    captureId,
                    createdAtMillis,
                    status,
                    screenshotPath,
                    compressionLevel,
                    report,
                    source,
                    categoryId,
                    categoryName,
                    categoryPath);

            Log.i(TAG, "Floating capture report save: " + saveResult);
            if (saveResult != null && saveResult.startsWith("REPORT_SAVE_SUCCESS_FALLBACK")) {
                mainHandler.post(() -> Toast.makeText(this,
                        "Shizuku report storage unavailable. Used all-files access instead.",
                        Toast.LENGTH_LONG).show());
            } else if (saveResult == null || !saveResult.startsWith("REPORT_SAVE_SUCCESS")) {
                mainHandler.post(() -> Toast.makeText(this,
                        "Could not save the floating capture report: " + saveResult,
                        Toast.LENGTH_LONG).show());
            }
            recordCaptureEvent(remote, captureId, "OVERLAY_REPORT_PERSISTED",
                    "status=" + status + "; screenshotPath=" + screenshotPath
                            + "; result=" + saveResult);

        } catch (Exception e) {
            boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
            recordCaptureEvent(remote, captureId, "OVERLAY_REPORT_PERSISTENCE_FAILED",
                    Log.getStackTraceString(e));
            Log.e(TAG, "Could not save floating capture report", e);
            mainHandler.post(() -> {
                if (fallbackUsed) Toast.makeText(this,
                        "Attempted report storage with all-files access after Shizuku failed.",
                        Toast.LENGTH_LONG).show();
                Toast.makeText(this,
                        "Could not save the floating capture report: " + safeErrorMessage(e),
                        Toast.LENGTH_LONG).show();
            });
        }

        sendBroadcast(new Intent(ACTION_REPORT_UPDATED)
                .setPackage(getPackageName()));

        final String finalResult = result;
        final String finalStatus = status;
        final String finalPath = screenshotPath;
        final String finalSource = source;
        final String finalDirectory = categoryPath;

        mainHandler.post(() -> {

            captureInProgress = false;

            showOverlay();

            if ("SUCCESS".equals(finalStatus) && finalPath != null) {
                latestScreenshotPath = finalPath;
                latestScreenshotDirectory = finalDirectory;
                latestScreenshotCaptureId = captureId;
                latestScreenshotMediaStoreUri = null;
                pendingDeleteConfirmationPath = null;
                pendingDeleteConfirmationDirectory = null;
                // Preview data is transient. Load the new thumbnail separately
                // after restoring the overlay and publishing capture completion.
                latestScreenshotPreviewBitmap = null;
                getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
                        .putString(PREF_LATEST_SCREENSHOT_PATH, finalPath)
                        .putString(PREF_LATEST_SCREENSHOT_DIRECTORY, finalDirectory)
                        .putString(PREF_LATEST_SCREENSHOT_CAPTURE_ID, captureId).apply();
                scanScreenshotIntoMediaStore(finalPath);
            }
            updateNotification(
                    "SUCCESS".equals(finalStatus)
                            ? null
                            : "Screenshot failed. Open the app for details."
            );
            if ("SUCCESS".equals(finalStatus) && finalPath != null) {
                loadLatestScreenshotPreview(remote, captureId);
            }

            if ("Assistant Timer".equals(finalSource)
                    && "SUCCESS".equals(finalStatus)
                    && finalPath != null) {
                Toast.makeText(
                        FloatingOverlayService.this,
                        "Timer screenshot saved",
                        Toast.LENGTH_SHORT).show();
            }
            String addedSuffix = reportValue(finalResult, "FILENAME_SUFFIX");
            if ("SUCCESS".equals(finalStatus) && addedSuffix != null) {
                String finalName = finalPath == null ? "screenshot"
                        : finalPath.substring(finalPath.lastIndexOf('/') + 1);
                Toast.makeText(FloatingOverlayService.this,
                        "Filename already existed. Saved as " + finalName,
                        Toast.LENGTH_LONG).show();
            }

            if (pendingTimerCapture) {
                mainHandler.postDelayed(
                        FloatingOverlayService.this::startQueuedTimerCapture,
                        100L);
            }
        });
    }

    private static String reportValue(String report, String key) {

        if (report == null || key == null) {
            return null;
        }

        String prefix = key + "=";

        for (String line : report.split("\\n")) {

            if (line.startsWith(prefix)) {
                return line.substring(prefix.length()).trim();
            }
        }

        return null;
    }

    @Override
    public void onTaskRemoved(Intent rootIntent) {
        // Keep the foreground service alive when its Activity task
        // is dismissed from the Recent Apps screen.
        super.onTaskRemoved(rootIntent);
    }

    @Override
    public void onDestroy() {

        mainHandler.removeCallbacksAndMessages(null);

        dismissAssistantMenu();

        hideOverlay();

        userServiceManager.removeListener(userServiceListener);
        CaptureCategoryStore.removeListener(categoryListener);

        captureExecutor.shutdownNow();
        previewExecutor.shutdownNow();

        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
