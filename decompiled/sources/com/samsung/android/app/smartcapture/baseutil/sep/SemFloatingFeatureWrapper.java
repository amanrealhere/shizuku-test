package com.samsung.android.app.smartcapture.baseutil.sep;

import com.samsung.android.feature.SemFloatingFeature;

/* JADX INFO: loaded from: classes.dex */
public abstract class SemFloatingFeatureWrapper {
    /* JADX INFO: renamed from: a */
    public static boolean m6628a(String str) {
        SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
        return semFloatingFeature != null && semFloatingFeature.getBoolean(str);
    }

    /* JADX INFO: renamed from: b */
    public static int m6629b(String str) {
        SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
        if (semFloatingFeature != null) {
            return semFloatingFeature.getInt(str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m6630c(String str) {
        SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
        if (semFloatingFeature == null) {
            return null;
        }
        return semFloatingFeature.getString(str);
    }
}
