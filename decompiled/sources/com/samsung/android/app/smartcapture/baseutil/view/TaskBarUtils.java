package com.samsung.android.app.smartcapture.baseutil.view;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.view.SemWindowManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class TaskBarUtils {
    /* JADX INFO: renamed from: a */
    public static int m6750a(Context context) {
        int identifier = context.getResources().getIdentifier("task_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        Log.m6504d("TaskBarUtils", "TASK BAR HEIGHT: " + dimensionPixelSize);
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: b */
    public static int m6751b(Context context) {
        try {
            if (DexUtils.m6360i(context.getDisplay())) {
                return 0;
            }
        } catch (Exception unused) {
        }
        return Settings.Global.getInt(context.getContentResolver(), "sem_task_bar_available", 0);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6752c(Context context) {
        return Rune.f13091v && Settings.Global.getInt(context.getContentResolver(), "task_bar", 0) == 1;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6753d(Context context) {
        boolean z9 = false;
        if (context == null) {
            return false;
        }
        if (!m6752c(context)) {
            Log.m6504d("TaskBarUtils", "TaskBar visibility : false, taskbar disabled");
            return false;
        }
        String packageName = DeviceUtils.m6277B(context).getPackageName();
        if (!packageName.equals("com.android.settings") && !packageName.equals("com.sec.android.app.desktoplauncher")) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            intent.setPackage(packageName);
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, SpenSettingSelectionInfo.FIND_TYPE_LINK);
            if (resolveInfoResolveActivity != null && resolveInfoResolveActivity.activityInfo != null) {
                return false;
            }
        }
        List<SemWindowManager.VisibleWindowInfo> visibleWindowInfoList = SemWindowManager.getInstance().getVisibleWindowInfoList();
        if (visibleWindowInfoList == null) {
            Log.m6504d("TaskBarUtils", "TaskBar visibility : false, infoList is null");
            return false;
        }
        for (SemWindowManager.VisibleWindowInfo visibleWindowInfo : visibleWindowInfoList) {
            if (visibleWindowInfo.name.contains("TaskbarWindow") && visibleWindowInfo.packageName.equals("com.sec.android.app.launcher")) {
                z9 = true;
                break;
            }
        }
        Log.m6504d("TaskBarUtils", "TaskBar visibility : " + z9);
        return z9;
    }
}
