package com.samsung.android.app.smartcapture.baseutil.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class NotificationReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Log.m6501a("NotificationReceiver", "onReceive()");
        if (intent != null && "android.intent.action.LOCALE_CHANGED".equals(intent.getAction())) {
            Log.m6501a("NotificationReceiver", "onReceive, updating notification channel");
            Context context2 = new ScreenshotNotification(context).f13278a;
            ((NotificationManager) context2.getSystemService("notification")).createNotificationChannel(new NotificationChannel("samsung_capture", FeatureUtils.m6377a(context2), 2));
            if (Rune.f13079p) {
                ScreenRecorderNotification.m6551a(context);
            }
        }
    }
}
