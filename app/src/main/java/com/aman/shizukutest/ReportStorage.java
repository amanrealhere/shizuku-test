package com.aman.shizukutest;

import android.os.Environment;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.nio.charset.StandardCharsets;

public final class ReportStorage {

    // Per-thread because different background operations can read/write at once.
    private static final ThreadLocal<Boolean> LAST_OPERATION_USED_DIRECT_FALLBACK =
            ThreadLocal.withInitial(() -> false);

    public static boolean wasLastOperationDirectFallback() {
        return LAST_OPERATION_USED_DIRECT_FALLBACK.get();
    }

    private static void appendFallbackMarker(
            CaptureReportStore store, String operation, String shizukuFailure)
            throws Exception {
        JSONObject details = new JSONObject();
        details.put("operation", operation);
        details.put("storageBackend", "APP_MANAGE_EXTERNAL_STORAGE");
        details.put("shizukuFailure", shizukuFailure == null ? "Unknown" : shizukuFailure);
        store.appendEvent(null, "APP_STORAGE_FALLBACK_USED", details.toString());
    }

    public static final String ROOT =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private ReportStorage() {
    }

    public static boolean hasDirectStorageAccess() {
        return android.os.Build.VERSION.SDK_INT >= 30
                && Environment.isExternalStorageManager();
    }

    // This app-process store is a fallback only. Normal report persistence,
    // listing, diagnostics, and exports are handled by the Shizuku UserService.
    // All-files access is required only when one of these fallback paths is used.
    private static CaptureReportStore directStore() throws Exception {
        if (!hasDirectStorageAccess()) {
            throw new IOException(
                    "All-files access has not been granted");
        }

        return new CaptureReportStore(new File(ROOT));
    }

