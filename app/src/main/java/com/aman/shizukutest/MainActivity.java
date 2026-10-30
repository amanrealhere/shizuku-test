package com.aman.shizukutest;

import android.content.ContentValues;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONObject;

import rikka.shizuku.Shizuku;

public class MainActivity extends AppCompatActivity {

    private static final int SHIZUKU_REQUEST_CODE = 100;

    private static final String SCREENSHOT_DIRECTORY =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private TextView statusText;
    private TextView uidText;
    private TextView captureText;
    private TextView compressionText;
    private SeekBar compressionSeekBar;

    private WindowManager windowManager;
    private View floatingButton;
    private WindowManager.LayoutParams floatingButtonParams;

    private boolean screenshotPending;
    private boolean userServiceBinding;
    private boolean overlayPermissionRequested;

    private volatile long screenshotStartNanos;
    private volatile long scheduleStartNanos;
    private volatile long bindStartNanos;
    private volatile long userServiceConnectedNanos;
    private volatile long screenshotCallStartNanos;
    private volatile long screenshotReturnNanos;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private IScreenshotUserService screenshotUserService;
    private CaptureReportStore reportStore;
    private String activeCaptureId;
    private long activeCaptureCreatedAtMillis;
    private int activeCompressionLevel = 1;
    private boolean activeReportSaved;

    private final ServiceConnection userServiceConnection =
            new ServiceConnection() {

                @Override
                public void onServiceConnected(
                        ComponentName componentName,
                        IBinder binder) {

                    screenshotUserService =
                            IScreenshotUserService.Stub
                                    .asInterface(binder);

                    userServiceBinding = false;

                    if (screenshotPending) {
                        userServiceConnectedNanos =
                                SystemClock.elapsedRealtimeNanos();
                        screenshotPending = false;
                        runScreenshot();
                    }
                }

                @Override
                public void onServiceDisconnected(
                        ComponentName componentName) {

                    screenshotUserService = null;
                    userServiceBinding = false;

                    if (screenshotPending) {
                        showFailureTimingReport(
                                "UserService disconnected while a screenshot was pending."
                        );
                    }
                }
            };

    private final Shizuku.OnRequestPermissionResultListener
            permissionResultListener =
            (requestCode, grantResult) -> {

                if (requestCode == SHIZUKU_REQUEST_CODE) {
                    updateStatus();

                    if (grantResult == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                        warmUserService();
                    }
                }
            };

    private final Shizuku.OnBinderReceivedListener
            binderReceivedListener = () -> {
                updateStatus();
                warmUserService();
            };

