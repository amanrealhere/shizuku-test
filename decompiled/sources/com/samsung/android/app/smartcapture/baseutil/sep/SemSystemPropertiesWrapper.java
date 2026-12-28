package com.samsung.android.app.smartcapture.baseutil.sep;

import android.os.SemSystemProperties;

/* JADX INFO: loaded from: classes.dex */
public abstract class SemSystemPropertiesWrapper {
    /* JADX INFO: renamed from: a */
    public static String m6632a(String str) {
        return SemSystemProperties.get(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m6633b(String str, String str2) {
        return SemSystemProperties.get(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static int m6634c() {
        return SemSystemProperties.getInt("sys.boot_completed", 0);
    }
}
