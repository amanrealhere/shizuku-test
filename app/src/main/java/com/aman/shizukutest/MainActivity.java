package com.aman.shizukutest;

import android.content.ClipData;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.content.ClipboardManager;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.graphics.Typeface;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONObject;
import org.json.JSONArray;

import rikka.shizuku.Shizuku;

public class MainActivity extends AppCompatActivity {

    private static final int SHIZUKU_REQUEST_CODE = 100;
    private static final int CATEGORY_FOLDER_REQUEST = 721;
    private EditText categoryPathPickerTarget;
    private String activeCaptureCategoryId = "";
    private String activeCaptureCategoryName = "";
    private String activeCaptureCategoryPath = CaptureCategoryStore.DEFAULT_DIRECTORY;

    private static final String SCREENSHOT_DIRECTORY =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private TextView statusText;
    private TextView uidText;
    private TextView captureText;
    private TextView compressionText;
    private SeekBar compressionSeekBar;

    private boolean screenshotPending;
    private boolean userServiceBinding;
    private boolean overlayPermissionRequested;
    private boolean allFilesPromptShown;

    private volatile long screenshotStartNanos;
    private volatile long scheduleStartNanos;
    private volatile long bindStartNanos;
    private volatile long userServiceConnectedNanos;
    private volatile long screenshotCallStartNanos;
    private volatile long screenshotReturnNanos;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private final BroadcastReceiver reportUpdatedReceiver =
            new BroadcastReceiver() {
                @Override
                public void onReceive(Context context, Intent intent) {
                    loadLatestSavedReport();
                }
            };

    private IScreenshotUserService screenshotUserService;
    private CaptureReportStore legacyReportStore;
    private boolean legacyMigrationInProgress;
    private boolean legacyMigrationComplete;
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

                    userServiceConnectedNanos =
                            SystemClock.elapsedRealtimeNanos();

