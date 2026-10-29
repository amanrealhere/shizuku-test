package com.aman.shizukutest;

import android.os.RemoteException;
import android.os.SystemClock;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.zip.CRC32;

public class ScreenshotUserService extends IScreenshotUserService.Stub {

    private final long serviceCreatedNanos =
            SystemClock.elapsedRealtimeNanos();

    public ScreenshotUserService() {
    }

    @Override
    public void destroy() {
        System.exit(0);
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
                    + e.getMessage();
        }
    }

    public String renameScreenshot(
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

            File target = new File(
                    parent,
                    "Screenshot_"
                            + captureTimestamp
                            + "_"
                            + safeLabel
                            + ".png"
            );

            if (target.exists()) {
                return "RENAME_FAILED\nReason: Target filename already exists";
            }

            String xmpResult;
            long xmpStartNanos = System.nanoTime();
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
                        + ": " + e.getMessage();
            }
            long xmpDurationNanos = System.nanoTime() - xmpStartNanos;

            if (!source.renameTo(target)) {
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
                    + "\n" + xmpResult;

        } catch (Exception e) {
            return "RENAME_FAILED\nReason: "
                    + e.getClass().getSimpleName()
                    + ": "
                    + e.getMessage();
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

        Process process = new ProcessBuilder(
                "sh",
                "-c",
                "dumpsys activity activities | grep topResumedActivity="
        ).start();

        StringBuilder output =
                new StringBuilder();

        try (BufferedReader reader =
                     new BufferedReader(
                             new InputStreamReader(
                                     process.getInputStream()))) {

            String line;

            while ((line = reader.readLine()) != null) {
                output.append(line);
            }
        }

        process.waitFor();

        String line =
                output.toString().trim();

        /*
         * Expected format:
         *
         * topResumedActivity=ActivityRecord{... u0
         * com.termux/.app.TermuxActivity t197}
         */

        int userIndex =
                line.indexOf(" u");

        if (userIndex < 0) {
            return new String[]{
                    "unknown",
                    "unknown"
            };
        }

        int componentStart =
                line.indexOf(' ', userIndex + 2);

        if (componentStart < 0) {
            return new String[]{
                    "unknown",
                    "unknown"
            };
        }

        componentStart++;

        String component =
                line.substring(componentStart);

        int spaceIndex =
                component.indexOf(' ');

        if (spaceIndex >= 0) {
            component =
                    component.substring(
                            0,
                            spaceIndex
                    );
        }

        int slashIndex =
                component.indexOf('/');

        if (slashIndex <= 0
                || slashIndex >= component.length() - 1) {

            return new String[]{
                    "unknown",
                    "unknown"
            };
        }

        String packageName =
                component.substring(
                        0,
                        slashIndex
                );

        String activityName =
                component.substring(
                        slashIndex + 1
                );

        if (activityName.startsWith(".")) {
            activityName =
                    packageName + activityName;
        }

        return new String[]{
                packageName,
                activityName
        };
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
