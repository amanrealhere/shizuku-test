package com.samsung.android.app.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class KnoxRestrictionsReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle bundle;
        String action = intent.getAction();
        if (action != null && "com.samsung.android.knox.intent.action.KNOX_RESTRICTIONS_CHANGED_INTERNAL".equals(action)) {
            Bundle bundleM5498a = SettingsUtils.m5498a(context);
            String string = (bundleM5498a == null || !bundleM5498a.containsKey("screenshots_and_screen_recorder") || (bundle = bundleM5498a.getBundle("screenshots_and_screen_recorder")) == null) ? null : bundle.getString("value");
            Log.m6501a("KnoxRestrictionsReceiver", "onReceive : ACTION_KNOX_RESTRICTIONS_CHANGED " + string);
            if (string != null) {
                if ("0".equals(string)) {
                    Settings.System.putInt(context.getContentResolver(), "enable_smart_capture", 0);
                } else if ("1".equals(string)) {
                    Settings.System.putInt(context.getContentResolver(), "enable_smart_capture", 1);
                }
            }
        }
    }
}
