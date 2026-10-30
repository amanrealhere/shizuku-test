package com.aman.shizukutest;

import android.content.Context;

import org.json.JSONObject;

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

public final class CaptureReportStore {

    private final File reportsDirectory;
    private final File diagnosticEventsFile;

    public CaptureReportStore(Context context) throws IOException {
        File root = new File(context.getFilesDir(), "screenshot-history");

        reportsDirectory = new File(root, "reports");
        diagnosticEventsFile = new File(root, "diagnostic-events.ndjson");

        if (!reportsDirectory.exists() && !reportsDirectory.mkdirs()) {
            throw new IOException("Could not create reports directory");
        }

        if (!reportsDirectory.isDirectory()) {
            throw new IOException("Reports path is not a directory");
        }

        if (!root.exists() && !root.mkdirs()) {
            throw new IOException("Could not create history directory");
        }
    }

    public synchronized void beginCapture(
            String captureId,
            long createdAtMillis,
            int compressionLevel) throws Exception {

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
                                + "Capture ID: " + id + "\n"
                                + "The application restarted before this capture "
                                + "could save its final result.\n"
                                + "No completion timings are available.\n"
                                + "====================================");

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

    public File getReportsDirectory() {
        return reportsDirectory;
    }
}
