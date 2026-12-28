package com.arcsoft.libarccommon.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class ArcCommonLog {
    public static final boolean LOG_ON = false;
    public static final String TAG_COMMA = ", ";
    public static final String TAG_COMMON = "ArcSoft_Java";
    public static final String TAG_THREAD = "thread: ";

    /* JADX INFO: renamed from: d */
    public static void m3559d(String str, String str2) {
    }

    /* JADX INFO: renamed from: e */
    public static void m3560e(String str, String str2) {
        if (str == null) {
            str = TAG_COMMON;
        }
        Log.e(str, TAG_THREAD + Thread.currentThread().getId() + TAG_COMMA + str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m3561i(String str, String str2) {
    }

    /* JADX INFO: renamed from: v */
    public static void m3562v(String str, String str2) {
    }

    public static void version(String str, String str2) {
        if (str == null) {
            str = TAG_COMMON;
        }
        Log.d(str, TAG_THREAD + Thread.currentThread().getId() + TAG_COMMA + str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m3563w(String str, String str2) {
    }
}
