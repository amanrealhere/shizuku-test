package com.aman.shizukutest;

import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

import org.json.JSONObject;

/** Owns the complete screenshot pipeline inside the Shizuku UserService process. */
public final class ScreenshotCaptureEngine {
    interface ReportStoreProvider {
        CaptureReportStore get() throws Exception;
    }

    private final ReportStoreProvider reportStoreProvider;

    ScreenshotCaptureEngine(ReportStoreProvider reportStoreProvider) {
        this.reportStoreProvider = reportStoreProvider;
    }

    private CaptureReportStore getReportStore() throws Exception {
        return reportStoreProvider.get();
    }

    private void appendDiagnosticEventQuietly(String captureId, String event, String details) {
        try {
            getReportStore().appendEvent(captureId, event, details);
        } catch (Throwable ignored) {
            // A diagnostic write must never prevent an otherwise valid capture.
        }
    }

    private static String safeErrorMessage(Throwable error) {
        if (error == null) return "Unknown error";
        String message = error.getMessage();
        return message == null || message.trim().isEmpty()
                ? "No error message provided" : message;
    }

public synchronized String capture(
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
            IScreenshotAppBridge appBridge) throws RemoteException {

        long serviceCallStartNanos = SystemClock.elapsedRealtimeNanos();
        Process process = null;
        File stderrFile = null;
        File pngFile = null;

        long captureStart = 0;
        long captureEnd = 0;
        long encodeStart = 0;
        long encodeEnd = 0;
        long rawBytes = 0;
        long frameWidth = 0;
        long frameHeight = 0;
        long frameFormat = 0;

        final String nl = System.lineSeparator();
        String journalWarning = null;

        try {
            if (compressionLevel < 0 || compressionLevel > 9) {
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_INVALID_COMPRESSION", "compressionLevel=" + compressionLevel);
                return "RAW_RGBA_PNG_FAILED" + nl
                        + "Invalid compression level";
            }

            /*
             * Journal the attempt under the Shizuku shell identity.
             * A failure to journal must not prevent an otherwise valid
             * screenshot from being captured.
             */
            try {
                CaptureReportStore store = getReportStore();

                store.beginCapture(
                        captureId,
                        createdAtMillis,
                        compressionLevel,
                        source,
                        timerDurationSeconds,
                        timerElapsedMillis,
                        categoryId,
                        categoryName,
                        categoryPath);

                store.appendEvent(captureId, "CAPTURE_STARTED",
                        "Capture attempt started");

            } catch (Exception journalException) {
                journalWarning =
                        journalException.getClass().getSimpleName()
                                + ": " + safeErrorMessage(journalException);
            }

            if (directory == null || !directory.startsWith("/")
                    || directory.contains("/../") || directory.endsWith("/..")) {
                throw new IOException("Screenshot destination must be a valid absolute path");
            }
            File destinationDirectory = new File(directory).getCanonicalFile();
            if (!destinationDirectory.isDirectory() && !destinationDirectory.mkdirs()
                    && !destinationDirectory.isDirectory()) {
                throw new IOException("Could not create screenshot destination: "
                        + destinationDirectory.getAbsolutePath());
            }
            directory = destinationDirectory.getAbsolutePath();
            Process mkdir = new ProcessBuilder(
                    "mkdir", "-p", directory).start();
            int mkdirExit = mkdir.waitFor();

            if (mkdirExit != 0) {
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_DIRECTORY_FAILED", "mkdir exit code=" + mkdirExit);
                return "RAW_RGBA_PNG_FAILED" + nl
                        + "mkdir failed: " + mkdirExit;
            }
            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_DIRECTORY_READY", "Screenshot directory is ready");

            String[] foreground = getTopResumedActivity();
            String packageName = foreground[0];
            String activityName = foreground[1];
            String appLabel = resolveApplicationLabel(appBridge, packageName, captureId);
            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_FOREGROUND_RESOLVED",
                    "packageName=" + packageName + "; activityName=" + activityName
                            + "; appLabel=" + appLabel);

            // Reserve a temporary output path before capture. The final filename is
            // assigned from the timestamp taken immediately before screencap starts.
            pngFile = new File(directory,
                    "Screenshot_capture_" + UUID.randomUUID() + ".png");
            if (!pngFile.createNewFile()) {
                throw new IOException("Could not reserve a temporary screenshot file");
            }
            stderrFile = new File(pngFile.getAbsolutePath() + ".screencap.stderr.tmp");

            captureStart = SystemClock.elapsedRealtimeNanos();
            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_SCREENCAP_STARTED", "Started Android screencap process");

            // Android's screencap stream has no embedded wall-clock timestamp.
            // Sample wall time at the capture request boundary and reuse this exact
            // value for the final filename and the XMP CaptureDateTime property.
            Date captureDate = new Date(System.currentTimeMillis());
            String timestamp = new SimpleDateFormat(
                    "yyyyMMdd_HHmmss_SSS", Locale.US).format(captureDate);
            String captureDateTime = new SimpleDateFormat(
                    "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US)
                    .format(captureDate);

            process = new ProcessBuilder("screencap")
                    .redirectError(stderrFile)
                    .start();

            ByteBuffer rawBuffer = null;
            String captureError = null;

            try (InputStream input = new java.io.BufferedInputStream(
                    process.getInputStream())) {

                // Read the complete 16-byte screencap header.
                byte[] header = new byte[16];
                int headerOffset = 0;

                while (headerOffset < header.length) {
                    int count = input.read(
                            header, headerOffset, header.length - headerOffset);

                    if (count < 0) {
                        throw new java.io.IOException(
                                "Incomplete screencap header: "
                                + headerOffset + "/16 bytes");
                    }

                    if (count == 0) continue;
                    headerOffset += count;
                }

                ByteBuffer headerView = ByteBuffer.wrap(header)
                        .order(ByteOrder.LITTLE_ENDIAN);

                long width = headerView.getInt() & 0xffffffffL;
                long height = headerView.getInt() & 0xffffffffL;
                long format = headerView.getInt() & 0xffffffffL;
                frameWidth = width;
                frameHeight = height;
                frameFormat = format;

                if (width == 0 || height == 0
                        || width > 32768 || height > 32768
                        || format != 1) {
                    throw new java.io.IOException(
                            "Invalid screencap header: width=" + width
                            + " height=" + height + " format=" + format);
                }

                long payloadSize = width * height * 4L;
                long totalSize = 16L + payloadSize;
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_SCREENCAP_HEADER_READ",
                        "width=" + width + "; height=" + height + "; pixelFormat=" + format
                                + "; pixels=" + (width * height)
                                + "; payloadBytes=" + payloadSize
                                + "; totalRawBytes=" + totalSize
                                + "; megapixels=" + String.format(Locale.US, "%.3f",
                                (width * height) / 1_000_000.0));

                if (totalSize > Integer.MAX_VALUE) {
                    throw new java.io.IOException(
                            "RGBA frame too large for direct ByteBuffer: "
                            + totalSize + " bytes");
                }

                // Allocate one direct buffer for header plus RGBA pixels.
                rawBuffer = ByteBuffer.allocateDirect((int) totalSize);
                rawBuffer.put(header);

                byte[] chunk = new byte[65536];
                long remaining = payloadSize;

                while (remaining > 0) {
                    int requested = (int) Math.min(
                            chunk.length, remaining);

                    int count = input.read(chunk, 0, requested);

                    if (count < 0) {
                        throw new java.io.IOException(
                                "Incomplete RGBA payload: "
                                + (payloadSize - remaining)
                                + "/" + payloadSize + " bytes");
                    }

                    if (count == 0) continue;

                    rawBuffer.put(chunk, 0, count);
                    remaining -= count;
                }

                // Reject unexpected trailing bytes.
                if (input.read() != -1) {
                    throw new java.io.IOException(
                            "Unexpected bytes after RGBA payload");
                }

                rawBytes = totalSize;
                rawBuffer.flip();

            } catch (java.io.IOException e) {
                captureError = safeErrorMessage(e);

                // Do not wait on a process whose output is no longer drained.
                if (process.isAlive()) {
                    process.destroyForcibly();
                }
            }

            int captureExit = process.waitFor();
            captureEnd = SystemClock.elapsedRealtimeNanos();

            String errorText = "";

            if (stderrFile.isFile()) {
                byte[] errorBytes = new byte[
                        (int) Math.min(stderrFile.length(), 8192)];

                try (FileInputStream errorInput =
                             new FileInputStream(stderrFile)) {
                    int errorLength = errorInput.read(errorBytes);

                    if (errorLength > 0) {
                        errorText = new String(
                                errorBytes, 0, errorLength,
                                StandardCharsets.UTF_8).trim();
                    }
                } catch (Exception ignored) {
                    errorText = "Could not read screencap error output";
                }
            }

            stderrFile.delete();

            if (captureError != null) {
                if (pngFile != null) pngFile.delete();
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_SCREENCAP_FAILED", captureError
                                + "; exitCode=" + captureExit
                                + "; durationMs=" + ((captureEnd - captureStart) / 1_000_000.0));
                return "RAW_CAPTURE_FAILED" + nl
                        + captureError
                        + nl + "Raw capture duration: "
                        + ((captureEnd - captureStart) / 1_000_000.0)
                        + " ms";
            }

