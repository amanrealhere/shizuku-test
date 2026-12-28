package com.samsung.android.app.smartcapture.screenrecorder.util;

/* JADX INFO: loaded from: classes.dex */
public abstract class Log {
    /* JADX INFO: renamed from: a */
    public static void m7175a(String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        android.util.Log.d("[SC_ScreenRecorder]_".concat(str), str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m7176b(String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        android.util.Log.e("[SC_ScreenRecorder]_".concat(str), str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m7177c(String str, String str2, Throwable th2) {
        if (str2 == null) {
            str2 = "null";
        }
        android.util.Log.e("[SC_ScreenRecorder]_".concat(str), str2, th2);
    }

    /* JADX INFO: renamed from: d */
    public static void m7178d(String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        android.util.Log.i("[SC_ScreenRecorder]_" + str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m7179e(String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        android.util.Log.v("[SC_ScreenRecorder]_".concat(str), str2);
    }

    /* JADX INFO: renamed from: f */
    public static void m7180f(String str, String str2) {
        if (str2 == null) {
            str2 = "null";
        }
        android.util.Log.w("[SC_ScreenRecorder]_".concat(str), str2);
    }
}
