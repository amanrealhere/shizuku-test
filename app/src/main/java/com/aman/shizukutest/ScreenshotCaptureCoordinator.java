package com.aman.shizukutest;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Sole app-process entry point for screenshot requests and report orchestration. */
public final class ScreenshotCaptureCoordinator {
    private static final String TAG = "ScreenshotCoordinator";
    private static volatile ScreenshotCaptureCoordinator instance;

    public interface Listener { void onCaptureCompleted(Outcome outcome); }

    public static final class Request {
        public final String source;
        public final int timerDurationSeconds;
        public final long timerElapsedMillis;
        public final CaptureCategoryStore.Category category;
        public final int compressionLevel;
        public final long requestedAtNanos;

        public Request(String source, int timerDurationSeconds, long timerElapsedMillis,
                       CaptureCategoryStore.Category category, int compressionLevel, long requestedAtNanos) {
            this.source = source == null || source.trim().isEmpty() ? "Unknown" : source;
            this.timerDurationSeconds = Math.max(0, timerDurationSeconds);
            this.timerElapsedMillis = Math.max(0L, timerElapsedMillis);
            this.category = category;
            this.compressionLevel = Math.max(0, Math.min(9, compressionLevel));
            this.requestedAtNanos = requestedAtNanos > 0L ? requestedAtNanos : SystemClock.elapsedRealtimeNanos();
        }
        public String getCategoryId() { return category == null ? "" : category.id; }
        public String getCategoryName() { return category == null ? "Default" : category.name; }
        public String getCategoryPath() { return category == null ? CaptureCategoryStore.DEFAULT_DIRECTORY : category.path; }
    }

    public static final class Outcome {
        public final String captureId;
        public final long createdAtMillis;
        public final String source;
        public final String status;
        public final String screenshotPath;
        public final String categoryId;
        public final String categoryName;
        public final String categoryPath;
        public final int compressionLevel;
        public final String resultText;
        public final String reportText;
        public final String reportSaveResult;
        public final long totalDurationNanos;
        public final long serviceCallDurationNanos;

        private Outcome(String captureId, long createdAtMillis, Request request, String status,
                        String screenshotPath, String resultText, String reportText,
                        String reportSaveResult, long totalDurationNanos, long serviceCallDurationNanos) {
            this.captureId = captureId;
            this.createdAtMillis = createdAtMillis;
            this.source = request.source;
            this.status = status;
            this.screenshotPath = screenshotPath;
            this.categoryId = request.getCategoryId();
            this.categoryName = request.getCategoryName();
            this.categoryPath = request.getCategoryPath();
            this.compressionLevel = request.compressionLevel;
            this.resultText = resultText;
            this.reportText = reportText;
            this.reportSaveResult = reportSaveResult;
            this.totalDurationNanos = totalDurationNanos;
            this.serviceCallDurationNanos = serviceCallDurationNanos;
        }
        public boolean isSuccess() { return "SUCCESS".equals(status) && screenshotPath != null && !screenshotPath.isEmpty(); }
        public boolean isReportSaved() { return reportSaveResult != null && reportSaveResult.startsWith("REPORT_SAVE_SUCCESS"); }
    }

    private final Context appContext;
    private final ScreenshotUserServiceManager userServiceManager;
    private final ExecutorService captureExecutor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private ScreenshotCaptureCoordinator(Context context) {
        appContext = context.getApplicationContext();
        userServiceManager = ScreenshotUserServiceManager.get(appContext);
    }

    public static ScreenshotCaptureCoordinator get(Context context) {
        ScreenshotCaptureCoordinator current = instance;
        if (current == null) synchronized (ScreenshotCaptureCoordinator.class) {
            current = instance;
            if (current == null) instance = current = new ScreenshotCaptureCoordinator(context);
        }
        return current;
    }

    public void capture(Request request, Listener listener) {
        if (request == null) throw new IllegalArgumentException("Capture request is required.");
        captureExecutor.execute(() -> {
            Outcome outcome = execute(request);
            mainHandler.post(() -> { if (listener != null) listener.onCaptureCompleted(outcome); });
        });
    }

