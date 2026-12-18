package com.aman.shizukutest;

import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.IntentFilter;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.graphics.Bitmap;
import android.provider.Settings;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.platform.ComposeView;

import java.io.IOException;
import java.util.Locale;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONObject;
import org.json.JSONArray;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import rikka.shizuku.Shizuku;

public class MainActivity extends AppCompatActivity implements MainScreenActions {

    private static final int SHIZUKU_REQUEST_CODE = 100;
    private static final String PREF_DIAGNOSTIC_LOGGING_ENABLED = "diagnostic_logging_enabled";
    private String activeCaptureCategoryId = "";
    private String activeCaptureCategoryName = "";
    private String activeCaptureCategoryPath = CaptureCategoryStore.DEFAULT_DIRECTORY;
    private final MainScreenStateHolder uiState = new MainScreenStateHolder();


    private boolean overlayPermissionRequested;

    private volatile long screenshotStartNanos;
    private volatile long scheduleStartNanos;
    private volatile long bindStartNanos;
    private volatile long userServiceConnectedNanos;
    private volatile long screenshotCallStartNanos;
    private volatile long screenshotReturnNanos;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());
    private ExecutorService diagnosticExecutor = Executors.newSingleThreadExecutor();

    private final BroadcastReceiver reportUpdatedReceiver =
            new BroadcastReceiver() {
                @Override
                public void onReceive(Context context, Intent intent) {
                    onRefreshReports();
                }
            };

    private ScreenshotUserServiceManager userServiceManager;
    private String activeCaptureId;
    private long activeCaptureCreatedAtMillis;
    private int activeCompressionLevel = 1;
    private boolean activeReportSaved;

    private final ScreenshotUserServiceManager.Listener userServiceListener =
            new ScreenshotUserServiceManager.Listener() {
                @Override
                public void onUserServiceConnected(IScreenshotUserService service) {
                    userServiceConnectedNanos = userServiceManager.getLastConnectedNanos();
                    refreshDiagnosticLoggingSetting(service);
                    logDiagnosticEvent(null, "APP_USER_SERVICE_CONNECTED",
                            "Shared Shizuku UserService connection is ready.");
                    onRefreshReports();
                }

                @Override
                public void onUserServiceDisconnected() {
                    logDiagnosticEvent(activeCaptureId, "APP_USER_SERVICE_DISCONNECTED",
                            "Shared UserService connection was lost.");
                }

                @Override
                public void onConnectionStateChanged(ScreenshotUserServiceManager.ConnectionSnapshot snapshot) {
                    uiState.setConnectionStatus(snapshot.isShizukuAvailable(),
                            snapshot.isPermissionGranted(), snapshot.isConnected(),
                            snapshot.getState(), snapshot.getMessage(), snapshot.getError());
                }
            };

    private final Shizuku.OnRequestPermissionResultListener
            permissionResultListener =
            (requestCode, grantResult) -> {
                if (requestCode == SHIZUKU_REQUEST_CODE) {
                    updateStatus();
                    userServiceManager.refreshAvailability();
                    if (grantResult == PackageManager.PERMISSION_GRANTED) warmUserService();
                }
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Shizuku.addRequestPermissionResultListener(
                permissionResultListener
        );

        userServiceManager = ScreenshotUserServiceManager.get(this);
        userServiceManager.addListener(userServiceListener);
        warmUserService();

        int savedCompressionLevel = getSharedPreferences(
                FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .getInt(FloatingOverlayService.KEY_COMPRESSION_LEVEL, 1);
        uiState.setCompressionLevel(Math.max(0, Math.min(9, savedCompressionLevel)));
        boolean overlayEnabled = getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .getBoolean(FloatingOverlayService.KEY_OVERLAY_ENABLED, true);
        uiState.setOverlayEnabled(overlayEnabled);
        boolean diagnosticsEnabled = getSharedPreferences(
                FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .getBoolean(PREF_DIAGNOSTIC_LOGGING_ENABLED, true);
        uiState.setDiagnosticsEnabled(diagnosticsEnabled, false);
        uiState.setCaptureMessage("Ready to capture", false);
        ComposeView composeView = new ComposeView(this);
        setContentView(composeView);
        MainScreenKt.setMainScreenContent(composeView, uiState, this);
        refreshCategories();

        updateStatus();

        if (overlayEnabled && Settings.canDrawOverlays(this)) startFloatingOverlayService();

    }


    private void LogReportStorageFallback(String result) {
        android.util.Log.w("ScreenshotTest", result);
        mainHandler.post(() -> Toast.makeText(MainActivity.this,
                "Shizuku report storage unavailable. Used all-files access instead.",
                Toast.LENGTH_LONG).show());
        logDiagnosticEvent(activeCaptureId, "APP_REPORT_STORAGE_FALLBACK", result);
    }

    /**
     * Diagnostics are Shizuku-first. If the UserService is unavailable or
     * its write fails, ReportStorage may use MANAGE_EXTERNAL_STORAGE only.
     * Every direct fallback is surfaced to the user and persisted as an event.
     */
    private synchronized void logDiagnosticEvent(String captureId, String event, String details) {
        if (!uiState.getState().getDiagnosticsEnabled()) return;
        final IScreenshotUserService service =
                userServiceManager == null ? null : userServiceManager.getService();
        diagnosticExecutor.execute(() -> {
            try {
                String result = ReportStorage.recordDiagnosticEvent(
                        service, captureId, event, details);
                if (result != null && result.startsWith("EVENT_LOG_SUCCESS_FALLBACK")) {
                    mainHandler.post(() -> Toast.makeText(
                            MainActivity.this,
                            "Shizuku storage unavailable. Used all-files access for diagnostic logging.",
                            Toast.LENGTH_LONG).show());
                } else if (result == null || !result.startsWith("EVENT_LOG_SUCCESS")) {
                    android.util.Log.w("ScreenshotTest",
                            "Diagnostic event write failed: " + event + " / " + result);
                    mainHandler.post(() -> Toast.makeText(
                            MainActivity.this,
                            "Could not save diagnostic event. Grant all-files access or restore Shizuku.",
                            Toast.LENGTH_LONG).show());
                }
            } catch (Exception e) {
                boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                android.util.Log.w("ScreenshotTest",
                        "Diagnostic event persistence failed: " + event, e);
                if (userServiceManager != null) {
                    userServiceManager.recordDiagnosticEvent(captureId, event,
                            (details == null ? "" : details + "; ")
                                    + "appDiagnosticWriteFailure=" + safeErrorMessage(e));
                }
                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(MainActivity.this,
                            "Attempted diagnostic storage with all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    Toast.makeText(MainActivity.this,
                            "Could not save diagnostic event: " + safeErrorMessage(e),
                            Toast.LENGTH_LONG).show();
                });
            }
        });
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

        updateStatus();
        userServiceManager.refreshAvailability();
        refreshDiagnosticLoggingSetting(userServiceManager.getService());
        refreshCategories();
        onRefreshReports();

        boolean overlayEnabled = getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .getBoolean(FloatingOverlayService.KEY_OVERLAY_ENABLED, true);
        uiState.setOverlayEnabled(overlayEnabled);
        if (overlayEnabled && Settings.canDrawOverlays(this)) {
            startFloatingOverlayService();
        }
    }

    private void updateStatus() {
        // Shizuku/UserService state is event-driven through the manager listener.
        // This method refreshes only Android permissions unrelated to that connection.
        uiState.setEnvironmentStatus(
                Settings.canDrawOverlays(this),
                ReportStorage.hasDirectStorageAccess());
    }

    private synchronized void clearPendingDiagnosticTasks() {
        diagnosticExecutor.shutdownNow();
        diagnosticExecutor = Executors.newSingleThreadExecutor();
    }

    private void refreshDiagnosticLoggingSetting(IScreenshotUserService remote) {
        new Thread(() -> {
            try {
                boolean enabled = ReportStorage.isDiagnosticLoggingEnabled(remote);
                getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                        .edit().putBoolean(PREF_DIAGNOSTIC_LOGGING_ENABLED, enabled).apply();
                mainHandler.post(() -> {
                    uiState.setDiagnosticsEnabled(enabled, false);
                    if (!enabled) {
                        clearPendingDiagnosticTasks();
                        if (userServiceManager != null) userServiceManager.clearPendingDiagnostics();
                    }
                });
            } catch (Exception e) {
                // Keep the last known setting if neither Shizuku nor all-files access
                // is available to read the shared setting file.
                android.util.Log.w("ScreenshotTest",
                        "Could not refresh diagnostic logging setting: " + safeErrorMessage(e));
            }
        }).start();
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
        startFloatingOverlayService(null, null, null);
    }

    private void startFloatingOverlayService(
            String latestScreenshotPath, String latestScreenshotDirectory) {
        startFloatingOverlayService(latestScreenshotPath, latestScreenshotDirectory, null);
    }

    private void startFloatingOverlayService(
            String latestScreenshotPath, String latestScreenshotDirectory,
            String latestScreenshotCaptureId) {

        if (!getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .getBoolean(FloatingOverlayService.KEY_OVERLAY_ENABLED, true)) {
            markNotificationPreviewNotApplicable(latestScreenshotCaptureId,
                    "The floating overlay is disabled.");
            return;
        }

        if (!Settings.canDrawOverlays(this)) {
            requestOverlayPermission();
            markNotificationPreviewNotApplicable(latestScreenshotCaptureId,
                    "Overlay permission is unavailable.");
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
        if (latestScreenshotPath != null && !latestScreenshotPath.isEmpty()
                && latestScreenshotDirectory != null && !latestScreenshotDirectory.isEmpty()) {
            serviceIntent.putExtra(FloatingOverlayService.EXTRA_LATEST_SCREENSHOT_PATH,
                    latestScreenshotPath);
            serviceIntent.putExtra(FloatingOverlayService.EXTRA_LATEST_SCREENSHOT_DIRECTORY,
                    latestScreenshotDirectory);
            if (latestScreenshotCaptureId != null && !latestScreenshotCaptureId.isEmpty()) {
                serviceIntent.putExtra(
                        FloatingOverlayService.EXTRA_LATEST_SCREENSHOT_CAPTURE_ID,
                        latestScreenshotCaptureId);
            }
        }

        try {

            if (android.os.Build.VERSION.SDK_INT >= 26) {
                startForegroundService(serviceIntent);
            } else {
                startService(serviceIntent);
            }

        } catch (Exception e) {

            uiState.setNotice("Floating service failed: "
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            markNotificationPreviewNotApplicable(latestScreenshotCaptureId,
                    "The floating notification service could not be started: "
                            + safeErrorMessage(e));
        }
    }

    private void markNotificationPreviewNotApplicable(String captureId, String reason) {
        if (captureId == null || captureId.isEmpty()) return;
        new Thread(() -> {
            try {
                ReportStorage.updateCaptureNotificationPreview(
                        userServiceManager == null ? null : userServiceManager.getService(),
                        captureId, "NOT_APPLICABLE", 0L, 0L, reason);
                mainHandler.post(this::onRefreshReports);
            } catch (Exception e) {
                android.util.Log.w("ScreenshotTest",
                        "Could not record that notification preview was not applicable", e);
            }
        }, "ScreenshotPreviewReport").start();
    }

    private void warmUserService() {
        if (userServiceManager != null) {
            userServiceManager.ensureConnected();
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
            userServiceManager.refreshAvailability();

            return;
        }

        Shizuku.requestPermission(
                SHIZUKU_REQUEST_CODE
        );
    }


    private void beginCaptureTiming() {
        activeCaptureId = UUID.randomUUID().toString();
        activeCaptureCreatedAtMillis = System.currentTimeMillis();

        activeCompressionLevel = uiState.getState().getCompressionLevel();

        activeReportSaved = false;

        screenshotStartNanos = SystemClock.elapsedRealtimeNanos();
        scheduleStartNanos = 0;
        bindStartNanos = userServiceManager == null
                ? 0L : userServiceManager.getLastBindStartedNanos();
        userServiceConnectedNanos = userServiceManager == null
                ? 0L : userServiceManager.getLastConnectedNanos();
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
                + "Button → UserService bind attempt: "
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
        String report = buildFailureTimingReport(failure);
        logDiagnosticEvent(activeCaptureId, "APP_CAPTURE_FAILED",
                failure == null ? "Unknown capture failure" : failure);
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

        logDiagnosticEvent(activeCaptureId, "APP_CAPTURE_SCHEDULED",
                "source=Main Activity; compressionLevel=" + activeCompressionLevel
                        + "; categoryId=" + activeCaptureCategoryId
                        + "; categoryName=" + activeCaptureCategoryName
                        + "; categoryPath=" + activeCaptureCategoryPath);

        IScreenshotUserService connectedService = userServiceManager.getService();
        if (connectedService == null) {
            String reason = userServiceManager.getSnapshot().getMessage();
            logDiagnosticEvent(activeCaptureId, "APP_CAPTURE_BLOCKED",
                    "reason=USER_SERVICE_NOT_CONNECTED; message=" + reason);
            showFailureTimingReport("Screenshot UserService is not connected. " + reason);
            return;
        }
        setCaptureMessage("Screenshot: capturing...", true);
        runScreenshot();
    }

    private void runScreenshot() {

        final IScreenshotUserService remote = userServiceManager.getService();
        if (remote == null) {
            showFailureTimingReport("UserService unavailable before capture.");
            return;
        }

        setCaptureMessage("Screenshot: capturing...", true);

        final int selectedCompressionLevel =
                uiState.getState().getCompressionLevel();

        final String captureId = activeCaptureId;
        final long captureCreatedAtMillis = activeCaptureCreatedAtMillis;
        final String captureDestinationDirectory = activeCaptureCategoryPath;
        // Keep the category identity and destination tied to this capture even
        // if the user changes the active category while the IPC call is running.
        final String captureCategoryId = activeCaptureCategoryId;
        final String captureCategoryName = activeCaptureCategoryName;

        new Thread(() -> {

            String result;
            String screenshotPath = null;

            try {
                screenshotCallStartNanos =
                        SystemClock.elapsedRealtimeNanos();
                logDiagnosticEvent(captureId, "APP_CAPTURE_IPC_STARTED",
                        "Calling unified captureScreenshot; compressionLevel=" + selectedCompressionLevel
                                + "; source=Main Activity; destination=" + captureDestinationDirectory);

                result =
                        remote.captureScreenshot(
                                        captureDestinationDirectory,
                                        selectedCompressionLevel,
                                        captureId,
                                        captureCreatedAtMillis,
                                        "Main Activity",
                                        0,
                                        0L,
                                        captureCategoryId,
                                        captureCategoryName,
                                        captureDestinationDirectory,
                                        userServiceManager.getAppBridge());

                screenshotReturnNanos =
                        SystemClock.elapsedRealtimeNanos();
                if (result == null) {
                    throw new IllegalStateException("Screenshot UserService returned a null result");
                }
                logDiagnosticEvent(captureId, "APP_CAPTURE_IPC_RETURNED",
                        "result=" + (result.startsWith("SUCCESS") ? "SUCCESS" : "FAILURE")
                                + "; durationMs=" + formatMilliseconds(safeDurationNanos(
                                screenshotCallStartNanos, screenshotReturnNanos))
                                + "; resultLengthChars=" + result.length());

                if (result.startsWith("SUCCESS\n")) {
                    screenshotPath = reportValue(result, "CAPTURE_PATH");
                    String finalizationStatus =
                            reportValue(result, "CAPTURE_FINALIZATION_STATUS");
                    String xmpStatus =
                            reportValue(result, "XMP_VERIFICATION_STATUS");

                    if (screenshotPath != null && !screenshotPath.isEmpty()) {
                        logDiagnosticEvent(captureId, "APP_CAPTURE_PIPELINE_COMPLETED",
                                "finalPath=" + screenshotPath
                                        + "; finalizationStatus=" + finalizationStatus
                                        + "; xmpStatus=" + xmpStatus);
                    } else {
                        screenshotPath = null;
                        logDiagnosticEvent(captureId, "APP_CAPTURE_FINAL_PATH_MISSING",
                                "The UserService reported capture success without a final path.");
                        result += "\nFinalization warning: the final screenshot path was not returned.";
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
                                + (safeErrorMessage(e));
                logDiagnosticEvent(captureId, "APP_CAPTURE_IPC_EXCEPTION",
                        android.util.Log.getStackTraceString(e));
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
                    setCaptureMessage("Screenshot saved successfully.");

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

                    startFloatingOverlayService(finalPath, captureDestinationDirectory, captureId);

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
        final IScreenshotUserService service = userServiceManager.getService();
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

                logDiagnosticEvent(captureId, "APP_REPORT_PERSISTED",
                        "status=" + status + "; result=" + result);
                if (result.startsWith("REPORT_SAVE_SUCCESS_FALLBACK")) {
                    LogReportStorageFallback(result);
                }
                mainHandler.post(this::onRefreshReports);

            } catch (Exception e) {
                final boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                final String failure = e.getClass().getSimpleName()
                        + ": " + (safeErrorMessage(e));
                logDiagnosticEvent(captureId, "APP_REPORT_PERSISTENCE_FAILED",
                        android.util.Log.getStackTraceString(e));

                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(MainActivity.this,
                            "Attempted report storage with all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    if (captureId.equals(activeCaptureId)) {
                        activeReportSaved = false;
                        setCaptureMessage(uiState.getState().getCaptureMessage()
                                + "\nWARNING: Report persistence failed: " + failure);
                        Toast.makeText(MainActivity.this,
                                "Capture report could not be saved: " + failure,
                                Toast.LENGTH_LONG).show();
                    }
                });
            }
        }).start();
    }

    @Override public void onCapture() {
        if (userServiceManager.getService() == null) {
            ScreenshotUserServiceManager.ConnectionSnapshot snapshot = userServiceManager.getSnapshot();
            String reason = snapshot.getError().isEmpty()
                    ? snapshot.getMessage() : snapshot.getMessage() + " " + snapshot.getError();
            logDiagnosticEvent(null, "APP_CAPTURE_BLOCKED",
                    "reasonCode=USER_SERVICE_NOT_CONNECTED; state=" + snapshot.getState()
                            + "; message=" + reason);
            Toast.makeText(this, "Screenshot unavailable: " + reason, Toast.LENGTH_LONG).show();
            userServiceManager.ensureConnected();
            return;
        }
        beginCaptureTiming();
        scheduleScreenshot();
    }

    @Override public void onRetryUserServiceConnection() {
        userServiceManager.refreshAvailability();
    }
    @Override public void onRequestShizukuPermission() { requestShizukuPermission(); }
    @Override public void onRequestOverlayPermission() { requestOverlayPermission(); }
    @Override public void onOverlayEnabledChanged(boolean enabled) {
        getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .edit().putBoolean(FloatingOverlayService.KEY_OVERLAY_ENABLED, enabled).apply();
        uiState.setOverlayEnabled(enabled);
        if (enabled) {
            if (Settings.canDrawOverlays(this)) {
                startFloatingOverlayService();
                uiState.setNotice("Floating overlay enabled.");
            } else {
                uiState.setNotice("Allow overlay access to show the floating screenshot button.");
                requestOverlayPermission();
            }
        } else {
            Intent stopIntent = new Intent(this, FloatingOverlayService.class)
                    .setAction(FloatingOverlayService.ACTION_STOP);
            try {
                startService(stopIntent);
            } catch (Exception e) {
                stopService(new Intent(this, FloatingOverlayService.class));
                uiState.setNotice("Floating overlay disabled. " + safeErrorMessage(e));
                return;
            }
            uiState.setNotice("Floating overlay disabled.");
        }
    }
    @Override public void onRequestStorageAccess() {
        if (android.os.Build.VERSION.SDK_INT < 30) return;
        try {
            Intent intent = new Intent(
                    Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        } catch (Exception e) {
            startActivity(new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION));
        }
    }
    @Override public void onCompressionChanged(int level) {
        int safeLevel = Math.max(0, Math.min(9, level));
        uiState.setCompressionLevel(safeLevel);
        getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                .edit().putInt(FloatingOverlayService.KEY_COMPRESSION_LEVEL, safeLevel).apply();
    }
    @Override public void onSelectCategory(String id) {
        CaptureCategoryStore.setActive(this, id);
        refreshCategories();
        String activeName = CaptureCategoryStore.getActiveName(this);
        String activePath = CaptureCategoryStore.getActivePath(this);
        uiState.setNotice("Category changed to " + activeName + ".");
        Toast.makeText(this, "Category: " + activeName, Toast.LENGTH_SHORT).show();
        logDiagnosticEvent(null, "APP_CATEGORY_SELECTED",
                "categoryId=" + CaptureCategoryStore.getActiveId(this)
                        + "; categoryName=" + activeName + "; categoryPath=" + activePath);
    }
    @Override public String onSaveCategory(String id, String name, String path) {
        try {
            boolean created = id == null || id.isEmpty();
            CaptureCategoryStore.Category saved;
            if (created) {
                saved = CaptureCategoryStore.add(this, name, path);
            } else {
                CaptureCategoryStore.rename(this, id, name, path);
                saved = CaptureCategoryStore.getById(this, id);
            }
            refreshCategories();
            if (saved != null) {
                logDiagnosticEvent(null, created ? "APP_CATEGORY_CREATED" : "APP_CATEGORY_UPDATED",
                        "categoryId=" + saved.id + "; categoryName=" + saved.name
                                + "; categoryPath=" + saved.path);
                Toast.makeText(this, created ? "Category created." : "Category updated.",
                        Toast.LENGTH_SHORT).show();
            }
            return null;
        } catch (Exception e) {
            return safeErrorMessage(e);
        }
    }
    @Override public String onDeleteCategory(String id) {
        try {
            CaptureCategoryStore.Category deleted = CaptureCategoryStore.getById(this, id);
            boolean wasActive = id != null && id.equals(CaptureCategoryStore.getActiveId(this));
            CaptureCategoryStore.delete(this, id);
            refreshCategories();
            if (deleted != null) {
                logDiagnosticEvent(null, "APP_CATEGORY_DELETED",
                        "categoryId=" + deleted.id + "; categoryName=" + deleted.name
                                + "; categoryPath=" + deleted.path
                                + "; directoryContentsChanged=false");
                Toast.makeText(this, wasActive
                        ? "Category deleted. Using Default."
                        : "Category deleted.", Toast.LENGTH_SHORT).show();
            }
            return null;
        } catch (Exception e) {
            return safeErrorMessage(e);
        }
    }
    private void refreshCategories() {
        uiState.setCategories(CaptureCategoryStore.getAll(this), CaptureCategoryStore.getActiveId(this));
    }
    @Override public void onRefreshReports() {
        uiState.setReports(uiState.getState().getReports(), true);
        final IScreenshotUserService service = userServiceManager.getService();
        new Thread(() -> {
            try {
                JSONArray array = ReportStorage.listReports(service);
                boolean fallback = ReportStorage.wasLastOperationDirectFallback();
                List<JSONObject> reports = new ArrayList<>();
                for (int i = 0; i < array.length(); i++) reports.add(array.getJSONObject(i));
                mainHandler.post(() -> {
                    uiState.setReports(reports, false);
                    if (fallback) Toast.makeText(MainActivity.this,
                            "Shizuku report reader unavailable. Used all-files access to read reports.",
                            Toast.LENGTH_LONG).show();
                    if (uiState.getState().getNotice().startsWith("Could not load capture reports:")) {
                        uiState.clearNotice();
                    }
                });
            } catch (Exception e) {
                boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                logDiagnosticEvent(null, "APP_REPORT_LIST_FAILED",
                        android.util.Log.getStackTraceString(e));
                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(MainActivity.this,
                            "Attempted report reading with all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    uiState.setReports(uiState.getState().getReports(), false);
                    uiState.setNotice("Could not load capture reports: " + safeErrorMessage(e));
                    Toast.makeText(MainActivity.this,
                            "Could not read capture reports: " + safeErrorMessage(e),
                            Toast.LENGTH_LONG).show();
                });
            }
        }).start();
    }
    @Override public void onDiagnosticLoggingChanged(boolean enabled) {
        final boolean previous = uiState.getState().getDiagnosticsEnabled();
        uiState.setDiagnosticsEnabled(enabled, true);
        final IScreenshotUserService service = userServiceManager == null
                ? null : userServiceManager.getService();
        new Thread(() -> {
            try {
                boolean actual = ReportStorage.setDiagnosticLoggingEnabled(service, enabled);
                getSharedPreferences(FloatingOverlayService.PREFS_NAME, MODE_PRIVATE)
                        .edit().putBoolean(PREF_DIAGNOSTIC_LOGGING_ENABLED, actual).apply();
                if (!actual) {
                    clearPendingDiagnosticTasks();
                    if (userServiceManager != null) userServiceManager.clearPendingDiagnostics();
                }
                mainHandler.post(() -> {
                    uiState.setDiagnosticsEnabled(actual, false);
                    Toast.makeText(MainActivity.this,
                            actual ? "Diagnostic event logging resumed."
                                    : "Diagnostic event logging paused. No new events will be recorded.",
                            Toast.LENGTH_LONG).show();
                    if (actual) onRefreshDiagnostics();
                });
            } catch (Exception e) {
                mainHandler.post(() -> {
                    uiState.setDiagnosticsEnabled(previous, false);
                    Toast.makeText(MainActivity.this,
                            "Could not change diagnostic logging: " + safeErrorMessage(e),
                            Toast.LENGTH_LONG).show();
                });
            }
        }).start();
    }

    @Override public void onRefreshDiagnostics() {
        MainScreenState current = uiState.getState();
        uiState.setDiagnostics(current.getDiagnosticEvents(),
                current.getDiagnosticsRawJson(), current.getDiagnosticsError(), true);
        final IScreenshotUserService service = userServiceManager.getService();
        new Thread(() -> {
            try {
                String raw = ReportStorage.listDiagnosticEventsJson(service);
                boolean fallback = ReportStorage.wasLastOperationDirectFallback();
                DiagnosticEventReadResult parsed = DiagnosticEventReader.parse(raw);
                mainHandler.post(() -> {
                    uiState.setDiagnostics(parsed.getEvents(), raw, parsed.getError(), false);
                    if (fallback) Toast.makeText(MainActivity.this,
                            "Shizuku unavailable. Read diagnostic history using all-files access.",
                            Toast.LENGTH_LONG).show();
                });
            } catch (Exception e) {
                boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                logDiagnosticEvent(null, "APP_DIAGNOSTIC_READ_FAILED",
                        android.util.Log.getStackTraceString(e));
                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(MainActivity.this,
                            "Attempted diagnostic reading with all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    uiState.setDiagnostics(current.getDiagnosticEvents(),
                            current.getDiagnosticsRawJson(),
                            "Could not load diagnostics: " + safeErrorMessage(e), false);
                    Toast.makeText(MainActivity.this,
                            "Cannot read diagnostic history: " + safeErrorMessage(e),
                            Toast.LENGTH_LONG).show();
                });
            }
        }).start();
    }

    @Override public void onLoadRawDiagnostics() {
        uiState.setRawDiagnosticFile(uiState.getState().getDiagnosticsRawFile(), true, "");
        final IScreenshotUserService service = userServiceManager.getService();
        new Thread(() -> {
            try {
                String raw = ReportStorage.readDiagnosticEventsRaw(service);
                boolean fallback = ReportStorage.wasLastOperationDirectFallback();
                mainHandler.post(() -> {
                    uiState.setRawDiagnosticFile(raw, false, "");
                    if (fallback) Toast.makeText(MainActivity.this,
                            "Shizuku unavailable. Read the raw NDJSON file using all-files access.",
                            Toast.LENGTH_LONG).show();
                });
            } catch (Exception e) {
                boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                logDiagnosticEvent(null, "APP_DIAGNOSTIC_RAW_READ_FAILED",
                        android.util.Log.getStackTraceString(e));
                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(MainActivity.this,
                            "Attempted raw-file reading with all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    uiState.setRawDiagnosticFile("", false, safeErrorMessage(e));
                    Toast.makeText(MainActivity.this,
                            "Cannot read raw diagnostic file: " + safeErrorMessage(e),
                            Toast.LENGTH_LONG).show();
                });
            }
        }).start();
    }
    @Override public void onCopyText(String label, String text) {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard == null) {
            Toast.makeText(this, "Clipboard is unavailable.", Toast.LENGTH_SHORT).show();
            return;
        }
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text == null ? "" : text));
        Toast.makeText(this, label + " copied.", Toast.LENGTH_SHORT).show();
    }

    @Override public void onExportReports() { exportAllReports(); }
    @Override public void onExportLogs() { exportAllLogs(); }
    @Override public void onRunNativeTests() {
        new Thread(() -> {
            String result;
            Bitmap bitmap = null;
            try {
                String version = ScreenshotNativeBridge.nativeVersion();
                bitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
                java.io.File testImage = new java.io.File(getFilesDir(), "exiv2-test.png");
                try (java.io.FileOutputStream output = new java.io.FileOutputStream(testImage)) {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, output))
                        throw new IOException("PNG test image could not be encoded");
                }
                result = version + "\n\n" + ScreenshotNativeBridge.nativeTestXmp(testImage.getAbsolutePath());
            } catch (Throwable e) {
                result = "Native check failed: " + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
            } finally {
                if (bitmap != null) bitmap.recycle();
            }
            final String finalResult = result;
            mainHandler.post(() -> setCaptureMessage(finalResult));
        }).start();
    }
    private static String safeErrorMessage(Throwable error) {
        if (error == null) return "Unknown error";
        String message = error.getMessage();
        return message == null || message.trim().isEmpty()
                ? "No error message provided" : message;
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
        final IScreenshotUserService service = userServiceManager.getService();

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
                            (result.startsWith("EXPORT_SUCCESS_FALLBACK")
                                    ? operation + " saved using all-files access: "
                                    : operation + " saved: ") + path,
                            android.widget.Toast.LENGTH_LONG).show();

                    MediaScannerConnection.scanFile(
                            this,
                            new String[]{path},
                            new String[]{"text/plain"},
                            null);
                });

            } catch (Exception e) {
                boolean fallbackUsed = ReportStorage.wasLastOperationDirectFallback();
                logDiagnosticEvent(null,
                        allLogs ? "APP_LOG_EXPORT_FAILED" : "APP_REPORT_EXPORT_FAILED",
                        android.util.Log.getStackTraceString(e));
                mainHandler.post(() -> {
                    if (fallbackUsed) Toast.makeText(MainActivity.this,
                            "Attempted export using all-files access after Shizuku failed.",
                            Toast.LENGTH_LONG).show();
                    showExportError(operation, e);
                });
            }
        }).start();
    }

    private void showExportError(String operation, Exception e) {
        Toast.makeText(this, operation + " failed: "
                + e.getClass().getSimpleName() + ": " + safeErrorMessage(e),
                Toast.LENGTH_LONG).show();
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

    @Override
    protected void onDestroy() {

        mainHandler.removeCallbacksAndMessages(null);

        Shizuku.removeRequestPermissionResultListener(
                permissionResultListener
        );
        userServiceManager.removeListener(userServiceListener);

        super.onDestroy();
    }
}
