package com.aman.shizukutest;

import android.os.Environment;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

public final class ReportStorage {

    private static boolean listFallbackEventRecorded;
    private static boolean diagnosticFallbackEventRecorded;

    public static final String ROOT =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private ReportStorage() {
    }

    public static boolean hasDirectStorageAccess() {
        return android.os.Build.VERSION.SDK_INT >= 30
                && Environment.isExternalStorageManager();
    }

    private static CaptureReportStore directStore() throws Exception {
        if (!hasDirectStorageAccess()) {
            throw new IOException(
                    "All-files access has not been granted");
        }

        return new CaptureReportStore(new File(ROOT));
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

    public static synchronized JSONArray listReports(
            IScreenshotUserService remote) throws Exception {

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

        if (!listFallbackEventRecorded) {
            try {
                store.appendEvent(null, "REPORT_LIST_STORAGE_FALLBACK", shizukuFailure);
                listFallbackEventRecorded = true;
            } catch (Exception ignored) {
                // Listing remains available even if diagnostics cannot be appended.
            }
        }

        JSONArray array = new JSONArray();

        for (JSONObject report : store.listReports()) {
            array.put(report);
        }

        return array;
    }

    public static synchronized String listDiagnosticEvents(
            IScreenshotUserService remote) throws Exception {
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
        if (!diagnosticFallbackEventRecorded) {
            try {
                store.appendEvent(null, "DIAGNOSTIC_LIST_STORAGE_FALLBACK", remoteFailure);
                diagnosticFallbackEventRecorded = true;
            } catch (Exception ignored) {
                // The diagnostic viewer can still display the readable history.
            }
        }
        return store.buildRecentDiagnosticEventsLog(150);
    }

    public static synchronized String export(
            IScreenshotUserService remote,
            boolean allLogs) throws Exception {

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

        try {
            store.appendEvent(null, "REPORT_EXPORT_STORAGE_FALLBACK",
                    operation + ": " + shizukuFailure);
        } catch (Exception ignored) {
            // Continue with direct export if the diagnostic append itself fails.
        }

        String content;

        if (allLogs) {
            content =
                    "SCREENSHOT TEST — COMPLETE DIAGNOSTIC LOG\n"
                    + "Exported: " + System.currentTimeMillis() + "\n"
                    + "========================================\n\n"
                    + "DIAGNOSTIC EVENTS\n"
                    + "----------------------------------------\n"
                    + store.buildAllDiagnosticEventsLog()
                    + "\n\nDIAGNOSTIC EVENTS (RAW NDJSON)\n"
                    + "----------------------------------------\n"
                    + store.readAllDiagnosticEvents()
                    + "\n\nALL CAPTURE REPORTS\n"
                    + "========================================\n"
                    + store.buildAllReportsLog();
        } else {
            content = store.buildAllReportsJson();
        }

        String timestamp = new SimpleDateFormat(
                "yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date());

        String suffix = UUID.randomUUID().toString().substring(0, 8);

        String filename = (allLogs ? "All_Logs_" : "All_Reports_")
                + timestamp + "_" + suffix + (allLogs ? ".log" : ".json");

        File output = store.exportTextFile(filename, content);

        return "EXPORT_SUCCESS_FALLBACK\nPATH="
                + output.getAbsolutePath()
                + "\nReason: " + shizukuFailure;
    }
}
