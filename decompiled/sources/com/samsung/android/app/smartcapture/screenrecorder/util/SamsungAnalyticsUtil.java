package com.samsung.android.app.smartcapture.screenrecorder.util;

import android.view.ContextThemeWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class SamsungAnalyticsUtil {

    public static class RecordingVideoSA {

        /* JADX INFO: renamed from: a */
        public final HashMap f14443a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static void m7185a(String str) {
        String str2;
        if (str.equals("all_sounds_with_mic")) {
            str2 = "Media and mic";
        } else {
            str2 = !str.equals("mute") ? "Media" : "None";
        }
        SmartCaptureSamsungAnalyticsUtils.m6196b("500", "5013", str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m7186b(ContextThemeWrapper contextThemeWrapper, String str) {
        String str2;
        if (str.equals("all_sounds_with_mic")) {
            str2 = "Media and mic";
        } else {
            str2 = !str.equals("mute") ? "Media" : "None";
        }
        SmartCaptureSamsungAnalyticsUtils.m6198d(contextThemeWrapper, "5003", str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m7187c(String str) {
        if (ScreenRecorderUtils.m7203i()) {
            SmartCaptureSamsungAnalyticsUtils.m6196b("372", "3704", str);
        } else {
            SmartCaptureSamsungAnalyticsUtils.m6196b("370", "3704", str);
        }
    }
}
