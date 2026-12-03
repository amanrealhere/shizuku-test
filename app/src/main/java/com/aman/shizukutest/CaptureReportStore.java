package com.aman.shizukutest;

import android.content.Context;
import android.os.SystemClock;

import org.json.JSONObject;
import org.json.JSONArray;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.IOException;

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

    private static final int REPORT_SCHEMA_VERSION = 7;
    private static final int MAX_REPORT_FILE_BYTES = 2 * 1024 * 1024;
    private static final Pattern NUMBER_PATTERN = Pattern.compile("-?[0-9]+(?:\\.[0-9]+)?");

    private final File rootDirectory;
    private final File reportsDirectory;
    private final File diagnosticEventsFile;
    private static final long MAX_DIAGNOSTIC_FILE_BYTES = 5L * 1024L * 1024L;
    private String lastDamagedReportSignature;

    /*
     * Legacy constructor. MainActivity uses this only to read the
     * old private report history for one-time migration.
     */
    public CaptureReportStore(Context context) throws IOException {
        this(new File(context.getFilesDir(), "screenshot-history"));
    }

    /*
     * The UserService supplies the shared-storage root.
     *
     * For the Shizuku instance this is:
     * Pictures/Screenshot Test/
     *
     * For the legacy instance it remains:
     * app-private/files/screenshot-history/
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
            int compressionLevel) throws Exception {
        beginCapture(captureId, createdAtMillis, compressionLevel, "Unknown");
    }

    public synchronized void beginCapture(
            String captureId,
            long createdAtMillis,
            int compressionLevel,
            String source) throws Exception {
        beginCapture(captureId, createdAtMillis, compressionLevel,
                source, 0, 0L);
    }

    public synchronized void beginCapture(
            String captureId,
            long createdAtMillis,
            int compressionLevel,
            String source,
            int timerDurationSeconds,
            long timerElapsedMillis) throws Exception {
        beginCapture(captureId, createdAtMillis, compressionLevel, source,
                timerDurationSeconds, timerElapsedMillis, "", "", "");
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
        object.put("createdAtIso", formatIsoTimestamp(createdAtMillis));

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
                (directory, name) ->
                        name.startsWith("pending_") && name.endsWith(".json"));

        if (pendingFiles == null) {
            return 0;
        }

        int recovered = 0;

        for (File pending : pendingFiles) {
            JSONObject object;

            try {
                byte[] data;
                try (FileInputStream input = new FileInputStream(pending)) {
                    data = new byte[(int) pending.length()];
                    int offset = 0;

                    while (offset < data.length) {
                        int count = input.read(data, offset, data.length - offset);
                        if (count < 0) {
                            throw new IOException("Incomplete pending record");
                        }
                        offset += count;
                    }
                }

                object = new JSONObject(new String(data, StandardCharsets.UTF_8));

                String id = object.getString("captureId");
                long created = object.getLong("createdAtMillis");
                int compression = object.optInt("compressionLevel", 1);
                String source = object.optString("source", "Unknown");
                boolean timerTriggered = object.optBoolean(
                        "timerTriggered", "Assistant Timer".equals(source));
                int timerDurationSeconds = object.optInt("timerDurationSeconds", 0);
                long timerElapsedMillis = object.optLong("timerElapsedMillis", 0L);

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
                        source);

                recovered++;

            } catch (Exception e) {
                throw new IOException(
                        "Could not recover pending capture " + pending.getName(), e);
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
            String reportText) throws Exception {
        saveReport(captureId, createdAtMillis, status, screenshotPath,
                compressionLevel, reportText, "Unknown");
    }

    public synchronized void saveReport(
            String captureId,
            long createdAtMillis,
            String status,
            String screenshotPath,
            int compressionLevel,
            String reportText,
            String source) throws Exception {
        saveReport(captureId, createdAtMillis, status, screenshotPath,
                compressionLevel, reportText, source, "", "", "");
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
        if (!savedCategoryPath.isEmpty()) category.put("path", savedCategoryPath);
        report.put("category", category);

        String resolvedPath = resolveScreenshotPath(screenshotPath, text);
        JSONObject screenshot = new JSONObject();
        if (resolvedPath != null) {
            File file = new File(resolvedPath);
            screenshot.put("path", resolvedPath);
            screenshot.put("name", file.getName());
            screenshot.put("mimeType", "image/png");
            if (file.isFile()) screenshot.put("sizeBytes", file.length());
        }
        report.put("screenshot", screenshot);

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
        String verificationMessage = extractReportValue(text, "XMP_METADATA_SUCCESS=");
        if (verificationMessage != null) metadata.put("verificationMessage", verificationMessage);
        if (verificationMessage != null && verificationMessage.toLowerCase(Locale.US).contains("four properties")) {
            metadata.put("propertiesVerified", 4);
        }
        if (metadata.length() > 0) report.put("metadata", metadata);

        if (timerTriggered) {
            JSONObject timer = new JSONObject();
            if (timerDurationSeconds >= 1 && timerDurationSeconds <= 999) {
                timer.put("durationSeconds", timerDurationSeconds);
            }
            if (timerElapsedMillis >= 0L) timer.put("elapsedBeforeCaptureMillis", timerElapsedMillis);
            report.put("timer", timer);
        }

        File temporary = new File(reportsDirectory, ".tmp-" + UUID.randomUUID() + ".json");
        byte[] data = report.toString(2).getBytes(StandardCharsets.UTF_8);
        if (data.length > MAX_REPORT_FILE_BYTES) {
            throw new IOException("Report exceeds the supported 2 MB size limit");
        }
        try {
            try (FileOutputStream output = new FileOutputStream(temporary)) {
                output.write(data);
                output.getFD().sync();
            }
            if (!temporary.renameTo(destination)) {
                throw new IOException("Could not finalize report file");
            }
            if (pending.exists()) pending.delete();
        } catch (Exception e) {
            temporary.delete();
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

    private static void addScreenshotMetadata(JSONObject report, String path)
            throws Exception {
        if (path == null || path.trim().isEmpty()) return;
        File file = new File(path);
        report.put("screenshotName", file.getName());
        report.put("screenshotMimeType", "image/png");
        report.put("screenshotExists", file.isFile());
        if (file.isFile()) {
            long bytes = file.length();
            report.put("screenshotSizeBytes", bytes);
            report.put("screenshotSizeKb", bytes / 1024.0);
            report.put("screenshotSizeMb", bytes / (1024.0 * 1024.0));
            report.put("screenshotSizeFormatted", formatFileSize(bytes));
            report.put("screenshotLastModifiedMillis", file.lastModified());
        } else {
            report.remove("screenshotSizeBytes");
            report.remove("screenshotSizeKb");
            report.remove("screenshotSizeMb");
            report.remove("screenshotSizeFormatted");
            report.remove("screenshotLastModifiedMillis");
        }
    }

    private static String appendScreenshotFileDetails(String reportText, String path) {
        String text = reportText == null ? "" : reportText;
        if (path == null || path.trim().isEmpty()) return text;
        File file = new File(path);
        StringBuilder details = new StringBuilder();
        details.append("\n\nSCREENSHOT FILE DETAILS\n");
        details.append("File name: ").append(file.getName()).append('\n');
        details.append("File path: ").append(path).append('\n');
        details.append("File exists: ").append(file.isFile()).append('\n');
        if (file.isFile()) {
            details.append("File size: ").append(file.length()).append(" bytes (")
                    .append(formatFileSize(file.length())).append(")\n");
            details.append("Last modified: ")
                    .append(formatIsoTimestamp(file.lastModified())).append('\n');
        } else {
            details.append("File size: unavailable (file not found)\n");
        }
        return text + details.toString();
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

    private static String normalizeSource(String source) {
        if (source == null || source.trim().isEmpty()) return "Unknown";
        String value = source.trim();
        if ("null".equalsIgnoreCase(value)) return "Unknown";
        if ("Main Activity".equalsIgnoreCase(value)) return "Main Activity";
        if ("Floating Overlay".equalsIgnoreCase(value)) return "Floating Overlay";
        if ("Assistant Timer".equalsIgnoreCase(value)) return "Assistant Timer";
        if ("Legacy".equalsIgnoreCase(value)) return "Legacy";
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

    private static String formatIsoTimestamp(long timestampMillis) {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US)
                .format(new Date(timestampMillis));
    }

    private static JSONObject readOptionalJson(File file) {
        if (file == null || !file.isFile() || file.length() > MAX_REPORT_FILE_BYTES) {
            return null;
        }
        try (FileInputStream input = new FileInputStream(file)) {
            byte[] data = new byte[(int) file.length()];
            int offset = 0;
            while (offset < data.length) {
                int count = input.read(data, offset, data.length - offset);
                if (count < 0) return null;
                offset += count;
            }
            return new JSONObject(new String(data, StandardCharsets.UTF_8));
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
        putMetric(metrics, "buttonToBindMs",
                extractReportDouble(reportText, "Button → bindUserService(): "));
        putMetric(metrics, "buttonToUserServiceConnectedMs",
                extractReportDouble(reportText, "Button → UserService connected: "));
        putMetric(metrics, "userServiceConnectedToIpcCallMs",
                extractReportDouble(reportText, "UserService connected → IPC call: "));
        putMetric(metrics, "ipcCallToUserServiceReturnMs",
                extractReportDouble(reportText, "IPC call → UserService return: "));
        putMetric(metrics, "buttonToCaptureReturnMs",
                extractReportDouble(reportText, "Button → return: "));
        putMetric(metrics, "returnToUiUpdateMs",
                extractReportDouble(reportText, "Return → UI update: "));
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
                    // Keep the original report text if a legacy dimension line is malformed.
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

    private static JSONObject extractReportData(String reportText) throws Exception {
        JSONObject data = new JSONObject();
        if (reportText == null) return data;
        for (String line : reportText.split("\\r?\\n")) {
            String value = line.trim();
            if (value.isEmpty() || value.matches("[-=]{3,}")) continue;
            int separator = value.indexOf(": ");
            if (separator <= 0) separator = value.indexOf('=');
            if (separator <= 0) continue;
            String key = value.substring(0, separator).trim();
            String raw = value.substring(separator + (value.charAt(separator) == '=' ? 1 : 2)).trim();
            if (key.isEmpty() || raw.isEmpty()) continue;
            String normalized = key.toLowerCase(Locale.US);
            if (normalized.equals("device") || normalized.equals("android")
                    || normalized.contains("abi")) continue;
            if (data.has(key)) continue;
            if ("true".equalsIgnoreCase(raw) || "false".equalsIgnoreCase(raw)) {
                data.put(key, Boolean.parseBoolean(raw));
            } else {
                try {
                    if (raw.matches("-?[0-9]+")) data.put(key, Long.parseLong(raw));
                    else if (raw.matches("-?[0-9]+\\.[0-9]+")) data.put(key, Double.parseDouble(raw));
                    else data.put(key, raw);
                } catch (NumberFormatException ignored) {
                    data.put(key, raw);
                }
            }
        }
        return data;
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
                name.startsWith("capture_") && name.endsWith(".json"));
        if (files == null) return reports;

        int damagedRecords = 0;
        StringBuilder damagedSignature = new StringBuilder();
        for (File file : files) {
            if (file.length() > MAX_REPORT_FILE_BYTES) {
                damagedRecords++;
                damagedSignature.append(file.getName()).append(':').append(file.length()).append(';');
                continue;
            }
            try {
                byte[] data;
                try (FileInputStream input = new FileInputStream(file)) {
                    data = new byte[(int) file.length()];
                    int offset = 0;
                    while (offset < data.length) {
                        int count = input.read(data, offset, data.length - offset);
                        if (count < 0) throw new IOException("Incomplete report file");
                        offset += count;
                    }
                }
                JSONObject report = new JSONObject(new String(data, StandardCharsets.UTF_8));
                normalizeLegacyReportInMemory(report);
                // Strip obsolete device metadata from the in-memory view only.
                // Existing report files are never rewritten or migrated for this.
                report.remove("deviceManufacturer");
                report.remove("deviceModel");
                report.remove("androidRelease");
                report.remove("sdkInt");
                report.remove("primaryAbi");
                report.remove("deviceBuild");
                reports.add(report);
            } catch (Exception ignored) {
                damagedRecords++;
                damagedSignature.append(file.getName()).append(';');
            }
        }

        Collections.sort(reports, (first, second) -> {
            int byTime = Long.compare(second.optLong("createdAtMillis"),
                    first.optLong("createdAtMillis"));
            if (byTime != 0) return byTime;
            return second.optString("captureId").compareTo(first.optString("captureId"));
        });

        String signature = damagedSignature.toString();
        if (!signature.equals(lastDamagedReportSignature)) {
            if (damagedRecords > 0) {
                try {
                    appendEvent(null, "REPORT_RECORDS_SKIPPED",
                            "Skipped " + damagedRecords
                                    + " unreadable or oversized report record(s): " + signature);
                } catch (Exception ignored) {
                    // A damaged log must not hide the remaining readable reports.
                }
            }
            lastDamagedReportSignature = signature;
        }
        return reports;
    }

    private static void normalizeLegacyReportInMemory(JSONObject report)
            throws Exception {
        if (!report.has("schemaVersion")) report.put("schemaVersion", 1);
        String source = normalizeSource(!report.has("source") || report.isNull("source")
                ? "Legacy" : report.optString("source", "Legacy"));
        report.put("source", source);
        String legacyCategoryId = report.optString("categoryId", "");
        if (!report.has("categoryId") || report.isNull("categoryId")
                || "null".equalsIgnoreCase(legacyCategoryId.trim())) report.put("categoryId", "");
        String legacyCategoryName = report.optString("categoryName", "");
        if (!report.has("categoryName") || report.isNull("categoryName")
                || legacyCategoryName.trim().isEmpty()
                || "null".equalsIgnoreCase(legacyCategoryName.trim())) {
            report.put("categoryName", "Uncategorized");
        }
        String legacyCategoryPath = report.optString("categoryPath", "");
        if (!report.has("categoryPath") || report.isNull("categoryPath")
                || "null".equalsIgnoreCase(legacyCategoryPath.trim())) report.put("categoryPath", "");
        report.put("status", normalizeStatus(report.optString("status", "UNKNOWN")));
        String oldScreenshotPath = report.optString("screenshotPath", "");
        if (report.isNull("screenshotPath") || oldScreenshotPath.trim().isEmpty()
                || "null".equalsIgnoreCase(oldScreenshotPath.trim())) {
            report.remove("screenshotPath");
            report.put("screenshotExists", false);
        }

        boolean timerTriggered = "Assistant Timer".equals(source);
        report.put("timerTriggered", timerTriggered);
        if (timerTriggered) {
            if (!report.has("timerDurationSeconds") || report.isNull("timerDurationSeconds")) {
                int duration = extractReportInt(report.optString("reportText", ""),
                        "Configured timer duration: ");
                if (duration >= 1 && duration <= 999) report.put("timerDurationSeconds", duration);
                else report.remove("timerDurationSeconds");
            }
            if (!report.has("timerElapsedMillis") || report.isNull("timerElapsedMillis")) {
                long elapsed = extractReportLong(report.optString("reportText", ""),
                        "Timer elapsed before capture: ");
                if (elapsed >= 0L) report.put("timerElapsedMillis", elapsed);
                else report.remove("timerElapsedMillis");
            }
        } else {
            report.put("timerDurationSeconds", 0);
            report.put("timerElapsedMillis", 0L);
        }

        long createdAt = report.optLong("createdAtMillis", 0L);
        if (!report.has("createdAtIso") || report.isNull("createdAtIso")
                || "null".equalsIgnoreCase(report.optString("createdAtIso", "").trim())) {
            report.put("createdAtIso", formatIsoTimestamp(createdAt));
        }
        if (!report.has("savedAtMillis") || report.isNull("savedAtMillis")) {
            report.put("savedAtMillis", createdAt);
        }
        if (!report.has("savedAtIso") || report.isNull("savedAtIso")
                || "null".equalsIgnoreCase(report.optString("savedAtIso", "").trim())) {
            report.put("savedAtIso", formatIsoTimestamp(report.optLong("savedAtMillis", createdAt)));
        }
        if (!report.has("compressionLevel") || report.isNull("compressionLevel")) {
            report.put("compressionLevel", 1);
        }
        if (!report.has("metrics") || report.optJSONObject("metrics") == null) {
            report.put("metrics", extractMetrics(
                    report.optString("reportText", ""),
                    report.optInt("compressionLevel", 1)));
        }
        String legacyReportText = report.optString("reportText", "");
        if (report.optJSONObject("reportData") == null) {
            report.put("reportData", extractReportData(legacyReportText));
        }
        // Legacy text is consumed only to reconstruct structured fields in memory.
        // The source JSON file is not rewritten.
        report.remove("reportText");
        String legacyPath = report.optString("screenshotPath", "");
        if (report.isNull("screenshotName")
                || "null".equalsIgnoreCase(report.optString("screenshotName", "").trim())) {
            report.remove("screenshotName");
        }
        if (!legacyPath.trim().isEmpty() && !"null".equalsIgnoreCase(legacyPath)) {
            addScreenshotMetadata(report, legacyPath);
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

        if (!file.isFile()) {
            return null;
        }
        if (file.length() > MAX_REPORT_FILE_BYTES) {
            throw new IOException("Report file exceeds the supported size limit");
        }

        byte[] data;

        try (FileInputStream input = new FileInputStream(file)) {
            data = new byte[(int) file.length()];
            int offset = 0;

            while (offset < data.length) {
                int count = input.read(data, offset, data.length - offset);
                if (count < 0) {
                    throw new IOException("Incomplete report file");
                }
                offset += count;
            }
        }

        return new JSONObject(new String(data, StandardCharsets.UTF_8));
    }

    public synchronized void appendEvent(
            String captureId,
            String event,
            String details) throws Exception {

        String eventName = event == null || event.trim().isEmpty()
                ? "UNKNOWN_EVENT" : event.trim();
        String severity = inferEventSeverity(eventName);
        String category = inferEventCategory(eventName);
        long now = System.currentTimeMillis();

        JSONObject object = new JSONObject();
        object.put("schemaVersion", 4);
        object.put("eventId", UUID.randomUUID().toString());
        object.put("timestampMillis", now);
        object.put("timestampIso", formatIsoTimestamp(now));
        object.put("elapsedRealtimeMillis", SystemClock.elapsedRealtime());
        object.put("processId", android.os.Process.myPid());
        object.put("threadName", Thread.currentThread().getName());
        if (captureId != null && !captureId.trim().isEmpty()) {
            object.put("captureId", captureId);
        }
        object.put("severity", severity);
        object.put("category", category);
        object.put("event", eventName);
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
                    if (!key.isEmpty() && !value.isEmpty()) {
                        try { structuredDetails.put(key, value); } catch (Exception ignored) { }
                    }
                }
            }
            if (structuredDetails.length() == 0 && !safeDetails.isEmpty()) {
                structuredDetails.put("message", safeDetails);
            }
        }
        object.put("detailsJson", structuredDetails);
        object.put("timeZone", java.util.TimeZone.getDefault().getID());
        object.put("processUptimeMillis", SystemClock.elapsedRealtime());
        object.put("availableProcessors", Runtime.getRuntime().availableProcessors());
        object.put("heapUsedBytes", Runtime.getRuntime().totalMemory()
                - Runtime.getRuntime().freeMemory());
        object.put("heapMaxBytes", Runtime.getRuntime().maxMemory());
        object.put("threadPriority", Thread.currentThread().getPriority());

        if (diagnosticEventsFile.isFile()
                && diagnosticEventsFile.length() >= MAX_DIAGNOSTIC_FILE_BYTES) {
            File archive = new File(rootDirectory,
                    "diagnostic-events-" + now + "-" + UUID.randomUUID() + ".ndjson");
            if (!diagnosticEventsFile.renameTo(archive)) {
                throw new IOException("Could not rotate diagnostic event history");
            }
        }

        byte[] data = (object.toString() + "\n").getBytes(StandardCharsets.UTF_8);
        try (FileOutputStream output = new FileOutputStream(diagnosticEventsFile, true)) {
            output.write(data);
            output.getFD().sync();
        }
    }

    private static String inferEventSeverity(String event) {
        String value = event.toUpperCase(Locale.US);
        if (value.contains("FAILED") || value.contains("FAILURE")
                || value.contains("ERROR") || value.contains("EXCEPTION")
                || value.contains("MISSING") || value.contains("INVALID")
                || value.contains("CORRUPT") || value.contains("INCOMPLETE")
                || value.contains("UNAVAILABLE") || value.contains("TIMEOUT")
                || value.contains("DENIED") || value.contains("SKIPPED")) return "ERROR";
        if (value.contains("WARNING") || value.contains("FALLBACK")
                || value.contains("INTERRUPT") || value.contains("DISCONNECT")
                || value.contains("DEGRADED")) return "WARNING";
        return "INFO";
    }

    private static String inferEventCategory(String event) {
        String value = event.toUpperCase(Locale.US);
        if (value.contains("CAPTURE")) return "CAPTURE";
        if (value.contains("DIAGNOSTIC")) return "DIAGNOSTICS";
        if (value.contains("REPORT") || value.contains("EXPORT")
                || value.contains("LEGACY")) return "REPORT_STORAGE";
        if (value.contains("RECOVERY")) return "RECOVERY";
        return "SYSTEM";
    }

    private File[] getDiagnosticEventFiles() {
        File[] archives = rootDirectory.listFiles((directory, name) ->
                name.startsWith("diagnostic-events-") && name.endsWith(".ndjson"));
        List<File> ordered = new ArrayList<>();
        File legacyArchive = new File(rootDirectory, "diagnostic-events.previous.ndjson");
        if (legacyArchive.isFile()) ordered.add(legacyArchive);
        if (archives != null) {
            List<File> sortedArchives = new ArrayList<>();
            Collections.addAll(sortedArchives, archives);
            Collections.sort(sortedArchives, Comparator.comparing(File::getName));
            ordered.addAll(sortedArchives);
        }
        if (diagnosticEventsFile.isFile()) ordered.add(diagnosticEventsFile);
        return ordered.toArray(new File[0]);
    }

    public synchronized String buildAllLogsJson() throws Exception {
        JSONArray events = new JSONArray();
        File[] sources = getDiagnosticEventFiles();
        for (File source : sources) {
            if (!source.isFile()) continue;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(source), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        JSONObject event = new JSONObject(line);
                        event.remove("androidRelease");
                        event.remove("sdkInt");
                        event.remove("manufacturer");
                        event.remove("deviceModel");
                        event.remove("device");
                        event.remove("brand");
                        event.remove("androidBuildDisplay");
                        event.remove("abi");
                        String legacyDetails = event.optString("details", "");
                        if (event.optJSONObject("detailsJson") == null && !legacyDetails.isEmpty()) {
                            JSONObject structuredDetails = new JSONObject();
                            structuredDetails.put("message", legacyDetails);
                            event.put("detailsJson", structuredDetails);
                        }
                        event.remove("details");
                        events.put(event);
                    } catch (Exception ignored) {
                        // Invalid legacy lines are skipped in the structured archive.
                    }
                }
            }
        }
        JSONObject archive = new JSONObject();
        long exportedAt = System.currentTimeMillis();
        archive.put("schemaVersion", REPORT_SCHEMA_VERSION);
        archive.put("exportedAtMillis", exportedAt);
        archive.put("exportedAtIso", formatIsoTimestamp(exportedAt));
        archive.put("diagnosticEventCount", events.length());
        archive.put("diagnosticEvents", events);
        archive.put("captureReports", new JSONObject(buildAllReportsJson())
                .optJSONArray("reports"));
        return archive.toString(2);
    }

    public synchronized String buildAllDiagnosticEventsLog() throws IOException {
        if (getDiagnosticEventFiles().length == 0) {
            return "No diagnostic events recorded.\n";
        }
        StringBuilder output = new StringBuilder();
        output.append("DIAGNOSTIC EVENT HISTORY\n");
        output.append("All rotated segments are retained and included below.\n");
        output.append("CPUs: ").append(Runtime.getRuntime().availableProcessors()).append('\n');
        output.append("========================\n");
        File[] sources = getDiagnosticEventFiles();
        for (File source : sources) {
            if (!source.isFile()) continue;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(source), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        JSONObject event = new JSONObject(line);
                        output.append('[').append(event.optString("timestampIso",
                                Long.toString(event.optLong("timestampMillis")))).append("] ")
                                .append(event.optString("severity", "INFO")).append(" / ")
                                .append(event.optString("category", "SYSTEM")).append(" / ")
                                .append(event.optString("event", "UNKNOWN")).append('\n');
                        if (event.has("captureId") && !event.isNull("captureId")) {
                            output.append("  Capture: ").append(event.optString("captureId"))
                                    .append('\n');
                        }
                        if (event.has("elapsedRealtimeMillis")) {
                            output.append("  Uptime: ").append(event.optLong("elapsedRealtimeMillis"))
                                    .append(" ms; PID: ").append(event.optInt("processId"))
                                    .append("; Thread: ").append(event.optString("threadName", "unknown"))
                                    .append('\n');
                        }
                        JSONObject detailsJson = event.optJSONObject("detailsJson");
                        if (detailsJson != null) {
                            output.append("  Structured data: ")
                                    .append(detailsJson.toString(2).replace("\n", "\n                    "))
                                    .append('\n');
                        }
                        if (event.has("heapUsedBytes")) {
                            output.append("  Heap: ").append(event.optLong("heapUsedBytes"))
                                    .append(" / ").append(event.optLong("heapMaxBytes"))
                                    .append(" bytes\n");
                        }
                        output.append('\n');
                    } catch (Exception malformed) {
                        output.append("[MALFORMED EVENT] ").append(line).append('\n');
                    }
                }
            }
        }
        return output.toString();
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
                        scannedEvents++;
                        String eventSeverity = event.optString("severity", "INFO");
                        if ("ERROR".equals(eventSeverity)) errorEvents++;
                        else if ("WARNING".equals(eventSeverity)) warningEvents++;
                        else infoEvents++;
                        block.append('[').append(event.optString("timestampIso",
                                Long.toString(event.optLong("timestampMillis")))).append("] ")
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
                        JSONObject detailsJson = event.optJSONObject("detailsJson");
                        if (detailsJson != null) {
                            block.append("  Structured data: ").append(detailsJson.toString(2)).append('\n');
                        }
                        if (event.has("heapUsedBytes")) {
                            block.append("  Heap: ").append(event.optLong("heapUsedBytes"))
                                    .append(" / ").append(event.optLong("heapMaxBytes")).append(" bytes\n");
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
        int successful = 0;
        int failed = 0;
        int interrupted = 0;
        for (JSONObject source : sourceReports) {
            JSONObject report = new JSONObject(source.toString());
            // Keep legacy files untouched; omit obsolete device metadata from exports.
            report.remove("deviceManufacturer");
            report.remove("deviceModel");
            report.remove("androidRelease");
            report.remove("sdkInt");
            report.remove("primaryAbi");
            report.remove("deviceBuild");
            report.remove("manufacturer");
            report.remove("device");
            report.remove("brand");
            report.remove("androidBuildDisplay");
            report.remove("abi");
            String status = report.optString("status", "UNKNOWN");
            if ("SUCCESS".equals(status)) successful++;
            else if ("FAILED".equals(status)) failed++;
            else if ("INTERRUPTED".equals(status)) interrupted++;
            reports.put(report);
        }
        JSONObject archive = new JSONObject();
        long exportedAt = System.currentTimeMillis();
        archive.put("schemaVersion", REPORT_SCHEMA_VERSION);
        archive.put("exportedAtMillis", exportedAt);
        archive.put("exportedAtIso", formatIsoTimestamp(exportedAt));
        archive.put("totalReports", reports.length());
        JSONObject counts = new JSONObject();
        counts.put("successful", successful);
        counts.put("failed", failed);
        counts.put("interrupted", interrupted);
        archive.put("statusCounts", counts);
        archive.put("reports", reports);
        return archive.toString(2);
    }

    public synchronized String buildAllReportsLog() throws Exception {
        List<JSONObject> reports = listReports();
        StringBuilder output = new StringBuilder();
        long exportedAt = System.currentTimeMillis();
        output.append("SCREENSHOT APP — CAPTURE REPORT ARCHIVE\n");
        output.append("Exported: ").append(formatIsoTimestamp(exportedAt)).append('\n');
        output.append("Report schema: v4 (legacy records are normalized on read)\n");
        output.append("Total reports: ").append(reports.size()).append('\n');
        int successfulReports = 0;
        int failedReports = 0;
        int interruptedReports = 0;
        for (JSONObject report : reports) {
            String status = report.optString("status", "UNKNOWN");
            if ("SUCCESS".equals(status)) successfulReports++;
            else if ("FAILED".equals(status)) failedReports++;
            else if ("INTERRUPTED".equals(status)) interruptedReports++;
        }
        output.append("Successful: ").append(successfulReports)
                .append(" · Failed: ").append(failedReports)
                .append(" · Interrupted: ").append(interruptedReports).append('\n');
        output.append("==============================================\n\n");

        Collections.reverse(reports);
        for (JSONObject report : reports) {
            output.append("CAPTURE ").append(report.optString("captureId")).append('\n');
            output.append("Created: ").append(report.optString("createdAtIso",
                    Long.toString(report.optLong("createdAtMillis")))).append('\n');
            output.append("Saved: ").append(report.optString("savedAtIso",
                    Long.toString(report.optLong("savedAtMillis")))).append('\n');
            output.append("Status: ").append(report.optString("status", "UNKNOWN")).append('\n');
            output.append("Source: ").append(report.optString("source", "Unknown")).append('\n');
            if (report.has("heapUsedBytes") && !report.isNull("heapUsedBytes")) {
                output.append("App heap: ").append(report.optLong("heapUsedBytes"))
                        .append(" / ").append(report.optLong("heapMaxBytes")).append(" bytes\n");
            }
            output.append("Category: ").append(report.optString("categoryName", "Uncategorized")).append('\n');
            output.append("Category path: ").append(report.optString("categoryPath", "")).append('\n');
            output.append("Compression level: ").append(report.optInt("compressionLevel", 1)).append('\n');
            output.append("Screenshot: ").append(report.isNull("screenshotPath")
                    ? "Unavailable" : report.optString("screenshotPath")).append('\n');
            output.append("Screenshot name: ").append(report.optString("screenshotName", "Unavailable")).append('\n');
            output.append("Screenshot exists: ");
            if (report.has("screenshotExists") && !report.isNull("screenshotExists")) {
                output.append(report.optBoolean("screenshotExists"));
            } else {
                output.append("Unknown");
            }
            output.append('\n');
            if (report.has("screenshotSizeBytes") && !report.isNull("screenshotSizeBytes")) {
                long screenshotBytes = report.optLong("screenshotSizeBytes");
                output.append("Screenshot size: ").append(screenshotBytes).append(" bytes (")
                        .append(formatFileSize(screenshotBytes)).append(")\n");
            }
            output.append("Timer triggered: ").append(report.optBoolean("timerTriggered"))
                    .append('\n');
            if (report.optBoolean("timerTriggered")) {
                output.append("Timer duration: ").append(report.isNull("timerDurationSeconds")
                        ? "Unknown" : report.optString("timerDurationSeconds") + " s").append('\n');
                output.append("Timer elapsed: ").append(report.isNull("timerElapsedMillis")
                        ? "Unknown" : report.optString("timerElapsedMillis") + " ms").append('\n');
            }
            JSONObject metrics = report.optJSONObject("metrics");
            if (metrics != null && metrics.length() > 0) {
                output.append("Metrics: ").append(metrics.toString()).append('\n');
            }
            output.append("Report data: ").append(report.optJSONObject("reportData") == null
                    ? "{}" : report.optJSONObject("reportData").toString()).append('\n');
            output.append("==============================================\n\n");
        }
        return output.toString();
    }
    public synchronized String readAllDiagnosticEvents()
            throws IOException {
        if (getDiagnosticEventFiles().length == 0) {
            return "No diagnostic events have been recorded yet.\n";
        }
        StringBuilder output = new StringBuilder();
        File[] sources = getDiagnosticEventFiles();
        for (File source : sources) {
            if (!source.isFile()) continue;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(source), StandardCharsets.UTF_8))) {
                char[] buffer = new char[8192];
                int count;
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        JSONObject event = new JSONObject(line);
                        event.remove("androidRelease");
                        event.remove("sdkInt");
                        event.remove("manufacturer");
                        event.remove("deviceModel");
                        event.remove("device");
                        event.remove("brand");
                        event.remove("androidBuildDisplay");
                        event.remove("abi");
                        String legacyDetails = event.optString("details", "");
                        if (event.optJSONObject("detailsJson") == null && !legacyDetails.isEmpty()) {
                            JSONObject structuredDetails = new JSONObject();
                            structuredDetails.put("message", legacyDetails);
                            event.put("detailsJson", structuredDetails);
                        }
                        event.remove("details");
                        output.append(event.toString()).append('\n');
                    } catch (Exception malformed) {
                        // Preserve malformed legacy lines verbatim for diagnosis.
                        output.append(line).append('\n');
                    }
                }
            }
        }
        return output.toString();
    }


    /*
     * Import the previous app-private history exactly once.
     *
     * The operation is retry-safe:
     * - Existing report IDs are not overwritten.
     * - Diagnostic lines are deduplicated.
     * - The completion marker is written only after the import succeeds.
     */
    public synchronized int importLegacyHistory(
            String reportsJson,
            String legacyEvents) throws Exception {

        File marker = new File(
                reportsDirectory, ".legacy-import-v1.done");

        if (marker.isFile()) {
            return 0;
        }

        JSONArray array = new JSONArray(
                reportsJson == null || reportsJson.trim().isEmpty()
                        ? "[]" : reportsJson);

        int imported = 0;

        for (int i = 0; i < array.length(); i++) {
            JSONObject object = array.getJSONObject(i);

            String id = object.optString("captureId", "");

            if (!id.matches("[a-fA-F0-9-]{36}")) {
                throw new IOException("Invalid legacy capture ID at index " + i);
            }

            File destination = new File(
                    reportsDirectory, "capture_" + id + ".json");

            if (destination.exists()) {
                continue;
            }

            saveReport(
                    id,
                    object.optLong("createdAtMillis"),
                    object.optString("status", "UNKNOWN"),
                    object.isNull("screenshotPath")
                            ? null : object.optString("screenshotPath"),
                    object.optInt("compressionLevel", 1),
                    object.optString("reportText", ""),
                    object.optString("source", "Legacy"));

            imported++;
        }

        importLegacyEvents(legacyEvents);

        File temporary = new File(
                reportsDirectory,
                ".legacy-import-" + UUID.randomUUID() + ".tmp");

        try {
            try (FileOutputStream output = new FileOutputStream(temporary)) {
                output.write(
                        Long.toString(System.currentTimeMillis())
                                .getBytes(StandardCharsets.UTF_8));
                output.getFD().sync();
            }

            if (!temporary.renameTo(marker)) {
                throw new IOException("Could not finalize legacy migration marker");
            }
        } catch (Exception e) {
            temporary.delete();
            throw e;
        }

        try {
            appendEvent(null, "LEGACY_HISTORY_IMPORTED",
                    "Imported " + imported + " report(s) and legacy diagnostic events");
        } catch (Exception ignored) {
            // Migration is already committed; diagnostics must not roll it back.
        }
        return imported;
    }

    private void importLegacyEvents(String events) throws IOException {
        if (events == null || events.isEmpty()) {
            return;
        }

        Set<String> existing = new HashSet<>();

        if (diagnosticEventsFile.isFile()) {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream(diagnosticEventsFile),
                            StandardCharsets.UTF_8))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    existing.add(line);
                }
            }
        }

        try (FileOutputStream output =
                     new FileOutputStream(diagnosticEventsFile, true)) {

            for (String line : events.split("\\r?\\n")) {
                if (line.isEmpty() || !existing.add(line)) {
                    continue;
                }

                output.write(line.getBytes(StandardCharsets.UTF_8));
                output.write('\n');
            }

            output.getFD().sync();
        }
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
