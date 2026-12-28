package com.samsung.android.app.smartcapture.baseutil.sep;

import com.samsung.android.feature.SemCscFeature;

/* JADX INFO: loaded from: classes.dex */
public abstract class SemCscFeatureWrapper {
    /* JADX INFO: renamed from: a */
    public static boolean m6624a() {
        SemCscFeature semCscFeature = SemCscFeature.getInstance();
        return semCscFeature != null && semCscFeature.getBoolean("CscFeature_Framework_EnableScrCaptureSoundOnlyInCamera");
    }

    /* JADX INFO: renamed from: b */
    public static String m6625b(String str, String str2) {
        SemCscFeature semCscFeature = SemCscFeature.getInstance();
        return semCscFeature != null ? semCscFeature.getString(str, str2) : str2;
    }
}
