package com.samsung.android.app.smartcapture.baseutil.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.provider.Settings;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.view.SemWindowManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarUtils {
    /* JADX INFO: renamed from: a */
    public static int m6735a(Context context) {
        boolean zM6753d = TaskBarUtils.m6753d(context);
        if (!m6737c(context) && !zM6753d) {
            return 0;
        }
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        int identifier2 = context.getResources().getIdentifier("navigation_bar_frame_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        return (m6738d(context) && zM6753d) ? dimensionPixelSize + (identifier2 > 0 ? context.getResources().getDimensionPixelSize(identifier2) : 0) : dimensionPixelSize;
    }

    /* JADX INFO: renamed from: b */
    public static int m6736b(Context context) {
        Insets insetsM6284I = DeviceUtils.m6284I(context, WindowInsets.Type.navigationBars(), true);
        if (insetsM6284I == null || insetsM6284I.left <= 0) {
            return (insetsM6284I == null || insetsM6284I.right <= 0) ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6737c(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        return identifier > 0 && resources.getBoolean(identifier);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6738d(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "navigation_bar_gesture_while_hidden", 0) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6739e(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "navigationbar_hide_bar_enabled") == 1;
        } catch (Settings.SettingNotFoundException e2) {
            Log.m6502b("NavigationBarUtils", e2.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6740f(Context context) {
        boolean z9 = false;
        if (!m6737c(context)) {
            Log.m6504d("NavigationBarUtils", "isNavigationBarVisible() NavigationBar is not supported.");
            return false;
        }
        List<SemWindowManager.VisibleWindowInfo> listM6766b = WindowManagerUtils.m6766b();
        if (listM6766b == null) {
            Log.m6504d("NavigationBarUtils", "Navigationbar visibility:false, infoList is null");
            return false;
        }
        for (SemWindowManager.VisibleWindowInfo visibleWindowInfo : listM6766b) {
            if (visibleWindowInfo.name.contains("NavigationBar") && visibleWindowInfo.packageName.equals("com.android.systemui")) {
                z9 = true;
                break;
            }
        }
        Log.m6504d("NavigationBarUtils", "Navigationbar visibility:" + z9);
        return z9;
    }
}
