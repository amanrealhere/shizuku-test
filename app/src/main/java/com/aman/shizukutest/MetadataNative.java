package com.aman.shizukutest;

public final class MetadataNative {
    static {
        System.loadLibrary("metadata_bridge");
    }

    private MetadataNative() {}

    public static native String nativeVersion();

    public static native String nativeTestXmp(String path);
}
