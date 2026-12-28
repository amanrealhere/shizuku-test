package com.samsung.android.scloud.lib.platform.api;

import android.os.Build;
import android.util.Log;
import java.util.Locale;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
class LOG {
    private static final boolean ENABLED = "eng".equals(Build.TYPE);
    private static final String PACKAGE_NICK = "SCPMLIB_1.0.0";
    private static final String PRETAG = "[SCPMLIB_1.0.0]";

    /* JADX INFO: renamed from: d */
    public static void m8511d(String str, String str2) {
        if (!ENABLED || str2 == null) {
            return;
        }
        Log.d(PRETAG + str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m8513e(String str, String str2, Throwable th2) {
        Locale locale = Locale.US;
        Log.e("[SCPMLIB_1.0.0][E]" + str, AbstractC10177l0.m19442h(str2, " ", th2 == null ? "" : Log.getStackTraceString(th2)));
    }

    /* JADX INFO: renamed from: i */
    public static void m8514i(String str, String str2) {
        if (str2 != null) {
            Log.i(PRETAG + str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8512e(String str, String str2) {
        m8513e(str, str2, null);
    }
}
