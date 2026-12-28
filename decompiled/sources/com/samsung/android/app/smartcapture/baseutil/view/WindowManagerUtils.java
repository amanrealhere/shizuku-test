package com.samsung.android.app.smartcapture.baseutil.view;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.view.SemWindowManager;
import java.util.List;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public abstract class WindowManagerUtils {
    /* JADX INFO: renamed from: a */
    public static String m6765a() {
        List<SemWindowManager.VisibleWindowInfo> listM6766b = m6766b();
        String str = "";
        if (listM6766b != null) {
            for (SemWindowManager.VisibleWindowInfo visibleWindowInfo : listM6766b) {
                if (visibleWindowInfo.focused) {
                    str = visibleWindowInfo.packageName;
                }
            }
        }
        AbstractC0073a.m148D("getCurrentFocusWindowPackage : ", str, "WindowManagerUtils");
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static List m6766b() {
        try {
            return SemWindowManager.getInstance().getVisibleWindowInfoList();
        } catch (SecurityException e2) {
            Log.m6502b("WindowManagerUtils", "getVisibleWindowList failed: " + e2);
            return null;
        }
    }
}
