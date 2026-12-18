package com.aman.shizukutest;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
    private final String serviceInstanceId = UUID.randomUUID().toString();

    public ScreenshotUserService() {
    }

    private static String safeErrorMessage(Throwable error) {
        if (error == null) return "Unknown error";
        String message = error.getMessage();
        return message == null || message.trim().isEmpty()
                ? "No error message provided" : message;
    }

    private void appendDiagnosticEventQuietly(
            String captureId, String event, String details) {
        try {
            getReportStore().appendEvent(captureId, event, details);
        } catch (Throwable ignored) {
            // Diagnostics must never prevent the screenshot operation itself.
        }
    }

    private static final String DEFAULT_SCREENSHOT_DIRECTORY =
            "/storage/emulated/0/Pictures/Screenshot Test";

    private CaptureReportStore reportStore;
    private ScreenshotCaptureEngine captureEngine;

    private synchronized CaptureReportStore getReportStore() throws Exception {
        if (reportStore == null) {
            File root = new File(DEFAULT_SCREENSHOT_DIRECTORY).getCanonicalFile();
            CaptureReportStore candidate = new CaptureReportStore(root);
            try {
                candidate.appendEvent(null, "USER_SERVICE_INITIALIZED",
                        "serviceInstanceId=" + serviceInstanceId
                                + "; serviceProcessId=" + android.os.Process.myPid()
                                + "; serviceUptimeAtStoreOpenMs="
                                + ((SystemClock.elapsedRealtimeNanos() - serviceCreatedNanos) / 1_000_000L)
                                + "; root=" + root.getAbsolutePath()
                                + "; reportSchema=7; diagnosticSchema=6");
            } catch (Exception ignored) {
                // A diagnostic write must not block report-store initialization.
            }

            int recovered = candidate.recoverInterruptedCaptures();
            if (recovered > 0) {
                candidate.appendEvent(null, "INTERRUPTION_RECOVERY",
                        "Recovered " + recovered + " interrupted capture(s)");
            }
            reportStore = candidate;
        }
        return reportStore;
    }

    @Override
    public void destroy() {
        System.exit(0);
    }


        @Override
    public String captureScreenshot(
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
        try {
            return getCaptureEngine().capture(
                    directory, compressionLevel, captureId, createdAtMillis,
                    source, timerDurationSeconds, timerElapsedMillis,
                    categoryId, categoryName, categoryPath, appBridge);
        } catch (Exception e) {
            appendDiagnosticEventQuietly(captureId, "CAPTURE_ENGINE_DELEGATION_FAILED",
                    e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "RAW_RGBA_PNG_FAILED\n" + e.getClass().getSimpleName()
                    + ": " + safeErrorMessage(e);
        }
    }

    private synchronized ScreenshotCaptureEngine getCaptureEngine() {
        if (captureEngine == null) {
            captureEngine = new ScreenshotCaptureEngine(this::getReportStore);
        }
        return captureEngine;
    }


    /** Resolve one capture output without ever accepting a directory as a target. */
    private File resolveScreenshotFileForAction(
            String screenshotPath, String expectedDirectory) throws IOException {
        if (screenshotPath == null || screenshotPath.trim().isEmpty()
                || expectedDirectory == null || expectedDirectory.trim().isEmpty()) {
            throw new IOException("Screenshot path or expected directory is missing");
        }
        File requested = new File(screenshotPath);
        if (!requested.isAbsolute()) throw new IOException("Screenshot path must be absolute");
        File screenshot = requested.getCanonicalFile();
        File directory = new File(expectedDirectory).getCanonicalFile();
        File parent = screenshot.getParentFile();
        if (!screenshot.getAbsolutePath().equals(requested.getAbsolutePath())
                || parent == null || !parent.equals(directory)) {
            throw new IOException("Screenshot is outside its expected destination");
        }
        if (!directory.isDirectory()) throw new IOException("Screenshot destination is not an existing directory");
        String name = screenshot.getName();
        boolean finalizedScreenshot = name.matches(
                "Screenshot_[0-9]{8}_[0-9]{6}_[0-9]{3}_.+\\.png");
        boolean captureOutputScreenshot = name.matches(
                "Screenshot_capture_[0-9a-fA-F-]{36}\\.png");
        if (!finalizedScreenshot && !captureOutputScreenshot) {
            throw new IOException("Target is not a screenshot output filename");
        }
        return screenshot;
    }

    /**
     * A matching filename is not enough to authorize deletion. Confirm that
     * the target begins with the PNG signature produced by the capture engine.
     */
    private static boolean hasPngSignature(File screenshot) throws IOException {
        final int[] signature = {
                0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A
        };
        try (FileInputStream input = new FileInputStream(screenshot)) {
            for (int expected : signature) {
                if (input.read() != expected) return false;
            }
        }
        return true;
    }

    @Override
    public String deleteScreenshot(String screenshotPath, String expectedDirectory)
            throws RemoteException {
        final File screenshot;
        try {
            screenshot = resolveScreenshotFileForAction(screenshotPath, expectedDirectory);
        } catch (SecurityException e) {
            return "SCREENSHOT_DELETE_PERMISSION_DENIED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        } catch (IOException e) {
            String detail = safeErrorMessage(e);
            if (detail.contains("not an existing directory")) {
                return "SCREENSHOT_DELETE_DIRECTORY_MISSING\n" + detail;
            }
            if (detail.contains("outside its expected destination")
                    || detail.contains("filename")) {
                return "SCREENSHOT_DELETE_INVALID_TARGET\n" + detail;
            }
            return "SCREENSHOT_DELETE_INVALID_REQUEST\n"
                    + e.getClass().getSimpleName() + ": " + detail;
        } catch (Exception e) {
            return "SCREENSHOT_DELETE_ERROR\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }

        try {
            if (!screenshot.exists()) return "SCREENSHOT_DELETE_NOT_FOUND";
            if (!screenshot.isFile()) return "SCREENSHOT_DELETE_NOT_REGULAR_FILE";
            if (screenshot.length() <= 8L || !hasPngSignature(screenshot)) {
                return "SCREENSHOT_DELETE_INVALID_FILE";
            }
            // Recheck immediately before the non-recursive delete. File.delete()
            // can also remove an empty directory, so never call it unless the
            // current target is still a regular file.
            if (!screenshot.isFile()) return "SCREENSHOT_DELETE_NOT_REGULAR_FILE";
            if (!screenshot.delete()) {
                // File.delete() reports only a boolean, not the underlying errno.
                // Do not guess: preserve a distinct raw result for the UI.
                if (!screenshot.exists()) return "SCREENSHOT_DELETE_NOT_FOUND";
                return "SCREENSHOT_DELETE_BLOCKED";
            }
            if (screenshot.exists()) return "SCREENSHOT_DELETE_VERIFY_FAILED";
            return "SCREENSHOT_DELETE_SUCCESS";
        } catch (SecurityException e) {
            return "SCREENSHOT_DELETE_PERMISSION_DENIED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        } catch (Exception e) {
            return "SCREENSHOT_DELETE_ERROR\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public byte[] readScreenshotThumbnail(
            String screenshotPath, String expectedDirectory) throws RemoteException {
        Bitmap bitmap = null;
        try {
            File screenshot = resolveScreenshotFileForAction(screenshotPath, expectedDirectory);
            if (!screenshot.isFile() || screenshot.length() <= 8L) return null;
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(screenshot.getAbsolutePath(), bounds);
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null;
            int sample = 1;
            while (Math.max(bounds.outWidth / sample, bounds.outHeight / sample) > 512) sample *= 2;
            BitmapFactory.Options decode = new BitmapFactory.Options();
            decode.inSampleSize = sample;
            decode.inPreferredConfig = Bitmap.Config.RGB_565;
            bitmap = BitmapFactory.decodeFile(screenshot.getAbsolutePath(), decode);
            if (bitmap == null) return null;
            ByteArrayOutputStream output = new ByteArrayOutputStream(64 * 1024);
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 82, output)) return null;
            byte[] thumbnail = output.toByteArray();
            return thumbnail.length <= 512 * 1024 ? thumbnail : null;
        } catch (Exception e) {
            android.util.Log.w("ScreenshotTest", "Could not create notification screenshot preview", e);
            return null;
        } finally {
            if (bitmap != null && !bitmap.isRecycled()) bitmap.recycle();
        }
    }

    @Override
    public boolean isDiagnosticLoggingEnabled() throws RemoteException {
        try {
            return getReportStore().isDiagnosticLoggingEnabled();
        } catch (Exception e) {
            throw new RemoteException("Could not read diagnostic logging setting: "
                    + safeErrorMessage(e));
        }
    }

    @Override
    public boolean setDiagnosticLoggingEnabled(boolean enabled) throws RemoteException {
        try {
            return getReportStore().setDiagnosticLoggingEnabled(enabled);
        } catch (Exception e) {
            throw new RemoteException("Could not update diagnostic logging setting: "
                    + safeErrorMessage(e));
        }
    }

    @Override
    public String recordDiagnosticEvent(
            String captureId, String event, String details) throws RemoteException {
        try {
            CaptureReportStore store = getReportStore();
            if (!store.isDiagnosticLoggingEnabled()) return "EVENT_LOG_SUCCESS_DISABLED";
            store.appendEvent(captureId, event, details);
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
                    getReportStore();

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

            try {
                store.appendEvent(captureId, "CAPTURE_REPORT_" + status, "");
            } catch (Exception ignored) {
                // The report file is already committed; event logging is best-effort.
            }

            return "REPORT_SAVE_SUCCESS";

        } catch (Exception e) {
            appendDiagnosticEventQuietly(captureId,
                    "REPORT_SAVE_FAILED", e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "REPORT_SAVE_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String updateCaptureNotificationPreview(
            String captureId, String status, long processingDurationMs,
            long generatedBytes, String detail) throws RemoteException {
        try {
            getReportStore().updateNotificationPreview(
                    captureId, status, processingDurationMs, generatedBytes, detail);
            return "PREVIEW_REPORT_UPDATE_SUCCESS";
        } catch (Exception e) {
            appendDiagnosticEventQuietly(captureId,
                    "NOTIFICATION_PREVIEW_REPORT_UPDATE_FAILED",
                    e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "PREVIEW_REPORT_UPDATE_FAILED\\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String listCaptureReports() throws RemoteException {
        try {
            CaptureReportStore store =
                    getReportStore();

            JSONArray array = new JSONArray();

            for (JSONObject report : store.listReports()) {
                array.put(report);
            }

            return array.toString();

        } catch (Exception e) {
            appendDiagnosticEventQuietly(null,
                    "REPORT_LIST_FAILED", e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "REPORT_LIST_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String listDiagnosticEventsJson() throws RemoteException {
        try {
            return getReportStore().buildRecentDiagnosticEventsJson(150);
        } catch (Exception e) {
            appendDiagnosticEventQuietly(null, "DIAGNOSTIC_LIST_JSON_FAILED",
                    e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            org.json.JSONObject error = new org.json.JSONObject();
            try {
                error.put("format", "screenshot-diagnostic-events");
                error.put("schemaVersion", 1);
                error.put("events", new org.json.JSONArray());
                error.put("error", safeErrorMessage(e));
            } catch (org.json.JSONException ignored) { }
            return error.toString();
        }
    }

    @Override
    public long getDiagnosticEventsRawSize() throws RemoteException {
        try {
            return getReportStore().getDiagnosticEventsRawSize();
        } catch (Exception e) {
            appendDiagnosticEventQuietly(null, "DIAGNOSTIC_RAW_SIZE_FAILED",
                    e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return -1L;
        }
    }

    @Override
    public byte[] readDiagnosticEventsRawChunk(long offset, int maxBytes)
            throws RemoteException {
        try {
            return getReportStore().readDiagnosticEventsRawChunk(offset, maxBytes);
        } catch (Exception e) {
            appendDiagnosticEventQuietly(null, "DIAGNOSTIC_RAW_CHUNK_FAILED",
                    "offset=" + offset + "; maxBytes=" + maxBytes + "; "
                            + e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            throw new RemoteException("Could not read raw diagnostic chunk: "
                    + safeErrorMessage(e));
        }
    }

    @Override
    public String listDiagnosticEvents() throws RemoteException {
        try {
            CaptureReportStore store =
                    getReportStore();
            return store.buildRecentDiagnosticEventsLog(150);
        } catch (Exception e) {
            appendDiagnosticEventQuietly(null,
                    "DIAGNOSTIC_LIST_FAILED", e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "DIAGNOSTIC_LIST_FAILED\n"
                    + e.getClass().getSimpleName() + ": " + safeErrorMessage(e);
        }
    }

    @Override
    public String exportAllReports() throws RemoteException {
        try {
            CaptureReportStore store =
                    getReportStore();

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
            appendDiagnosticEventQuietly(null,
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
                    getReportStore();

            try {
                store.appendEvent(null, "REPORT_EXPORT_STARTED", "kind=all-logs");
            } catch (Exception ignored) { }
            String content = store.buildAllLogsJson();

            String name = "All_Logs_"
                    + new SimpleDateFormat(
                            "yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date())
                    + "_" + UUID.randomUUID().toString().substring(0, 8)
                    + ".json";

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
            appendDiagnosticEventQuietly(null,
                    "REPORT_EXPORT_FAILED", "kind=all-logs; "
                            + e.getClass().getSimpleName() + ": " + safeErrorMessage(e));
            return "EXPORT_FAILED\n"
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


}
