package com.aman.shizukutest;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.graphics.PorterDuff;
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

    private static final String SCREENSHOT_DIRECTORY =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private static final String CHANNEL_ID =
            "floating_screenshot_service";

    private static final int NOTIFICATION_ID = 4101;
    private static final int BUTTON_SIZE_DP = 48;
    private static final int SNAP_DURATION_MS = 180;
    private static final long DOUBLE_TAP_WINDOW_MS = 250L;
    private static final String KEY_TIMER_END = "assistant_timer_end_elapsed";
    private static final String KEY_TIMER_START = "assistant_timer_start_elapsed";
    private static final String KEY_TIMER_DURATION = "assistant_timer_duration_seconds";
    private static final String KEY_TIMER_WALL_START = "assistant_timer_wall_start";

    private static final long CAPTURE_BIND_TIMEOUT_MS = 15000L;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private final ExecutorService captureExecutor =
            Executors.newSingleThreadExecutor();

    private WindowManager windowManager;
    private ImageView floatingButton;
    private WindowManager.LayoutParams buttonParams;

    private boolean overlayAdded;
    private boolean captureInProgress;
    private boolean capturePending;
    private boolean userServiceBinding;

    private AssistantMenuController assistantMenu;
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

    private IScreenshotUserService screenshotUserService;

    /*
     * This deliberately has a different process suffix and tag from
     * MainActivity's UserService binding. The Activity destroys its own
     * binding in onDestroy(); it must not destroy this background binding.
     */
    private final Shizuku.UserServiceArgs userServiceArgs =
            new Shizuku.UserServiceArgs(
                    new ComponentName(
                            "com.aman.shizukutest",
                            ScreenshotUserService.class.getName()
                    )
            )
                    .daemon(false)
                    .processNameSuffix("floating-screenshot")
                    .tag("FloatingScreenshotUserService");

    private final Shizuku.OnBinderReceivedListener binderReceivedListener =
            () -> mainHandler.post(this::ensureUserServiceBound);

    private final Shizuku.OnBinderDeadListener binderDeadListener =
            () -> mainHandler.post(() -> {
                screenshotUserService = null;
                userServiceBinding = false;
            });

    private final ServiceConnection userServiceConnection =
            new ServiceConnection() {

                @Override
                public void onServiceConnected(
                        ComponentName name,
                        IBinder binder) {

                    screenshotUserService =
                            IScreenshotUserService.Stub.asInterface(binder);

                    userServiceBinding = false;

                    if (capturePending) {
                        runPendingCapture();
                    }
                }

                @Override
                public void onServiceDisconnected(ComponentName name) {

                    screenshotUserService = null;
                    userServiceBinding = false;

                    if (capturePending) {
                        mainHandler.postDelayed(
                                FloatingOverlayService.this::ensureUserServiceBound,
                                500
                        );
                    }
                }
            };

    @Override
    public void onCreate() {
        super.onCreate();

        windowManager =
                (WindowManager) getSystemService(WINDOW_SERVICE);

        createNotificationChannel();

        Shizuku.addBinderReceivedListener(binderReceivedListener);
        Shizuku.addBinderDeadListener(binderDeadListener);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        String action = intent == null ? null : intent.getAction();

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

        if (!Settings.canDrawOverlays(this)) {
            updateNotification("Overlay permission is unavailable.");
            hideOverlay();
            stopForeground(true);
            stopSelf();
            return START_NOT_STICKY;
        }

        showOverlay();
        restoreAssistantTimer();
        ensureUserServiceBound();

        return START_STICKY;
    }

    private void startAsForegroundService() {

        Notification notification =
                buildNotification("Floating screenshot button is active.");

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

    private Notification buildNotification(String message) {

        Intent openIntent = new Intent(this, MainActivity.class);

        openIntent.addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TOP
                        | Intent.FLAG_ACTIVITY_SINGLE_TOP
        );

        PendingIntent openPendingIntent =
                PendingIntent.getActivity(
                        this,
                        4101,
                        openIntent,
                        PendingIntent.FLAG_UPDATE_CURRENT
                                | PendingIntent.FLAG_IMMUTABLE
                );

        Notification.Builder builder;

        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(this, CHANNEL_ID);
        } else {
            builder = new Notification.Builder(this);
            builder.setPriority(Notification.PRIORITY_LOW);
        }

        return builder
                .setSmallIcon(R.drawable.ic_screenshot_camera)
                .setContentTitle("Screenshot Test")
                .setContentText(message)
                .setContentIntent(openPendingIntent)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .addAction(
                        R.drawable.ic_screenshot_camera,
                        "Stop",
                        createStopPendingIntent()
                )
                .build();
    }

    private void updateNotification(String message) {

        NotificationManager manager =
                (NotificationManager) getSystemService(
                        NOTIFICATION_SERVICE);

        if (manager != null) {
            manager.notify(
                    NOTIFICATION_ID,
                    buildNotification(message)
            );
        }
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
        } catch (Exception e) {
            Log.e(TAG, "Could not add floating button", e);
        }
    }

    private void createOverlayButton() {

        GradientDrawable background = new GradientDrawable();
        background.setShape(GradientDrawable.OVAL);
        background.setColor(Color.rgb(218, 220, 224));
        background.setStroke(dp(1), 0x665F6368);

        RippleDrawable ripple = new RippleDrawable(
                ColorStateList.valueOf(0x443C4043),
                background,
                null
        );

        ImageView button = new ImageView(this);

        button.setImageResource(R.drawable.ic_screenshot_camera);
        button.setColorFilter(Color.rgb(32, 33, 36), PorterDuff.Mode.SRC_IN);
        button.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        button.setPadding(dp(12), dp(12), dp(12), dp(12));
        button.setBackground(ripple);
        button.setElevation(dp(7));
        button.setAlpha(0.97f);
        button.setContentDescription("Take screenshot");

        floatingButton = button;

        int windowType =
                Build.VERSION.SDK_INT >= 26
                        ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                        : WindowManager.LayoutParams.TYPE_PHONE;

        buttonParams = new WindowManager.LayoutParams(
                dp(BUTTON_SIZE_DP),
                dp(BUTTON_SIZE_DP),
                windowType,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
                        | WindowManager.LayoutParams.FLAG_SPLIT_TOUCH,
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

                        view.setPressed(true);

                        view.animate()
                                .scaleX(0.93f)
                                .scaleY(0.93f)
                                .setDuration(90)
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
                                .setDuration(100)
                                .start();

                        if (moved) {
                            snapToNearestEdge();
                        } else {
                            mainHandler.postDelayed(
                                    FloatingOverlayService.this::handleOverlayTap,
                                    45
                            );
                        }

                        return true;

                    case MotionEvent.ACTION_CANCEL:

                        view.setPressed(false);

                        view.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100)
                                .start();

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
            assistantMenu = new AssistantMenuController(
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
                        CaptureCategoryStore.setActive(this, categoryId);
                        Toast.makeText(this,
                                "Active category: " + CaptureCategoryStore.getActiveName(this),
                                Toast.LENGTH_SHORT).show();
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
        AssistantMenuController current = assistantMenu;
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

        floatingButton.animate()
                .scaleX(0.88f)
                .scaleY(0.88f)
                .setDuration(75)
                .withEndAction(() -> {
                    hideOverlay();
                    mainHandler.postDelayed(
                            () -> startCaptureFromOverlay("Floating Overlay", 0, 0L,
                                    categoryId, categoryName, categoryPath),
                            100L);
                })
                .start();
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

        activeCaptureSource = source == null ? "Floating Overlay" : source;
        activeTimerDurationSeconds = timerDurationSeconds;
        activeTimerElapsedMillis = timerElapsedMillis;
        activeCaptureCategoryId = categoryId == null ? "" : categoryId;
        activeCaptureCategoryName = categoryName == null ? "" : categoryName;
        activeCaptureCategoryPath = categoryPath == null || categoryPath.isEmpty()
                ? CaptureCategoryStore.DEFAULT_DIRECTORY : categoryPath;
        activeTimerStartedElapsedRealtime = "Assistant Timer".equals(activeCaptureSource)
                ? SystemClock.elapsedRealtime() - timerElapsedMillis : 0L;

        try {
            if (!Shizuku.pingBinder()) {
                persistPreCaptureFailure(
                        "SHIZUKU_UNAVAILABLE",
                        "Shizuku binder is unavailable.",
                        activeCaptureSource,
                        activeTimerDurationSeconds,
                        activeTimerElapsedMillis);
                updateNotification(
                        "Shizuku is unavailable. Report saved if storage access is allowed.");
                showOverlay();
                return;
            }

            if (Shizuku.checkSelfPermission()
                    != PackageManager.PERMISSION_GRANTED) {
                persistPreCaptureFailure(
                        "SHIZUKU_PERMISSION_MISSING",
                        "Shizuku permission has not been granted.",
                        activeCaptureSource,
                        activeTimerDurationSeconds,
                        activeTimerElapsedMillis);
                updateNotification(
                        "Shizuku permission is required. Open the app.");
                showOverlay();
                return;
            }

        } catch (Exception e) {
            persistPreCaptureFailure(
                    "SHIZUKU_PERMISSION_CHECK_FAILED",
                    e.getClass().getSimpleName() + ": " + safeErrorMessage(e),
                    activeCaptureSource,
                    activeTimerDurationSeconds,
                    activeTimerElapsedMillis);
            updateNotification(
                    "Could not check Shizuku permission. Open the app.");
            showOverlay();
            return;
        }

        captureInProgress = true;
        capturePending = true;

        updateNotification("Preparing screenshot capture...");

        ensureUserServiceBound();

        if (screenshotUserService != null) {
            runPendingCapture();
        }

        mainHandler.postDelayed(() -> {

            if (capturePending && screenshotUserService == null) {

                capturePending = false;
                captureInProgress = false;

                persistPreCaptureFailure(
                        "USER_SERVICE_BIND_TIMEOUT",
                        "Shizuku UserService did not connect within "
                                + CAPTURE_BIND_TIMEOUT_MS + " ms.");

                showOverlay();

                updateNotification(
                        "Shizuku UserService connection timed out.");

                if (pendingTimerCapture) {
                    mainHandler.postDelayed(
                            this::startQueuedTimerCapture, 100L);
                }
            }

        }, CAPTURE_BIND_TIMEOUT_MS);
    }

    private void ensureUserServiceBound() {

        if (screenshotUserService != null || userServiceBinding) {
            return;
        }

        try {
            if (!Shizuku.pingBinder()) {
                return;
            }

            if (Shizuku.checkSelfPermission()
                    != PackageManager.PERMISSION_GRANTED) {
                return;
            }

            userServiceBinding = true;

            Shizuku.bindUserService(
                    userServiceArgs,
                    userServiceConnection
            );

        } catch (Exception e) {

            userServiceBinding = false;

            Log.e(TAG, "Shizuku UserService binding failed", e);

            if (capturePending) {

                capturePending = false;
                captureInProgress = false;

                persistPreCaptureFailure(
                        "USER_SERVICE_BIND_FAILED",
                        e.getClass().getSimpleName() + ": " + safeErrorMessage(e));

                showOverlay();

                updateNotification(
                        "Could not connect to the screenshot service.");

                if (pendingTimerCapture) {
                    mainHandler.postDelayed(
                            this::startQueuedTimerCapture, 100L);
                }
            }
        }
    }

    private void runPendingCapture() {

        if (!capturePending || screenshotUserService == null) {
            return;
        }

        capturePending = false;

        final IScreenshotUserService remote =
                screenshotUserService;

        final String captureSource = activeCaptureSource;
        final int timerDuration = activeTimerDurationSeconds;
        final long timerStartedAt = activeTimerStartedElapsedRealtime;
        final String categoryId = activeCaptureCategoryId;
        final String categoryName = activeCaptureCategoryName;
        final String categoryPath = activeCaptureCategoryPath;
        captureExecutor.execute(() -> performCapture(remote, captureSource,
                timerDuration, timerStartedAt, categoryId, categoryName, categoryPath));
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

            } catch (Exception e) {
                Log.e(TAG,
                        "Could not persist pre-capture failure report", e);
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
        if (remote == null) {
            Log.w(TAG, event + " (UserService unavailable): " + details);
            return;
        }
        try {
            String result = remote.recordDiagnosticEvent(captureId, event, details);
            if (result == null || !result.startsWith("EVENT_LOG_SUCCESS")) {
                Log.w(TAG, "Could not persist " + event + ": " + result);
            }
        } catch (Exception e) {
            Log.w(TAG, "Diagnostic event IPC failed: " + event, e);
        }
    }

    private void performCapture(
            IScreenshotUserService remote,
            String source,
            int timerDurationSeconds,
            long timerStartedAtElapsedRealtime,
            String categoryId,
            String categoryName,
            String categoryPath) {

        final long timerElapsedMillis = "Assistant Timer".equals(source)
                && timerStartedAtElapsedRealtime > 0
                ? SystemClock.elapsedRealtime() - timerStartedAtElapsedRealtime
                : 0L;

        final String captureId = UUID.randomUUID().toString();
        final long createdAtMillis = System.currentTimeMillis();

        final long startedNanos =
                SystemClock.elapsedRealtimeNanos();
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

            result = remote.takeScreenshotRawRgba(
                    categoryPath,
                    compressionLevel,
                    captureId,
                    createdAtMillis,
                    source,
                    timerDurationSeconds,
                    timerElapsedMillis,
                    categoryId,
                    categoryName,
                    categoryPath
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

                String capturePath =
                        reportValue(result, "CAPTURE_PATH");

                String timestamp =
                        reportValue(result, "CAPTURE_TIMESTAMP");

                String packageName =
                        reportValue(result, "PACKAGE_NAME");

                String activityName =
                        reportValue(result, "ACTIVITY_NAME");

                String captureDateTime =
                        reportValue(result, "CAPTURE_DATETIME");

                screenshotPath = capturePath;

                if (capturePath != null
                        && timestamp != null
                        && packageName != null
                        && activityName != null
                        && captureDateTime != null) {

                    try {

                        String appLabel =
                                resolveApplicationLabel(packageName);

                        String renameResult =
                                remote.renameScreenshot(
                                        capturePath,
                                        timestamp,
                                        appLabel,
                                        packageName,
                                        activityName,
                                        captureDateTime
                                );

                        if (renameResult != null
                                && renameResult.startsWith("RENAME_SUCCESS\n")) {

                            String finalPath =
                                    reportValue(renameResult, "FINAL_PATH");

                            if (finalPath != null && !finalPath.isEmpty()) {
                                screenshotPath = finalPath;
                            }

                            result += "\n" + renameResult;
                            recordCaptureEvent(remote, captureId, "OVERLAY_SCREENSHOT_RENAME_SUCCEEDED",
                                    "finalPath=" + screenshotPath + "; finalBytes="
                                            + reportValue(renameResult, "FINAL_FILE_SIZE_BYTES"));

                        } else {
                            recordCaptureEvent(remote, captureId, "OVERLAY_SCREENSHOT_RENAME_FAILED",
                                    renameResult == null ? "renameScreenshot returned null" : renameResult);
                            result += "\nFilename warning: "
                                    + (renameResult == null
                                    ? "rename returned null"
                                    : renameResult);
                        }

                    } catch (Exception e) {
                        recordCaptureEvent(remote, captureId, "OVERLAY_SCREENSHOT_RENAME_EXCEPTION",
                                Log.getStackTraceString(e));
                        result += "\nFilename warning: "
                                + e.getClass().getSimpleName()
                                + ": " + (safeErrorMessage(e));
                    }

                } else {
                    recordCaptureEvent(remote, captureId, "OVERLAY_CAPTURE_METADATA_INCOMPLETE",
                            "Capture succeeded but path/timestamp/foreground metadata was incomplete"
                                    + "; capturePath=" + capturePath + "; timestamp=" + timestamp
                                    + "; package=" + packageName + "; activity=" + activityName);
                    result += "\nFilename warning: capture details were incomplete.";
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
            recordCaptureEvent(remote, captureId, "OVERLAY_REPORT_PERSISTED",
                    "status=" + status + "; screenshotPath=" + screenshotPath
                            + "; result=" + saveResult);

        } catch (Exception e) {
            recordCaptureEvent(remote, captureId, "OVERLAY_REPORT_PERSISTENCE_FAILED",
                    Log.getStackTraceString(e));
            Log.e(TAG, "Could not save floating capture report", e);
        }

        sendBroadcast(new Intent(ACTION_REPORT_UPDATED)
                .setPackage(getPackageName()));

        final String finalResult = result;
        final String finalStatus = status;
        final String finalPath = screenshotPath;
        final String finalSource = source;

        if ("SUCCESS".equals(finalStatus) && finalPath != null) {

            MediaScannerConnection.scanFile(
                    this,
                    new String[]{finalPath},
                    new String[]{"image/png"},
                    null
            );
        }

        mainHandler.post(() -> {

            captureInProgress = false;

            showOverlay();

            updateNotification(
                    "SUCCESS".equals(finalStatus)
                            ? "Screenshot saved."
                            : "Screenshot failed. Open the app for details."
            );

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

    private String resolveApplicationLabel(String packageName) {

        if (packageName == null || packageName.trim().isEmpty()) {
            return "unknown";
        }

        try {

            android.content.pm.ApplicationInfo info =
                    getPackageManager().getApplicationInfo(packageName, 0);

            CharSequence label =
                    getPackageManager().getApplicationLabel(info);

            if (label != null && !label.toString().trim().isEmpty()) {
                return label.toString();
            }

        } catch (Exception ignored) {
        }

        return packageName;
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

        Shizuku.removeBinderReceivedListener(binderReceivedListener);
        Shizuku.removeBinderDeadListener(binderDeadListener);

        try {

            if (userServiceBinding || screenshotUserService != null) {

                Shizuku.unbindUserService(
                        userServiceArgs,
                        userServiceConnection,
                        true
                );
            }

        } catch (Exception e) {
            Log.w(TAG, "UserService unbind failed", e);
        }

        screenshotUserService = null;

        captureExecutor.shutdownNow();

        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