            if (captureExit != 0) {
                if (pngFile != null) pngFile.delete();
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_SCREENCAP_FAILED", "exitCode=" + captureExit
                                + "; stderr=" + errorText);
                return "RAW_CAPTURE_FAILED" + nl
                        + "screencap exit code: " + captureExit
                        + (errorText.isEmpty()
                        ? "" : nl + "screencap stderr: " + errorText)
                        + nl + "Raw capture duration: "
                        + ((captureEnd - captureStart) / 1_000_000.0)
                        + " ms";
            }

            if (rawBuffer == null) {
                if (pngFile != null) pngFile.delete();
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_RAW_BUFFER_MISSING", "RGBA buffer was not created");
                return "RAW_CAPTURE_FAILED" + nl
                        + "RGBA buffer was not created";
            }

            encodeStart = SystemClock.elapsedRealtimeNanos();
            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_PNG_ENCODING_STARTED", "PNG encoding started");

            String encodeResult =
                    ScreenshotNativeBridge.nativeEncodeRawRgbaBufferToPng(
                            rawBuffer,
                            pngFile.getAbsolutePath(),
                            compressionLevel);

            encodeEnd = SystemClock.elapsedRealtimeNanos();

            boolean encoderSucceeded = encodeResult != null
                    && encodeResult.startsWith("PNG_ENCODE_SUCCESS:");
            boolean pngOutputValid = pngFile.isFile() && pngFile.length() > 8L;
            if (encoderSucceeded && !pngOutputValid) {
                encodeResult = "PNG_OUTPUT_INVALID: encoder reported success but the PNG file is missing or too small";
            }
            if (!encoderSucceeded || !pngOutputValid) {
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_PNG_ENCODING_FAILED", "durationMs="
                                + ((encodeEnd - encodeStart) / 1_000_000.0)
                                + "; compressionLevel=" + compressionLevel
                                + "; encoderResult=" + encodeResult);
                if (pngFile.exists()) pngFile.delete();

                return "PNG_ENCODING_FAILED" + nl
                        + "Raw RGBA bytes: " + rawBytes
                        + nl + "PNG encoding duration: "
                        + ((encodeEnd - encodeStart) / 1_000_000.0)
                        + " ms"
                        + nl + "Compression level: " + compressionLevel
                        + nl + "Encoder result: " + encodeResult;
            }

            long pngBytes = pngFile.length();
            double compressionRatio = pngBytes > 0L
                    ? (double) rawBytes / (double) pngBytes : 0.0;
            String pngSizeFormatted = pngBytes < 1024L
                    ? pngBytes + " B"
                    : pngBytes < 1024L * 1024L
                    ? String.format(Locale.US, "%.2f KB", pngBytes / 1024.0)
                    : String.format(Locale.US, "%.2f MB", pngBytes / (1024.0 * 1024.0));
            String successReport =
                    "SUCCESS"
                    + nl + "CAPTURE_PATH=" + pngFile.getAbsolutePath()
                    + nl + "SCREENSHOT_NAME=" + pngFile.getName()
                    + nl + "SCREENSHOT_SIZE_BYTES=" + pngBytes
                    + nl + "SCREENSHOT_SIZE_FORMATTED=" + pngSizeFormatted
                    + nl + "SCREENSHOT_COMPRESSION_RATIO=" + String.format(Locale.US, "%.3f", compressionRatio)
                    + nl + "CAPTURE_TIMESTAMP=" + timestamp
                    + nl + "CAPTURE_DATETIME=" + captureDateTime
                    + nl + "PACKAGE_NAME=" + packageName
                    + nl + "ACTIVITY_NAME=" + activityName
                    + nl + "APP_LABEL=" + appLabel
                    + nl + "PACKAGE_ACTIVITY=" + packageName + "/" + activityName
                    + nl + "Screen dimensions: " + frameWidth + "x" + frameHeight
                    + nl + "Screencap pixel format: " + frameFormat
                    + nl + "Capture preparation duration: "
                    + ((captureStart - serviceCallStartNanos) / 1_000_000.0) + " ms"
                    + nl + "UserService call total: "
                    + ((SystemClock.elapsedRealtimeNanos() - serviceCallStartNanos) / 1_000_000.0) + " ms"
                    + nl + "Raw capture duration: "
                    + ((captureEnd - captureStart) / 1_000_000.0)
                    + " ms"
                    + nl + "PNG encoding duration: "
                    + ((encodeEnd - encodeStart) / 1_000_000.0)
                    + " ms"
                    + nl + "Raw RGBA bytes: " + rawBytes
                    + nl + "PNG bytes: " + pngBytes
                    + nl + "PNG size: " + pngSizeFormatted
                    + nl + "Raw-to-PNG ratio: " + String.format(Locale.US, "%.3f", compressionRatio) + ":1"
                    + nl + "PNG compression level: " + compressionLevel
                    + nl + "PNG encoder: " + encodeResult;

            if (journalWarning != null) {
                successReport += nl + "REPORT_JOURNAL_WARNING=" + journalWarning;
            }
            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_PNG_ENCODING_SUCCEEDED", "PNG encoding completed");

            // Capture, Exiv2/XMP metadata and final naming are one operation.
            String rawPath = pngFile.getAbsolutePath();
            String finalizationResult = finalizeScreenshotFile(
                    pngFile, timestamp, appLabel, packageName, activityName, captureDateTime);
            String finalPath = rawPath;
            String finalizationStatus = "WARNING";
            if (finalizationResult != null
                    && finalizationResult.startsWith("FINALIZATION_SUCCESS\n")) {
                String reportedFinalPath = reportValue(finalizationResult, "FINAL_PATH");
                if (reportedFinalPath != null && !reportedFinalPath.isEmpty()) {
                    finalPath = reportedFinalPath;
                    finalizationStatus = "SUCCESS".equals(reportValue(
                            finalizationResult, "XMP_VERIFICATION_STATUS"))
                            ? "COMPLETE" : "WARNING";
                }
                String xmpStatus =
                        reportValue(finalizationResult, "XMP_VERIFICATION_STATUS");
                appendDiagnosticEventQuietly(captureId,
                        "SUCCESS".equals(xmpStatus)
                                ? "CAPTURE_FINALIZATION_SUCCEEDED"
                                : "CAPTURE_FINALIZATION_XMP_WARNING",
                        "finalPath=" + finalPath + "; xmpStatus=" + xmpStatus);
            } else {
                appendDiagnosticEventQuietly(captureId,
                        "CAPTURE_FINALIZATION_WARNING",
                        finalizationResult == null ? "Finalization returned null" : finalizationResult);
            }

            successReport = successReport.replace(
                    "CAPTURE_PATH=" + rawPath,
                    "CAPTURE_RAW_PATH=" + rawPath + nl + "CAPTURE_PATH=" + finalPath);
            successReport = successReport.replace(
                    "SCREENSHOT_NAME=" + pngFile.getName(),
                    "SCREENSHOT_NAME=" + new File(finalPath).getName());
            successReport += nl + "CAPTURE_FINALIZATION_STATUS=" + finalizationStatus;
            if (finalizationResult != null) successReport += nl + finalizationResult;

            return successReport;

        } catch (InterruptedException e) {
            if (process != null) {
                process.destroyForcibly();
            }

            if (pngFile != null && pngFile.exists()) pngFile.delete();
            if (stderrFile != null && stderrFile.exists()) {
                stderrFile.delete();
            }

            captureEnd = SystemClock.elapsedRealtimeNanos();
            Thread.currentThread().interrupt();

            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_INTERRUPTED", "Screenshot capture thread was interrupted");
            return "RAW_CAPTURE_INTERRUPTED" + nl
                    + "Screenshot capture was interrupted."
                    + nl + "Raw capture duration: "
                    + (captureStart > 0
                    ? ((captureEnd - captureStart) / 1_000_000.0) + " ms"
                    : "N/A");

        } catch (OutOfMemoryError e) {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
            }

            if (pngFile != null && pngFile.exists()) pngFile.delete();
            if (stderrFile != null && stderrFile.exists()) {
                stderrFile.delete();
            }

            Runtime runtime = Runtime.getRuntime();
            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_MEMORY_FAILURE", "Direct RGBA buffer allocation failed: " + e
                            + "; heapUsedBytes=" + (runtime.totalMemory() - runtime.freeMemory())
                            + "; heapMaxBytes=" + runtime.maxMemory()
                            + "; rawFrameBytes=" + rawBytes
                            + "; width=" + frameWidth + "; height=" + frameHeight);
            return "RAW_RGBA_PNG_FAILED" + nl
                    + "Direct RGBA buffer allocation failed: " + e;

        } catch (Exception e) {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
            }

            if (pngFile != null && pngFile.exists()) pngFile.delete();
            if (stderrFile != null && stderrFile.exists()) {
                stderrFile.delete();
            }

            appendDiagnosticEventQuietly(captureId,
                    "CAPTURE_UNEXPECTED_FAILURE", e.getClass().getSimpleName()
                            + ": " + safeErrorMessage(e) + "\n"
                            + android.util.Log.getStackTraceString(e));
            return "RAW_RGBA_PNG_FAILED" + nl
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    private String resolveApplicationLabel(IScreenshotAppBridge appBridge,
                                            String packageName, String captureId) {
        if (appBridge != null && packageName != null && !packageName.isEmpty()
                && !"Unavailable".equals(packageName)) {
            try {
                String label = appBridge.getApplicationLabel(packageName);
                if (label != null && !label.trim().isEmpty()) return label.trim();
                appendDiagnosticEventQuietly(captureId, "CAPTURE_APP_LABEL_UNAVAILABLE",
                        "PackageManager returned an empty label; packageName=" + packageName);
            } catch (Exception e) {
                appendDiagnosticEventQuietly(captureId, "CAPTURE_APP_LABEL_LOOKUP_FAILED",
                        "packageName=" + packageName + "; errorType="
                                + e.getClass().getSimpleName() + "; errorMessage="
                                + safeErrorMessage(e) + "; errorStackTrace="
                                + Log.getStackTraceString(e));
            }
        } else {
            appendDiagnosticEventQuietly(captureId, "CAPTURE_APP_LABEL_LOOKUP_SKIPPED",
                    "packageName=" + packageName + "; appBridgeAvailable=" + (appBridge != null));
        }
        return packageName == null || packageName.isEmpty()
                || "Unavailable".equals(packageName) ? "UnknownApp" : packageName;
    }


    private static String sanitizeFileComponent(String value) {
        if (value == null) return "";

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '/' || c == '\\'
                    || c == ':' || c == '*'
                    || c == '?' || c == '"'
                    || c == '<' || c == '>'
                    || c == '|'
                    || Character.isISOControl(c)) {
                result.append('-');
            } else {
                result.append(c);
            }
        }

        String safe = result.toString().trim();
        while (!safe.isEmpty()
                && (safe.endsWith(".") || safe.endsWith(" "))) {
            safe = safe.substring(0, safe.length() - 1);
        }
        return safe;
    }

    private static String reportValue(String report, String key) {
        if (report == null || key == null) return null;
        String prefix = key + "=";
        for (String line : report.split("\\n")) {
            if (line.startsWith(prefix)) return line.substring(prefix.length()).trim();
        }
        return null;
    }

    private String finalizeScreenshotFile(
            File source,
            String captureTimestamp,
            String appLabel,
            String packageName,
            String activityName,
            String captureDateTime) throws RemoteException {

        try {
            if (source == null || !source.isFile()
                    || captureTimestamp == null
                    || !captureTimestamp.matches("[0-9]{8}_[0-9]{6}_[0-9]{3}")) {
                return "FINALIZATION_FAILED\nReason: Invalid path or timestamp";
            }

            File parent = source.getParentFile();

            if (parent == null || !source.isFile()) {
                return "FINALIZATION_FAILED\nReason: Source screenshot not found";
            }

            // The label is resolved by the app-process callback because the
            // Shizuku UserService is not a normal Android application process.
            String safeLabel = sanitizeFileComponent(appLabel);

            if (safeLabel.isEmpty()
                    || safeLabel.equals(".")
                    || safeLabel.equals("..")) {
                safeLabel = sanitizeFileComponent(packageName);
            }

            if (safeLabel.isEmpty()
                    || safeLabel.equals(".")
                    || safeLabel.equals("..")) {
                safeLabel = "UnknownApp";
            }

            String baseName = "Screenshot_" + captureTimestamp + "_" + safeLabel;
            int suffix = 0;
            File target = null;
            boolean targetReserved = false;
            while (suffix < 100000) {
                File candidate = new File(parent, baseName
                        + (suffix == 0 ? "" : "_" + suffix) + ".png");
                if (candidate.createNewFile()) {
                    target = candidate;
                    targetReserved = true;
                    break;
                }
                suffix++;
            }
            if (!targetReserved || target == null) {
                return "FINALIZATION_FAILED\nReason: Could not reserve an unused screenshot filename";
            }

            String xmpResult;
            long xmpStartNanos = SystemClock.elapsedRealtimeNanos();
            try {
                xmpResult = ScreenshotNativeBridge.nativeWriteScreenshotMetadata(
                        source.getAbsolutePath(),
                        appLabel,
                        packageName,
                        activityName,
                        captureDateTime
                );
            } catch (Throwable e) {
                xmpResult = "XMP_METADATA_FAILED: "
                        + e.getClass().getSimpleName()
                        + ": " + safeErrorMessage(e);
            }
            long xmpDurationNanos =
                    SystemClock.elapsedRealtimeNanos() - xmpStartNanos;

            if (!source.renameTo(target)) {
                target.delete();
                return "FINALIZATION_FAILED\nReason: File.renameTo returned false"
                        + "\n" + xmpResult;
            }

            boolean xmpVerified =
                    xmpResult != null
                            && xmpResult.startsWith("XMP_METADATA_SUCCESS:");

            return "FINALIZATION_SUCCESS\nFINAL_PATH="
                    + target.getAbsolutePath()
                    + "\nFINAL_FILE_SIZE_BYTES=" + target.length()
                    + "\nXMP_DURATION_NANOS=" + xmpDurationNanos
                    + "\nXMP_VERIFICATION_STATUS="
                    + (xmpVerified ? "SUCCESS" : "FAILED")
                    + (suffix > 0 ? "\nFILENAME_SUFFIX_ADDED=true\nFILENAME_SUFFIX=_" + suffix : "")
                    + "\n" + xmpResult;

        } catch (Exception e) {
            return "FINALIZATION_FAILED\nReason: "
                    + e.getClass().getSimpleName()
                    + ": "
                    + safeErrorMessage(e);
        }
    }


    private String[] getTopResumedActivity()
            throws Exception {
        String command = "dumpsys activity activities | grep -E -m 2 'topResumedActivity=|mResumedActivity='; "
                + "dumpsys window | grep -m 1 mCurrentFocus";
        Process process = new ProcessBuilder("sh", "-c", command)
                .redirectErrorStream(true).start();
        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (output.length() > 0) output.append('\n');
                output.append(line);
            }
        }
        int exitCode = process.waitFor();
        String raw = output.toString();
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(
                "\\bu\\d+\\s+([A-Za-z0-9_.]+)/([A-Za-z0-9.$_]+)");
        String[] preferredMarkers = new String[]{
                "topResumedActivity=", "mResumedActivity=", "mCurrentFocus"
        };
        for (String marker : preferredMarkers) {
            for (String line : raw.split("\\n")) {
                if (!line.contains(marker)) continue;
                java.util.regex.Matcher matcher = pattern.matcher(line);
                if (matcher.find()) {
                    String packageName = matcher.group(1);
                    String activityName = matcher.group(2);
                    if (activityName.startsWith(".")) activityName = packageName + activityName;
                    return new String[]{packageName, activityName};
                }
            }
        }
        appendDiagnosticEventQuietly(null,
                "CAPTURE_FOREGROUND_LOOKUP_INCOMPLETE",
                "Could not resolve the foreground package/activity; exitCode=" + exitCode
                        + "; commandOutput=" + (raw.isEmpty() ? "empty" : raw));
        return new String[]{"Unavailable", "Unavailable"};
    }

}