    /**
     * Read the shared diagnostic logging switch through Shizuku first.
     * The direct store is permitted only by the existing All files access gate.
     */
    public static synchronized boolean isDiagnosticLoggingEnabled(
            IScreenshotUserService remote) throws Exception {
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        if (remote != null) {
            try {
                return remote.isDiagnosticLoggingEnabled();
            } catch (Exception ignored) {
                // Fall through to the explicitly permitted all-files fallback.
            }
        }
        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);
        return store.isDiagnosticLoggingEnabled();
    }

    /**
     * Change the shared diagnostic logging switch through Shizuku first.
     * The store itself writes the final pause/resume transition event.
     */
    public static synchronized boolean setDiagnosticLoggingEnabled(
            IScreenshotUserService remote, boolean enabled) throws Exception {
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        if (remote != null) {
            try {
                return remote.setDiagnosticLoggingEnabled(enabled);
            } catch (Exception ignored) {
                // Fall through to the explicitly permitted all-files fallback.
            }
        }
        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);
        return store.setDiagnosticLoggingEnabled(enabled);
    }

    /**
     * Persist a diagnostic event through Shizuku first, then through the
     * app's MANAGE_EXTERNAL_STORAGE access. No SAF or MediaStore path exists.
     *
     * A fallback result is explicit so the caller can notify the user.
     */
    public static synchronized String recordDiagnosticEvent(
            IScreenshotUserService remote,
            String captureId,
            String event,
            String details) throws Exception {
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String shizukuFailure;
        if (remote != null) {
            try {
                String result = remote.recordDiagnosticEvent(captureId, event, details);
                if (result != null && result.startsWith("EVENT_LOG_SUCCESS")) { LAST_OPERATION_USED_DIRECT_FALLBACK.set(false); return result; }
                shizukuFailure = result == null ? "Shizuku returned null" : result;
            } catch (Exception e) {
                shizukuFailure = e.getClass().getSimpleName() + ": " + e.getMessage();
            }
        } else {
            shizukuFailure = "Shizuku UserService unavailable";
        }

        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);
        if (!store.isDiagnosticLoggingEnabled()) return "EVENT_LOG_SUCCESS_DISABLED";
        JSONObject fallback = new JSONObject();
        fallback.put("operation", "recordDiagnosticEvent");
        fallback.put("requestedEvent", event == null ? "UNKNOWN_EVENT" : event);
        fallback.put("storageBackend", "APP_MANAGE_EXTERNAL_STORAGE");
        fallback.put("shizukuFailure", shizukuFailure);
        try {
            store.appendEvent(captureId, "APP_STORAGE_FALLBACK_USED", fallback.toString());
        } catch (Exception ignored) {
            // Still attempt the requested event; its details also identify the fallback backend.
        }

        JSONObject enriched = new JSONObject();
        enriched.put("storageBackend", "APP_MANAGE_EXTERNAL_STORAGE");
        enriched.put("shizukuFailure", shizukuFailure);
        enriched.put("originalDetails", details == null ? "" : details);
        store.appendEvent(captureId, event, enriched.toString());
        return "EVENT_LOG_SUCCESS_FALLBACK\n" + shizukuFailure;
    }

    /** Read parsed event data from Shizuku, with an all-files-access fallback. */
    public static synchronized String listDiagnosticEventsJson(
            IScreenshotUserService remote) throws Exception {
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String shizukuFailure;
        if (remote != null) {
            try {
                String result = remote.listDiagnosticEventsJson();
                if (result != null && result.trim().startsWith("{")) {
                    JSONObject envelope = new JSONObject(result);
                    if ("screenshot-diagnostic-events".equals(envelope.optString("format"))
                            && envelope.optString("error").isEmpty()) {
                        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
                        return result;
                    }
                    shizukuFailure = envelope.optString("error",
                            "Shizuku returned an invalid diagnostic response");
                } else {
                    shizukuFailure = result == null ? "Shizuku returned null" : result;
                }
            } catch (Exception e) {
                shizukuFailure = e.getClass().getSimpleName() + ": " + e.getMessage();
            }
        } else {
            shizukuFailure = "Shizuku UserService unavailable";
        }
        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);
        try {
            appendFallbackMarker(store, "listDiagnosticEventsJson", shizukuFailure);
            store.appendEvent(null, "APP_DIAGNOSTIC_READ_FALLBACK",
                    "storageBackend=APP_MANAGE_EXTERNAL_STORAGE; shizukuFailure=" + shizukuFailure);
        } catch (Exception ignored) {
            // Reading remains useful even if the fallback marker cannot be appended.
        }
        return store.buildRecentDiagnosticEventsJson(150);
    }

    /** Return the exact active NDJSON file contents, without JSON reformatting. */
    public static synchronized String readDiagnosticEventsRaw(
            IScreenshotUserService remote) throws Exception {
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String shizukuFailure;
        if (remote != null) {
            try {
                long size = remote.getDiagnosticEventsRawSize();
                if (size < 0L) {
                    throw new IOException("Shizuku could not determine the diagnostic file size");
                }
                if (size > Integer.MAX_VALUE) {
                    throw new IOException("Diagnostic file is too large to display in one app-process text buffer");
                }
                ByteArrayOutputStream bytes = new ByteArrayOutputStream((int) size);
                long offset = 0L;
                final int chunkSize = 48 * 1024;
                while (offset < size) {
                    int requested = (int) Math.min((long) chunkSize, size - offset);
                    byte[] chunk = remote.readDiagnosticEventsRawChunk(offset, requested);
                    if (chunk == null || chunk.length == 0 || chunk.length > requested) {
                        throw new IOException("Incomplete raw diagnostic chunk at byte " + offset);
                    }
                    bytes.write(chunk);
                    offset += chunk.length;
                }
                LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
                return new String(bytes.toByteArray(), StandardCharsets.UTF_8);
            } catch (Exception e) {
                shizukuFailure = e.getClass().getSimpleName() + ": " + e.getMessage();
            }
        } else {
            shizukuFailure = "Shizuku UserService unavailable";
        }
        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);
        try {
            appendFallbackMarker(store, "readDiagnosticEventsRaw", shizukuFailure);
            store.appendEvent(null, "APP_DIAGNOSTIC_RAW_READ_FALLBACK",
                    "storageBackend=APP_MANAGE_EXTERNAL_STORAGE; shizukuFailure=" + shizukuFailure);
        } catch (Exception ignored) {
            // The raw read can still succeed when the file is readable but not writable.
        }
        return store.readDiagnosticEventsRaw();
    }

    public static synchronized String saveReport(
            IScreenshotUserService remote,
            String captureId,
            long createdAtMillis,
            String status,
            String screenshotPath,
            int compressionLevel,
            String reportText,
            String source) throws Exception {
        return saveReport(remote, captureId, createdAtMillis, status, screenshotPath,
                compressionLevel, reportText, source, "", "", "");
    }

    public static synchronized String saveReport(
            IScreenshotUserService remote,
            String captureId,
            long createdAtMillis,
            String status,
            String screenshotPath,
            int compressionLevel,
            String reportText,
            String source,
            String categoryId,
            String categoryName,
            String categoryPath) throws Exception {

        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String shizukuFailure = null;

        if (remote != null) {
            try {
                String result = remote.saveCaptureReport(
                        captureId,
                        createdAtMillis,
                        status,
                        screenshotPath,
                        compressionLevel,
                        reportText,
                        source,
                        categoryId,
                        categoryName,
                        categoryPath);

                if (result != null
                        && result.startsWith("REPORT_SAVE_SUCCESS")) {
                    return result;
                }

                shizukuFailure = result == null
                        ? "Shizuku returned null"
                        : result;

            } catch (Exception e) {
                shizukuFailure = e.getClass().getSimpleName()
                        + ": " + e.getMessage();
            }
        } else {
            shizukuFailure = "Shizuku UserService unavailable";
        }

        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);

        try { appendFallbackMarker(store, "saveCaptureReport", shizukuFailure); }
        catch (Exception ignored) { /* Preserve the report write attempt. */ }

        JSONObject existing = store.getReport(captureId);

        if (existing == null) {
            store.saveReport(
                    captureId,
                    createdAtMillis,
                    status,
                    screenshotPath,
                    compressionLevel,
                    reportText,
                    source,
                    categoryId,
                    categoryName,
                    categoryPath);
        }

        String sourceName = source == null ? "unknown" : source;
        String fallbackReason;

        int reasonSeparator = sourceName.indexOf(':');

        if (remote != null) {
            fallbackReason = "SHIZUKU_REPORT_SAVE_FAILED";
        } else if (reasonSeparator >= 0) {
            fallbackReason = sourceName.substring(reasonSeparator + 1);
            sourceName = sourceName.substring(0, reasonSeparator);
        } else {
            fallbackReason = "SHIZUKU_UNAVAILABLE";
        }

        JSONObject details = new JSONObject();
        details.put("source", sourceName);
        details.put("reason", fallbackReason);
        details.put("shizukuResult", shizukuFailure);
        details.put("existingReport", existing != null);

        try {
            store.appendEvent(captureId, "REPORT_STORAGE_FALLBACK", details.toString());
        } catch (Exception ignored) {
            // Report persistence has succeeded; fallback diagnostics are best-effort.
        }

        return "REPORT_SAVE_SUCCESS_FALLBACK\n"
                + "Reason: " + shizukuFailure
                + "\nExisting report preserved: " + (existing != null);
    }

    /**
     * Persist the result of the asynchronous notification thumbnail operation.
     * The pending capture journal is updated if the final report is still being
     * written by the app process.
     */
    public static synchronized String updateCaptureNotificationPreview(
            IScreenshotUserService remote, String captureId, String status,
            long processingDurationMs, long generatedBytes, String detail)
            throws Exception {
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String shizukuFailure = null;
        if (remote != null) {
            try {
                String result = remote.updateCaptureNotificationPreview(
                        captureId, status, processingDurationMs, generatedBytes, detail);
                if (result != null && result.startsWith("PREVIEW_REPORT_UPDATE_SUCCESS")) {
                    return result;
                }
                shizukuFailure = result == null ? "Shizuku returned null" : result;
            } catch (Exception e) {
                shizukuFailure = e.getClass().getSimpleName() + ": " + e.getMessage();
            }
        } else {
            shizukuFailure = "Shizuku UserService unavailable";
        }

        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);
        try {
            appendFallbackMarker(store, "updateCaptureNotificationPreview", shizukuFailure);
        } catch (Exception ignored) {
            // Preview report persistence remains the primary operation.
        }
        store.updateNotificationPreview(
                captureId, status, processingDurationMs, generatedBytes,
                (detail == null ? "" : detail)
                        + (detail == null || detail.isEmpty() ? "" : "; ")
                        + "Shizuku update fallback: " + shizukuFailure);
        return "PREVIEW_REPORT_UPDATE_SUCCESS_FALLBACK\n" + shizukuFailure;
    }

    public static synchronized JSONArray listReports(
            IScreenshotUserService remote) throws Exception {

        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String shizukuFailure = null;

        if (remote != null) {
            try {
                String result = remote.listCaptureReports();

                if (result != null && result.trim().startsWith("[")) {
                    return new JSONArray(result);
                }

                shizukuFailure = result == null
                        ? "Shizuku returned null"
                        : result;

            } catch (Exception e) {
                shizukuFailure = e.getClass().getSimpleName()
                        + ": " + e.getMessage();
            }
        } else {
            shizukuFailure = "Shizuku UserService unavailable";
        }

        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);

        try {
            appendFallbackMarker(store, "listCaptureReports", shizukuFailure);
            store.appendEvent(null, "REPORT_LIST_STORAGE_FALLBACK", shizukuFailure);
        } catch (Exception ignored) {
            // Listing remains available even if diagnostics cannot be appended.
        }

        JSONArray array = new JSONArray();

        for (JSONObject report : store.listReports()) {
            array.put(report);
        }

        return array;
    }

    public static synchronized String listDiagnosticEvents(
            IScreenshotUserService remote) throws Exception {
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String remoteFailure = null;
        if (remote != null) {
            try {
                String result = remote.listDiagnosticEvents();
                if (result != null && !result.startsWith("DIAGNOSTIC_LIST_FAILED")) {
                    return result;
                }
                remoteFailure = result == null ? "Shizuku returned null" : result;
            } catch (Exception e) {
                remoteFailure = e.getClass().getSimpleName() + ": " + e.getMessage();
            }
        } else {
            remoteFailure = "Shizuku UserService unavailable";
        }

        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);
        try {
            appendFallbackMarker(store, "listDiagnosticEvents", remoteFailure);
            store.appendEvent(null, "DIAGNOSTIC_LIST_STORAGE_FALLBACK", remoteFailure);
        } catch (Exception ignored) {
            // The diagnostic viewer can still display the readable history.
        }
        return store.buildRecentDiagnosticEventsLog(150);
    }

    public static synchronized String export(
            IScreenshotUserService remote,
            boolean allLogs) throws Exception {

        LAST_OPERATION_USED_DIRECT_FALLBACK.set(false);
        String operation = allLogs
                ? "Export All Logs" : "Export All Reports";

        String shizukuFailure = null;

        if (remote != null) {
            try {
                String result = allLogs
                        ? remote.exportAllLogs()
                        : remote.exportAllReports();

                if (result != null && result.startsWith("EXPORT_SUCCESS")) {
                    return result;
                }

                shizukuFailure = result == null
                        ? "Shizuku returned null"
                        : result;

            } catch (Exception e) {
                shizukuFailure = e.getClass().getSimpleName()
                        + ": " + e.getMessage();
            }
        } else {
            shizukuFailure = "Shizuku UserService unavailable";
        }

        CaptureReportStore store = directStore();
        LAST_OPERATION_USED_DIRECT_FALLBACK.set(true);

        try {
            appendFallbackMarker(store, allLogs ? "exportAllLogs" : "exportAllReports", shizukuFailure);
            store.appendEvent(null, "REPORT_EXPORT_STORAGE_FALLBACK",
                    operation + ": " + shizukuFailure);
        } catch (Exception ignored) {
            // Continue with direct export if the diagnostic append itself fails.
        }

        String content;

        if (allLogs) {
            content = store.buildAllLogsJson();
        } else {
            content = store.buildAllReportsJson();
        }

        String timestamp = new SimpleDateFormat(
                "yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date());

        String suffix = UUID.randomUUID().toString().substring(0, 8);

        String filename = (allLogs ? "All_Logs_" : "All_Reports_")
                + timestamp + "_" + suffix + ".json";

        File output = store.exportTextFile(filename, content);

        return "EXPORT_SUCCESS_FALLBACK\nPATH="
                + output.getAbsolutePath()
                + "\nReason: " + shizukuFailure;
    }
}