    private final Shizuku.OnBinderDeadListener
            binderDeadListener =
            this::updateStatus;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            reportStore = new CaptureReportStore(this);
            int recovered = reportStore.recoverInterruptedCaptures();
            if (recovered > 0) {
                android.util.Log.i("ScreenshotTest",
                        "Recovered " + recovered + " interrupted capture(s)");
            }
        } catch (Exception e) {
            android.util.Log.e("ScreenshotTest", "Report store initialization failed", e);
        }

        Shizuku.addRequestPermissionResultListener(
                permissionResultListener
        );

        Shizuku.addBinderReceivedListener(
                binderReceivedListener
        );

        Shizuku.addBinderDeadListener(
                binderDeadListener
        );

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Screenshot Test");
        title.setTextSize(28);
        layout.addView(title);

        statusText = new TextView(this);
        statusText.setTextSize(18);
        statusText.setPadding(0, 32, 0, 16);
        layout.addView(statusText);

        uidText = new TextView(this);
        uidText.setTextSize(18);
        uidText.setPadding(0, 0, 0, 16);
        layout.addView(uidText);

        Button permissionButton = new Button(this);
        permissionButton.setText("Request Shizuku Permission");
        permissionButton.setOnClickListener(
                v -> requestShizukuPermission()
        );
        layout.addView(permissionButton);

        Button screenshotButton = new Button(this);
        screenshotButton.setText("Take Screenshot");
        screenshotButton.setOnClickListener(
                v -> {
                    beginCaptureTiming();
                    scheduleScreenshot();
                }
        );
        layout.addView(screenshotButton);

        Button reportsButton = new Button(this);
        reportsButton.setText("Reports and Exports");
        reportsButton.setOnClickListener(v -> showReportsDialog());
        layout.addView(reportsButton);

        compressionText = new TextView(this);
        compressionText.setTextSize(16);
        compressionText.setPadding(0, 16, 0, 0);
        compressionText.setText("PNG compression level: 1");
        layout.addView(compressionText);

        compressionSeekBar = new SeekBar(this);
        compressionSeekBar.setMax(9);
        compressionSeekBar.setProgress(1);
        compressionSeekBar.setContentDescription(
                "PNG compression level from 0 to 9");
        compressionSeekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar, int progress, boolean fromUser) {
                        compressionText.setText(
                                "PNG compression level: " + progress);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {}

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {}
                });
        layout.addView(compressionSeekBar);

        captureText = new TextView(this);
        captureText.setTextSize(18);
        captureText.setPadding(0, 24, 0, 0);
        captureText.setTextIsSelectable(true);
        captureText.setText("Screenshot: READY");
        layout.addView(captureText);

        Button nativeTestButton = new Button(this);
        nativeTestButton.setText("Test Native C++");
        nativeTestButton.setOnClickListener(v -> {
            try {
                String result = MetadataNative.nativeVersion();
                captureText.setText("JNI TEST: SUCCESS\n" + result);
            } catch (Throwable e) {
                captureText.setText(
                        "JNI TEST: FAILED\n"
                                + e.getClass().getSimpleName()
                                + ": " + e.getMessage()
                );
            }
        });
        layout.addView(nativeTestButton);

        Button exiv2TestButton = new Button(this);
        exiv2TestButton.setText("Test Exiv2 XMP");
        exiv2TestButton.setOnClickListener(v -> {
            Bitmap bitmap = null;
            try {
                bitmap = Bitmap.createBitmap(
                        128, 128, Bitmap.Config.ARGB_8888);
                java.io.File testImage =
                        new java.io.File(getFilesDir(), "exiv2-test.png");

                try (java.io.FileOutputStream output =
                             new java.io.FileOutputStream(testImage)) {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, output)) {
                        throw new IOException("PNG compression failed");
                    }
                }

                String result =
                        MetadataNative.nativeTestXmp(testImage.getAbsolutePath());

                if (!result.startsWith("EXIV2 XMP TEST: SUCCESS")) {
                    captureText.setText(result);
                    return;
                }

                String exportName =
                        "exiv2-qorvex-test-" + System.currentTimeMillis() + ".png";
                Uri exportedImage =
                        exportTestImageToDownloads(testImage, exportName);

                captureText.setText(
                        result
                                + "\n\nExported PNG: Download/" + exportName
                                + "\nURI: " + exportedImage);
            } catch (Throwable e) {
                captureText.setText(
                        "EXIV2 TEST FAILED\n"
                                + e.getClass().getSimpleName()
                                + ": " + e.getMessage());
            } finally {
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        });
        layout.addView(exiv2TestButton);

        setContentView(layout);

        updateStatus();

        if (!Settings.canDrawOverlays(this)) {
            statusText.append("\nFloating button: overlay permission required");
        } else {
            showFloatingButton();
        }

        warmUserService();
    }

    private Uri exportTestImageToDownloads(
            java.io.File source, String displayName) throws IOException {

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            throw new IOException(
                    "Test export requires Android 10 or newer");
        }

        ContentValues values = new ContentValues();
        values.put(MediaStore.MediaColumns.DISPLAY_NAME, displayName);
        values.put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
        values.put(
                MediaStore.MediaColumns.RELATIVE_PATH,
                Environment.DIRECTORY_DOWNLOADS);
        values.put(MediaStore.MediaColumns.IS_PENDING, 1);

        Uri destination = getContentResolver().insert(
                MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);

        if (destination == null) {
            throw new IOException("Could not create the exported PNG");
        }

        try {
            try (InputStream input = new FileInputStream(source);
                 OutputStream output =
                         getContentResolver().openOutputStream(destination, "w")) {

                if (output == null) {
                    throw new IOException("Could not open the exported PNG");
                }

                byte[] buffer = new byte[8192];
                int count;

                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }
            }

            ContentValues completed = new ContentValues();
            completed.put(MediaStore.MediaColumns.IS_PENDING, 0);

            if (getContentResolver().update(
                    destination, completed, null, null) != 1) {
                throw new IOException("Could not finalize the exported PNG");
            }

            return destination;
        } catch (IOException | RuntimeException e) {
            getContentResolver().delete(destination, null, null);
            throw e;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        overlayPermissionRequested = false;

        if (Settings.canDrawOverlays(this)) {
            showFloatingButton();
        }
    }

    private void updateStatus() {
        boolean binderAvailable = Shizuku.pingBinder();

        if (binderAvailable) {
            statusText.setText(
                    "Shizuku binder: AVAILABLE"
            );

            uidText.setText(
                    "Shizuku UID: " + Shizuku.getUid()
            );

        } else {
            statusText.setText(
                    "Shizuku binder: NOT AVAILABLE"
            );

            uidText.setText(
                    "Shizuku UID: unavailable"
            );
        }
    }

    private void requestOverlayPermission() {
        if (overlayPermissionRequested) {
            return;
        }

        overlayPermissionRequested = true;

        Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
        );

        startActivity(intent);
    }

    private void showFloatingButton() {
        if (!Settings.canDrawOverlays(this)) {
            requestOverlayPermission();
            return;
        }

        if (floatingButton != null) {
            return;
        }

        windowManager =
                (WindowManager) getSystemService(Context.WINDOW_SERVICE);

        final int size =
                (int) (64 * getResources().getDisplayMetrics().density);

        GradientDrawable background = new GradientDrawable();
        background.setShape(GradientDrawable.OVAL);
        background.setColor(Color.rgb(35, 35, 35));
        background.setStroke(
                (int) (2 * getResources().getDisplayMetrics().density),
                Color.WHITE
        );

        android.widget.TextView button = new android.widget.TextView(this);
        button.setText("●");
        button.setTextColor(Color.WHITE);
        button.setTextSize(22);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background);
        button.setContentDescription("Take screenshot");

        floatingButton = button;

        floatingButtonParams =
                new WindowManager.LayoutParams(
                        size,
                        size,
                        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_SPLIT_TOUCH,
                        PixelFormat.TRANSLUCENT
                );

        floatingButtonParams.gravity = Gravity.TOP | Gravity.START;
        floatingButtonParams.x = 24;
        floatingButtonParams.y = 300;

        button.setOnTouchListener(new View.OnTouchListener() {

            private int initialX;
            private int initialY;
            private float initialTouchX;
            private float initialTouchY;
            private boolean moved;

            @Override
            public boolean onTouch(View v, MotionEvent event) {

                switch (event.getActionMasked()) {

                    case MotionEvent.ACTION_DOWN:
                        initialX = floatingButtonParams.x;
                        initialY = floatingButtonParams.y;
                        initialTouchX = event.getRawX();
                        initialTouchY = event.getRawY();
                        moved = false;
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        float dx =
                                event.getRawX() - initialTouchX;
                        float dy =
                                event.getRawY() - initialTouchY;

                        if (Math.abs(dx) > 8 || Math.abs(dy) > 8) {
                            moved = true;
                        }

                        floatingButtonParams.x =
                                initialX + (int) dx;
                        floatingButtonParams.y =
                                initialY + (int) dy;

                        try {
                            windowManager.updateViewLayout(
                                    floatingButton,
                                    floatingButtonParams
                            );
                        } catch (Exception ignored) {
                        }

                        return true;

                    case MotionEvent.ACTION_UP:
                        if (!moved) {
                            beginCaptureTiming();

                            hideFloatingButton();

                            // Give WindowManager/SurfaceFlinger a chance
                            // to commit the overlay removal before screencap.
                            mainHandler.postDelayed(
                                    this::startFloatingScreenshot,
                                    50
                            );
                        }
                        return true;

                    case MotionEvent.ACTION_CANCEL:
                        return true;

                    default:
                        return true;
                }
            }

            private void startFloatingScreenshot() {
                scheduleScreenshot();
            }
        });

        try {
            windowManager.addView(
                    floatingButton,
                    floatingButtonParams
            );
        } catch (Exception e) {
            floatingButton = null;
            statusText.setText(
                    "Floating button failed: "
                            + e.getClass().getSimpleName()
                            + ": "
                            + e.getMessage()
            );
        }
    }

    private void hideFloatingButton() {
        if (floatingButton == null || windowManager == null) {
            return;
        }

        try {
            windowManager.removeView(floatingButton);
        } catch (Exception ignored) {
        }
    }

    private void restoreFloatingButton() {
        if (floatingButton == null) {
            showFloatingButton();
            return;
        }

        if (!Settings.canDrawOverlays(this)) {
            return;
        }

        try {
            windowManager.addView(
                    floatingButton,
                    floatingButtonParams
            );
        } catch (Exception ignored) {
        }
    }

    private void warmUserService() {
        if (!Shizuku.pingBinder()) {
            return;
        }

        if (Shizuku.checkSelfPermission()
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            return;
        }

        if (screenshotUserService != null || userServiceBinding) {
            if (Settings.canDrawOverlays(this)) {
                showFloatingButton();
            }
            return;
        }

        try {
            userServiceBinding = true;

            Shizuku.bindUserService(
                    userServiceArgs,
                    userServiceConnection
            );
        } catch (Exception e) {
            userServiceBinding = false;

            captureText.setText(
                    "UserService warm-up failed: "
                            + e.getClass().getSimpleName()
                            + ": "
                            + e.getMessage()
            );
        }
    }

    private void requestShizukuPermission() {

        if (!Shizuku.pingBinder()) {
            statusText.setText(
                    "Shizuku is not available."
            );
            return;
        }

        if (Shizuku.checkSelfPermission()
                == android.content.pm.PackageManager.PERMISSION_GRANTED) {

            statusText.setText(
                    "Shizuku permission: GRANTED"
            );

            return;
        }

        Shizuku.requestPermission(
                SHIZUKU_REQUEST_CODE
        );
    }

    private void beginCaptureTiming() {
        activeCaptureId = UUID.randomUUID().toString();
        activeCaptureCreatedAtMillis = System.currentTimeMillis();
        activeCompressionLevel = compressionSeekBar == null
                ? 1 : compressionSeekBar.getProgress();
        activeReportSaved = false;
        if (reportStore != null) {
            try {
                reportStore.beginCapture(
                        activeCaptureId,
                        activeCaptureCreatedAtMillis,
                        activeCompressionLevel);
                recordDiagnosticEvent(
                        "CAPTURE_STARTED", "Capture attempt started");
            } catch (Exception e) {
                android.util.Log.e("ScreenshotTest",
                        "Could not journal capture start", e);
            }
        }
        screenshotStartNanos = SystemClock.elapsedRealtimeNanos();
        scheduleStartNanos = 0;
        bindStartNanos = 0;
        userServiceConnectedNanos = 0;
        screenshotCallStartNanos = 0;
        screenshotReturnNanos = 0;
    }

    private static long safeDurationNanos(long start, long end) {
        if (start <= 0 || end <= 0 || end < start) {
            return -1;
        }
        return end - start;
    }

    private String buildFailureTimingReport(String failure) {
        long uiReceivedNanos = SystemClock.elapsedRealtimeNanos();

        long buttonToSchedule =
                safeDurationNanos(screenshotStartNanos, scheduleStartNanos);
        long buttonToBind =
                safeDurationNanos(screenshotStartNanos, bindStartNanos);
        long buttonToConnected =
                safeDurationNanos(screenshotStartNanos, userServiceConnectedNanos);
        long connectedToCall =
                safeDurationNanos(userServiceConnectedNanos, screenshotCallStartNanos);
        long callToReturn =
                safeDurationNanos(screenshotCallStartNanos, screenshotReturnNanos);
        long buttonToReturn =
                safeDurationNanos(screenshotStartNanos, screenshotReturnNanos);
        long returnToUi =
                safeDurationNanos(screenshotReturnNanos, uiReceivedNanos);
        long buttonToUi =
                safeDurationNanos(screenshotStartNanos, uiReceivedNanos);

        String resultStatus =
                failure != null && failure.startsWith("RAW_CAPTURE_INTERRUPTED")
                        ? "INTERRUPTED"
                        : "FAILED";

        return "===== SCREENSHOT TIMING REPORT =====\n"
                + "File: unavailable\n"
                + "Result: " + resultStatus + "\n\n"
                + "MAIN APP TIMING\n"
                + "Button → scheduleScreenshot(): "
                + formatMilliseconds(buttonToSchedule) + " ms\n"
                + "Button → bindUserService(): "
                + formatMilliseconds(buttonToBind) + " ms\n"
                + "Button → UserService connected: "
                + formatMilliseconds(buttonToConnected) + " ms\n"
                + "UserService connected → IPC call: "
                + formatMilliseconds(connectedToCall) + " ms\n"
                + "IPC call → UserService return: "
                + formatMilliseconds(callToReturn) + " ms\n"
                + "Button → return: "
                + formatMilliseconds(buttonToReturn) + " ms\n"
                + "Return → UI update: "
                + formatMilliseconds(returnToUi) + " ms\n"
                + "Button → UI result: "
                + formatMilliseconds(buttonToUi) + " ms\n\n"
                + "FAILURE DETAILS\n"
                + failure + "\n"
                + "====================================";
    }

    private void showFailureTimingReport(String failure) {
        screenshotPending = false;
        String report = buildFailureTimingReport(failure);
        persistActiveReport(
                failure != null && failure.startsWith("RAW_CAPTURE_INTERRUPTED")
                        ? "INTERRUPTED" : "FAILED",
                null,
                activeCompressionLevel,
                report);
        captureText.setText(report);
        restoreFloatingButton();
    }

    private void scheduleScreenshot() {

        scheduleStartNanos =
                SystemClock.elapsedRealtimeNanos();

        screenshotPending = true;

        if (!Shizuku.pingBinder()) {
            showFailureTimingReport("Shizuku unavailable.");
            return;
        }

        if (Shizuku.checkSelfPermission()
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {

            showFailureTimingReport(
                    "Shizuku permission required; requesting permission."
            );

            requestShizukuPermission();
            return;
        }

        captureText.setText(
                "Screenshot: capturing..."
        );

        if (screenshotUserService != null) {
            screenshotPending = false;
            runScreenshot();
        } else {
            startUserService();
        }
    }

    private void startUserService() {

        if (!Shizuku.pingBinder()) {
            showFailureTimingReport(
                    "Shizuku became unavailable before service binding."
            );
            return;
        }

        if (Shizuku.checkSelfPermission()
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {

            showFailureTimingReport(
                    "Shizuku permission was lost before service binding."
            );
            return;
        }

        captureText.setText(
                "Screenshot: connecting to Shizuku..."
        );

        try {
            bindStartNanos =
                    SystemClock.elapsedRealtimeNanos();

            userServiceBinding = true;

            Shizuku.bindUserService(
                    userServiceArgs,
                    userServiceConnection
            );

        } catch (Exception e) {
            userServiceBinding = false;
            showFailureTimingReport(
                    "Service binding failed: "
                            + e.getClass().getSimpleName()
                            + ": "
                            + e.getMessage()
            );
        }
    }

    private void runScreenshot() {

        if (screenshotUserService == null) {
            showFailureTimingReport("UserService unavailable before capture.");
            return;
        }

        captureText.setText(
                "Screenshot: capturing..."
        );

        final int selectedCompressionLevel =
                compressionSeekBar == null ? 1 : compressionSeekBar.getProgress();

        new Thread(() -> {

            String result;
            String screenshotPath = null;

            try {
                screenshotCallStartNanos =
                        SystemClock.elapsedRealtimeNanos();

                result =
                        screenshotUserService
                                .takeScreenshotRawRgba(SCREENSHOT_DIRECTORY, selectedCompressionLevel);

                screenshotReturnNanos =
                        SystemClock.elapsedRealtimeNanos();

                if (result.startsWith("SUCCESS\n")) {
                    String capturePath =
                            reportValue(result, "CAPTURE_PATH");

                    String captureTimestamp =
                            reportValue(result, "CAPTURE_TIMESTAMP");

                    String packageName =
                            reportValue(result, "PACKAGE_NAME");

                    String activityName =
                            reportValue(result, "ACTIVITY_NAME");

                    String captureDateTime =
                            reportValue(result, "CAPTURE_DATETIME");

                    screenshotPath = capturePath;

                    if (capturePath != null
                            && !capturePath.isEmpty()
                            && captureTimestamp != null
                            && !captureTimestamp.isEmpty()
                            && packageName != null
                            && !packageName.isEmpty()
                            && activityName != null
                            && !activityName.isEmpty()
                            && captureDateTime != null
                            && !captureDateTime.isEmpty()) {

                        try {
                            String appLabel =
                                    resolveApplicationLabel(packageName);

                            String renameResult =
                                    screenshotUserService.renameScreenshot(
                                            capturePath,
                                            captureTimestamp,
                                            appLabel,
                                            packageName,
                                            activityName,
                                            captureDateTime
                                    );

                            if (renameResult != null
                                    && renameResult.startsWith("RENAME_SUCCESS\n")) {

                                String renamedPath =
                                        reportValue(renameResult, "FINAL_PATH");

                                if (renamedPath != null
                                        && !renamedPath.isEmpty()) {
                                    screenshotPath = renamedPath;
                                } else {
                                    screenshotPath = null;
                                    result += "\nFilename warning: "
                                            + "rename reported success, but returned no final path. "
                                            + "The final path cannot be verified.";
                                }

                                result += "\n" + renameResult;

                            } else {
                                result += "\nFilename warning: "
                                        + (renameResult == null
                                        ? "rename returned null"
                                        : renameResult);
                            }

                        } catch (Exception renameException) {
                            screenshotPath = null;
                            result += "\nFilename warning: "
                                    + "rename outcome is uncertain; final path cannot be verified. "
                                    + renameException.getClass().getSimpleName()
                                    + ": "
                                    + renameException.getMessage();
                        }

                    } else {
                        result += "\nFilename warning: capture details were missing.";
                    }
                }

            } catch (Exception e) {

                screenshotReturnNanos =
                        SystemClock.elapsedRealtimeNanos();

                result =
                        "Exception: "
                                + e.getClass()
                                .getSimpleName()
                                + ": "
                                + e.getMessage();
            }

            final String finalResult = result;
            final String finalPath = screenshotPath;

            mainHandler.post(() -> {

                if (finalResult.startsWith("SUCCESS\n")) {

                    long uiReceivedNanos =
                            SystemClock.elapsedRealtimeNanos();

                    long buttonToSchedule =
                            safeDurationNanos(screenshotStartNanos, scheduleStartNanos);

                    long buttonToBind =
                            safeDurationNanos(screenshotStartNanos, bindStartNanos);

                    long buttonToConnected =
                            safeDurationNanos(screenshotStartNanos, userServiceConnectedNanos);

                    long connectedToCall =
                            safeDurationNanos(userServiceConnectedNanos, screenshotCallStartNanos);

                    long callToReturn =
                            safeDurationNanos(screenshotCallStartNanos, screenshotReturnNanos);

                    long buttonToReturn =
                            safeDurationNanos(screenshotStartNanos, screenshotReturnNanos);

                    long returnToUi =
                            safeDurationNanos(screenshotReturnNanos, uiReceivedNanos);

                    long buttonToUi =
                            safeDurationNanos(screenshotStartNanos, uiReceivedNanos);

                    String report =
                            "===== SCREENSHOT TIMING REPORT =====\n"
                                    + "File: " + (finalPath != null ? finalPath : "unavailable") + "\n"
                                    + "Result: SUCCESS\n\n"
                                    + "MAIN APP TIMING\n"
                                    + "Button → scheduleScreenshot(): "
                                    + formatMilliseconds(buttonToSchedule)
                                    + " ms\n"
                                    + "Button → bindUserService(): "
                                    + formatMilliseconds(buttonToBind)
                                    + " ms\n"
                                    + "Button → UserService connected: "
                                    + formatMilliseconds(buttonToConnected)
                                    + " ms\n"
                                    + "UserService connected → IPC call: "
                                    + formatMilliseconds(connectedToCall)
                                    + " ms\n"
                                    + "IPC call → UserService return: "
                                    + formatMilliseconds(callToReturn)
                                    + " ms\n"
                                    + "Button → SUCCESS returned: "
                                    + formatMilliseconds(buttonToReturn)
                                    + " ms\n"
                                    + "SUCCESS → UI update: "
                                    + formatMilliseconds(returnToUi)
                                    + " ms\n"
                                    + "Button → UI result: "
                                    + formatMilliseconds(buttonToUi)
                                    + " ms\n\n"
                                    + "USER SERVICE REPORT\n"
                                    + finalResult
                                    + "\n"
                                    + "====================================";

                    persistActiveReport(
                            "SUCCESS", finalPath,
                            selectedCompressionLevel, report);
                    captureText.setText(report);

                    if (finalPath != null) {
                        MediaScannerConnection.scanFile(
                                this,
                                new String[]{finalPath},
                                new String[]{"image/png"},
                                null
                        );
                    }

                    restoreFloatingButton();

                } else {

                    showFailureTimingReport(finalResult);

                    android.widget.Toast.makeText(
                            MainActivity.this,
                            "Screenshot failed — see details below",
                            android.widget.Toast.LENGTH_LONG
                    ).show();
                }

            });

        }).start();
    }

    private void persistActiveReport(
            String status,
            String screenshotPath,
            int compressionLevel,
            String reportText) {

        if (activeReportSaved || activeCaptureId == null) {
            return;
        }

        if (reportStore == null) {
            captureText.append("\n\nWARNING: Persistent report store is unavailable.");
            return;
        }

        try {
            reportStore.saveReport(
                    activeCaptureId,
                    activeCaptureCreatedAtMillis,
                    status,
                    screenshotPath,
                    compressionLevel,
                    reportText);

            activeReportSaved = true;

            recordDiagnosticEvent(
                    "CAPTURE_" + status,
                    "Report saved. Screenshot path: "
                            + (screenshotPath == null ? "unavailable" : screenshotPath));

        } catch (Exception e) {
            captureText.append(
                    "\n\nWARNING: Could not save persistent report: "
                            + e.getClass().getSimpleName()
                            + ": " + e.getMessage());

            android.util.Log.e(
                    "ScreenshotTest", "Could not save capture report", e);
        }
    }

    private void recordDiagnosticEvent(String event, String details) {
        if (reportStore == null) {
            return;
        }

        try {
            reportStore.appendEvent(activeCaptureId, event, details);
        } catch (Exception e) {
            android.util.Log.e(
                    "ScreenshotTest", "Could not append diagnostic event", e);
        }
    }

    private void showReportsDialog() {
        if (reportStore == null) {
            new AlertDialog.Builder(this)
                    .setTitle("Reports unavailable")
                    .setMessage("Persistent report storage could not be initialized.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        try {
            List<JSONObject> reports = reportStore.listReports();

            List<String> labels = new ArrayList<>();
            List<JSONObject> validReports = new ArrayList<>();

            for (JSONObject report : reports) {
                String id = report.optString("captureId");
                String status = report.optString("status", "UNKNOWN");
                long created = report.optLong("createdAtMillis");

                labels.add(status + "  •  " + id.substring(0, 8)
                        + "  •  " + android.text.format.DateFormat
                        .format("yyyy-MM-dd HH:mm:ss", created));
                validReports.add(report);
            }

            String[] items = labels.toArray(new String[0]);

            new AlertDialog.Builder(this)
                    .setTitle("Saved Capture Reports (" + items.length + ")")
                    .setItems(items, (dialog, which) ->
                            showReportDetail(validReports.get(which)))
                    .setPositiveButton("Export All Reports", (dialog, which) ->
                            exportAllReports())
                    .setNeutralButton("Export All Logs", (dialog, which) ->
                            exportAllLogs())
                    .setNegativeButton("Close", null)
                    .show();

        } catch (Exception e) {
            new AlertDialog.Builder(this)
                    .setTitle("Could not load reports")
                    .setMessage(e.getClass().getSimpleName() + ": " + e.getMessage())
                    .setPositiveButton("OK", null)
                    .show();
        }
    }

    private void showReportDetail(JSONObject report) {
        String text = report.optString("reportText", "Report text unavailable.");

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(report.optString("status", "Capture report"))
                .setMessage(text)
                .setPositiveButton("Copy Report", (d, which) -> {
                    ClipboardManager clipboard =
                            (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                    clipboard.setPrimaryClip(
                            ClipData.newPlainText("Screenshot capture report", text));
                    android.widget.Toast.makeText(
                            this, "Report copied", android.widget.Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Back", (d, which) -> showReportsDialog())
                .create();

        dialog.show();
        dialog.getWindow().setLayout(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.92),
                (int) (getResources().getDisplayMetrics().heightPixels * 0.75));
    }

    private void exportAllReports() {
        try {
            String content = reportStore.buildAllReportsLog();
            String name = "All_Reports_" + exportTimestamp() + "_"+ UUID.randomUUID().toString().substring(0, 8) + ".log";
            Uri uri = exportTextLog(name, content);

            android.widget.Toast.makeText(
                    this, "All reports exported", android.widget.Toast.LENGTH_LONG).show();

            MediaScannerConnection.scanFile(
                    this, new String[]{uri.toString()},
                    new String[]{"text/plain"}, null);

        } catch (Exception e) {
            showExportError("Export All Reports", e);
        }
    }

    private void exportAllLogs() {
        try {
            String content =
                    "SCREENSHOT TEST — COMPLETE DIAGNOSTIC LOG\n"
                    + "Exported: " + System.currentTimeMillis() + "\n"
                    + "========================================\n\n"
                    + "DIAGNOSTIC EVENTS\n"
                    + "----------------------------------------\n"
                    + reportStore.readAllDiagnosticEvents()
                    + "\n\nALL CAPTURE REPORTS\n"
                    + "========================================\n"
                    + reportStore.buildAllReportsLog();

            String name = "All_Logs_" + exportTimestamp() + "_"+ UUID.randomUUID().toString().substring(0, 8) + ".log";
            Uri uri = exportTextLog(name, content);

            android.widget.Toast.makeText(
                    this, "All logs exported", android.widget.Toast.LENGTH_LONG).show();

            MediaScannerConnection.scanFile(
                    this, new String[]{uri.toString()},
                    new String[]{"text/plain"}, null);

        } catch (Exception e) {
            showExportError("Export All Logs", e);
        }
    }

    private String exportTimestamp() {
        return new java.text.SimpleDateFormat(
                "yyyyMMdd_HHmmss_SSS", Locale.US)
                .format(new java.util.Date());
    }

    private Uri exportTextLog(String displayName, String content)
            throws IOException {

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            throw new IOException(
                    "This export implementation requires Android 10 or newer.");
        }

        ContentValues values = new ContentValues();
        values.put(MediaStore.MediaColumns.DISPLAY_NAME, displayName);
        values.put(MediaStore.MediaColumns.MIME_TYPE, "text/plain");
        values.put(
                MediaStore.MediaColumns.RELATIVE_PATH,
                Environment.DIRECTORY_PICTURES + "/Screenshot Test");
        values.put(MediaStore.MediaColumns.IS_PENDING, 1);

        Uri destination = getContentResolver().insert(
                MediaStore.Files.getContentUri("external"), values);

        if (destination == null) {
            throw new IOException("MediaStore could not create the log file.");
        }

        try {
            try (OutputStream output =
                         getContentResolver().openOutputStream(destination, "w")) {
                if (output == null) {
                    throw new IOException("Could not open the exported log.");
                }
                output.write(content.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                output.flush();
            }

            ContentValues completed = new ContentValues();
            completed.put(MediaStore.MediaColumns.IS_PENDING, 0);

            if (getContentResolver().update(
                    destination, completed, null, null) != 1) {
                throw new IOException("Could not finalize the exported log.");
            }

            return destination;

        } catch (IOException | RuntimeException e) {
            getContentResolver().delete(destination, null, null);
            throw e;
        }
    }

    private void showExportError(String operation, Exception e) {
        new AlertDialog.Builder(this)
                .setTitle(operation + " failed")
                .setMessage(e.getClass().getSimpleName() + ": " + e.getMessage())
                .setPositiveButton("OK", null)
                .show();
    }

    private String resolveApplicationLabel(String packageName) {
        if (packageName == null || packageName.trim().isEmpty()) {
            return "unknown";
        }

        try {
            PackageManager packageManager = getPackageManager();

            android.content.pm.ApplicationInfo applicationInfo =
                    packageManager.getApplicationInfo(packageName, 0);

            CharSequence label =
                    packageManager.getApplicationLabel(applicationInfo);

            if (label != null && !label.toString().trim().isEmpty()) {
                return label.toString();
            }
        } catch (Exception ignored) {
            // Fall back to the stable package ID if lookup fails.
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

    private static String formatMilliseconds(long nanos) {
        if (nanos < 0) {
            return "N/A";
        }
        return String.format(
                Locale.US,
                "%.3f",
                nanos / 1_000_000.0
        );
    }

    private void disconnectUserService() {

        if (screenshotUserService != null) {
            screenshotUserService = null;
        }

        try {
            Shizuku.unbindUserService(
                    userServiceArgs,
                    userServiceConnection,
                    true
            );
        } catch (Exception ignored) {
        }
    }

    @Override
    protected void onDestroy() {

        mainHandler.removeCallbacksAndMessages(null);

        try {
            Shizuku.unbindUserService(
                    userServiceArgs,
                    userServiceConnection,
                    true
            );
        } catch (Exception ignored) {
        }

        Shizuku.removeRequestPermissionResultListener(
                permissionResultListener
        );

        Shizuku.removeBinderReceivedListener(
                binderReceivedListener
        );

        Shizuku.removeBinderDeadListener(
                binderDeadListener
        );

        if (floatingButton != null && windowManager != null) {
            try {
                windowManager.removeView(floatingButton);
            } catch (Exception ignored) {
            }
            floatingButton = null;
        }

        super.onDestroy();
    }
}