    private Outcome execute(Request request) {
        String captureId = UUID.randomUUID().toString();
        long createdAtMillis = System.currentTimeMillis();
        long startNanos = request.requestedAtNanos;
        long serviceCallDurationNanos = -1L;
        String resultText;
        String screenshotPath = null;
        String status = "FAILED";

        userServiceManager.recordDiagnosticEvent(captureId, "CAPTURE_COORDINATOR_STARTED",
                "source=" + request.source + "; categoryId=" + request.getCategoryId()
                        + "; categoryName=" + request.getCategoryName()
                        + "; categoryPath=" + request.getCategoryPath()
                        + "; compressionLevel=" + request.compressionLevel);

        IScreenshotUserService remote = userServiceManager.getService();
        if (remote == null) {
            userServiceManager.ensureConnected();
            ScreenshotUserServiceManager.ConnectionSnapshot connection = userServiceManager.getSnapshot();
            resultText = "USER_SERVICE_NOT_CONNECTED\n" + connection.getState()
                    + ": " + connection.getMessage()
                    + (connection.getError().isEmpty() ? "" : "\n" + connection.getError());
        } else {
            long callStart = SystemClock.elapsedRealtimeNanos();
            try {
                resultText = remote.captureScreenshot(
                        request.getCategoryPath(), request.compressionLevel, captureId, createdAtMillis,
                        request.source, request.timerDurationSeconds, request.timerElapsedMillis,
                        request.getCategoryId(), request.getCategoryName(), request.getCategoryPath(),
                        userServiceManager.getAppBridge());
                if (resultText == null) throw new IllegalStateException("Screenshot UserService returned null.");
                serviceCallDurationNanos = SystemClock.elapsedRealtimeNanos() - callStart;
                if (resultText.startsWith("SUCCESS\n")) {
                    screenshotPath = reportValue(resultText, "CAPTURE_PATH");
                    if (screenshotPath != null && !screenshotPath.isEmpty()) status = "SUCCESS";
                    else {
                        resultText += "\nFinalization warning: the final screenshot path was not returned.";
                        status = "FAILED";
                    }
                } else {
                    status = resultText.startsWith("RAW_CAPTURE_INTERRUPTED") ? "INTERRUPTED" : "FAILED";
                }
            } catch (Exception error) {
                serviceCallDurationNanos = SystemClock.elapsedRealtimeNanos() - callStart;
                status = "FAILED";
                resultText = "SCREENSHOT_CAPTURE_EXCEPTION\n" + error.getClass().getSimpleName()
                        + ": " + safeMessage(error);
                Log.e(TAG, "Unified screenshot request failed: " + captureId, error);
                userServiceManager.recordDiagnosticEvent(captureId, "CAPTURE_COORDINATOR_EXCEPTION",
                        Log.getStackTraceString(error));
                userServiceManager.handleRemoteFailure(remote, error);
                userServiceManager.ensureConnected();
            }
        }

        long totalDurationNanos = Math.max(0L, SystemClock.elapsedRealtimeNanos() - startNanos);
        String report = buildReport(request, captureId, createdAtMillis, status, screenshotPath,
                resultText, totalDurationNanos, serviceCallDurationNanos);
        String saveResult;
        try {
            saveResult = ReportStorage.saveReport(remote, captureId, createdAtMillis, status,
                    screenshotPath, request.compressionLevel, report, request.source,
                    request.getCategoryId(), request.getCategoryName(), request.getCategoryPath());
        } catch (Exception error) {
            saveResult = "REPORT_SAVE_FAILED\n" + error.getClass().getSimpleName() + ": " + safeMessage(error);
            Log.e(TAG, "Could not persist unified capture report " + captureId, error);
        }
        if (saveResult == null || !saveResult.startsWith("REPORT_SAVE_SUCCESS")) {
            Log.w(TAG, "Capture report persistence failed for " + captureId + ": " + saveResult);
        }
        userServiceManager.recordDiagnosticEvent(captureId, "CAPTURE_COORDINATOR_COMPLETED",
                "status=" + status + "; screenshotPath=" + screenshotPath
                        + "; durationMs=" + formatMillis(totalDurationNanos)
                        + "; reportSaveResult=" + saveResult);
        appContext.sendBroadcast(new Intent(FloatingOverlayService.ACTION_REPORT_UPDATED)
                .setPackage(appContext.getPackageName()));
        return new Outcome(captureId, createdAtMillis, request, status, screenshotPath,
                resultText, report, saveResult, totalDurationNanos, serviceCallDurationNanos);
    }

    private static String buildReport(Request request, String captureId, long createdAtMillis,
                                      String status, String screenshotPath, String resultText,
                                      long totalDurationNanos, long serviceCallDurationNanos) {
        return "===== SCREENSHOT CAPTURE REPORT =====\n"
                + "Capture ID: " + captureId + "\n"
                + "Created: " + createdAtMillis + "\n"
                + "Source: " + request.source + "\n"
                + "Category ID: " + request.getCategoryId() + "\n"
                + "Category: " + request.getCategoryName() + "\n"
                + "Destination: " + request.getCategoryPath() + "\n"
                + ("Assistant Timer".equals(request.source)
                    ? "Timer triggered: true\nConfigured timer duration: " + request.timerDurationSeconds
                        + " seconds\nTimer elapsed before capture: " + request.timerElapsedMillis + " ms\n"
                    : "Timer triggered: false\n")
                + "Status: " + status + "\n"
                + "Screenshot: " + (screenshotPath == null ? "unavailable" : screenshotPath) + "\n"
                + "Compression level: " + request.compressionLevel + "\n"
                + "Capture request to result: " + formatMillis(totalDurationNanos) + " ms\n"
                + "UserService IPC duration: " + formatMillis(serviceCallDurationNanos) + " ms\n\n"
                + "USER SERVICE RESULT\n" + resultText + "\n====================================";
    }

    private static String reportValue(String report, String key) {
        if (report == null || key == null) return null;
        String prefix = key + "=";
        for (String line : report.split("\\n")) {
            if (line.startsWith(prefix)) return line.substring(prefix.length()).trim();
        }
        return null;
    }

    private static String formatMillis(long nanos) {
        return nanos < 0L ? "unavailable" : String.format(Locale.US, "%.3f", nanos / 1_000_000.0);
    }

    private static String safeMessage(Throwable error) {
        String message = error == null ? null : error.getMessage();
        return message == null || message.trim().isEmpty()
                ? (error == null ? "Unknown error" : error.getClass().getSimpleName()) : message;
    }
}
