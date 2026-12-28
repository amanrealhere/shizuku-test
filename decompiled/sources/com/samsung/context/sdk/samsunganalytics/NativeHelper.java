package com.samsung.context.sdk.samsunganalytics;

/* JADX INFO: loaded from: classes2.dex */
public class NativeHelper {
    static {
        System.loadLibrary("DiagMonKey");
    }

    public static native char[] getSALTKey();
}
