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
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ComposeView;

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

public class MainActivity extends AppCompatActivity implements ScreenshotMainActions {

    private static final int SHIZUKU_REQUEST_CODE = 100;
    private static final int CATEGORY_FOLDER_REQUEST = 721;
    private String activeCaptureCategoryId = "";
    private String activeCaptureCategoryName = "";
    private String activeCaptureCategoryPath = CaptureCategoryStore.DEFAULT_DIRECTORY;
    private final ScreenshotMainUiStateHolder uiState = new ScreenshotMainUiStateHolder();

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
                    onRefreshReports();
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

                    updateStatus();
                    ensureLegacyHistoryMigrated();
                    onRefreshReports();
                }

                @Override
                public void onServiceDisconnected(
                        ComponentName componentName) {

                    screenshotUserService = null;
                    userServiceBinding = false;
                    updateStatus();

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

        int savedCompressionLevel = getSharedPreferences(
                FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .getInt(FloatingOverlayService.KEY_COMPRESSION_LEVEL, 1);
        uiState.setCompressionLevel(Math.max(0, Math.min(9, savedCompressionLevel)));
        uiState.setCaptureMessage("Ready to capture");
        ComposeView composeView = new ComposeView(this);
        composeView.setViewCompositionStrategy(
                androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        setContentView(composeView);
        ScreenshotMainUiKt.setScreenshotMainContent(composeView, uiState, this);
        refreshCategories();
        mainHandler.post(this::requestAllFilesAccess);

        updateStatus();

        if (Settings.canDrawOverlays(this)) startFloatingOverlayService();
        warmUserService();
        onRefreshReports();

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
                    if (!uiState.getState().getCaptureInProgress()) {
                        uiState.setCaptureMessage(
                                "Latest capture report is available in History.", false);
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
        updateStatus();
        refreshCategories();
        onRefreshReports();

        if (Settings.canDrawOverlays(this)) {
            startFloatingOverlayService();
        }
    }

    private void updateStatus() {
        boolean binderAvailable = Shizuku.pingBinder();
        boolean permissionGranted = binderAvailable
                && Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED;
        uiState.setSystemStatus(binderAvailable, permissionGranted,
                Settings.canDrawOverlays(this), screenshotUserService != null);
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

            uiState.setNotice("Floating service failed: "
                    + e.getClass().getSimpleName() + ": " + e.getMessage());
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

            setCaptureMessage("UserService warm-up failed: "
                    + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private void requestShizukuPermission() {

        if (!Shizuku.pingBinder()) {
            uiState.setNotice("Shizuku is not available. Start it and try again.");
            return;
        }

        if (Shizuku.checkSelfPermission()
                == android.content.pm.PackageManager.PERMISSION_GRANTED) {

            updateStatus();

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

        activeCompressionLevel = uiState.getState().getCompressionLevel();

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
        setCaptureMessage("Screenshot failed. Open History for the full diagnostic report.");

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

        setCaptureMessage("Screenshot: capturing...", true);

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

        setCaptureMessage("Screenshot: connecting to Shizuku...", true);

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

        setCaptureMessage("Screenshot: capturing...", true);

        final int selectedCompressionLevel =
                uiState.getState().getCompressionLevel();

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
                    setCaptureMessage("Screenshot saved successfully. Open History for capture timings and metadata.");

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
                mainHandler.post(this::onRefreshReports);

            } catch (Exception e) {
                final String failure = e.getClass().getSimpleName()
                        + ": " + e.getMessage();

                mainHandler.post(() -> {
                    if (captureId.equals(activeCaptureId)) {
                        activeReportSaved = false;
                        setCaptureMessage(uiState.getState().getCaptureMessage()
                                + "\nWARNING: Report persistence failed: " + failure);
                    }
                });
            }
        }).start();
    }

    @Override public void onCapture() {
        beginCaptureTiming();
        scheduleScreenshot();
    }
    @Override public void onRequestShizukuPermission() { requestShizukuPermission(); }
    @Override public void onRequestOverlayPermission() { requestOverlayPermission(); }
    @Override public void onCompressionChanged(int level) {
        int safeLevel = Math.max(0, Math.min(9, level));
        uiState.setCompressionLevel(safeLevel);
        getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .edit().putInt(FloatingOverlayService.KEY_COMPRESSION_LEVEL, safeLevel).apply();
    }
    @Override public void onSelectCategory(String id) {
        CaptureCategoryStore.setActive(this, id);
        refreshCategories();
        uiState.setNotice("Save location changed to " + CaptureCategoryStore.getActiveName(this) + ".");
    }
    @Override public String onSaveCategory(String id, String name, String path) {
        try {
            if (id == null || id.isEmpty()) CaptureCategoryStore.add(this, name, path);
            else CaptureCategoryStore.rename(this, id, name, path);
            refreshCategories();
            return null;
        } catch (Exception e) {
            return e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
        }
    }
    @Override public String onDeleteCategory(String id) {
        try {
            CaptureCategoryStore.delete(this, id);
            refreshCategories();
            return null;
        } catch (Exception e) {
            return e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
        }
    }
    @Override public void onBrowseFolder() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
        startActivityForResult(intent, CATEGORY_FOLDER_REQUEST);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != CATEGORY_FOLDER_REQUEST || resultCode != RESULT_OK
                || data == null || data.getData() == null) return;
        String path = CaptureCategoryStore.resolveDocumentsTreePath(data.getData());
        if (path == null) {
            Toast.makeText(this,
                    "That location does not expose a local folder path. Choose a folder under device storage or enter its absolute path.",
                    Toast.LENGTH_LONG).show();
            return;
        }
        uiState.setFolderPickerResult(path);
    }
    private void refreshCategories() {
        uiState.setCategories(CaptureCategoryStore.getAll(this), CaptureCategoryStore.getActiveId(this));
    }
    @Override public void onRefreshReports() {
        uiState.setReports(uiState.getState().getReports(), true);
        final IScreenshotUserService service = screenshotUserService;
        new Thread(() -> {
            try {
                JSONArray array = ReportStorage.listReports(service);
                List<JSONObject> reports = new ArrayList<>();
                for (int i = 0; i < array.length(); i++) reports.add(array.getJSONObject(i));
                mainHandler.post(() -> uiState.setReports(reports, false));
            } catch (Exception e) {
                mainHandler.post(() -> {
                    uiState.setReports(uiState.getState().getReports(), false);
                    uiState.setNotice("Could not load capture reports: " + e.getMessage());
                });
            }
        }).start();
    }
    @Override public void onRefreshDiagnostics() {
        uiState.setDiagnostics(uiState.getState().getDiagnosticsText(), true);
        final IScreenshotUserService service = screenshotUserService;
        new Thread(() -> {
            try {
                String result = ReportStorage.listDiagnosticEvents(service);
                mainHandler.post(() -> uiState.setDiagnostics(result, false));
            } catch (Exception e) {
                mainHandler.post(() -> uiState.setDiagnostics("Could not load diagnostics: "
                        + e.getMessage(), false));
            }
        }).start();
    }
    @Override public void onExportReports() { exportAllReports(); }
    @Override public void onExportLogs() { exportAllLogs(); }
    @Override public void onRunNativeTests() {
        new Thread(() -> {
            String result;
            Bitmap bitmap = null;
            try {
                String version = MetadataNative.nativeVersion();
                bitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
                java.io.File testImage = new java.io.File(getFilesDir(), "exiv2-test.png");
                try (java.io.FileOutputStream output = new java.io.FileOutputStream(testImage)) {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, output))
                        throw new IOException("PNG test image could not be encoded");
                }
                result = version + "\n\n" + MetadataNative.nativeTestXmp(testImage.getAbsolutePath());
            } catch (Throwable e) {
                result = "Native check failed: " + e.getClass().getSimpleName() + ": " + e.getMessage();
            } finally {
                if (bitmap != null) bitmap.recycle();
            }
            final String finalResult = result;
            mainHandler.post(() -> setCaptureMessage(finalResult));
        }).start();
    }
    private void setCaptureMessage(String message) { setCaptureMessage(message, false); }
    private void setCaptureMessage(String message, boolean inProgress) {
        uiState.setCaptureMessage(message == null ? "" : message, inProgress);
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
        Toast.makeText(this, operation + " failed: "
                + e.getClass().getSimpleName() + ": " + e.getMessage(),
                Toast.LENGTH_LONG).show();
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
