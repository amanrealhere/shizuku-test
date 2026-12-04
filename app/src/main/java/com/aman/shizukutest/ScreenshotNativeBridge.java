package com.aman.shizukutest;

public final class ScreenshotNativeBridge {
    static {
        System.loadLibrary("screenshot_native_bridge");
    }

    private ScreenshotNativeBridge() {}

    public static native String nativeVersion();

    public static native String nativeTestXmp(String path);

    public static native String nativeEncodeRawRgbaBufferToPng(
            java.nio.ByteBuffer rawBuffer,
            String pngPath,
            int compressionLevel);

    public static native String nativeWriteScreenshotMetadata(
            String path,
            String appName,
            String packageName,
            String activityName,
            String captureDateTime
    );
}
