package com.aman.shizukutest;

interface IScreenshotUserService {
    void destroy() = 16777114;

    String takeScreenshot(String directory) = 1;

    String takeScreenshotRawRgba(
            String directory,
            int compressionLevel,
            String captureId,
            long createdAtMillis,
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis,
            String categoryId,
            String categoryName,
            String categoryPath) = 3;

    String renameScreenshot(
            String path,
            String captureTimestamp,
            String appLabel,
            String packageName,
            String activityName,
            String captureDateTime) = 2;

    String saveCaptureReport(
            String captureId,
            long createdAtMillis,
            String status,
            String screenshotPath,
            int compressionLevel,
            String reportText,
            String source,
            String categoryId,
            String categoryName,
            String categoryPath) = 4;

    String listCaptureReports() = 5;

    String listDiagnosticEvents() = 10;

    String exportAllReports() = 6;

    String exportAllLogs() = 7;

    String importLegacyHistory(
            String reportsJson,
            String diagnosticEvents) = 8;

    String writeSharedFile(
            String relativeDirectory,
            String displayName,
            in byte[] data) = 9;

    String recordDiagnosticEvent(
            String captureId,
            String event,
            String details) = 11;
}
