package com.samsung.android.app.smartcapture.baseutil.view;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.view.SemWindowManager;
import java.util.List;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class StatusBarUtils {
    /* JADX INFO: renamed from: a */
    public static int m6748a(Context context) {
        int iIntValue = 0;
        if (context == null) {
            return 0;
        }
        try {
            iIntValue = ((Integer) ReflectionUtils.m6593b(null, "com.android.internal.policy.SystemBarUtils", "getStatusBarHeight", context)).intValue();
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "getStatusBarHeight: ", "StatusBarUtils");
        }
        Log.m6501a("StatusBarUtils", "StatusBar height:" + iIntValue);
        return iIntValue;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6749b() {
        List<SemWindowManager.VisibleWindowInfo> listM6766b = WindowManagerUtils.m6766b();
        boolean z9 = false;
        if (listM6766b == null) {
            Log.m6504d("StatusBarUtils", "Statusbar visibility:false, infoList is null");
            return false;
        }
        for (SemWindowManager.VisibleWindowInfo visibleWindowInfo : listM6766b) {
            if (visibleWindowInfo.name.contains("StatusBar") && visibleWindowInfo.packageName.equals("com.android.systemui")) {
                z9 = true;
                break;
            }
        }
        Log.m6504d("StatusBarUtils", "Statusbar visibility:" + z9);
        return z9;
    }
}
