package com.aman.shizukutest;

import android.os.SystemClock;
import android.util.AtomicFile;

import org.json.JSONObject;
import org.json.JSONArray;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.RandomAccessFile;

import java.nio.charset.StandardCharsets;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.HashSet;
import java.util.Set;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class CaptureReportStore {

    private static final int REPORT_SCHEMA_VERSION = 8;
    private static final int LEGACY_REPORT_SCHEMA_VERSION = 7;
    private static final int DIAGNOSTIC_EVENT_SCHEMA_VERSION = 6;
    private static final int MAX_REPORT_FILE_BYTES = 2 * 1024 * 1024;
    private static final Pattern NUMBER_PATTERN = Pattern.compile("-?[0-9]+(?:\\.[0-9]+)?");

    private final File rootDirectory;
    private final File reportsDirectory;
    private final File diagnosticEventsFile;
    private final File diagnosticsPausedFile;
    private String lastSkippedReportSignature;

    /*
     * The Shizuku UserService owns the shared report and diagnostic store.
     */
    public CaptureReportStore(File root) throws IOException {
        if (root == null) {
            throw new IOException("Report root is null");
        }

        rootDirectory = root.getCanonicalFile();

        if (!rootDirectory.exists() && !rootDirectory.mkdirs()) {
            throw new IOException("Could not create report root: " + rootDirectory);
        }

        if (!rootDirectory.isDirectory()) {
            throw new IOException("Report root is not a directory");
        }

        reportsDirectory = new File(rootDirectory, "reports");
        diagnosticEventsFile =
                new File(rootDirectory, "diagnostic-events.ndjson");
        diagnosticsPausedFile = new File(rootDirectory, ".diagnostics-paused");

        if (!reportsDirectory.exists() && !reportsDirectory.mkdirs()) {
            throw new IOException("Could not create reports directory");
        }

        if (!reportsDirectory.isDirectory()) {
            throw new IOException("Reports path is not a directory");
        }
    }

    public synchronized void beginCapture(
            String captureId,
            long createdAtMillis,
            int compressionLevel,
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis,
            String categoryId,
            String categoryName,
            String categoryPath) throws Exception {

        if (captureId == null || !captureId.matches(
                "[a-fA-F0-9-]{36}")) {
            throw new IllegalArgumentException("Invalid capture ID");
        }

        File pending = new File(
                reportsDirectory, "pending_" + captureId + ".json");

        if (pending.exists()) {
            throw new IOException("Pending capture already exists");
        }

        JSONObject object = new JSONObject();
        object.put("captureId", captureId);
        object.put("createdAtMillis", createdAtMillis);
        object.put("compressionLevel", compressionLevel);
        String sourceValue = normalizeSource(source);
        boolean timerTriggered = "Assistant Timer".equals(sourceValue);
        if (timerTriggered && (timerDurationSeconds < 1 || timerDurationSeconds > 999
                || timerElapsedMillis < 0L)) {
            throw new IllegalArgumentException("Invalid assistant timer metadata");
        }
        object.put("schemaVersion", REPORT_SCHEMA_VERSION);
        object.put("source", sourceValue);
        object.put("categoryId", categoryId == null ? "" : categoryId);
        object.put("categoryName", categoryName == null ? "" : categoryName);
        object.put("categoryPath", categoryPath == null ? "" : categoryPath);
        object.put("timerTriggered", timerTriggered);
        object.put("timerDurationSeconds", timerTriggered ? timerDurationSeconds : 0);
        object.put("timerElapsedMillis", timerTriggered ? timerElapsedMillis : 0L);
        object.put("notificationPreview", createNotificationPreviewRecord("PENDING"));

        File temporary = new File(
                reportsDirectory, ".pending-" + UUID.randomUUID() + ".tmp");

        try {
            byte[] data = object.toString(2).getBytes(StandardCharsets.UTF_8);

            try (FileOutputStream output = new FileOutputStream(temporary)) {
                output.write(data);
                output.getFD().sync();
            }

            if (!temporary.renameTo(pending)) {
                throw new IOException("Could not create pending capture record");
            }
        } catch (Exception e) {
            temporary.delete();
            throw e;
        }
    }

    public synchronized int recoverInterruptedCaptures() throws Exception {
        File[] pendingFiles = reportsDirectory.listFiles(
                (directory, name) -> name.startsWith("pending_")
                        && (name.endsWith(".json") || name.endsWith(".json.bak")));

        if (pendingFiles == null) {
            return 0;
        }

        int recovered = 0;
        int skipped = 0;
        Set<String> visitedPending = new HashSet<>();

        for (File candidate : pendingFiles) {
            File pending = candidate.getName().endsWith(".json.bak")
                    ? new File(reportsDirectory,
                        candidate.getName().substring(0, candidate.getName().length() - 4))
                    : candidate;
            if (!visitedPending.add(pending.getName())) continue;
            try {
                byte[] data;
                try (FileInputStream input = new AtomicFile(pending).openRead()) {
                    long pendingLength = input.getChannel().size();
                    if (pendingLength <= 0L || pendingLength > MAX_REPORT_FILE_BYTES) {
                        skipped++;
                        continue;
                    }
                    data = new byte[(int) pendingLength];
                    int offset = 0;
                    while (offset < data.length) {
                        int count = input.read(data, offset, data.length - offset);
                        if (count < 0) {
                            throw new IOException("Incomplete pending record");
                        }
                        offset += count;
                    }
                }

                JSONObject object = new JSONObject(new String(data, StandardCharsets.UTF_8));
                int pendingSchema = object.optInt("schemaVersion", -1);
                if (pendingSchema != REPORT_SCHEMA_VERSION
                        && pendingSchema != LEGACY_REPORT_SCHEMA_VERSION) {
                    skipped++;
                    continue;
                }

                String id = object.getString("captureId");
                long created = object.getLong("createdAtMillis");
                int compression = object.getInt("compressionLevel");
                String source = object.getString("source");
                boolean timerTriggered = object.getBoolean("timerTriggered");
                int timerDurationSeconds = object.getInt("timerDurationSeconds");
                long timerElapsedMillis = object.getLong("timerElapsedMillis");

                File completed = new File(
                        reportsDirectory, "capture_" + id + ".json");

                if (completed.exists()) {
                    pending.delete();
                    continue;
                }

                saveReport(
                        id,
                        created,
                        "INTERRUPTED",
                        null,
                        compression,
                        "===== SCREENSHOT TIMING REPORT =====\n"
                                + "Result: INTERRUPTED\n"
                                + "Source: " + source + "\n"
                                + (timerTriggered
                                ? "Timer triggered: true\nConfigured timer duration: "
                                        + timerDurationSeconds + " seconds\nTimer elapsed before capture: "
                                        + timerElapsedMillis + " ms\n"
                                : "Timer triggered: false\n")
                                + "Capture ID: " + id + "\n"
                                + "The application restarted before this capture "
                                + "could save its final result.\n"
                                + "No completion timings are available.\n"
                                + "====================================",
                        source, "", "", "");

                recovered++;

            } catch (Exception e) {
                skipped++;
            }
        }

        if (skipped > 0) {
            try {
                appendEvent(null, "PENDING_CAPTURE_RECORDS_SKIPPED",
                        "Skipped " + skipped + " unsupported, incomplete, or oversized pending capture record(s)");
            } catch (Exception ignored) {
                // Pending-record cleanup must not block service startup.
            }
        }
        return recovered;
    }

    public synchronized void saveReport(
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

        if (captureId == null || !captureId.matches("[a-fA-F0-9-]{36}")) {
            throw new IllegalArgumentException("Invalid capture ID");
        }
        String normalizedStatus = normalizeStatus(status);
        String sourceValue = normalizeSource(source);
        File destination = new File(reportsDirectory, "capture_" + captureId + ".json");
        if (destination.exists()) {
            throw new IOException("Capture report already exists: " + captureId);
        }

        String text = reportText == null ? "" : reportText;
        File pending = new File(reportsDirectory, "pending_" + captureId + ".json");
        JSONObject pendingRecord = readOptionalJson(pending);
        boolean timerTriggered = "Assistant Timer".equals(sourceValue);
        int timerDurationSeconds = timerTriggered
                ? (pendingRecord == null
                    ? extractReportInt(text, "Configured timer duration: ")
                    : pendingRecord.optInt("timerDurationSeconds",
                        extractReportInt(text, "Configured timer duration: ")))
                : 0;
        long timerElapsedMillis = timerTriggered
                ? (pendingRecord == null
                    ? extractReportLong(text, "Timer elapsed before capture: ")
                    : pendingRecord.optLong("timerElapsedMillis",
                        extractReportLong(text, "Timer elapsed before capture: ")))
                : 0L;

        JSONObject parsed = extractMetrics(text, compressionLevel);
        JSONObject report = new JSONObject();
        report.put("format", "screenshot-capture-report");
        report.put("schemaVersion", REPORT_SCHEMA_VERSION);
        report.put("captureId", captureId);
        report.put("createdAtMillis", createdAtMillis);
        report.put("savedAtMillis", System.currentTimeMillis());
        report.put("status", normalizedStatus);
        report.put("source", sourceValue);

        String resolvedPath = resolveScreenshotPath(screenshotPath, text);
        JSONObject category = new JSONObject();
        String savedCategoryId = categoryId == null || categoryId.isEmpty()
                ? (pendingRecord == null ? "" : pendingRecord.optString("categoryId", ""))
                : categoryId;
        String savedCategoryName = categoryName == null || categoryName.isEmpty()
                ? (pendingRecord == null ? "Default" : pendingRecord.optString("categoryName", "Default"))
                : categoryName;
        String savedCategoryPath = categoryPath == null || categoryPath.isEmpty()
                ? (pendingRecord == null ? "" : pendingRecord.optString("categoryPath", ""))
                : categoryPath;
        category.put("id", savedCategoryId);
        category.put("name", savedCategoryName);
        if (resolvedPath == null && !savedCategoryPath.isEmpty()) category.put("path", savedCategoryPath);
        report.put("category", category);

        if (resolvedPath != null) {
            JSONObject screenshot = new JSONObject();
            screenshot.put("path", resolvedPath);
            report.put("screenshot", screenshot);
        }

        JSONObject pipeline = new JSONObject();
        pipeline.put("captureEngine", "Android screencap");
        pipeline.put("executionService", "Shizuku UserService");
        pipeline.put("imageFormat", "PNG");
        pipeline.put("metadataFormat", "XMP");
        String finalizationStatus = extractReportValue(text, "CAPTURE_FINALIZATION_STATUS=");
        if (finalizationStatus != null) pipeline.put("finalizationStatus", finalizationStatus);
        String metadataVerification = extractReportValue(text, "XMP_VERIFICATION_STATUS=");
        if (metadataVerification != null) pipeline.put("metadataVerificationStatus", metadataVerification);
        report.put("capturePipeline", pipeline);

        JSONObject preview = pendingRecord == null
                ? createNotificationPreviewRecord(resolvedPath == null ? "NOT_APPLICABLE" : "PENDING")
                : pendingRecord.optJSONObject("notificationPreview");
        if (preview == null) {
            preview = createNotificationPreviewRecord(resolvedPath == null ? "NOT_APPLICABLE" : "PENDING");
        } else {
            preview = new JSONObject(preview.toString());
        }
        if (resolvedPath == null) preview.put("status", "NOT_APPLICABLE");
        report.put("notificationPreview", preview);

        if (resolvedPath != null) {
            JSONObject fileAccess = new JSONObject();
            fileAccess.put("openWithSupported", true);
            fileAccess.put("openWithMethod", "Android ACTION_VIEW chooser through AndroidX FileProvider");
            fileAccess.put("uriType", "content");
            fileAccess.put("mimeType", "image/png");
            fileAccess.put("readGrant", "temporary");
            fileAccess.put("writeGrant", false);
            fileAccess.put("deleteConfirmationRequired", true);
            fileAccess.put("deleteScope", "single screenshot file");
            fileAccess.put("recursiveDeletion", false);
            JSONArray deletionChecks = new JSONArray();
            deletionChecks.put("canonical absolute path");
            deletionChecks.put("exact expected parent directory");
            deletionChecks.put("accepted screenshot filename");
            deletionChecks.put("existing regular file");
            deletionChecks.put("minimum valid PNG file size");
            deletionChecks.put("PNG file signature");
            deletionChecks.put("regular-file recheck immediately before deletion");
            fileAccess.put("deletionValidation", deletionChecks);
            report.put("fileAccess", fileAccess);
        }

        JSONObject environment = new JSONObject();
        environment.put("appVersionName", BuildConfig.VERSION_NAME);
        environment.put("appVersionCode", BuildConfig.VERSION_CODE);
        environment.put("androidApiLevel", android.os.Build.VERSION.SDK_INT);
        environment.put("deviceManufacturer", android.os.Build.MANUFACTURER);
        environment.put("deviceModel", android.os.Build.MODEL);
        report.put("environment", environment);

        report.put("captureDiagnostics", buildCaptureDiagnosticsSafely(captureId));

        JSONObject image = new JSONObject();
        image.put("format", "PNG");
        image.put("compressionLevel", compressionLevel);
        copyIfPresent(parsed, image, "screenWidth", "width");
        copyIfPresent(parsed, image, "screenHeight", "height");
        copyIfPresent(parsed, image, "screencapPixelFormat", "pixelFormat");
        copyIfPresent(parsed, image, "rawRgbaBytes", "rawPixelBytes");
        copyIfPresent(parsed, image, "pngBytes", "encodedBytes");
        report.put("imageEncoding", image);

        JSONObject timings = new JSONObject();
        String[] timingKeys = new String[] {
                "capturePreparationDurationMs", "rawCaptureDurationMs",
                "pngEncodingDurationMs", "userServiceCallTotalMs",
                "floatingCaptureDurationMs", "buttonToScheduleMs",
                "buttonToBindMs", "buttonToUserServiceConnectedMs",
                "userServiceConnectedToIpcCallMs", "ipcCallToUserServiceReturnMs",
                "buttonToCaptureReturnMs", "returnToUiUpdateMs", "buttonToUiResultMs"
        };
        for (String key : timingKeys) copyIfPresent(parsed, timings, key, key);
        if (timings.length() > 0) report.put("timingsMs", timings);

        JSONObject foreground = new JSONObject();
        copyIfPresent(parsed, foreground, "packageName", "packageName");
        copyIfPresent(parsed, foreground, "activityName", "activityName");
        if (foreground.length() > 0) report.put("foreground", foreground);

        JSONObject metadata = new JSONObject();
        String xmpDuration = extractReportValue(text, "XMP_DURATION_NANOS=");
        if (xmpDuration != null) {
            try { metadata.put("writeDurationNanos", Long.parseLong(xmpDuration)); }
            catch (NumberFormatException ignored) { }
        }
        String verification = extractReportValue(text, "XMP_VERIFICATION_STATUS=");
        if (verification != null) metadata.put("verificationStatus", verification);
        if (metadata.length() > 0) {
            metadata.put("format", "XMP");
            report.put("metadata", metadata);
        }

        if (timerTriggered) {
            JSONObject timer = new JSONObject();
            if (timerDurationSeconds >= 1 && timerDurationSeconds <= 999) {
                timer.put("durationSeconds", timerDurationSeconds);
            }
            if (timerElapsedMillis >= 0L) timer.put("elapsedBeforeCaptureMillis", timerElapsedMillis);
            report.put("timer", timer);
        }

        byte[] data = report.toString(2).getBytes(StandardCharsets.UTF_8);
        if (data.length > MAX_REPORT_FILE_BYTES) {
            throw new IOException("Report exceeds the supported 2 MB size limit");
        }
        writeAtomically(destination, data);
        if (pending.exists()) pending.delete();
    }

    private static void writeAtomically(File destination, byte[] data) throws IOException {
        AtomicFile atomicFile = new AtomicFile(destination);
        FileOutputStream output = null;
        try {
            output = atomicFile.startWrite();
            output.write(data);
            output.getFD().sync();
            atomicFile.finishWrite(output);
        } catch (IOException e) {
            if (output != null) atomicFile.failWrite(output);
            throw e;
        }
    }

    private static void copyIfPresent(JSONObject source, JSONObject destination,
            String sourceKey, String destinationKey) throws Exception {
        if (source != null && source.has(sourceKey) && !source.isNull(sourceKey)) {
            destination.put(destinationKey, source.get(sourceKey));
        }
    }

    private static String resolveScreenshotPath(String suppliedPath, String reportText) {
        String[] candidates = new String[] {
                suppliedPath,
                extractReportValue(reportText, "FINAL_PATH="),
                extractReportValue(reportText, "CAPTURE_PATH=")
        };
        String firstUsable = null;
        for (String candidate : candidates) {
            if (candidate == null || candidate.trim().isEmpty()
                    || "null".equalsIgnoreCase(candidate.trim())
                    || "unavailable".equalsIgnoreCase(candidate.trim())) {
                continue;
            }
            String value = candidate.trim();
            if (firstUsable == null) firstUsable = value;
            try {
                File file = new File(value);
                if (file.isFile() && file.length() > 0L) {
                    return file.getCanonicalPath();
                }
            } catch (IOException ignored) {
                // Keep checking the remaining candidate paths.
            }
        }
        return firstUsable;
    }

    private static String normalizeSource(String source) {
        if (source == null || source.trim().isEmpty()) return "Unknown";
        String value = source.trim();
        if ("null".equalsIgnoreCase(value)) return "Unknown";
        if ("Main Activity".equalsIgnoreCase(value)) return "Main Activity";
        if ("Floating Overlay".equalsIgnoreCase(value)) return "Floating Overlay";
        if ("Assistant Timer".equalsIgnoreCase(value)) return "Assistant Timer";
        return value;
    }


    private static String normalizeStatus(String status) {
        String value = status == null ? "UNKNOWN" : status.trim().toUpperCase(Locale.US);
        if (!"SUCCESS".equals(value) && !"FAILED".equals(value)
                && !"INTERRUPTED".equals(value) && !"UNKNOWN".equals(value)) {
            return "UNKNOWN";
        }
        return value;
    }


    private static String formatFileSize(long bytes) {
        if (bytes < 1024L) return bytes + " B";
        if (bytes < 1024L * 1024L) {
            return String.format(Locale.US, "%.2f KB", bytes / 1024.0);
        }
        if (bytes < 1024L * 1024L * 1024L) {
            return String.format(Locale.US, "%.2f MB", bytes / (1024.0 * 1024.0));
        }
        return String.format(Locale.US, "%.2f GB",
                bytes / (1024.0 * 1024.0 * 1024.0));
    }

    private static String formatIsoTimestamp(long timestampMillis) {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US)
                .format(new Date(timestampMillis));
    }


    private static JSONObject readOptionalJson(File file) {
        if (file == null) return null;
        try (FileInputStream input = new AtomicFile(file).openRead()) {
            long length = input.getChannel().size();
            if (length <= 0L || length > MAX_REPORT_FILE_BYTES) return null;
            byte[] data = new byte[(int) length];
            int offset = 0;
            while (offset < data.length) {
                int count = input.read(data, offset, data.length - offset);
                if (count < 0) return null;
                offset += count;
            }
            JSONObject object = new JSONObject(new String(data, StandardCharsets.UTF_8));
            int schema = object.optInt("schemaVersion", -1);
            return schema == REPORT_SCHEMA_VERSION
                    || schema == LEGACY_REPORT_SCHEMA_VERSION ? object : null;
        } catch (Exception ignored) {
            return null;
        }
    }

    private static int extractReportInt(String reportText, String prefix) {
        long value = extractReportLong(reportText, prefix);
        return value < 0L || value > Integer.MAX_VALUE ? -1 : (int) value;
    }

    private static long extractReportLong(String reportText, String prefix) {
        if (reportText == null) return -1L;
        for (String line : reportText.split("\\r?\\n")) {
            if (line.startsWith(prefix)) {
                Matcher matcher = NUMBER_PATTERN.matcher(line.substring(prefix.length()));
                if (matcher.find()) {
                    try { return Long.parseLong(matcher.group()); }
                    catch (NumberFormatException ignored) { return -1L; }
                }
            }
        }
        return -1L;
    }

    private static double extractReportDouble(String reportText, String prefix) {
        if (reportText == null) return -1.0;
        for (String line : reportText.split("\\r?\\n")) {
            if (line.startsWith(prefix)) {
                Matcher matcher = NUMBER_PATTERN.matcher(line.substring(prefix.length()));
                if (matcher.find()) {
                    try { return Double.parseDouble(matcher.group()); }
                    catch (NumberFormatException ignored) { return -1.0; }
                }
            }
        }
        return -1.0;
    }

    private static String extractReportValue(String reportText, String prefix) {
        if (reportText == null) return null;
        for (String line : reportText.split("\\r?\\n")) {
            if (line.startsWith(prefix)) return line.substring(prefix.length()).trim();
        }
        return null;
    }

    private static JSONObject extractMetrics(String reportText, int compressionLevel)
            throws Exception {
        JSONObject metrics = new JSONObject();
        putMetric(metrics, "capturePreparationDurationMs",
                extractReportDouble(reportText, "Capture preparation duration: "));
        putMetric(metrics, "rawCaptureDurationMs",
                extractReportDouble(reportText, "Raw capture duration: "));
        putMetric(metrics, "pngEncodingDurationMs",
                extractReportDouble(reportText, "PNG encoding duration: "));
        putMetric(metrics, "userServiceCallTotalMs",
                extractReportDouble(reportText, "UserService call total: "));
        putMetric(metrics, "floatingCaptureDurationMs",
                extractReportDouble(reportText, "Floating capture duration: "));
        putMetric(metrics, "buttonToScheduleMs",
                extractReportDouble(reportText, "Button → scheduleScreenshot(): "));
        double bindDuration = extractReportDouble(reportText, "Button → bindUserService(): ");
        if (bindDuration < 0.0) {
            bindDuration = extractReportDouble(reportText, "Button → UserService bind attempt: ");
        }
        putMetric(metrics, "buttonToBindMs", bindDuration);
        putMetric(metrics, "buttonToUserServiceConnectedMs",
                extractReportDouble(reportText, "Button → UserService connected: "));
        putMetric(metrics, "userServiceConnectedToIpcCallMs",
                extractReportDouble(reportText, "UserService connected → IPC call: "));
        putMetric(metrics, "ipcCallToUserServiceReturnMs",
                extractReportDouble(reportText, "IPC call → UserService return: "));
        double captureReturn = extractReportDouble(reportText, "Button → return: ");
        if (captureReturn < 0.0) {
            captureReturn = extractReportDouble(reportText, "Button → SUCCESS returned: ");
        }
        putMetric(metrics, "buttonToCaptureReturnMs", captureReturn);
        double returnToUi = extractReportDouble(reportText, "Return → UI update: ");
        if (returnToUi < 0.0) {
            returnToUi = extractReportDouble(reportText, "SUCCESS → UI update: ");
        }
        putMetric(metrics, "returnToUiUpdateMs", returnToUi);
        putMetric(metrics, "buttonToUiResultMs",
                extractReportDouble(reportText, "Button → UI result: "));
        putMetric(metrics, "rawRgbaBytes",
                extractReportLong(reportText, "Raw RGBA bytes: "));
        putMetric(metrics, "pngBytes",
                extractReportLong(reportText, "PNG bytes: "));
        metrics.put("compressionLevel", compressionLevel);
        String packageName = extractReportValue(reportText, "PACKAGE_NAME=");
        String activityName = extractReportValue(reportText, "ACTIVITY_NAME=");
        if (packageName != null) metrics.put("packageName", packageName);
        if (activityName != null) metrics.put("activityName", activityName);
        String dimensions = extractReportValue(reportText, "Screen dimensions: ");
        if (dimensions != null) {
            String[] parts = dimensions.split("x", 2);
            if (parts.length == 2) {
                try {
                    metrics.put("screenWidth", Long.parseLong(parts[0].trim()));
                    metrics.put("screenHeight", Long.parseLong(parts[1].trim()));
                } catch (NumberFormatException ignored) {
                    // Ignore malformed dimension metadata.
                }
            }
        }
        String pixelFormat = extractReportValue(reportText, "Screencap pixel format: ");
        if (pixelFormat != null) {
            try { metrics.put("screencapPixelFormat", Long.parseLong(pixelFormat)); }
            catch (NumberFormatException ignored) { }
        }
        return metrics;
    }

    private static JSONObject createNotificationPreviewRecord(String status)
            throws Exception {
        JSONObject preview = new JSONObject();
        preview.put("status", status);
        preview.put("format", "JPEG");
        preview.put("processing", "asynchronous");
        preview.put("maximumDimensionPx", 512);
        preview.put("bitmapConfig", "RGB_565");
        preview.put("quality", 82);
        preview.put("maximumBytes", 512 * 1024);
        preview.put("scope", "latest screenshot notification only");
        return preview;
    }

    private JSONObject buildCaptureDiagnosticsSafely(String captureId) {
        try {
            return buildCaptureDiagnostics(captureId);
        } catch (Exception e) {
            JSONObject unavailable = new JSONObject();
            try {
                unavailable.put("available", false);
                unavailable.put("loggingEnabledAtSave", isDiagnosticLoggingEnabled());
                unavailable.put("eventCount", 0);
                unavailable.put("includedEventCount", 0);
                unavailable.put("eventsTruncated", false);
                unavailable.put("error", e.getClass().getSimpleName() + ": "
                        + (e.getMessage() == null ? "Diagnostic history could not be read" : e.getMessage()));
            } catch (Exception ignored) { }
            return unavailable;
        }
    }

    private JSONObject buildCaptureDiagnostics(String captureId) throws Exception {
        JSONArray included = new JSONArray();
        int total = 0;
        final int maximumIncludedEvents = 80;
        final int maximumDetailCharacters = 4096;
        final int maximumScanBytes = 512 * 1024;
        long sourceBytes = diagnosticEventsFile.isFile() ? diagnosticEventsFile.length() : 0L;
        int bytesToRead = (int) Math.min(sourceBytes, (long) maximumScanBytes);
        if (bytesToRead > 0) {
            byte[] data = new byte[bytesToRead];
            try (RandomAccessFile input = new RandomAccessFile(diagnosticEventsFile, "r")) {
                input.seek(sourceBytes - bytesToRead);
                input.readFully(data);
            }
            String raw = new String(data, StandardCharsets.UTF_8);
            if (sourceBytes > bytesToRead) {
                int firstLineBreak = raw.indexOf('\n');
                raw = firstLineBreak >= 0 ? raw.substring(firstLineBreak + 1) : "";
            }
            for (String line : raw.split("\\n")) {
                if (line.isEmpty()) continue;
                try {
                    JSONObject event = new JSONObject(line);
                    if (!captureId.equals(event.optString("captureId", ""))
                            || !isCurrentDiagnosticEvent(event)) continue;
                    total++;
                    JSONObject compact = new JSONObject();
                    copyIfPresent(event, compact, "eventId", "eventId");
                    copyIfPresent(event, compact, "timestampMillis", "timestampMillis");
                    copyIfPresent(event, compact, "severity", "severity");
                    copyIfPresent(event, compact, "category", "category");
                    copyIfPresent(event, compact, "event", "event");
                    JSONObject details = event.optJSONObject("details");
                    if (details != null) {
                        String encoded = details.toString();
                        if (encoded.length() <= maximumDetailCharacters) {
                            compact.put("details", details);
                        } else {
                            compact.put("detailsText",
                                    encoded.substring(0, maximumDetailCharacters));
                            compact.put("detailsTruncated", true);
                        }
                    }
                    if (included.length() == maximumIncludedEvents) {
                        JSONArray trimmed = new JSONArray();
                        for (int i = 1; i < included.length(); i++) {
                            trimmed.put(included.get(i));
                        }
                        included = trimmed;
                    }
                    included.put(compact);
                } catch (Exception malformed) {
                    // A malformed diagnostic line must not prevent a report from being saved.
                }
            }
        }
        boolean scanWindowLimited = sourceBytes > maximumScanBytes;
        JSONObject diagnostics = new JSONObject();
        diagnostics.put("available", true);
        diagnostics.put("scope", "matching events already persisted when the capture report was saved");
        diagnostics.put("snapshotAtMillis", System.currentTimeMillis());
        diagnostics.put("loggingEnabledAtSave", isDiagnosticLoggingEnabled());
        diagnostics.put("eventCount", total);
        diagnostics.put("includedEventCount", included.length());
        diagnostics.put("eventsTruncated", total > included.length() || scanWindowLimited);
        diagnostics.put("scanWindowBytes", bytesToRead);
        diagnostics.put("scanWindowLimited", scanWindowLimited);
        diagnostics.put("events", included);
        return diagnostics;
    }

    private static void putMetric(JSONObject object, String key, double value)
            throws Exception {
        if (value >= 0.0 && !Double.isNaN(value) && !Double.isInfinite(value)) {
            object.put(key, value);
        }
    }

    private static void putMetric(JSONObject object, String key, long value)
            throws Exception {
        if (value >= 0L) object.put(key, value);
    }

    public synchronized List<JSONObject> listReports() throws Exception {
        List<JSONObject> reports = new ArrayList<>();
        File[] files = reportsDirectory.listFiles((directory, name) ->
                name.startsWith("capture_")
                        && (name.endsWith(".json") || name.endsWith(".json.bak")));
        if (files == null) return reports;

        int skippedRecords = 0;
        StringBuilder skippedSignature = new StringBuilder();
        Set<String> visitedReports = new HashSet<>();
        for (File candidate : files) {
            File file = candidate.getName().endsWith(".json.bak")
                    ? new File(reportsDirectory,
                        candidate.getName().substring(0, candidate.getName().length() - 4))
                    : candidate;
            if (!visitedReports.add(file.getName())) continue;
            try {
                byte[] data;
                try (FileInputStream input = new AtomicFile(file).openRead()) {
                    long length = input.getChannel().size();
                    if (length > MAX_REPORT_FILE_BYTES) {
                        skippedRecords++;
                        skippedSignature.append(file.getName()).append(":oversized-")
                                .append(length).append(';');
                        continue;
                    }
                    data = new byte[(int) length];
                    int offset = 0;
                    while (offset < data.length) {
                        int count = input.read(data, offset, data.length - offset);
                        if (count < 0) throw new IOException("Incomplete report file");
                        offset += count;
                    }
                }
                String rawJson = new String(data, StandardCharsets.UTF_8);
                JSONObject report = new JSONObject(rawJson);
                if (!isCurrentReport(report)) {
                    skippedRecords++;
                    skippedSignature.append(file.getName()).append(":unsupported-schema-")
                            .append(report.optInt("schemaVersion", -1)).append(';');
                    continue;
                }
                report.put("__rawJson", rawJson);
                addCurrentReportDisplayFields(report);
                reports.add(report);
            } catch (Exception ignored) {
                skippedRecords++;
                skippedSignature.append(file.getName()).append(":unreadable;");
            }
        }

        Collections.sort(reports, (first, second) -> {
            int byTime = Long.compare(second.optLong("createdAtMillis"),
                    first.optLong("createdAtMillis"));
            if (byTime != 0) return byTime;
            return second.optString("captureId").compareTo(first.optString("captureId"));
        });

        String signature = skippedSignature.toString();
        if (!signature.equals(lastSkippedReportSignature)) {
            if (skippedRecords > 0) {
                try {
                    appendEvent(null, "REPORT_RECORDS_SKIPPED",
                            "Skipped " + skippedRecords
                                    + " unsupported, unreadable, or oversized report record(s): "
                                    + signature);
                } catch (Exception ignored) {
                    // A damaged log must not hide the remaining readable reports.
                }
            }
            lastSkippedReportSignature = signature;
        }
        return reports;
    }

    private static boolean isCurrentReport(JSONObject report) {
        int schema = report == null ? -1 : report.optInt("schemaVersion", -1);
        return report != null
                && (schema == REPORT_SCHEMA_VERSION || schema == LEGACY_REPORT_SCHEMA_VERSION)
                && "screenshot-capture-report".equals(report.optString("format"));
    }

    private static void addCurrentReportDisplayFields(JSONObject report) throws Exception {
        JSONObject category = report.optJSONObject("category");
        JSONObject screenshot = report.optJSONObject("screenshot");
        JSONObject image = report.optJSONObject("imageEncoding");
        JSONObject timings = report.optJSONObject("timingsMs");
        JSONObject foreground = report.optJSONObject("foreground");
        if (category != null) {
            report.put("categoryId", category.optString("id", ""));
            report.put("categoryName", category.optString("name", "Default"));
            String categoryPath = category.optString("path", "");
            if (categoryPath.isEmpty()) {
                JSONObject screenshotForPath = report.optJSONObject("screenshot");
                String screenshotPath = screenshotForPath == null ? "" : screenshotForPath.optString("path", "");
                if (!screenshotPath.isEmpty()) {
                    File screenshotFile = new File(screenshotPath);
                    categoryPath = screenshotFile.getParent() == null ? "" : screenshotFile.getParent();
                }
            }
            report.put("categoryPath", categoryPath);
        }
        if (screenshot != null) {
            String path = screenshot.optString("path", "");
            report.put("screenshotPath", path);
            if (!path.isEmpty()) {
                File file = new File(path);
                report.put("screenshotName", file.getName());
                report.put("screenshotMimeType", "image/png");
                report.put("screenshotExists", file.isFile());
                if (file.isFile()) {
                    long bytes = file.length();
                    report.put("screenshotSizeBytes", bytes);
                    report.put("screenshotSizeFormatted", formatFileSize(bytes));
                    report.put("categoryPath", file.getParent() == null ? "" : file.getParent());
                }
            }
        }
        if (image != null) {
            report.put("compressionLevel", image.optInt("compressionLevel", 1));
            JSONObject metrics = new JSONObject();
            copyIfPresent(image, metrics, "width", "screenWidth");
            copyIfPresent(image, metrics, "height", "screenHeight");
            copyIfPresent(image, metrics, "pixelFormat", "screencapPixelFormat");
            copyIfPresent(image, metrics, "rawPixelBytes", "rawRgbaBytes");
            copyIfPresent(image, metrics, "encodedBytes", "pngBytes");
            if (timings != null) {
                JSONArray names = timings.names();
                if (names != null) for (int i = 0; i < names.length(); i++) {
                    String key = names.getString(i);
                    metrics.put(key, timings.get(key));
                }
            }
            if (foreground != null) {
                copyIfPresent(foreground, metrics, "packageName", "packageName");
                copyIfPresent(foreground, metrics, "activityName", "activityName");
            }
            report.put("metrics", metrics);
        }
    }

    public synchronized JSONObject getReport(String captureId)
            throws Exception {

        if (captureId == null || !captureId.matches(
                "[a-fA-F0-9-]{36}")) {
            throw new IllegalArgumentException("Invalid capture ID");
        }

        File file = new File(
                reportsDirectory, "capture_" + captureId + ".json");

        File backup = new File(file.getAbsolutePath() + ".bak");
        if (!file.isFile() && !backup.isFile()) {
            return null;
        }
        byte[] data;

        try (FileInputStream input = new AtomicFile(file).openRead()) {
            long length = input.getChannel().size();
            if (length > MAX_REPORT_FILE_BYTES) {
                throw new IOException("Report file exceeds the supported size limit");
            }
            data = new byte[(int) length];
            int offset = 0;
            while (offset < data.length) {
                int count = input.read(data, offset, data.length - offset);
                if (count < 0) throw new IOException("Incomplete report file");
                offset += count;
            }
        }

        JSONObject report = new JSONObject(new String(data, StandardCharsets.UTF_8));
        if (!isCurrentReport(report)) {
            throw new IOException("Unsupported capture report format");
        }
        return report;
    }

    /**
     * Update the notification preview outcome after thumbnail work completes.
     * The update is written to the pending journal if the final report has not
     * yet been committed, avoiding a race with the app-process capture report.
     */
    public synchronized void updateNotificationPreview(
            String captureId, String status, long processingDurationMs,
            long generatedBytes, String detail) throws Exception {
        if (captureId == null || !captureId.matches("[a-fA-F0-9-]{36}")) {
            throw new IllegalArgumentException("Invalid capture ID");
        }
        if (!"READY".equals(status) && !"UNAVAILABLE".equals(status)
                && !"NOT_APPLICABLE".equals(status)) {
            throw new IllegalArgumentException("Invalid notification preview status");
        }
        if (processingDurationMs < 0L || generatedBytes < 0L) {
            throw new IllegalArgumentException("Invalid notification preview metrics");
        }
        File completed = new File(reportsDirectory, "capture_" + captureId + ".json");
        File pending = new File(reportsDirectory, "pending_" + captureId + ".json");
        JSONObject record;
        File destination;
        if (completed.isFile() || new File(completed.getAbsolutePath() + ".bak").isFile()) {
            record = getReport(captureId);
            destination = completed;
        } else {
            record = readOptionalJson(pending);
            destination = pending;
        }
        if (record == null || !destination.isFile()) {
            throw new IOException("Capture report or pending journal was not found");
        }
        JSONObject preview = record.optJSONObject("notificationPreview");
        if (preview == null) preview = createNotificationPreviewRecord("PENDING");
        preview.put("status", status);
        preview.put("processingDurationMs", processingDurationMs);
        preview.put("generatedBytes", generatedBytes);
        preview.put("updatedAtMillis", System.currentTimeMillis());
        String safeDetail = detail == null ? "" : detail.trim();
        if (safeDetail.length() > 500) safeDetail = safeDetail.substring(0, 500);
        if (!safeDetail.isEmpty()) preview.put("detail", safeDetail);
        record.put("notificationPreview", preview);
        writeAtomically(destination,
                record.toString(2).getBytes(StandardCharsets.UTF_8));
    }

    /** Diagnostics are enabled by default until the user explicitly pauses them. */
    public synchronized boolean isDiagnosticLoggingEnabled() {
        return !diagnosticsPausedFile.exists();
    }

    /**
     * Pausing creates the marker first, then writes the final pause event.
     * Resuming records its transition event before removing the marker.
     */
    public synchronized boolean setDiagnosticLoggingEnabled(boolean enabled) throws Exception {
        boolean currentlyEnabled = isDiagnosticLoggingEnabled();
        if (currentlyEnabled == enabled) return currentlyEnabled;

        if (!enabled) {
            if (!diagnosticsPausedFile.createNewFile() && !diagnosticsPausedFile.exists()) {
                throw new IOException("Could not persist the diagnostics-paused setting");
            }
            try {
                appendEvent(null, "DIAGNOSTIC_LOGGING_PAUSED",
                        "Diagnostic event logging was paused by the user.");
            } catch (Exception e) {
                diagnosticsPausedFile.delete();
                throw e;
            }
        } else {
            // Record the resume marker while ordinary events are still blocked.
            appendEvent(null, "DIAGNOSTIC_LOGGING_RESUMED",
                    "Diagnostic event logging was resumed by the user.");
            if (diagnosticsPausedFile.exists() && !diagnosticsPausedFile.delete()) {
                // Keep the final event consistent with the still-paused state.
                appendEvent(null, "DIAGNOSTIC_LOGGING_PAUSED",
                        "Resume failed because the pause setting could not be removed.");
                throw new IOException("Could not remove the diagnostics-paused setting");
            }
        }
        return enabled;
    }

    public synchronized void appendEvent(
            String captureId,
            String event,
            String details) throws Exception {

        String eventName = event == null || event.trim().isEmpty()
                ? "UNKNOWN_EVENT" : event.trim();
        if (!isDiagnosticLoggingEnabled()
                && !"DIAGNOSTIC_LOGGING_PAUSED".equals(eventName)
                && !"DIAGNOSTIC_LOGGING_RESUMED".equals(eventName)) return;
        long now = System.currentTimeMillis();
        JSONObject object = new JSONObject();
        object.put("format", "screenshot-diagnostic-event");
        object.put("schemaVersion", DIAGNOSTIC_EVENT_SCHEMA_VERSION);
        object.put("eventId", UUID.randomUUID().toString());
        object.put("timestampMillis", now);
        object.put("elapsedRealtimeMillis", SystemClock.elapsedRealtime());
        if (captureId != null && !captureId.trim().isEmpty()) object.put("captureId", captureId);
        object.put("severity", inferEventSeverity(eventName));
        object.put("category", inferEventCategory(eventName));
        object.put("event", eventName);
        object.put("processId", android.os.Process.myPid());
        object.put("threadName", Thread.currentThread().getName());
        object.put("appVersionName", BuildConfig.VERSION_NAME);
        object.put("appVersionCode", BuildConfig.VERSION_CODE);
        object.put("androidApiLevel", android.os.Build.VERSION.SDK_INT);
        object.put("deviceManufacturer", android.os.Build.MANUFACTURER);
        object.put("deviceModel", android.os.Build.MODEL);

        String safeDetails = details == null ? "" : details.trim();
        JSONObject structuredDetails = new JSONObject();
        if (safeDetails.startsWith("{")) {
            try {
                structuredDetails = new JSONObject(safeDetails);
            } catch (Exception ignored) {
                structuredDetails.put("message", safeDetails);
            }
        } else {
            for (String part : safeDetails.split(";")) {
                int separator = part.indexOf('=');
                if (separator > 0 && separator < part.length() - 1) {
                    String key = part.substring(0, separator).trim();
                    String value = part.substring(separator + 1).trim();
                    if (key.isEmpty() || value.isEmpty()) continue;
                    try {
                        if ("true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value)) {
                            structuredDetails.put(key, Boolean.parseBoolean(value));
                        } else if (value.matches("-?[0-9]+")) {
                            structuredDetails.put(key, Long.parseLong(value));
                        } else if (value.matches("-?[0-9]+\\.[0-9]+")) {
                            structuredDetails.put(key, Double.parseDouble(value));
                        } else {
                            structuredDetails.put(key, value);
                        }
                    } catch (Exception ignored) {
                        structuredDetails.put(key, value);
                    }
                }
            }
            if (structuredDetails.length() == 0 && !safeDetails.isEmpty()) {
                structuredDetails.put("message", safeDetails);
            }
        }
        if (structuredDetails.length() > 0) object.put("details", structuredDetails);

        // Keep one append-only NDJSON history. Do not rotate or reject it
        // based on file size: every successful append remains in this file.
        byte[] data = (object.toString() + "\n").getBytes(StandardCharsets.UTF_8);
        try (FileOutputStream output = new FileOutputStream(diagnosticEventsFile, true)) {
            output.write(data);
            output.getFD().sync();
        }
    }

    /**
     * Returns the exact bytes of the active NDJSON file as UTF-8 text.
     * No formatting, parsing, or re-serialization is performed.
     */
    public synchronized String readDiagnosticEventsRaw() throws IOException {
        if (!diagnosticEventsFile.isFile()) return "";
        if (diagnosticEventsFile.length() > Integer.MAX_VALUE) {
            throw new IOException("Diagnostic file is too large for a single in-memory text view");
        }
        StringBuilder raw = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(diagnosticEventsFile), StandardCharsets.UTF_8))) {
            char[] buffer = new char[8192];
            int count;
            while ((count = reader.read(buffer)) != -1) {
                raw.append(buffer, 0, count);
            }
        }
        return raw.toString();
    }

    /** File length is read separately so Binder transfers can be chunked. */
    public synchronized long getDiagnosticEventsRawSize() {
        return diagnosticEventsFile.isFile() ? diagnosticEventsFile.length() : 0L;
    }

    /**
     * Reads a bounded byte range from the active NDJSON file. Callers should
     * use chunks well below Binder's transaction limit and decode only after
     * assembling the complete UTF-8 byte sequence.
     */
    public synchronized byte[] readDiagnosticEventsRawChunk(long offset, int maxBytes)
            throws IOException {
        if (offset < 0L || maxBytes < 1 || maxBytes > 48 * 1024) {
            throw new IllegalArgumentException("Invalid raw diagnostic chunk range");
        }
        if (!diagnosticEventsFile.isFile() || offset >= diagnosticEventsFile.length()) {
            return new byte[0];
        }
        int count = (int) Math.min((long) maxBytes, diagnosticEventsFile.length() - offset);
        byte[] data = new byte[count];
        try (RandomAccessFile input = new RandomAccessFile(diagnosticEventsFile, "r")) {
            input.seek(offset);
            input.readFully(data);
        }
        return data;
    }

    private static String inferEventSeverity(String event) {
        String value = event.toUpperCase(Locale.US);
        if (value.contains("FAILED") || value.contains("FAILURE")
                || value.contains("ERROR") || value.contains("EXCEPTION")
                || value.contains("MISSING") || value.contains("INVALID")
                || value.contains("CORRUPT") || value.contains("INCOMPLETE")
                || value.contains("UNAVAILABLE") || value.contains("TIMEOUT")
                || value.contains("DENIED") || value.contains("SKIPPED")
                || value.contains("REJECTED")) return "ERROR";
        if (value.contains("WARNING") || value.contains("FALLBACK")
                || value.contains("INTERRUPT") || value.contains("DISCONNECT")
                || value.contains("DEGRADED") || value.contains("RETRY")
                || value.contains("REBOUND") || value.contains("CONNECTION_LOST")
                || value.contains("BINDER_DIED") || value.contains("INVALIDATED")
                || value.contains("BLOCKED")) return "WARNING";
        return "INFO";
    }

    private static String inferEventCategory(String event) {
        String value = event.toUpperCase(Locale.US);
        if (value.contains("USER_SERVICE") || value.contains("SHIZUKU")
                || value.contains("BINDER")) return "SERVICE_CONNECTION";
        if (value.contains("OVERLAY") || value.contains("TIMER")) return "AUTOMATION";
        if (value.contains("CAPTURE") || value.contains("SCREENCAP")
                || value.contains("PNG_ENCODING")) return "CAPTURE";
        if (value.contains("DIAGNOSTIC")) return "DIAGNOSTICS";
        if (value.contains("REPORT") || value.contains("EXPORT")
                || value.contains("STORAGE")) return "REPORT_STORAGE";
        if (value.contains("RECOVERY") || value.contains("PENDING")) return "RECOVERY";
        return "SYSTEM";
    }

    private File[] getDiagnosticEventFiles() {
        File[] archives = rootDirectory.listFiles((directory, name) ->
                name.startsWith("diagnostic-events-") && name.endsWith(".ndjson"));
        List<File> ordered = new ArrayList<>();
        if (archives != null) {
            List<File> sortedArchives = new ArrayList<>();
            Collections.addAll(sortedArchives, archives);
            Collections.sort(sortedArchives, Comparator.comparing(File::getName));
            ordered.addAll(sortedArchives);
        }
        if (diagnosticEventsFile.isFile()) ordered.add(diagnosticEventsFile);
        return ordered.toArray(new File[0]);
    }

    private static boolean isCurrentDiagnosticEvent(JSONObject event) {
        return event != null
                && event.optInt("schemaVersion", -1) == DIAGNOSTIC_EVENT_SCHEMA_VERSION
                && "screenshot-diagnostic-event".equals(event.optString("format"));
    }

    public synchronized String buildAllLogsJson() throws Exception {
        JSONArray events = new JSONArray();
        JSONArray unparsedLines = new JSONArray();
        File[] sources = getDiagnosticEventFiles();
        for (File source : sources) {
            if (!source.isFile()) continue;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(source), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        JSONObject event = new JSONObject(line);
                        if (isCurrentDiagnosticEvent(event)) events.put(event);
                    } catch (Exception ignored) {
                        unparsedLines.put(line);
                    }
                }
            }
        }
        JSONObject archive = new JSONObject();
        long exportedAt = System.currentTimeMillis();
        archive.put("format", "screenshot-diagnostics-archive");
        archive.put("schemaVersion", 1);
        archive.put("exportedAtMillis", exportedAt);
        archive.put("diagnosticEvents", events);
        archive.put("unparsedLines", unparsedLines);
        return archive.toString(2);
    }

    /**
     * Returns recent stored diagnostic events as a JSON envelope for the UI.
     * The on-disk NDJSON event records are read-only here and are not rewritten.
     */
    public synchronized String buildRecentDiagnosticEventsJson(int requestedLimit)
            throws IOException {
        int limit = Math.max(1, Math.min(requestedLimit, 500));
        List<JSONObject> recent = new ArrayList<>();
        JSONArray malformedLines = new JSONArray();
        int scanned = 0;
        int malformedCount = 0;

        for (File source : getDiagnosticEventFiles()) {
            if (!source.isFile()) continue;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(source), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        JSONObject event = new JSONObject(line);
                        if (!isCurrentDiagnosticEvent(event)) continue;
                        // Preserve the original on-disk line for the raw-event viewer.
                        event.put("__rawLine", line);
                        scanned++;
                        recent.add(event);
                        if (recent.size() > limit) recent.remove(0);
                    } catch (Exception malformed) {
                        malformedCount++;
                        if (malformedLines.length() < 20) {
                            malformedLines.put(line.substring(0, Math.min(line.length(), 2048)));
                        }
                    }
                }
            }
        }

        JSONArray events = new JSONArray();
        for (JSONObject event : recent) events.put(event);

        JSONObject result = new JSONObject();
        try {
            result.put("format", "screenshot-diagnostic-events");
            result.put("schemaVersion", 1);
            result.put("eventSchemaVersion", DIAGNOSTIC_EVENT_SCHEMA_VERSION);
            result.put("requestedLimit", limit);
            result.put("scannedCurrentEvents", scanned);
            result.put("returnedEvents", events.length());
            result.put("malformedLineCount", malformedCount);
            result.put("events", events);
            result.put("malformedLines", malformedLines);
            result.put("historyExport", "Export All Logs");
        } catch (org.json.JSONException e) {
            throw new IOException("Could not build diagnostic event response", e);
        }
        return result.toString();
    }

    public synchronized String buildRecentDiagnosticEventsLog(int requestedLimit)
            throws IOException {
        int limit = Math.max(1, Math.min(requestedLimit, 500));
        List<String> recent = new ArrayList<>();
        int scannedEvents = 0;
        int errorEvents = 0;
        int warningEvents = 0;
        int infoEvents = 0;
        File[] sources = getDiagnosticEventFiles();
        for (File source : sources) {
            if (!source.isFile()) continue;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(source), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    StringBuilder block = new StringBuilder();
                    try {
                        JSONObject event = new JSONObject(line);
                        if (!isCurrentDiagnosticEvent(event)) continue;
                        scannedEvents++;
                        String eventSeverity = event.optString("severity", "INFO");
                        if ("ERROR".equals(eventSeverity)) errorEvents++;
                        else if ("WARNING".equals(eventSeverity)) warningEvents++;
                        else infoEvents++;
                        block.append('[').append(formatIsoTimestamp(event.optLong("timestampMillis"))).append("] ")
                                .append(event.optString("severity", "INFO")).append(" / ")
                                .append(event.optString("category", "SYSTEM")).append(" / ")
                                .append(event.optString("event", "UNKNOWN")).append('\n');
                        if (event.has("captureId") && !event.isNull("captureId")) {
                            block.append("  Capture: ").append(event.optString("captureId")).append('\n');
                        }
                        if (event.has("elapsedRealtimeMillis")) {
                            block.append("  Uptime: ").append(event.optLong("elapsedRealtimeMillis"))
                                    .append(" ms; PID: ").append(event.optInt("processId"))
                                    .append("; Thread: ").append(event.optString("threadName", "unknown"))
                                    .append('\n');
                        }
                        if (event.has("appVersionName") || event.has("androidApiLevel")) {
                            block.append("  Environment: app v")
                                    .append(event.optString("appVersionName", "unknown"))
                                    .append(" (code ").append(event.optInt("appVersionCode", -1))
                                    .append("); Android API ").append(event.optInt("androidApiLevel", -1))
                                    .append("; device ")
                                    .append(event.optString("deviceManufacturer", "unknown"))
                                    .append(' ').append(event.optString("deviceModel", "unknown"))
                                    .append('\n');
                        }
                        JSONObject details = event.optJSONObject("details");
                        if (details != null) {
                            block.append("  Structured data: ").append(details.toString(2)).append('\n');
                        }
                    } catch (Exception malformed) {
                        block.append("[MALFORMED EVENT] ").append(line.substring(
                                0, Math.min(line.length(), 2048))).append('\n');
                    }
                    recent.add(block.toString());
                    if (recent.size() > limit) recent.remove(0);
                }
            }
        }

        StringBuilder output = new StringBuilder();
        output.append("LATEST DIAGNOSTIC EVENTS (").append(recent.size())
                .append(" shown; maximum ").append(limit).append(")\n");
        output.append("Scanned: ").append(scannedEvents).append(" events · Errors: ")
                .append(errorEvents).append(" · Warnings: ").append(warningEvents)
                .append(" · Info: ").append(infoEvents).append('\n');
        output.append("Full history is preserved in Export All Logs.\n");
        output.append("==============================================\n");
        for (String event : recent) output.append(event).append('\n');
        if (recent.isEmpty()) output.append("No diagnostic events recorded.\n");
        return output.toString();
    }

    public synchronized String buildAllReportsJson() throws Exception {
        List<JSONObject> sourceReports = listReports();
        JSONArray reports = new JSONArray();
        for (JSONObject source : sourceReports) {
            reports.put(new JSONObject(source.optString("__rawJson", source.toString())));
        }
        JSONObject archive = new JSONObject();
        archive.put("format", "screenshot-report-archive");
        archive.put("schemaVersion", 1);
        archive.put("exportedAtMillis", System.currentTimeMillis());
        archive.put("reports", reports);
        return archive.toString(2);
    }

    /*
     * Export files are written directly into the shared screenshot
     * directory by the UserService. No MediaStore insertion is used.
     */
    public synchronized File exportTextFile(
            String displayName,
            String content) throws IOException {

        if (displayName == null
                || !displayName.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,180}")) {
            throw new IOException("Invalid export filename");
        }

        File destination = new File(rootDirectory, displayName);

        if (destination.exists()) {
            throw new IOException("Export already exists: " + displayName);
        }

        File temporary = new File(
                rootDirectory,
                "." + displayName + "." + UUID.randomUUID() + ".tmp");

        try {
            byte[] data = (content == null ? "" : content)
                    .getBytes(StandardCharsets.UTF_8);

            try (FileOutputStream output = new FileOutputStream(temporary)) {
                output.write(data);
                output.getFD().sync();
            }

            if (!temporary.renameTo(destination)) {
                throw new IOException("Could not finalize export file");
            }

            return destination;

        } catch (Exception e) {
            temporary.delete();

            if (e instanceof IOException) {
                throw (IOException) e;
            }

            throw new IOException("Export failed", e);
        }
    }

    public File getReportsDirectory() {
        return reportsDirectory;
    }
}
