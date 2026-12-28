package com.samsung.android.app.smartcapture.baseutil.pkg;

import android.content.Context;
import android.content.pm.PackageManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class PackageUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m6555a(Context context, int i11, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getApplicationInfo(str, i11).enabled;
            }
            Log.m6502b("PackageUtils", "isPackageDisabled : Failed to get package manager!");
            return false;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m6502b("PackageUtils", e2.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6556b(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.m6502b("PackageUtils", "isPackageAvailable : Failed to get package manager!");
                return false;
            }
            boolean z9 = packageManager.getPackageInfo(str, 0) != null;
            StringBuilder sb2 = new StringBuilder("isPackageAvailable : ");
            sb2.append(str);
            sb2.append(" is ");
            sb2.append(z9 ? "available" : "not available");
            Log.m6501a("PackageUtils", sb2.toString());
            return z9;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m6502b("PackageUtils", "isPackageAvailable : " + str + " is not available. e=" + e2);
            return false;
        }
    }
}
