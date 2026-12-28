package com.samsung.android.app.smartcapture.screenwriter;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.DeleteAfterSharingCheckHandler;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.BaseNotification;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DeleteAfterSharingCheckboxReceiver extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    public static void m7459a(Context context, boolean z9, boolean z11) {
        ScreenWriterActivity screenWriterActivity;
        boolean z12 = ScreenWriterActivity.f15264M3;
        synchronized (ScreenWriterActivity.class) {
            screenWriterActivity = ScreenWriterActivity.f15265N3;
        }
        if (screenWriterActivity != null) {
            boolean z13 = true;
            screenWriterActivity.f15355u3 = true;
            if (z11) {
                if (!z9) {
                    screenWriterActivity.m7470H(false);
                }
                screenWriterActivity.m7491m(false, null);
            } else {
                if (DeviceUtils.m6315g0(context) && !PackageUtils.m6556b(context, "com.sec.android.gallery3d")) {
                    z13 = false;
                }
                screenWriterActivity.m7465C(z13);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ScreenWriterActivity screenWriterActivity;
        if (intent != null && "com.android.intentresolver.action.DELETE_AFTER_SHARING".equals(intent.getAction())) {
            boolean booleanExtra = intent.getBooleanExtra("checked_value", false);
            ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT", ComponentName.class);
            String packageName = componentName != null ? componentName.getPackageName() : null;
            Log.m6504d("DeleteAfterSharingCheckboxReceiver", "onReceive() : isDeleteAfterSharingChecked : " + booleanExtra + " chosenPackageName : " + packageName);
            boolean z9 = ScreenWriterActivity.f15264M3;
            synchronized (ScreenWriterActivity.class) {
                screenWriterActivity = ScreenWriterActivity.f15265N3;
            }
            boolean z11 = true;
            if (screenWriterActivity != null) {
                Log.m6504d("ScreenWriterActivity", "setSharedComponent()");
                screenWriterActivity.f15281G3 = true;
                if (screenWriterActivity.f15287J2) {
                    SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("309", "3092", packageName);
                } else {
                    boolean zM7501w = screenWriterActivity.m7501w();
                    String strM7480R = screenWriterActivity.m7480R();
                    boolean z12 = screenWriterActivity.f15289K2;
                    String strM7479Q = screenWriterActivity.m7479Q();
                    SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                    HashMap map = new HashMap();
                    map.put("Draw", zM7501w ? "1" : "0");
                    map.put("Crop", strM7480R);
                    map.put("Scroll capture", z12 ? "1" : "0");
                    map.put("Smart crop", strM7479Q);
                    map.put("BG app", packageName);
                    SmartCaptureSamsungAnalyticsUtils.m6197c("360", "3624", map);
                }
            } else {
                Log.m6502b("DeleteAfterSharingCheckboxReceiver", "FlashAnnotateActivity instance is null.");
            }
            Bundle extras = intent.getExtras();
            if (extras == null) {
                Log.m6502b("DeleteAfterSharingCheckboxReceiver", "bundle is null");
                return;
            }
            int i11 = extras.getInt("origin");
            if (i11 == 1) {
                if (booleanExtra) {
                    String string = extras.getString("originalImageFilePath");
                    if (!TextUtils.isEmpty(string) && FileUtils.m6407i(context, string)) {
                        BaseNotification.m6546b(context);
                        Log.m6504d("DeleteAfterSharingCheckboxReceiver", "onReceive() : file delete success");
                    }
                }
                m7459a(context, true, booleanExtra);
            } else if (i11 == 2 || i11 == 3 || i11 == 4) {
                if (!booleanExtra && !"com.samsung.android.app.memory".equals(packageName)) {
                    z11 = false;
                }
                m7459a(context, false, z11);
            } else {
                Log.m6502b("DeleteAfterSharingCheckboxReceiver", "Invalid origin value");
            }
            new DeleteAfterSharingCheckHandler(context).m6183a(booleanExtra);
        }
    }
}
