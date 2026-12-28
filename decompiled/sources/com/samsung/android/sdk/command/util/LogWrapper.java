package com.samsung.android.sdk.command.util;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LogWrapper {
    private static final String LOG_PREFIX = "[CmdL-2.0.8]";

    /* JADX INFO: renamed from: d */
    public static int m8534d(String str, String str2) {
        return Log.d(LOG_PREFIX + str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static int m8535e(String str, String str2) {
        return Log.e(LOG_PREFIX + str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static int m8536i(String str, String str2) {
        return Log.i(LOG_PREFIX + str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static int m8537w(String str, String str2) {
        return Log.w(LOG_PREFIX + str, str2);
    }
}
