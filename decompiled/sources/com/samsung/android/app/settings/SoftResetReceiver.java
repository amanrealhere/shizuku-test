package com.samsung.android.app.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class SoftResetReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action != null && "com.samsung.intent.action.SETTINGS_SOFT_RESET".equals(action)) {
            Log.m6501a("SoftResetReceiver", "onReceive : ACTION_SETTINGS_SOFT_RESET");
            SettingsUtils.m5502e(context);
        }
    }
}
