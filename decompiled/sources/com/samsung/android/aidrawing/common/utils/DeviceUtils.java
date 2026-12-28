package com.samsung.android.aidrawing.common.utils;

import android.content.Context;
import android.os.SemSystemProperties;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.sep.SemSystemPropertiesWrapper;
import com.samsung.android.feature.SemCscFeature;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.view.SemWindowManager;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/DeviceUtils;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeviceUtils {

    /* JADX INFO: renamed from: a */
    public static final DeviceUtils f8709a = new DeviceUtils();

    /* JADX INFO: renamed from: b */
    public static final String f8710b;

    /* JADX INFO: renamed from: c */
    public static final String f8711c;

    /* JADX INFO: renamed from: d */
    public static final int f8712d;

    static {
        Logger.f8663a.getClass();
        LoggerBase loggerBaseM4849a = Logger.Companion.m4849a("DeviceUtils");
        String str = SemSystemProperties.get("persist.omc.country_code", SemSystemProperties.get("ro.csc.country_code", "NONE"));
        AbstractC6405j.m14277e(str, "get(...)");
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String upperCase = str.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        f8710b = upperCase;
        String string = SemCscFeature.getInstance().getString("CountryISO");
        AbstractC6405j.m14277e(string, "getString(...)");
        Locale locale2 = Locale.getDefault();
        AbstractC6405j.m14277e(locale2, "getDefault(...)");
        String upperCase2 = string.toUpperCase(locale2);
        AbstractC6405j.m14277e(upperCase2, "toUpperCase(...)");
        f8711c = upperCase2;
        int i11 = SemFloatingFeature.getInstance().getInt("SEC_FLOATING_FEATURE_SIP_CONFIG_FOLD_UX_VERSION");
        if (i11 == 81) {
            i11 = 113;
        }
        loggerBaseM4849a.m4853d(AbstractC8471a.m17545f(i11, "floating fold feature : "), new Object[0]);
        if (i11 < 0) {
            i11 = 0;
        }
        f8712d = i11;
    }

    private DeviceUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4882a() {
        return SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4883b() {
        return m4882a() && m4884c();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4884c() {
        return SemWindowManager.getInstance().isFolded();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4885d(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4886e(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4887f() {
        String strM4860a = SemSystemPropertiesWrapper.m4860a("ro.build.characteristics");
        return strM4860a != null && AbstractC12165o.m21672s(strM4860a, EternalContract.DEVICE_TYPE_TABLET, false);
    }
}