                    ensureLegacyHistoryMigrated();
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
            // Read-only source for the one-time migration to Shizuku storage.
            legacyReportStore = new CaptureReportStore(this);
        } catch (Exception e) {
            android.util.Log.e(
                    "ScreenshotTest", "Legacy report store unavailable", e);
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

        Button categoriesButton = new Button(this);
        categoriesButton.setText("Categories and Save Locations");
        categoriesButton.setOnClickListener(v -> showCategoriesDialog());
        layout.addView(categoriesButton);

        compressionText = new TextView(this);
        compressionText.setTextSize(16);
        compressionText.setPadding(0, 16, 0, 0);
        compressionText.setText("PNG compression level: 1");
        layout.addView(compressionText);

        compressionSeekBar = new SeekBar(this);
        compressionSeekBar.setMax(9);
        int savedCompressionLevel =
                getSharedPreferences(
                        FloatingOverlayService.PREFS_NAME,
                        MODE_PRIVATE
                ).getInt(
                        FloatingOverlayService.KEY_COMPRESSION_LEVEL, 1);

        savedCompressionLevel =
                Math.max(0, Math.min(9, savedCompressionLevel));

        compressionSeekBar.setProgress(savedCompressionLevel);

        compressionText.setText(
                "PNG compression level: " + savedCompressionLevel);
        compressionSeekBar.setContentDescription(
                "PNG compression level from 0 to 9");
        compressionSeekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar, int progress, boolean fromUser) {

                        compressionText.setText(
                                "PNG compression level: " + progress);

                        if (fromUser) {
                            getSharedPreferences(
                                    FloatingOverlayService.PREFS_NAME,
                                    MODE_PRIVATE
                            ).edit()
                                    .putInt(
                                            FloatingOverlayService.KEY_COMPRESSION_LEVEL,
                                            progress)
                                    .apply();
                        }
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
                String exportedPath =
                        exportTestImageToDownloads(testImage, exportName);

                captureText.setText(
                        result
                                + "\n\nExported PNG: Download/" + exportName
                                + "\nPath: " + exportedPath);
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
        mainHandler.post(this::requestAllFilesAccess);

        updateStatus();

        if (!Settings.canDrawOverlays(this)) {
            statusText.append("\nFloating button: overlay permission required");
        } else {
            startFloatingOverlayService();
        }

        warmUserService();
    }


    private String exportTestImageToDownloads(
            java.io.File source, String displayName) throws Exception {

        final IScreenshotUserService service = screenshotUserService;

        if (service == null) {
            throw new IOException("Shizuku UserService is unavailable");
        }

        byte[] data;

        try (InputStream input = new FileInputStream(source);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[8192];
            int count;

            while ((count = input.read(buffer)) != -1) {
                output.write(buffer, 0, count);
            }

            data = output.toByteArray();
        }

        String result = service.writeSharedFile(
                "Download", displayName, data);

        if (result == null || !result.startsWith("FILE_WRITE_SUCCESS")) {
            throw new IOException(
                    result == null ? "Service returned null" : result);
        }

        String path = reportValue(result, "PATH");

        if (path == null || path.isEmpty()) {
            throw new IOException("Service returned no output path");
        }

        MediaScannerConnection.scanFile(
                this,
                new String[]{path},
                new String[]{"image/png"},
                null);

        return path;
    }

    private void requestAllFilesAccess() {
        if (android.os.Build.VERSION.SDK_INT < 30
                || ReportStorage.hasDirectStorageAccess()
                || allFilesPromptShown) {
            return;
        }

        allFilesPromptShown = true;

        new AlertDialog.Builder(this)
                .setTitle("Allow report storage fallback")
                .setMessage(
                        "Screenshot Test normally uses Shizuku to save reports "
                        + "and logs. Allow all-files access so the app can still "
                        + "save and read reports when Shizuku is unavailable? "
                        + "This permission does not enable screenshots without Shizuku.")
                .setPositiveButton("Grant access", (dialog, which) -> {
                    try {
                        Intent intent = new Intent(
                                Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                                Uri.parse("package:" + getPackageName()));
                        startActivity(intent);
                    } catch (Exception e) {
                        Intent intent = new Intent(
                                Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                        startActivity(intent);
                    }
                })
                .setNegativeButton("Not now", null)
                .show();
    }

    private void loadLatestSavedReport() {
        final IScreenshotUserService service = screenshotUserService;

        new Thread(() -> {
            try {
                JSONArray reports = ReportStorage.listReports(service);

                if (reports.length() == 0) {
                    return;
                }

                JSONObject latest = reports.getJSONObject(0);
                String reportText = latest.optString(
                        "reportText", "The latest report has no text.");

                mainHandler.post(() -> {
                    if (captureText == null) {
                        return;
                    }

                    String current = captureText.getText().toString();
                    if (!current.startsWith("Screenshot: capturing")) {
                        captureText.setText(reportText);
                    }
                });

            } catch (Exception e) {
                android.util.Log.w(
                        "ScreenshotTest",
                        "Could not reload latest saved report: " + e.getMessage());
            }
        }).start();
    }

    private void LogReportStorageFallback(String result) {
        android.util.Log.w("ScreenshotTest", result);
    }

    @Override
    protected void onStart() {
        super.onStart();

        IntentFilter filter = new IntentFilter(
                FloatingOverlayService.ACTION_REPORT_UPDATED);

        if (android.os.Build.VERSION.SDK_INT >= 33) {
            registerReceiver(
                    reportUpdatedReceiver,
                    filter,
                    Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(reportUpdatedReceiver, filter);
        }
    }

    @Override
    protected void onStop() {
        unregisterReceiver(reportUpdatedReceiver);
        super.onStop();
    }

    @Override
    protected void onResume() {
        super.onResume();

        overlayPermissionRequested = false;

        loadLatestSavedReport();

        if (Settings.canDrawOverlays(this)) {
            startFloatingOverlayService();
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

    private void startFloatingOverlayService() {

        if (!Settings.canDrawOverlays(this)) {
            requestOverlayPermission();
            return;
        }

        // Request notification permission once on Android 13+.
        // The foreground service can still run if this permission
        // is denied, although Android may show its notification
        // only in the system's active-apps interface.

        if (android.os.Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(
                        "android.permission.POST_NOTIFICATIONS")
                != PackageManager.PERMISSION_GRANTED) {

            android.content.SharedPreferences preferences =
                    getSharedPreferences(
                            FloatingOverlayService.PREFS_NAME,
                            MODE_PRIVATE);

            if (!preferences.getBoolean(
                    "notification_permission_requested", false)) {

                preferences.edit()
                        .putBoolean(
                                "notification_permission_requested", true)
                        .apply();

                requestPermissions(
                        new String[]{
                                "android.permission.POST_NOTIFICATIONS"
                        },
                        4103);
            }
        }

        Intent serviceIntent =
                new Intent(this, FloatingOverlayService.class);

        try {

            if (android.os.Build.VERSION.SDK_INT >= 26) {
                startForegroundService(serviceIntent);
            } else {
                startService(serviceIntent);
            }

        } catch (Exception e) {

            if (statusText != null) {
                statusText.setText(
                        "Floating service failed: "
                                + e.getClass().getSimpleName()
                                + ": " + e.getMessage());
            }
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
            if (screenshotUserService != null) {
                ensureLegacyHistoryMigrated();
            }

            if (Settings.canDrawOverlays(this)) {
                startFloatingOverlayService();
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


    /*
     * The app-private store is now read-only. Its old records are
     * transferred once to the shell-owned shared-storage store.
     *
     * The service writes a completion marker, so this remains safe
     * across app restarts and service reconnections.
     */
    private void ensureLegacyHistoryMigrated() {
        if (screenshotUserService == null) {
            return;
        }

        if (legacyMigrationComplete) {
            loadLatestSavedReport();

            if (screenshotPending) {
                screenshotPending = false;
                runScreenshot();
            }
            return;
        }

        if (legacyMigrationInProgress) {
            return;
        }

        legacyMigrationInProgress = true;

        final IScreenshotUserService service = screenshotUserService;

        new Thread(() -> {
            String result;

            try {
                JSONArray reports = new JSONArray();

                if (legacyReportStore != null) {
                    for (JSONObject report : legacyReportStore.listReports()) {
                        reports.put(report);
                    }
                }

                String events = legacyReportStore == null
                        ? ""
                        : legacyReportStore.readAllDiagnosticEvents();

                result = service.importLegacyHistory(
                        reports.toString(), events);

            } catch (Exception e) {
                result = "LEGACY_IMPORT_FAILED\n"
                        + e.getClass().getSimpleName() + ": " + e.getMessage();
            }

            final String finalResult = result;

            mainHandler.post(() -> {
                legacyMigrationInProgress = false;

                legacyMigrationComplete =
                        finalResult != null
                                && finalResult.startsWith("LEGACY_IMPORT_SUCCESS");

                if (!legacyMigrationComplete) {
                    android.util.Log.e(
                            "ScreenshotTest",
                            "Legacy history migration failed: " + finalResult);
                }

                loadLatestSavedReport();

                if (screenshotPending && screenshotUserService != null) {
                    screenshotPending = false;
                    runScreenshot();
                }
            });
        }).start();
    }

    private void beginCaptureTiming() {
        activeCaptureId = UUID.randomUUID().toString();
        activeCaptureCreatedAtMillis = System.currentTimeMillis();

        activeCompressionLevel = compressionSeekBar == null
                ? 1 : compressionSeekBar.getProgress();

        activeReportSaved = false;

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
                + "Source: Main Activity\n"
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
        captureText.setText(report);

        persistActiveReport(
                activeCaptureId,
                activeCaptureCreatedAtMillis,
                failure != null && failure.startsWith("RAW_CAPTURE_INTERRUPTED")
                        ? "INTERRUPTED" : "FAILED",
                null,
                activeCompressionLevel,
                report);
        startFloatingOverlayService();
    }

    private void scheduleScreenshot() {

        scheduleStartNanos =
                SystemClock.elapsedRealtimeNanos();

        CaptureCategoryStore.Category selectedCategory =
                CaptureCategoryStore.getActive(this);
        activeCaptureCategoryId = selectedCategory == null ? "" : selectedCategory.id;
        activeCaptureCategoryName = selectedCategory == null ? "Default" : selectedCategory.name;
        activeCaptureCategoryPath = selectedCategory == null
                ? CaptureCategoryStore.DEFAULT_DIRECTORY : selectedCategory.path;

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
            ensureLegacyHistoryMigrated();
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

        final String captureId = activeCaptureId;
        final long captureCreatedAtMillis = activeCaptureCreatedAtMillis;

        new Thread(() -> {

            String result;
            String screenshotPath = null;

            try {
                screenshotCallStartNanos =
                        SystemClock.elapsedRealtimeNanos();

                result =
                        screenshotUserService
                                .takeScreenshotRawRgba(
                                        activeCaptureCategoryPath,
                                        selectedCompressionLevel,
                                        captureId,
                                        captureCreatedAtMillis,
                                        "Main Activity",
                                        0,
                                        0L,
                                        activeCaptureCategoryId,
                                        activeCaptureCategoryName,
                                        activeCaptureCategoryPath);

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
                                    + "Source: Main Activity\n"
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
                            captureId,
                            captureCreatedAtMillis,
                            "SUCCESS",
                            finalPath,
                            selectedCompressionLevel,
                            report);
                    captureText.setText(report);

                    String addedSuffix = reportValue(finalResult, "FILENAME_SUFFIX");
                    if (addedSuffix != null && !addedSuffix.isEmpty()) {
                        String finalName = finalPath == null ? "screenshot" :
                                finalPath.substring(finalPath.lastIndexOf('/') + 1);
                        Toast.makeText(MainActivity.this,
                                "Filename already existed. Saved as " + finalName,
                                Toast.LENGTH_LONG).show();
                    }

                    if (finalPath != null) {
                        MediaScannerConnection.scanFile(
                                this,
                                new String[]{finalPath},
                                new String[]{"image/png"},
                                null
                        );
                    }

                    startFloatingOverlayService();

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
            String captureId,
            long createdAtMillis,
            String status,
            String screenshotPath,
            int compressionLevel,
            String reportText) {

        if (activeReportSaved || captureId == null) {
            return;
        }

        activeReportSaved = true;
        final IScreenshotUserService service = screenshotUserService;
        final String categoryId = activeCaptureCategoryId;
        final String categoryName = activeCaptureCategoryName;
        final String categoryPath = activeCaptureCategoryPath;

        new Thread(() -> {
            try {
                String result = ReportStorage.saveReport(
                        service,
                        captureId,
                        createdAtMillis,
                        status,
                        screenshotPath,
                        compressionLevel,
                        reportText,
                        "Main Activity",
                        categoryId,
                        categoryName,
                        categoryPath);

                if (result == null
                        || !result.startsWith("REPORT_SAVE_SUCCESS")) {
                    throw new IOException(
                            result == null ? "Storage returned null" : result);
                }

                if (result.startsWith("REPORT_SAVE_SUCCESS_FALLBACK")) {
                    LogReportStorageFallback(result);
                }

            } catch (Exception e) {
                final String failure = e.getClass().getSimpleName()
                        + ": " + e.getMessage();

                mainHandler.post(() -> {
                    if (captureId.equals(activeCaptureId)) {
                        activeReportSaved = false;
                        captureText.append(
                                "\n\nWARNING: Report persistence failed:\n"
                                        + failure);
                    }
                });
            }
        }).start();
    }

    private void showCategoriesDialog() {
        final List<CaptureCategoryStore.Category> categories =
                CaptureCategoryStore.getAll(this);
        final String activeId = CaptureCategoryStore.getActiveId(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(12), dp(20), dp(8));

        TextView summary = new TextView(this);
        summary.setText("ACTIVE SAVE LOCATION\n"
                + CaptureCategoryStore.getActiveName(this) + "\n"
                + CaptureCategoryStore.getActivePath(this)
                + "\n\n" + categories.size() + " of "
                + CaptureCategoryStore.MAX_CATEGORIES + " custom categories");
        summary.setTextSize(14);
        summary.setTextColor(Color.WHITE);
        summary.setPadding(dp(14), dp(14), dp(14), dp(14));
        GradientDrawable summaryBackground = new GradientDrawable();
        summaryBackground.setColor(Color.rgb(38, 42, 48));
        summaryBackground.setCornerRadius(dp(16));
        summary.setBackground(summaryBackground);
        root.addView(summary, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        final AlertDialog[] managerDialog = new AlertDialog[1];
        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        list.setPadding(0, dp(8), 0, dp(8));

        addCategoryManagerRow(list, "Default", CaptureCategoryStore.DEFAULT_DIRECTORY,
                activeId.isEmpty(), () -> {
                    if (managerDialog[0] != null) managerDialog[0].dismiss();
                    CaptureCategoryStore.setActive(this, "");
                    Toast.makeText(this, "Default save location selected",
                            Toast.LENGTH_SHORT).show();
                    showCategoriesDialog();
                }, null);

        for (CaptureCategoryStore.Category category : categories) {
            addCategoryManagerRow(list, category.name, category.path,
                    category.id.equals(activeId),
                    () -> {
                        if (managerDialog[0] != null) managerDialog[0].dismiss();
                        CaptureCategoryStore.setActive(this, category.id);
                        Toast.makeText(this, "Saving to " + category.name,
                                Toast.LENGTH_SHORT).show();
                        showCategoriesDialog();
                    },
                    () -> {
                        if (managerDialog[0] != null) managerDialog[0].dismiss();
                        showCategoryActions(category);
                    });
        }

        if (categories.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("No custom categories yet. Create one to organize screenshots by destination.");
            empty.setTextSize(14);
            empty.setTextColor(Color.LTGRAY);
            empty.setPadding(dp(8), dp(18), dp(8), dp(18));
            list.addView(empty);
        }
        scroll.addView(list);
        LinearLayout.LayoutParams scrollParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        scrollParams.topMargin = dp(8);
        root.addView(scroll, scrollParams);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Categories and save locations")
                .setView(root)
                .setPositiveButton("Add category", null)
                .setNegativeButton("Done", null)
                .create();
        managerDialog[0] = dialog;
        dialog.setOnShowListener(ignored -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                if (CaptureCategoryStore.getAll(this).size()
                        >= CaptureCategoryStore.MAX_CATEGORIES) {
                    Toast.makeText(this, "You have reached the 30 category limit.",
                            Toast.LENGTH_LONG).show();
                    return;
                }
                dialog.dismiss();
                showCategoryEditor(null);
            });
            dialog.getWindow().setLayout(
                    Math.min(getResources().getDisplayMetrics().widthPixels - dp(32), dp(520)),
                    Math.min(getResources().getDisplayMetrics().heightPixels - dp(80), dp(680)));
        });
        dialog.show();
    }

    private void addCategoryManagerRow(
            LinearLayout parent, String name, String path, boolean active,
            Runnable onSelect, Runnable onManage) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(14), dp(12), dp(14), dp(10));
        GradientDrawable background = new GradientDrawable();
        background.setColor(active ? Color.rgb(43, 49, 57) : Color.rgb(29, 32, 37));
        background.setCornerRadius(dp(14));
        background.setStroke(dp(1), active ? Color.rgb(150, 180, 220)
                : Color.rgb(65, 70, 78));
        card.setBackground(background);

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        cardParams.bottomMargin = dp(8);
        parent.addView(card, cardParams);

        TextView title = new TextView(this);
        title.setText((active ? "✓  " : "") + name + (active ? "  ·  ACTIVE" : ""));
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setTypeface(null, Typeface.BOLD);
        card.addView(title);

        TextView destination = new TextView(this);
        destination.setText(path);
        destination.setTextColor(Color.LTGRAY);
        destination.setTextSize(12);
        destination.setPadding(0, dp(4), 0, dp(8));
        card.addView(destination);

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        Button select = new Button(this);
        select.setText(active ? "Selected" : "Use");
        select.setEnabled(!active);
        select.setOnClickListener(v -> onSelect.run());
        actions.addView(select, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        if (onManage != null) {
            Button manage = new Button(this);
            manage.setText("Manage");
            manage.setOnClickListener(v -> onManage.run());
            LinearLayout.LayoutParams manageParams = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            manageParams.leftMargin = dp(8);
            actions.addView(manage, manageParams);
        }
        card.addView(actions);
    }

    private void showCategoryActions(CaptureCategoryStore.Category category) {
        String active = CaptureCategoryStore.getActiveId(this);
        String[] actions = new String[]{
                category.id.equals(active) ? "Currently active" : "Use this category",
                "Edit category",
                "Delete category"
        };
        new AlertDialog.Builder(this)
                .setTitle(category.name)
                .setMessage(category.path)
                .setItems(actions, (dialog, which) -> {
                    if (which == 0) {
                        CaptureCategoryStore.setActive(this, category.id);
                        Toast.makeText(this, "Saving to " + category.name, Toast.LENGTH_SHORT).show();
                        showCategoriesDialog();
                    } else if (which == 1) {
                        showCategoryEditor(category);
                    } else {
                        new AlertDialog.Builder(this)
                                .setTitle("Delete category?")
                                .setMessage("Only the category entry will be deleted. Its folder and every file inside it will remain untouched.")
                                .setNegativeButton("Cancel", null)
                                .setPositiveButton("Delete", (d, w) -> {
                                    try {
                                        CaptureCategoryStore.delete(this, category.id);
                                        Toast.makeText(this, "Category deleted; folder and files were left untouched.", Toast.LENGTH_LONG).show();
                                        showCategoriesDialog();
                                    } catch (Exception e) {
                                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
                                    }
                                }).show();
                    }
                })
                .setNegativeButton("Back", (d, w) -> showCategoriesDialog())
                .show();
    }

    private void showCategoryEditor(CaptureCategoryStore.Category existing) {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(18);
        form.setPadding(pad, dp(8), pad, 0);

        EditText name = new EditText(this);
        name.setSingleLine(true);
        name.setHint("Category name");
        if (existing != null) name.setText(existing.name);
        form.addView(name);

        EditText path = new EditText(this);
        path.setSingleLine(false);
        path.setMinLines(2);
        path.setHint("Absolute folder path, beginning with /");
        if (existing != null) path.setText(existing.path);
        form.addView(path);

        Button browse = new Button(this);
        browse.setText("Choose folder with Android Documents");
        browse.setOnClickListener(v -> {
            categoryPathPickerTarget = path;
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
            try {
                startActivityForResult(intent, CATEGORY_FOLDER_REQUEST);
            } catch (Exception e) {
                Toast.makeText(this, "Android folder picker unavailable: " + e.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
        form.addView(browse);
        TextView pickerNote = new TextView(this);
        pickerNote.setText("The picker only fills in a local absolute path. No SAF file access is retained; cloud and virtual locations are not supported.");
        pickerNote.setTextSize(12);
        pickerNote.setPadding(0, dp(4), 0, dp(8));
        form.addView(pickerNote);

        AlertDialog editor = new AlertDialog.Builder(this)
                .setTitle(existing == null ? "Create category" : "Edit category")
                .setView(form)
                .setPositiveButton(existing == null ? "Create" : "Save", null)
                .setNegativeButton("Cancel", null)
                .create();
        editor.setOnShowListener(d -> editor.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(v -> {
                    try {
                        if (existing == null) {
                            CaptureCategoryStore.add(this, name.getText().toString(),
                                    path.getText().toString());
                        } else {
                            CaptureCategoryStore.rename(this, existing.id,
                                    name.getText().toString(), path.getText().toString());
                        }
                        editor.dismiss();
                        showCategoriesDialog();
                    } catch (Exception e) {
                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                }));
        editor.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != CATEGORY_FOLDER_REQUEST || resultCode != RESULT_OK
                || data == null || data.getData() == null) return;
        String path = CaptureCategoryStore.resolveDocumentsTreePath(data.getData());
        if (path == null) {
            Toast.makeText(this,
                    "That Documents location does not expose a local filesystem path. Choose a folder under internal/shared storage, or enter its absolute path manually.",
                    Toast.LENGTH_LONG).show();
            return;
        }
        if (categoryPathPickerTarget != null) {
            categoryPathPickerTarget.setText(path);
            categoryPathPickerTarget = null;
        }
    }

    private void showReportsDialog() {
        if (legacyMigrationInProgress) {
            new AlertDialog.Builder(this)
                    .setTitle("Migration in progress")
                    .setMessage("Please open Reports and Exports again in a moment.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        final IScreenshotUserService service = screenshotUserService;

        new Thread(() -> {
            try {
                JSONArray array = ReportStorage.listReports(service);
                List<JSONObject> reports = new ArrayList<>();

                for (int i = 0; i < array.length(); i++) {
                    reports.add(array.getJSONObject(i));
                }

                mainHandler.post(() -> showReportListDialog(reports));

            } catch (Exception e) {
                mainHandler.post(() ->
                        new AlertDialog.Builder(this)
                                .setTitle("Could not load reports")
                                .setMessage(
                                        e.getClass().getSimpleName()
                                                + ": " + e.getMessage()
                                                + "\n\nIf Shizuku is unavailable, grant "
                                                + "all-files access to use direct storage.")
                                .setPositiveButton("OK", null)
                                .show());
            }
        }).start();
    }

    private void showReportListDialog(List<JSONObject> reports) {
        List<JSONObject> validReports = new ArrayList<>(reports);
        int mainActivityCount = 0;
        int floatingOverlayCount = 0;
        int assistantTimerCount = 0;
        int otherSourceCount = 0;
        int successCount = 0;
        int failedCount = 0;
        int interruptedCount = 0;

        for (JSONObject report : validReports) {
            String source = report.optString("source", "Unknown");
            String status = report.optString("status", "UNKNOWN");
            if ("Main Activity".equals(source)) mainActivityCount++;
            else if ("Floating Overlay".equals(source)) floatingOverlayCount++;
            else if ("Assistant Timer".equals(source)) assistantTimerCount++;
            else otherSourceCount++;
            if ("SUCCESS".equals(status)) successCount++;
            else if ("FAILED".equals(status)) failedCount++;
            else if ("INTERRUPTED".equals(status)) interruptedCount++;
        }
        int otherStatusCount = validReports.size()
                - successCount - failedCount - interruptedCount;
        java.util.Map<String, int[]> categoryCounts = new java.util.TreeMap<>();
        for (JSONObject report : validReports) {
            String category = report.optString("categoryName", "Uncategorized");
            if (category.isEmpty()) category = "Uncategorized";
            int[] counts = categoryCounts.get(category);
            if (counts == null) {
                counts = new int[4];
                categoryCounts.put(category, counts);
            }
            counts[0]++;
            String categoryStatus = report.optString("status", "UNKNOWN");
            if ("SUCCESS".equals(categoryStatus)) counts[1]++;
            else if ("FAILED".equals(categoryStatus)) counts[2]++;
            else if ("INTERRUPTED".equals(categoryStatus)) counts[3]++;
        }
        StringBuilder categorySummary = new StringBuilder();
        for (java.util.Map.Entry<String, int[]> entry : categoryCounts.entrySet()) {
            if (categorySummary.length() > 0) categorySummary.append("   ·   ");
            int[] counts = entry.getValue();
            categorySummary.append(entry.getKey()).append(": ").append(counts[0])
                    .append(" total (").append(counts[1]).append(" success, ")
                    .append(counts[2]).append(" failed, ")
                    .append(counts[3]).append(" interrupted)");
        }

        int padding = dp(16);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(padding, dp(8), padding, dp(4));

        TextView summary = new TextView(this);
        summary.setText("TOTAL  " + validReports.size()
                + "       SUCCESS  " + successCount
                + "       FAILED  " + failedCount
                + "       INTERRUPTED  " + interruptedCount
                + "       OTHER  " + otherStatusCount
                + "\nMain Activity  " + mainActivityCount
                + "     Floating Overlay  " + floatingOverlayCount
                + "     Assistant Timer  " + assistantTimerCount
                + "     Other / Legacy  " + otherSourceCount
                + "\nBY CATEGORY  " + (categorySummary.length() == 0 ? "No reports yet" : categorySummary));
        summary.setTextColor(Color.rgb(220, 224, 230));
        summary.setTextSize(12);
        summary.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        summary.setPadding(dp(12), dp(12), dp(12), dp(12));
        summary.setBackground(reportBackground(Color.rgb(39, 43, 50), dp(12)));
        content.addView(summary, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        TextView diagnosticsLink = new TextView(this);
        diagnosticsLink.setText("OPEN DIAGNOSTIC EVENT LOG  →");
        diagnosticsLink.setTextColor(Color.rgb(130, 190, 235));
        diagnosticsLink.setTextSize(12);
        diagnosticsLink.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        diagnosticsLink.setPadding(dp(8), dp(12), dp(8), dp(8));
        diagnosticsLink.setOnClickListener(v -> showDiagnosticEventsDialog());
        content.addView(diagnosticsLink);

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextSize(14);
        search.setHint("Search ID, status, category, source, app or report text");
        search.setPadding(dp(12), dp(8), dp(12), dp(8));
        LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        searchParams.topMargin = dp(10);
        content.addView(search, searchParams);

        ScrollView scroll = new ScrollView(this);
        LinearLayout rows = new LinearLayout(this);
        rows.setOrientation(LinearLayout.VERTICAL);
        rows.setPadding(0, dp(6), 0, dp(6));
        scroll.addView(rows);
        LinearLayout.LayoutParams scrollParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(420));
        scrollParams.topMargin = dp(6);
        content.addView(scroll, scrollParams);

        Runnable rebuildRows = () -> {
            rows.removeAllViews();
            String query = search.getText().toString().trim().toLowerCase(Locale.US);
            int shown = 0;
            for (JSONObject report : validReports) {
                String id = report.optString("captureId", "");
                String status = report.optString("status", "UNKNOWN");
                String source = report.optString("source", "Unknown");
                String text = report.optString("reportText", "");
                JSONObject metrics = report.optJSONObject("metrics");
                String packageName = metrics == null ? "" : metrics.optString("packageName", "");
                String screenshotPath = report.isNull("screenshotPath")
                        ? "" : report.optString("screenshotPath", "");
                String categoryName = report.optString("categoryName", "Uncategorized");
                String categoryPath = report.optString("categoryPath", "");
                String searchable = (id + " " + status + " " + source + " " + categoryName
                        + " " + categoryPath + " " + packageName + " " + screenshotPath + " " + text)
                        .toLowerCase(Locale.US);
                if (!query.isEmpty() && !searchable.contains(query)) continue;

                long created = report.optLong("createdAtMillis", 0L);
                String shortId = id.length() > 8 ? id.substring(0, 8) : id;
                String date = android.text.format.DateFormat.format(
                        "yyyy-MM-dd HH:mm:ss", created).toString();
                String label = status + "   •   " + source + "\n"
                        + "Category: " + (categoryName.isEmpty() ? "Uncategorized" : categoryName)
                        + "\n" + date + "   •   " + shortId
                        + (packageName.isEmpty() ? "" : "\n" + packageName);
                TextView row = new TextView(this);
                row.setText(label);
                row.setTextSize(13);
                row.setTextColor(Color.rgb(225, 228, 233));
                row.setLineSpacing(dp(2), 1.0f);
                row.setPadding(dp(13), dp(11), dp(13), dp(11));
                row.setBackground(reportBackground(Color.rgb(35, 39, 45), dp(10)));
                row.setOnClickListener(v -> showReportDetail(report));
                LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                rowParams.bottomMargin = dp(7);
                rows.addView(row, rowParams);

                int statusColor = reportStatusColor(status);
                android.text.SpannableString styled = new android.text.SpannableString(label);
                styled.setSpan(new ForegroundColorSpan(statusColor), 0, status.length(),
                        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                styled.setSpan(new StyleSpan(Typeface.BOLD), 0, status.length(),
                        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                row.setText(styled);
                shown++;
            }
            if (shown == 0) {
                TextView empty = new TextView(this);
                empty.setText(query.isEmpty() ? "No saved capture reports yet."
                        : "No reports match this search.");
                empty.setTextColor(Color.LTGRAY);
                empty.setTextSize(14);
                empty.setPadding(dp(12), dp(20), dp(12), dp(20));
                rows.addView(empty);
            }
        };
        rebuildRows.run();
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                rebuildRows.run();
            }
            @Override public void afterTextChanged(Editable s) { }
        });

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Capture Reports")
                .setView(content)
                .setPositiveButton("Export Reports", (d, which) -> exportAllReports())
                .setNeutralButton("Export All Logs", (d, which) -> exportAllLogs())
                .setNegativeButton("Close", null)
                .create();
        dialog.show();
        content.setFocusableInTouchMode(true);
        content.requestFocus();
        dialog.getWindow().setLayout(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.94),
                (int) (getResources().getDisplayMetrics().heightPixels * 0.82));
    }


    private void showDiagnosticEventsDialog() {
        final IScreenshotUserService service = screenshotUserService;
        new Thread(() -> {
            try {
                String events = ReportStorage.listDiagnosticEvents(service);
                mainHandler.post(() -> {
                    LinearLayout content = new LinearLayout(this);
                    content.setOrientation(LinearLayout.VERTICAL);
                    content.setPadding(dp(12), dp(8), dp(12), dp(8));

                    TextView explanation = new TextView(this);
                    explanation.setText("Chronological diagnostic history. INFO, WARNING and ERROR entries are color-coded. Select text to copy individual details.");
                    explanation.setTextColor(Color.rgb(195, 202, 212));
                    explanation.setTextSize(12);
                    explanation.setPadding(dp(4), dp(4), dp(4), dp(10));
                    content.addView(explanation);

                    ScrollView scroll = new ScrollView(this);
                    TextView body = new TextView(this);
                    body.setText(buildSyntaxHighlightedReport(events));
                    body.setTextColor(Color.rgb(218, 222, 229));
                    body.setTextSize(11);
                    body.setTypeface(Typeface.MONOSPACE);
                    body.setTextIsSelectable(true);
                    body.setLineSpacing(dp(2), 1.0f);
                    body.setPadding(dp(12), dp(12), dp(12), dp(12));
                    body.setBackground(reportBackground(Color.rgb(25, 28, 33), dp(10)));
                    scroll.addView(body);
                    content.addView(scroll, new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT, dp(440)));

                    AlertDialog dialog = new AlertDialog.Builder(this)
                            .setTitle("Diagnostic Events")
                            .setView(content)
                            .setPositiveButton("Copy Events", (d, which) ->
                                    copyReportText("Screenshot diagnostic events", events))
                            .setNegativeButton("Close", null)
                            .create();
                    dialog.show();
                    dialog.getWindow().setLayout(
                            (int) (getResources().getDisplayMetrics().widthPixels * 0.94),
                            (int) (getResources().getDisplayMetrics().heightPixels * 0.84));
                });
            } catch (Exception e) {
                mainHandler.post(() -> new AlertDialog.Builder(this)
                        .setTitle("Could not load diagnostic events")
                        .setMessage(e.getClass().getSimpleName() + ": " + e.getMessage())
                        .setPositiveButton("OK", null)
                        .show());
            }
        }).start();
    }

    private void showReportDetail(JSONObject report) {
        String reportText = report.optString("reportText", "Report text unavailable.");
        String id = report.optString("captureId", "Unknown");
        String status = report.optString("status", "UNKNOWN");
        String source = report.optString("source", "Unknown");
        String categoryName = report.optString("categoryName", "Uncategorized");
        String categoryPath = report.optString("categoryPath", "");
        long created = report.optLong("createdAtMillis", 0L);
        String date = android.text.format.DateFormat.format(
                "yyyy-MM-dd HH:mm:ss", created).toString();

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(14), dp(8), dp(14), dp(8));

        TextView metadata = new TextView(this);
        JSONObject metrics = report.optJSONObject("metrics");
        String metricSummary = "";
        if (metrics != null) {
            if (metrics.has("rawCaptureDurationMs")) {
                metricSummary += "\nRAW CAPTURE  " + metrics.optString("rawCaptureDurationMs") + " ms";
            }
            if (metrics.has("pngEncodingDurationMs")) {
                metricSummary += "\nPNG ENCODE   " + metrics.optString("pngEncodingDurationMs") + " ms";
            }
            if (metrics.has("floatingCaptureDurationMs")) {
                metricSummary += "\nOVERLAY TOTAL " + metrics.optString("floatingCaptureDurationMs") + " ms";
            }
            if (metrics.has("buttonToUiResultMs")) {
                metricSummary += "\nMAIN UI TOTAL " + metrics.optString("buttonToUiResultMs") + " ms";
            }
            if (metrics.has("pngBytes")) {
                metricSummary += "\nPNG SIZE     " + metrics.optLong("pngBytes") + " bytes";
            }
            if (metrics.has("screenWidth") && metrics.has("screenHeight")) {
                metricSummary += "\nDISPLAY      " + metrics.optLong("screenWidth")
                        + " × " + metrics.optLong("screenHeight");
            }
            if (metrics.has("packageName")) {
                metricSummary += "\nAPP          " + metrics.optString("packageName");
            }
        }
        String screenshotPath = report.isNull("screenshotPath")
                ? "Unavailable" : report.optString("screenshotPath");
        metadata.setText("SOURCE   " + source
                + "\nCREATED  " + date
                + "\nCAPTURE  " + id
                + "\nSTATUS   " + status
                + "\nCATEGORY " + categoryName
                + (categoryPath.isEmpty() ? "" : "\nDESTINATION " + categoryPath)
                + "\nSCREENSHOT " + screenshotPath
                + metricSummary
                + (report.optBoolean("timerTriggered")
                ? "\nTIMER    " + (report.isNull("timerDurationSeconds")
                    ? "duration unknown"
                    : report.optInt("timerDurationSeconds") + " seconds")
                    + (report.isNull("timerElapsedMillis") ? ""
                        : " / " + report.optLong("timerElapsedMillis") + " ms elapsed")
                    : ""));
        metadata.setTextColor(Color.rgb(210, 216, 224));
        metadata.setTextSize(12);
        metadata.setTypeface(Typeface.MONOSPACE);
        metadata.setPadding(dp(12), dp(11), dp(12), dp(11));
        metadata.setBackground(reportBackground(Color.rgb(39, 43, 50), dp(10)));
        content.addView(metadata);

        ScrollView scroll = new ScrollView(this);
        TextView body = new TextView(this);
        body.setText(buildSyntaxHighlightedReport(reportText));
        body.setTextColor(Color.rgb(218, 222, 229));
        body.setTextSize(12);
        body.setTypeface(Typeface.MONOSPACE);
        body.setTextIsSelectable(true);
        body.setLineSpacing(dp(2), 1.0f);
        body.setPadding(dp(12), dp(12), dp(12), dp(12));
        body.setBackground(reportBackground(Color.rgb(25, 28, 33), dp(10)));
        scroll.addView(body);
        LinearLayout.LayoutParams bodyParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(420));
        bodyParams.topMargin = dp(10);
        content.addView(scroll, bodyParams);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Capture Report • " + status)
                .setView(content)
                .setPositiveButton("Copy Report", (d, which) -> copyReportText(
                        "Screenshot capture report", reportText))
                .setNeutralButton("Copy JSON", (d, which) -> {
                    try {
                        copyReportText("Screenshot capture JSON", report.toString(2));
                    } catch (Exception e) {
                        android.widget.Toast.makeText(this,
                                "Could not format report JSON", android.widget.Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Back", (d, which) -> showReportsDialog())
                .create();
        dialog.show();
        dialog.getWindow().setLayout(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.94),
                (int) (getResources().getDisplayMetrics().heightPixels * 0.82));
    }

    private void copyReportText(String label, String text) {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text));
        android.widget.Toast.makeText(this, "Copied to clipboard",
                android.widget.Toast.LENGTH_SHORT).show();
    }

    private SpannableStringBuilder buildSyntaxHighlightedReport(String text) {
        SpannableStringBuilder styled = new SpannableStringBuilder(text == null ? "" : text);
        String value = text == null ? "" : text;
        int lineStart = 0;
        while (lineStart < value.length()) {
            int lineEnd = value.indexOf('\n', lineStart);
            if (lineEnd < 0) lineEnd = value.length();
            String line = value.substring(lineStart, lineEnd);
            int color = Color.rgb(218, 222, 229);
            if (line.startsWith("SUCCESS") || line.contains("STATUS: SUCCESS")
                    || line.contains("SUCCESS")) color = Color.rgb(115, 210, 145);
            if (line.contains("FAILED") || line.contains("FAILURE")
                    || line.contains("ERROR")) color = Color.rgb(255, 125, 125);
            if (line.contains("WARNING") || line.contains("INTERRUPTED")
                    || line.contains("stderr:")) {
                color = Color.rgb(255, 190, 105);
            }
            int separator = line.indexOf(':');
            int equals = line.indexOf('=');
            int keyEnd = separator >= 0 ? separator : equals;
            if (keyEnd > 0 && lineStart + keyEnd <= lineEnd) {
                styled.setSpan(new ForegroundColorSpan(Color.rgb(130, 185, 225)),
                        lineStart, lineStart + keyEnd,
                        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                styled.setSpan(new StyleSpan(Typeface.BOLD),
                        lineStart, lineStart + keyEnd,
                        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                if (lineEnd > lineStart + keyEnd + 1) {
                    styled.setSpan(new ForegroundColorSpan(color),
                            lineStart + keyEnd + 1, lineEnd,
                            android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                }
            } else if (lineEnd > lineStart) {
                styled.setSpan(new ForegroundColorSpan(color), lineStart, lineEnd,
                        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                if (color != Color.rgb(218, 222, 229)) {
                    styled.setSpan(new StyleSpan(Typeface.BOLD), lineStart, lineEnd,
                            android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                }
            }
            lineStart = lineEnd + 1;
        }
        return styled;
    }

    private int reportStatusColor(String status) {
        if ("SUCCESS".equals(status)) return Color.rgb(115, 210, 145);
        if ("FAILED".equals(status)) return Color.rgb(255, 125, 125);
        if ("INTERRUPTED".equals(status)) return Color.rgb(255, 190, 105);
        return Color.rgb(190, 195, 205);
    }

    private GradientDrawable reportBackground(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radius);
        drawable.setStroke(dp(1), Color.rgb(57, 62, 70));
        return drawable;
    }

    private int dp(float value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }


    private void exportAllReports() {
        runLogExport(false);
    }

    private void exportAllLogs() {
        runLogExport(true);
    }

    private void runLogExport(boolean allLogs) {
        final IScreenshotUserService service = screenshotUserService;

        final String operation =
                allLogs ? "Export All Logs" : "Export All Reports";

        new Thread(() -> {
            try {
                String result = ReportStorage.export(service, allLogs);

                if (result == null || !result.startsWith("EXPORT_SUCCESS")) {
                    throw new IOException(
                            result == null ? "Storage returned null" : result);
                }

                String path = reportValue(result, "PATH");

                if (path == null || path.isEmpty()) {
                    throw new IOException("Export returned no file path");
                }

                mainHandler.post(() -> {
                    android.widget.Toast.makeText(
                            this,
                            operation + " saved: " + path,
                            android.widget.Toast.LENGTH_LONG).show();

                    MediaScannerConnection.scanFile(
                            this,
                            new String[]{path},
                            new String[]{"text/plain"},
                            null);
                });

            } catch (Exception e) {
                mainHandler.post(() -> showExportError(operation, e));
            }
        }).start();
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

        super.onDestroy();
    }
}
