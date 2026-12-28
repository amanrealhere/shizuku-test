package com.samsung.android.livetranslation.util;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LTTLogger {
    public static String LOG_TAG = null;
    public static final String TIME_TAKEN_TAG = "TIME_TAKEN ";
    private static final boolean USE_VERBOSE_LOG;

    static {
        String str = Build.TYPE;
        USE_VERBOSE_LOG = str.contentEquals("eng") || str.contentEquals("userdebug");
        LOG_TAG = "LTT_4x ";
    }

    /* JADX INFO: renamed from: d */
    public static void m8426d(String str, String str2) {
        if (USE_VERBOSE_LOG) {
            Log.d(str, LOG_TAG + str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8427e(String str, String str2) {
        Log.e(str, LOG_TAG + str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m8428i(String str, String str2) {
        Log.i(str, LOG_TAG + str2);
    }

    /* JADX INFO: renamed from: p */
    public static void m8429p(String str, String str2) {
        Log.v(str, LOG_TAG + TIME_TAKEN_TAG + str2);
    }

    /* JADX INFO: renamed from: v */
    public static void m8430v(String str, String str2) {
        if (USE_VERBOSE_LOG) {
            Log.v(str, LOG_TAG + str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m8431w(String str, String str2) {
        Log.w(str, LOG_TAG + str2);
    }
}
