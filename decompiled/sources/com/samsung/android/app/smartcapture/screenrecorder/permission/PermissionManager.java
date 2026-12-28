package com.samsung.android.app.smartcapture.screenrecorder.permission;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PermissionManager {

    /* JADX INFO: renamed from: a */
    public static final String[] f14084a = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};

    /* JADX INFO: renamed from: b */
    public static ResultHandler f14085b;

    /* JADX INFO: renamed from: c */
    public static PermissionCheckAbortRequestListener f14086c;

    public interface PermissionCheckAbortRequestListener {
    }

    public interface ResultHandler {
        /* JADX INFO: renamed from: a */
        void mo7038a(boolean z9, boolean z11);
    }

    /* JADX INFO: renamed from: a */
    public static void m7065a() {
        PermissionCheckAbortRequestListener permissionCheckAbortRequestListener = f14086c;
        if (permissionCheckAbortRequestListener != null) {
            PermissionCheckActivity.this.finishAndRemoveTask();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7066b(Context context) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 2; i11++) {
            String str = f14084a[i11];
            if (context.checkSelfPermission(str) != 0) {
                arrayList.add(str);
            }
        }
        return ((String[]) arrayList.toArray(new String[arrayList.size()])).length == 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7067c(Context context) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        List listM6346w = DeviceUtils.m6346w(context, EnumC1814f0.EDITION_MAX_VALUE);
        if (listM6346w != null && !listM6346w.isEmpty()) {
            Iterator it = listM6346w.iterator();
            while (it.hasNext() && (runningTaskInfo = (ActivityManager.RunningTaskInfo) it.next()) != null) {
                try {
                    ComponentName componentName = runningTaskInfo.baseActivity;
                    if (componentName != null && componentName.getClassName().equals(PermissionCheckActivity.class.getName())) {
                        return true;
                    }
                    ComponentName componentName2 = runningTaskInfo.topActivity;
                    if (componentName2 != null && componentName2.getClassName().equals(PermissionCheckActivity.class.getName())) {
                        return true;
                    }
                } catch (Exception e2) {
                    Log.m6502b("DeviceUtils", e2.toString());
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m7068d(Context context, ResultHandler resultHandler, boolean z9) {
        com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7175a("PermissionManager", "requestPermissions, isRecordAudioOnly : " + z9);
        if (m7066b(context)) {
            com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7175a("PermissionManager", "requestPermissions : All permissions are acquired");
            resultHandler.mo7038a(true, false);
            return;
        }
        if (!m7067c(context)) {
            Intent intent = new Intent(context, (Class<?>) PermissionCheckActivity.class);
            intent.addFlags(813793280);
            intent.putExtra("recordAudioOnly", z9);
            context.startActivity(intent);
        }
        f14085b = resultHandler;
    }
}
