package com.aman.shizukutest;

public final class MetadataNative {
    static {
        System.loadLibrary("metadata_bridge");
    }

    private MetadataNative() {}

    public static native String nativeVersion();

    public static native String nativeTestXmp(String path);

    public static native String nativeEncodeRawRgbaToPng(
            String rawPath, String pngPath, int compressionLevel);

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
