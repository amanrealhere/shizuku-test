package com.samsung.android.sdk.bixby2;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtil {
    public static final String KEY_ENGINEERING_MODE = "engineeringMode";
    private static final String PREFIX_IUG = "IUG# ";
    private static boolean sEngineeringMode = false;

    /* JADX INFO: renamed from: c */
    public static void m8527c(String str, String str2) {
        if (sEngineeringMode) {
            Log.i(str, PREFIX_IUG + str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m8528d(String str, String str2) {
    }

    /* JADX INFO: renamed from: e */
    public static void m8529e(String str, String str2) {
        Log.e(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m8530i(String str, String str2) {
        Log.i(str, str2);
    }

    public static void setEngineeringMode(boolean z9) {
        sEngineeringMode = z9;
    }

    /* JADX INFO: renamed from: v */
    public static void m8531v(String str, String str2) {
    }

    /* JADX INFO: renamed from: w */
    public static void m8532w(String str, String str2) {
    }
}
