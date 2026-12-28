package com.samsung.android.app.smartcapture.baseutil.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.view.ContextThemeWrapper;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderNotification {

    /* JADX INFO: renamed from: a */
    public final Context f13294a;

    /* JADX INFO: renamed from: b */
    public NotificationManager f13295b;

    public ScreenRecorderNotification(ContextThemeWrapper contextThemeWrapper) {
        this.f13294a = contextThemeWrapper.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static void m6551a(Context context) {
        ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(new NotificationChannel("CHANNEL_ID_RECORDING_SCREEN", context.getString(R.string.screen_recorder), 2));
    }
}
