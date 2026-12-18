package com.aman.shizukutest;

import com.aman.shizukutest.IScreenshotAppBridge;

interface IScreenshotUserService {
    void destroy() = 16777114;

    String captureScreenshot(
            String directory,
            int compressionLevel,
            String captureId,
            long createdAtMillis,
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis,
            String categoryId,
            String categoryName,
            String categoryPath,
            IScreenshotAppBridge appBridge) = 3;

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

    String listDiagnosticEventsJson() = 12;

    long getDiagnosticEventsRawSize() = 13;

    byte[] readDiagnosticEventsRawChunk(long offset, int maxBytes) = 14;

    boolean isDiagnosticLoggingEnabled() = 15;

    boolean setDiagnosticLoggingEnabled(boolean enabled) = 16;

    String exportAllReports() = 6;

    String exportAllLogs() = 7;

    String writeSharedFile(
            String relativeDirectory,
            String displayName,
            in byte[] data) = 9;

    String deleteScreenshot(String screenshotPath, String expectedDirectory) = 17;

    byte[] readScreenshotThumbnail(String screenshotPath, String expectedDirectory) = 18;

    String updateCaptureNotificationPreview(
            String captureId,
            String status,
            long processingDurationMs,
            long generatedBytes,
            String detail) = 19;

    String recordDiagnosticEvent(
            String captureId,
            String event,
            String details) = 11;
}
