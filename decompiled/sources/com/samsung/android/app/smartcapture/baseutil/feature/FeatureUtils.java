package com.samsung.android.app.smartcapture.baseutil.feature;

import android.content.Context;
import android.os.SemSystemProperties;
import android.provider.Settings;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SemCscFeatureWrapper;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class FeatureUtils {
    /* JADX INFO: renamed from: a */
    public static String m6377a(Context context) {
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6378b() {
        return Objects.equals(SemSystemProperties.get("debug.ai_select_test", "0"), "1");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6379c() {
        return SemCscFeatureWrapper.m6625b("CountryISO", "").equalsIgnoreCase("CN");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6380d(Context context) {
        boolean z9 = true;
        if (!Rune.f13077o && Settings.System.getInt(context.getContentResolver(), "csc_pref_camera_forced_shuttersound_key", 0) != 1) {
            z9 = false;
        }
        if (z9) {
            Log.m6501a("FeatureUtils", "shouldPlayCaptureSoundOnCameraMode : Force capture sound feature is enabled on camera mode.");
        }
        return z9;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6381e(Context context) {
        return TextExtractionProvider.isTextExtractionSupported(context) && TextExtractionProvider.with(context).getTextExtraction() != null;
    }
}
