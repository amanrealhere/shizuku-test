package com.samsung.android.imagetranslation.common;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LTTLogger {
    public static String LOG_TAG = null;
    public static final String TIME_TAKEN_TAG = "PROFILING ";
    private static final boolean USE_VERBOSE_LOG;

    static {
        String str = Build.TYPE;
        USE_VERBOSE_LOG = str.contentEquals("eng") || str.contentEquals("userdebug");
        LOG_TAG = "LTT_J ";
    }

    /* JADX INFO: renamed from: d */
    public static void m8354d(String str, String str2) {
        if (USE_VERBOSE_LOG) {
            Log.d(str, LOG_TAG + str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8355e(String str, String str2) {
        Log.e(str, LOG_TAG + str2);
    }

    /* JADX INFO: renamed from: h */
    public static void m8356h(String str, String str2) {
        if (Dump.isDumpEnabled()) {
            Log.d(str, LOG_TAG + str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m8357i(String str, String str2) {
        Log.i(str, LOG_TAG + str2);
    }

    /* JADX INFO: renamed from: p */
    public static void m8358p(String str, String str2) {
        if (Dump.isDumpEnabled()) {
            Log.v(str, LOG_TAG + TIME_TAKEN_TAG + str2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m8359v(String str, String str2) {
        if (USE_VERBOSE_LOG) {
            Log.v(str, LOG_TAG + str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m8360w(String str, String str2) {
        Log.w(str, LOG_TAG + str2);
    }
}
