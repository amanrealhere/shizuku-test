package com.aman.shizukutest;

import android.os.RemoteException;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ScreenshotUserService extends IScreenshotUserService.Stub {

    public ScreenshotUserService() {
    }

    @Override
    public void destroy() {
        System.exit(0);
    }

    @Override
    public String takeScreenshot(String path) throws RemoteException {
        try {
            Process mkdir = new ProcessBuilder(
                    "mkdir",
                    "-p",
                    "/storage/emulated/0/Pictures/Screenshot Test"
            ).start();

            int mkdirExit = mkdir.waitFor();

            if (mkdirExit != 0) {
                return "mkdir failed with exit code " + mkdirExit;
            }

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

            if (exitCode == 0) {
                return "SUCCESS";
            }

            return "screencap failed with exit code "
                    + exitCode
                    + (error.length() > 0
                    ? ": " + error.toString().trim()
                    : "");

        } catch (Exception e) {
            return "Exception: "
                    + e.getClass().getSimpleName()
                    + ": "
                    + e.getMessage();
        }
    }
}
