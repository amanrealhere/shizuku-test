package com.samsung.android.app.smartcapture.baseutil.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class Log {
    /* JADX INFO: renamed from: a */
    public static void m6501a(String str, String str2) {
        android.util.Log.d("[SmartCapture]_" + str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m6502b(String str, String str2) {
        android.util.Log.e("[SmartCapture]_" + str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m6503c(String str, String str2, Throwable th2) {
        android.util.Log.e("[SmartCapture]_" + str, str2, th2);
    }

    /* JADX INFO: renamed from: d */
    public static int m6504d(String str, String str2) {
        return android.util.Log.i("[SmartCapture]_" + str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m6505e(Context context) {
        String string;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                string = packageInfo.versionName;
                if (string == null) {
                    string = Integer.toString(packageInfo.versionCode);
                }
            } catch (PackageManager.NameNotFoundException e2) {
                m6502b("Log", "getVersionCodeName : e=" + e2);
                string = "N/A";
            }
        } else {
            string = "N/A";
        }
        m6501a("Log", "VersionCodeName : " + string);
    }

    /* JADX INFO: renamed from: f */
    public static void m6506f(String str, String str2) {
        android.util.Log.v("[SmartCapture]_" + str, str2);
    }

    /* JADX INFO: renamed from: g */
    public static void m6507g(String str, String str2) {
        android.util.Log.w("[SmartCapture]_".concat(str), str2);
    }
}
