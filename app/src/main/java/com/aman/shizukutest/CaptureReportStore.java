package com.aman.shizukutest;

import android.content.Context;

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

public final class CaptureReportStore {

    private final File rootDirectory;
    private final File reportsDirectory;
    private final File diagnosticEventsFile;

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
        String sourceValue = source == null ? "Unknown" : source;
        boolean timerTriggered = "Assistant Timer".equals(sourceValue);
        object.put("source", sourceValue);
        object.put("timerTriggered", timerTriggered);
        object.put("timerDurationSeconds", timerTriggered ? timerDurationSeconds : 0);
        object.put("timerElapsedMillis", timerTriggered ? timerElapsedMillis : 0L);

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

        if (captureId == null || !captureId.matches(
                "[a-fA-F0-9-]{36}")) {
            throw new IllegalArgumentException("Invalid capture ID");
        }

        File destination = new File(
                reportsDirectory, "capture_" + captureId + ".json");

        if (destination.exists()) {
            throw new IOException("Capture report already exists: " + captureId);
        }

        JSONObject object = new JSONObject();

        object.put("captureId", captureId);
        object.put("createdAtMillis", createdAtMillis);
        object.put("status", status);
        object.put("screenshotPath",
                screenshotPath == null ? JSONObject.NULL : screenshotPath);
        object.put("compressionLevel", compressionLevel);
        String sourceValue = source == null ? "Unknown" : source;
        boolean timerTriggered = "Assistant Timer".equals(sourceValue);
        object.put("source", sourceValue);
        object.put("timerTriggered", timerTriggered);
        object.put("timerDurationSeconds", timerTriggered
                ? extractReportNumber(reportText, "Configured timer duration: ") : 0L);
        object.put("timerElapsedMillis", timerTriggered
                ? extractReportNumber(reportText, "Timer elapsed before capture: ") : 0L);
        object.put("reportText", reportText);

        File temporary = new File(
                reportsDirectory,
                ".tmp-" + UUID.randomUUID() + ".json");

        byte[] data = object.toString(2).getBytes(StandardCharsets.UTF_8);

        try {
            try (FileOutputStream output = new FileOutputStream(temporary)) {
                output.write(data);
                output.getFD().sync();
            }

            if (!temporary.renameTo(destination)) {
                throw new IOException("Could not finalize report file");
            }
            File pending = new File(
                    reportsDirectory, "pending_" + captureId + ".json");
            if (pending.exists() && !pending.delete()) {
                // The completed report is authoritative; recovery will
                // recognize it and remove the stale pending marker.
            }
        } catch (Exception e) {
            temporary.delete();
            throw e;
        }
    }

    private static long extractReportNumber(String reportText, String prefix) {
        if (reportText == null) return -1L;
        for (String line : reportText.split("\\n")) {
            if (line.startsWith(prefix)) {
                String value = line.substring(prefix.length()).trim();
                int separator = value.indexOf(' ');
                if (separator >= 0) value = value.substring(0, separator);
                try {
                    return Long.parseLong(value);
                } catch (NumberFormatException ignored) {
                    return -1L;
                }
            }
        }
        return -1L;
    }

    public synchronized List<JSONObject> listReports() throws Exception {
        List<JSONObject> reports = new ArrayList<>();

        File[] files = reportsDirectory.listFiles(
                (directory, name) ->
                        name.startsWith("capture_") && name.endsWith(".json"));

        if (files == null) {
            return reports;
        }

        for (File file : files) {
            try {
                byte[] data;

                try (FileInputStream input = new FileInputStream(file)) {
                    data = new byte[(int) file.length()];
                    int offset = 0;

                    while (offset < data.length) {
                        int count = input.read(data, offset, data.length - offset);
                        if (count < 0) break;
                        offset += count;
                    }

                    if (offset != data.length) {
                        continue;
                    }
                }

                reports.add(new JSONObject(
                        new String(data, StandardCharsets.UTF_8)));

            } catch (Exception ignored) {
                // Preserve other valid reports if one record is damaged.
            }
        }

        Collections.sort(reports, (first, second) ->
                Long.compare(
                        second.optLong("createdAtMillis"),
                        first.optLong("createdAtMillis")));

        return reports;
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

        JSONObject object = new JSONObject();

        object.put("timestampMillis", System.currentTimeMillis());
        object.put("captureId",
                captureId == null ? JSONObject.NULL : captureId);
        object.put("event", event);
        object.put("details", details == null ? "" : details);

        byte[] data = (object.toString() + "\n")
                .getBytes(StandardCharsets.UTF_8);

        try (FileOutputStream output =
                     new FileOutputStream(diagnosticEventsFile, true)) {

            output.write(data);
            output.getFD().sync();
        }
    }

    public synchronized String buildAllReportsLog() throws Exception {
        List<JSONObject> reports = listReports();

        StringBuilder output = new StringBuilder();

        output.append("SCREENSHOT TEST — ALL CAPTURE REPORTS\n");
        output.append("Exported: ").append(System.currentTimeMillis()).append('\n');
        output.append("Total reports: ").append(reports.size()).append('\n');
        output.append("========================================\n\n");

        Collections.reverse(reports);

        for (JSONObject report : reports) {
            output.append("CAPTURE ID: ")
                    .append(report.optString("captureId"))
                    .append('\n');

            output.append("CREATED AT: ")
                    .append(report.optLong("createdAtMillis"))
                    .append('\n');

            output.append("STATUS: ")
                    .append(report.optString("status"))
                    .append('\n');

            output.append("SOURCE: ")
                    .append(report.optString("source", "Unknown"))
                    .append('\n');

            output.append("----------------------------------------\n");

            output.append(report.optString("reportText"))
                    .append('\n');

            output.append("========================================\n\n");
        }

        return output.toString();
    }

    public synchronized String readAllDiagnosticEvents()
            throws IOException {

        if (!diagnosticEventsFile.isFile()) {
            return "No diagnostic events have been recorded yet.\n";
        }

        StringBuilder output = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(diagnosticEventsFile),
                        StandardCharsets.UTF_8))) {

            char[] buffer = new char[8192];
            int count;

            while ((count = reader.read(buffer)) != -1) {
                output.append(buffer, 0, count);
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
