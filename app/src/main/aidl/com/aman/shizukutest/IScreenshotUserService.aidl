package com.aman.shizukutest;

interface IScreenshotUserService {
    void destroy() = 16777114;
    String takeScreenshot(String directory) = 1;
    String renameScreenshot(String path, String captureTimestamp, String appLabel, String packageName, String activityName, String captureDateTime) = 2;
}
