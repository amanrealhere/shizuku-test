package com.aman.shizukutest;

import android.os.RemoteException;
import android.os.SystemClock;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.zip.CRC32;

public class ScreenshotUserService extends IScreenshotUserService.Stub {

    private final long serviceCreatedNanos =
            SystemClock.elapsedRealtimeNanos();

    public ScreenshotUserService() {
    }

    private static String safeErrorMessage(Throwable error) {
        if (error == null) return "Unknown error";
        String message = error.getMessage();
        return message == null || message.trim().isEmpty()
                ? "No error message provided" : message;
    }

    private void appendDiagnosticEventQuietly(
            String directory, String captureId, String event, String details) {
        try {
            getReportStore(DEFAULT_SCREENSHOT_DIRECTORY).appendEvent(captureId, event, details);
        } catch (Throwable ignored) {
            // Diagnostics must never prevent the screenshot operation itself.
        }
    }

    private static final String DEFAULT_SCREENSHOT_DIRECTORY =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private CaptureReportStore reportStore;
    private String reportStoreRoot;

    private synchronized CaptureReportStore getReportStore(
            String screenshotDirectory) throws Exception {

        // Reports and diagnostics always remain in the original central folder.
        File requested = new File(DEFAULT_SCREENSHOT_DIRECTORY).getCanonicalFile();

        if (reportStore == null) {
            CaptureReportStore candidate =
                    new CaptureReportStore(requested);
            try {
                candidate.appendEvent(null, "REPORT_STORE_OPENED",
                        "root=" + requested.getAbsolutePath() + "; reportSchema=3");
            } catch (Exception ignored) {
                // A diagnostic write must not block report-store initialization.
            }

            int recovered = candidate.recoverInterruptedCaptures();

            if (recovered > 0) {
                candidate.appendEvent(
                        null,
                        "INTERRUPTION_RECOVERY",
                        "Recovered " + recovered + " interrupted capture(s)");
            }

            reportStore = candidate;
            reportStoreRoot = requested.getAbsolutePath();

        } else if (!requested.getAbsolutePath().equals(reportStoreRoot)) {
            throw new IOException("Report store root changed unexpectedly");
        }

        return reportStore;
    }

    @Override
    public void destroy() {
        System.exit(0);
    }


    @Override
    public String takeScreenshotRawRgba(
            String directory,
            int compressionLevel,
            String captureId,
            long createdAtMillis,
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis,
            String categoryId,
            String categoryName,
            String categoryPath) throws RemoteException {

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
                appendDiagnosticEventQuietly(directory, captureId,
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
                CaptureReportStore store = getReportStore(directory);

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
                        "Capture attempt started; source=" + source
                                + "; compressionLevel=" + compressionLevel
                                + "; categoryId=" + categoryId
                                + "; categoryName=" + categoryName
                                + "; categoryPath=" + categoryPath
                                + ("Assistant Timer".equals(source)
                                ? "; timerDurationSeconds=" + timerDurationSeconds
                                    + "; timerElapsedMillis=" + timerElapsedMillis : ""));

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
                appendDiagnosticEventQuietly(directory, captureId,
                        "CAPTURE_DIRECTORY_FAILED", "mkdir exit code=" + mkdirExit);
                return "RAW_RGBA_PNG_FAILED" + nl
                        + "mkdir failed: " + mkdirExit;
            }
            appendDiagnosticEventQuietly(directory, captureId,
                    "CAPTURE_DIRECTORY_READY", "Screenshot directory is ready");

            String[] foreground = getTopResumedActivity();
            String packageName = foreground[0];
            String activityName = foreground[1];
            appendDiagnosticEventQuietly(directory, captureId,
                    "CAPTURE_FOREGROUND_RESOLVED",
                    "packageName=" + packageName + "; activityName=" + activityName);

            Date captureDate = new Date();

            String timestamp = new SimpleDateFormat(
                    "yyyyMMdd_HHmmss_SSS", Locale.US).format(captureDate);

