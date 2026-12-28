package com.samsung.android.sdk.bixby2.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.sdk.bixby2.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ApplicationTriggerReceiver extends BroadcastReceiver {
    private static final String TAG = "ApplicationTriggerReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        LogUtil.m8530i(TAG, "onReceived()");
        if (context != null) {
            context.unregisterReceiver(this);
            LogUtil.m8530i(TAG, "ApplicationTriggerReceiver unRegistered");
        }
    }
}
