package com.samsung.android.app;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.samsung.android.app.settings.SettingsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import p008a7.RunnableC0129f;

/* JADX INFO: loaded from: classes.dex */
public class SmartCaptureReceiver extends BroadcastReceiver {
    static final String ACTION_UPDATE_CUSTOMTILE_VISIBILITY = "com.samsung.systemui.qs.action.ACTION_UPDATE_CUSTOMTILE_VISIBILITY";
    private static final String SETTINGS_ALIAS_CLASS_NAME = "com.samsung.android.app.settings.SettingsAliasActivity";
    private static final String SETTINGS_CLASS_NAME = "com.samsung.android.app.settings.SettingsActivity";
    private static final String TAG = "SmartCaptureReceiver";
    private static final String TILE_SERVICE_CLASS_NAME = "com.samsung.android.app.screenrecorder.view.RecordScreenTile";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prepareScreenAiEngine$0(Context context, BroadcastReceiver.PendingResult pendingResult) {
        try {
            ConfigurationRepository.f12930a.getClass();
            ConfigurationRepository.m6265c();
            ScreenAiEngine.f16395a.getClass();
            ScreenAiEngine.m7820e(context);
        } catch (Exception e2) {
            Log.m6502b(TAG, "prepareScreenAiEngine failed : " + e2);
        } finally {
            if (pendingResult != null) {
                pendingResult.finish();
            }
        }
    }

    private void prepareScreenAiEngine(Context context) {
        new Thread(new RunnableC0129f(9, context, goAsync()), "SmartCaptureReceiver-prepare").start();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.m6504d(TAG, "action = " + intent.getAction());
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        switch (action) {
            case "android.intent.action.LOCALE_CHANGED":
                prepareScreenAiEngine(context);
                break;
            case "android.intent.action.BOOT_COMPLETED":
            case "android.intent.action.MY_PACKAGE_REPLACED":
                int i11 = SmartCaptureSamsungAnalyticsUtils.f12842a;
                if (!context.getSharedPreferences("samsung_capture_sa_status_shared_prefs", 0).getBoolean("key_samsung_capture_status_log_written", false)) {
                    SettingsUtils.m5503f(context);
                }
                if (!Rune.f13079p) {
                    try {
                        Log.m6504d(TAG, "SCREEN_RECORDER feature is disabled");
                        PackageManager packageManager = context.getPackageManager();
                        packageManager.setComponentEnabledSetting(new ComponentName("com.samsung.android.app.smartcapture", SETTINGS_ALIAS_CLASS_NAME), 1, 1);
                        packageManager.setComponentEnabledSetting(new ComponentName("com.samsung.android.app.smartcapture", SETTINGS_CLASS_NAME), 2, 1);
                        packageManager.setComponentEnabledSetting(new ComponentName("com.samsung.android.app.smartcapture", TILE_SERVICE_CLASS_NAME), 2, 1);
                    } catch (Exception e2) {
                        Log.m6502b(TAG, e2.toString());
                    }
                    break;
                } else {
                    Log.m6504d(TAG, "SCREEN_RECORDER feature is enabled");
                    try {
                        PackageManager packageManager2 = context.getPackageManager();
                        packageManager2.setComponentEnabledSetting(new ComponentName("com.samsung.android.app.smartcapture", SETTINGS_CLASS_NAME), 1, 1);
                        packageManager2.setComponentEnabledSetting(new ComponentName("com.samsung.android.app.smartcapture", SETTINGS_ALIAS_CLASS_NAME), 2, 1);
                        if (packageManager2.getComponentEnabledSetting(new ComponentName("com.samsung.android.app.smartcapture", TILE_SERVICE_CLASS_NAME)) != 1) {
                            Log.m6504d(TAG, "RecordScreenTile service is disabled. But Floating feature enabled.");
                            packageManager2.setComponentEnabledSetting(new ComponentName("com.samsung.android.app.smartcapture", TILE_SERVICE_CLASS_NAME), 1, 1);
                        }
                    } catch (Exception e11) {
                        Log.m6502b(TAG, e11.toString());
                    }
                    break;
                }
                prepareScreenAiEngine(context);
                break;
        }
    }
}
