package com.samsung.android.app.smartcapture.baseutil.log;

import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class Assert {

    /* JADX INFO: renamed from: a */
    public static boolean f13183a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f13184b = false;

    public static class AssertionFailedException extends RuntimeException {
    }

    /* JADX INFO: renamed from: a */
    public static void m6493a(String str) {
        if (!f13184b) {
            f13183a = "eng".equals(SemSystemPropertiesWrapper.m6632a("ro.build.type"));
            Log.m6501a("Assert", "init : Eng=" + f13183a);
            f13184b = true;
        }
        if (str == null) {
            Log.m6502b("Assert", "Assertion failed");
            str = "";
        } else {
            Log.m6502b("Assert", "Assertion failed : ".concat(str));
        }
        AssertionFailedException assertionFailedException = new AssertionFailedException(str);
        Log.m6502b("Assert", assertionFailedException.toString());
        if (f13183a) {
            throw assertionFailedException;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6494b(String str, boolean z9) {
        if (z9) {
            return;
        }
        m6493a(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m6495c(Object obj) {
        if (obj == null) {
            m6493a("The object is null!");
        }
    }
}
