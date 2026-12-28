package com.samsung.android.app.smartcapture.baseutil.captureplugin;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/captureplugin/CapturePluginManager;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapturePluginManager {

    /* JADX INFO: renamed from: a */
    public static final CapturePluginManager f12885a = new CapturePluginManager();

    /* JADX INFO: renamed from: b */
    public static final String f12886b = "CapturePluginManager";

    private CapturePluginManager() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6221a(Context context, boolean z9) {
        if (z9) {
            if (PackageUtils.m6556b(context, "com.samsung.android.app.captureplugin") && context.getSharedPreferences("preferences_capture_plugin", 4).getBoolean("primarySwitch", true)) {
                return false;
            }
        } else if (PackageUtils.m6556b(context, "com.samsung.android.app.captureplugin")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6222b(Context context, String str) {
        String str2;
        AbstractC6405j.m14278f(context, "context");
        CapturePluginConstants.f12883a.getClass();
        Pair pair = (Pair) CapturePluginConstants.f12884b.get(str);
        if (pair == null || (str2 = (String) pair.f28132b) == null) {
            return false;
        }
        boolean z9 = Boolean.parseBoolean(str2);
        boolean zM6224d = m6224d(context, str);
        if (m6221a(context, zM6224d)) {
            Log.i(f12886b, "CapturePlugin is not available, return defaultValue: " + z9);
            return z9;
        }
        if (zM6224d) {
            return context.getSharedPreferences("preferences_capture_plugin", 4).getBoolean(str, z9);
        }
        Object objM6225a = CapturePluginUtils.m6225a(context, str);
        if (objM6225a != null) {
            try {
                return ((Boolean) objM6225a).booleanValue();
            } catch (Exception unused) {
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: c */
    public static int m6223c(Context context, String str) {
        String str2;
        AbstractC6405j.m14278f(context, "context");
        CapturePluginConstants.f12883a.getClass();
        Pair pair = (Pair) CapturePluginConstants.f12884b.get(str);
        Integer numValueOf = (pair == null || (str2 = (String) pair.f28132b) == null) ? null : Integer.valueOf(Integer.parseInt(str2));
        if (numValueOf == null) {
            Log.e(f12886b, "Wrong defaultValue during read int. key : ".concat(str));
            return -1;
        }
        boolean zM6224d = m6224d(context, str);
        if (m6221a(context, zM6224d)) {
            return numValueOf.intValue();
        }
        if (zM6224d) {
            return context.getSharedPreferences("preferences_capture_plugin", 4).getInt(str, numValueOf.intValue());
        }
        int iIntValue = numValueOf.intValue();
        Object objM6225a = CapturePluginUtils.m6225a(context, str);
        if (objM6225a != null) {
            try {
                return ((Integer) objM6225a).intValue();
            } catch (Exception unused) {
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6224d(Context context, String str) {
        String str2 = f12886b;
        AbstractC6405j.m14278f(context, "context");
        String str3 = "None";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.samsung.android.app.captureplugin", 128);
            AbstractC6405j.m14277e(applicationInfo, "getApplicationInfo(...)");
            String string = applicationInfo.metaData.getString("pluginCommunicationDirection", "None");
            AbstractC6405j.m14275c(string);
            str3 = string;
        } catch (Exception e2) {
            Log.i(str2, "Exception occurred during getPluginMetaData. : " + e2);
        }
        boolean zEquals = str3.equals("pluginToCapture");
        boolean zContains = context.getSharedPreferences("preferences_capture_plugin", 4).contains(str);
        boolean z9 = zEquals && zContains;
        Log.i(str2, "key: " + str + ", getPluginMetaData: " + zEquals + ", useInternalValue: " + zContains);
        return z9;
    }
}