            String captureDateTime = new SimpleDateFormat(
                    "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US)
                    .format(captureDate);

            String baseName = "Screenshot_" + timestamp;
            int rawSuffix = 0;
            while (true) {
                String candidateName = baseName
                        + (rawSuffix == 0 ? "" : "_" + rawSuffix) + ".png";
                File candidate = new File(directory, candidateName);
                if (candidate.createNewFile()) {
                    pngFile = candidate;
                    break;
                }
                rawSuffix++;
            }
            stderrFile = new File(pngFile.getAbsolutePath() + ".screencap.stderr.tmp");

            captureStart = SystemClock.elapsedRealtimeNanos();
            appendDiagnosticEventQuietly(directory, captureId,
                    "CAPTURE_SCREENCAP_STARTED", "Started Android screencap process");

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
                appendDiagnosticEventQuietly(directory, captureId,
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
                appendDiagnosticEventQuietly(directory, captureId,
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
                appendDiagnosticEventQuietly(directory, captureId,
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
                appendDiagnosticEventQuietly(directory, captureId,
                        "CAPTURE_RAW_BUFFER_MISSING", "RGBA buffer was not created");
                return "RAW_CAPTURE_FAILED" + nl
                        + "RGBA buffer was not created";
            }

            encodeStart = SystemClock.elapsedRealtimeNanos();
            appendDiagnosticEventQuietly(directory, captureId,
                    "CAPTURE_PNG_ENCODING_STARTED", "PNG encoding started");

            String encodeResult =
                    MetadataNative.nativeEncodeRawRgbaBufferToPng(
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
                appendDiagnosticEventQuietly(directory, captureId,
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
            appendDiagnosticEventQuietly(directory, captureId,
                    "CAPTURE_PNG_ENCODING_SUCCEEDED", "fileName=" + pngFile.getName()
                            + "; path=" + pngFile.getAbsolutePath()
                            + "; width=" + frameWidth + "; height=" + frameHeight
                            + "; pixelFormat=" + frameFormat
                            + "; rawBytes=" + rawBytes + "; pngBytes=" + pngBytes
                            + "; pngSize=" + pngSizeFormatted
                            + "; rawToPngRatio=" + String.format(Locale.US, "%.3f", compressionRatio)
                            + "; compressionLevel=" + compressionLevel
                            + "; captureDurationMs=" + ((captureEnd - captureStart) / 1_000_000.0)
                            + "; encodingDurationMs=" + ((encodeEnd - encodeStart) / 1_000_000.0));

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

            appendDiagnosticEventQuietly(directory, captureId,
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
            appendDiagnosticEventQuietly(directory, captureId,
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

            appendDiagnosticEventQuietly(directory, captureId,
                    "CAPTURE_UNEXPECTED_FAILURE", e.getClass().getSimpleName()
                            + ": " + safeErrorMessage(e) + "\n"
                            + android.util.Log.getStackTraceString(e));
            return "RAW_RGBA_PNG_FAILED" + nl
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String takeScreenshot(String directory) throws RemoteException {

        final long callStartNanos =
                SystemClock.elapsedRealtimeNanos();

        try {
            final long mkdirStartNanos =
                    SystemClock.elapsedRealtimeNanos();

            Process mkdir = new ProcessBuilder(
                    "mkdir",
                    "-p",
                    directory
            ).start();

            int mkdirExit = mkdir.waitFor();

            final long mkdirEndNanos =
                    SystemClock.elapsedRealtimeNanos();

            if (mkdirExit != 0) {
                return buildReport(
                        callStartNanos,
                        mkdirStartNanos,
                        mkdirEndNanos,
                        0,
                        0,
                        mkdirExit,
                        -1,
                        -1,
                        "mkdir failed"
                );
            }

            /*
             * Capture the foreground application immediately before
             * taking the screenshot.
             */
            final String[] foreground =
                    getTopResumedActivity();

            final String packageName =
                    foreground[0];

            final String activityName =
                    foreground[1];

            final Date captureDate = new Date();

            final String captureTimestamp =
                    new SimpleDateFormat(
                            "yyyyMMdd_HHmmss_SSS",
                            Locale.US
                    ).format(captureDate);

            final String captureDateTime =
                    new SimpleDateFormat(
                            "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
                            Locale.US
                    ).format(captureDate);

            final String path =
                    directory
                            + "/Screenshot_"
                            + captureTimestamp
                            + ".png";

            final long screencapStartNanos =
                    SystemClock.elapsedRealtimeNanos();

            Process process = new ProcessBuilder(
                    "screencap",
                    "-p",
                    path
            ).start();

            StringBuilder error = new StringBuilder();

            try (BufferedReader reader =
                         new BufferedReader(
                                 new InputStreamReader(
                                         process.getErrorStream()))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    error.append(line).append('\n');
                }
            }

            int exitCode = process.waitFor();

            final long screencapEndNanos =
                    SystemClock.elapsedRealtimeNanos();

            long fileSize = -1;

            if (exitCode == 0) {
                fileSize = new File(path).length();
            }

            String errorText =
                    error.length() > 0
                            ? error.toString().trim()
                            : "";

            String report = buildReport(
                    callStartNanos,
                    mkdirStartNanos,
                    mkdirEndNanos,
                    screencapStartNanos,
                    screencapEndNanos,
                    mkdirExit,
                    exitCode,
                    fileSize,
                    errorText
            );

            if (exitCode == 0) {
                return report
                        + "\nCAPTURE_PATH=" + path
                        + "\nCAPTURE_TIMESTAMP=" + captureTimestamp
                        + "\nCAPTURE_DATETIME=" + captureDateTime
                        + "\nPACKAGE_NAME=" + packageName
                        + "\nACTIVITY_NAME=" + activityName;
            }

            return report;

        } catch (Exception e) {

            return "USER_SERVICE_EXCEPTION\n"
                    + "Exception: "
                    + e.getClass().getSimpleName()
                    + ": "
                    + safeErrorMessage(e);
        }
    }

    public synchronized String renameScreenshot(
            String path,
            String captureTimestamp,
            String appLabel,
            String packageName,
            String activityName,
            String captureDateTime) throws RemoteException {

        try {
            if (path == null || path.isEmpty()
                    || captureTimestamp == null
                    || !captureTimestamp.matches("[0-9]{8}_[0-9]{6}_[0-9]{3}")) {
                return "RENAME_FAILED\nReason: Invalid path or timestamp";
            }

            File source = new File(path);
            File parent = source.getParentFile();

            if (parent == null || !source.isFile()) {
                return "RENAME_FAILED\nReason: Source screenshot not found";
            }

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
                return "RENAME_FAILED\nReason: Could not reserve an unused screenshot filename";
            }

            String xmpResult;
            long xmpStartNanos = SystemClock.elapsedRealtimeNanos();
            try {
                xmpResult = MetadataNative.nativeWriteScreenshotMetadata(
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
                return "RENAME_FAILED\nReason: File.renameTo returned false"
                        + "\n" + xmpResult;
            }

            boolean xmpVerified =
                    xmpResult != null
                            && xmpResult.startsWith("XMP_METADATA_SUCCESS:");

            return "RENAME_SUCCESS\nFINAL_PATH="
                    + target.getAbsolutePath()
                    + "\nFINAL_FILE_SIZE_BYTES=" + target.length()
                    + "\nXMP_DURATION_NANOS=" + xmpDurationNanos
                    + "\nXMP_VERIFICATION_STATUS="
                    + (xmpVerified ? "SUCCESS" : "FAILED")
                    + (suffix > 0 ? "\nFILENAME_SUFFIX_ADDED=true\nFILENAME_SUFFIX=_" + suffix : "")
                    + "\n" + xmpResult;

        } catch (Exception e) {
            return "RENAME_FAILED\nReason: "
                    + e.getClass().getSimpleName()
                    + ": "
                    + safeErrorMessage(e);
        }
    }


    @Override
    public String recordDiagnosticEvent(
            String captureId, String event, String details) throws RemoteException {
        try {
            getReportStore(DEFAULT_SCREENSHOT_DIRECTORY).appendEvent(
                    captureId, event, details);
            return "EVENT_LOG_SUCCESS";
        } catch (Exception e) {
            android.util.Log.w("ScreenshotTest", "Could not persist diagnostic event: " + event, e);
            return "EVENT_LOG_FAILED\n" + e.getClass().getSimpleName()
                    + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String saveCaptureReport(
            String captureId,
            long createdAtMillis,
            String status,
            String screenshotPath,
            int compressionLevel,
            String reportText,
            String source,
            String categoryId,
            String categoryName,
            String categoryPath) throws RemoteException {

        try {
            if (!"SUCCESS".equals(status)
                    && !"FAILED".equals(status)
                    && !"INTERRUPTED".equals(status)) {
                throw new IOException("Invalid capture report status");
            }

            CaptureReportStore store =
                    getReportStore(DEFAULT_SCREENSHOT_DIRECTORY);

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

            JSONObject eventDetails = new JSONObject();
            eventDetails.put("status", status);
            eventDetails.put("source", source == null ? "Unknown" : source);
            eventDetails.put("categoryId", categoryId == null ? "" : categoryId);
            eventDetails.put("categoryName", categoryName == null ? "Uncategorized" : categoryName);
            eventDetails.put("categoryPath", categoryPath == null ? "" : categoryPath);
            if (screenshotPath != null && !screenshotPath.trim().isEmpty()) {
                File screenshotFile = new File(screenshotPath);
                eventDetails.put("screenshotPath", screenshotPath);
                eventDetails.put("screenshotName", screenshotFile.getName());
                eventDetails.put("screenshotExists", screenshotFile.isFile());
                if (screenshotFile.isFile()) {
                    eventDetails.put("screenshotSizeBytes", screenshotFile.length());
                    eventDetails.put("screenshotSizeKb", screenshotFile.length() / 1024.0);
                    eventDetails.put("screenshotSizeMb",
                            screenshotFile.length() / (1024.0 * 1024.0));
                }
            }
            eventDetails.put("compressionLevel", compressionLevel);
            try {
                store.appendEvent(captureId, "CAPTURE_REPORT_" + status, eventDetails.toString());
            } catch (Exception ignored) {
                // The report file is already committed; event logging is best-effort.
            }

            return "REPORT_SAVE_SUCCESS";

        } catch (Exception e) {
            appendDiagnosticEventQuietly(DEFAULT_SCREENSHOT_DIRECTORY, captureId,
                    "REPORT_SAVE_FAILED", e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "REPORT_SAVE_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String listCaptureReports() throws RemoteException {
        try {
            CaptureReportStore store =
                    getReportStore(DEFAULT_SCREENSHOT_DIRECTORY);

            JSONArray array = new JSONArray();

            for (JSONObject report : store.listReports()) {
                array.put(report);
            }

            return array.toString();

        } catch (Exception e) {
            appendDiagnosticEventQuietly(DEFAULT_SCREENSHOT_DIRECTORY, null,
                    "REPORT_LIST_FAILED", e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "REPORT_LIST_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String listDiagnosticEvents() throws RemoteException {
        try {
            CaptureReportStore store =
                    getReportStore(DEFAULT_SCREENSHOT_DIRECTORY);
            return store.buildRecentDiagnosticEventsLog(150);
        } catch (Exception e) {
            appendDiagnosticEventQuietly(DEFAULT_SCREENSHOT_DIRECTORY, null,
                    "DIAGNOSTIC_LIST_FAILED", e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "DIAGNOSTIC_LIST_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String exportAllReports() throws RemoteException {
        try {
            CaptureReportStore store =
                    getReportStore(DEFAULT_SCREENSHOT_DIRECTORY);

            String name = "All_Reports_"
                    + new SimpleDateFormat(
                            "yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date())
                    + "_" + UUID.randomUUID().toString().substring(0, 8)
                    + ".json";

            try {
                store.appendEvent(null, "REPORT_EXPORT_STARTED", "kind=reports");
            } catch (Exception ignored) { }
            File output = store.exportTextFile(
                    name, store.buildAllReportsJson());
            try {
                store.appendEvent(null, "REPORT_EXPORT_SUCCEEDED",
                        "kind=reports; path=" + output.getAbsolutePath()
                                + "; bytes=" + output.length());
            } catch (Exception ignored) {
                // The exported file is already complete.
            }

            return "EXPORT_SUCCESS\nPATH=" + output.getAbsolutePath();

        } catch (Exception e) {
            appendDiagnosticEventQuietly(DEFAULT_SCREENSHOT_DIRECTORY, null,
                    "REPORT_EXPORT_FAILED", "kind=reports; "
                            + e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "EXPORT_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String exportAllLogs() throws RemoteException {
        try {
            CaptureReportStore store =
                    getReportStore(DEFAULT_SCREENSHOT_DIRECTORY);

            try {
                store.appendEvent(null, "REPORT_EXPORT_STARTED", "kind=all-logs");
            } catch (Exception ignored) { }
            String content =
                    "SCREENSHOT TEST — COMPLETE DIAGNOSTIC LOG\n"
                    + "Exported: " + System.currentTimeMillis() + "\n"
                    + "========================================\n\n"
                    + "DIAGNOSTIC EVENTS (READABLE)\n"
                    + "----------------------------------------\n"
                    + store.buildAllDiagnosticEventsLog()
                    + "\n\nDIAGNOSTIC EVENTS (RAW NDJSON)\n"
                    + "----------------------------------------\n"
                    + store.readAllDiagnosticEvents()
                    + "\n\nALL CAPTURE REPORTS\n"
                    + "========================================\n"
                    + store.buildAllReportsLog();

            String name = "All_Logs_"
                    + new SimpleDateFormat(
                            "yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date())
                    + "_" + UUID.randomUUID().toString().substring(0, 8)
                    + ".log";

            File output = store.exportTextFile(name, content);
            try {
                store.appendEvent(null, "REPORT_EXPORT_SUCCEEDED",
                        "kind=all-logs; path=" + output.getAbsolutePath()
                                + "; bytes=" + output.length());
            } catch (Exception ignored) {
                // The exported file is already complete.
            }

            return "EXPORT_SUCCESS\nPATH=" + output.getAbsolutePath();

        } catch (Exception e) {
            appendDiagnosticEventQuietly(DEFAULT_SCREENSHOT_DIRECTORY, null,
                    "REPORT_EXPORT_FAILED", "kind=all-logs; "
                            + e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "EXPORT_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String importLegacyHistory(
            String reportsJson,
            String diagnosticEvents) throws RemoteException {

        try {
            CaptureReportStore store =
                    getReportStore(DEFAULT_SCREENSHOT_DIRECTORY);

            int imported = store.importLegacyHistory(
                    reportsJson, diagnosticEvents);

            return "LEGACY_IMPORT_SUCCESS\nIMPORTED_REPORTS=" + imported;

        } catch (Exception e) {
            return "LEGACY_IMPORT_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    /*
     * Used for the small Exiv2 test PNG.
     * The app sends its bytes over Binder; the shell-UID service
     * performs the actual shared-storage write.
     */
    @Override
    public String writeSharedFile(
            String relativeDirectory,
            String displayName,
            byte[] data) throws RemoteException {

        File temporary = null;

        try {
            if (!"Download".equals(relativeDirectory)) {
                throw new IOException("Only the Download directory is allowed");
            }

            if (displayName == null
                    || !displayName.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,180}")) {
                throw new IOException("Invalid filename");
            }

            if (data == null || data.length == 0 || data.length > 524288) {
                throw new IOException("Invalid or oversized file data");
            }

            File directory = new File(
                    "/storage/emulated/0/Download").getCanonicalFile();

            if (!directory.exists() && !directory.mkdirs()) {
                throw new IOException("Could not create Download directory");
            }

            File destination = new File(directory, displayName);

            if (destination.exists()) {
                throw new IOException("Destination already exists");
            }

            temporary = new File(
                    directory,
                    "." + displayName + "." + UUID.randomUUID() + ".tmp");

            try (FileOutputStream output = new FileOutputStream(temporary)) {
                output.write(data);
                output.getFD().sync();
            }

            if (!temporary.renameTo(destination)) {
                throw new IOException("Could not finalize shared file");
            }

            return "FILE_WRITE_SUCCESS\nPATH=" + destination.getAbsolutePath();

        } catch (Exception e) {
            if (temporary != null) {
                temporary.delete();
            }

            return "FILE_WRITE_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    private static String sanitizeFileComponent(String value) {
        if (value == null) {
            return "";
        }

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

    private String[] getTopResumedActivity()
            throws Exception {
        String command = "dumpsys activity activities | grep -m 1 topResumedActivity=; "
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
        java.util.regex.Matcher matcher = pattern.matcher(raw);
        if (matcher.find()) {
            String packageName = matcher.group(1);
            String activityName = matcher.group(2);
            if (activityName.startsWith(".")) activityName = packageName + activityName;
            return new String[]{packageName, activityName};
        }
        java.util.regex.Pattern fallback = java.util.regex.Pattern.compile(
                "([A-Za-z0-9_.]+)/([A-Za-z0-9.$_]+)");
        matcher = fallback.matcher(raw);
        if (matcher.find()) {
            String packageName = matcher.group(1);
            String activityName = matcher.group(2);
            if (activityName.startsWith(".")) activityName = packageName + activityName;
            return new String[]{packageName, activityName};
        }
        appendDiagnosticEventQuietly(DEFAULT_SCREENSHOT_DIRECTORY, null,
                "CAPTURE_FOREGROUND_LOOKUP_INCOMPLETE",
                "Could not resolve the foreground package/activity; exitCode=" + exitCode
                        + "; commandOutput=" + (raw.isEmpty() ? "empty" : raw));
        return new String[]{"Unavailable", "Unavailable"};
    }

    private String buildReport(
            long callStartNanos,
            long mkdirStartNanos,
            long mkdirEndNanos,
            long screencapStartNanos,
            long screencapEndNanos,
            int mkdirExit,
            int screencapExit,
            long fileSize,
            String errorText) {

        long serviceToCall =
                callStartNanos - serviceCreatedNanos;

        long mkdirDuration =
                mkdirEndNanos - mkdirStartNanos;

        long screencapDuration =
                screencapEndNanos > 0
                        ? screencapEndNanos - screencapStartNanos
                        : 0;

        long callDuration =
                SystemClock.elapsedRealtimeNanos()
                        - callStartNanos;

        StringBuilder report =
                new StringBuilder();

        report.append(
                "UserService constructed → takeScreenshot(): "
        )
                .append(
                        formatMilliseconds(
                                serviceToCall
                        )
                )
                .append(" ms\n");

        report.append("mkdir duration: ")
                .append(
                        formatMilliseconds(
                                mkdirDuration
                        )
                )
                .append(" ms\n");

        report.append("mkdir exit code: ")
                .append(mkdirExit)
                .append('\n');

        if (screencapStartNanos > 0) {

            report.append("screencap duration: ")
                    .append(
                            formatMilliseconds(
                                    screencapDuration
                            )
                    )
                    .append(" ms\n");

            report.append("screencap exit code: ")
                    .append(screencapExit)
                    .append('\n');
        }

        if (fileSize >= 0) {

            report.append("PNG file size: ")
                    .append(fileSize)
                    .append(" bytes\n");
        }

        report.append("UserService call total: ")
                .append(
                        formatMilliseconds(
                                callDuration
                        )
                )
                .append(" ms\n");

        if (!errorText.isEmpty()) {

            report.append("stderr: ")
                    .append(errorText)
                    .append('\n');
        }

        if (screencapExit == 0) {

            report.insert(
                    0,
                    "SUCCESS\n"
            );

            report.append(
                    "STATUS: SUCCESS"
            );

        } else {

            report.append(
                    "STATUS: FAILED"
            );
        }

        return report.toString();
    }

    private static String formatMilliseconds(
            long nanos) {

        return String.format(
                Locale.US,
                "%.3f",
                nanos / 1_000_000.0
        );
    }
}
