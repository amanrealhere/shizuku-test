package com.aman.shizukutest;

import android.os.RemoteException;
import android.os.SystemClock;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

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
    public String takeScreenshot(String path) throws RemoteException {

        final long callStartNanos =
                SystemClock.elapsedRealtimeNanos();

        try {
            final long mkdirStartNanos =
                    SystemClock.elapsedRealtimeNanos();

            Process mkdir = new ProcessBuilder(
                    "mkdir",
                    "-p",
                    "/storage/emulated/0/Pictures/Screenshot Test"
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

            return buildReport(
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

        } catch (Exception e) {

            return "USER_SERVICE_EXCEPTION\n"
                    + "Exception: "
                    + e.getClass().getSimpleName()
                    + ": "
                    + e.getMessage();
        }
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

        report.append("UserService constructed → takeScreenshot(): ")
                .append(formatMilliseconds(serviceToCall))
                .append(" ms\n");

        report.append("mkdir duration: ")
                .append(formatMilliseconds(mkdirDuration))
                .append(" ms\n");

        report.append("mkdir exit code: ")
                .append(mkdirExit)
                .append('\n');

        if (screencapStartNanos > 0) {
            report.append("screencap duration: ")
                    .append(formatMilliseconds(screencapDuration))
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
                .append(formatMilliseconds(callDuration))
                .append(" ms\n");

        if (!errorText.isEmpty()) {
            report.append("stderr: ")
                    .append(errorText)
                    .append('\n');
        }

        if (screencapExit == 0) {
            report.insert(0, "SUCCESS\n");
            report.append("STATUS: SUCCESS");
        } else {
            report.append("STATUS: FAILED");
        }

        return report.toString();
    }

    private static String formatMilliseconds(long nanos) {
        return String.format(
                java.util.Locale.US,
                "%.3f",
                nanos / 1_000_000.0
        );
    }
}
