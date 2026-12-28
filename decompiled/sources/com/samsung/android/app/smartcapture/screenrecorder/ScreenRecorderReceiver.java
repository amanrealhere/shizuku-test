package com.samsung.android.app.smartcapture.screenrecorder;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        Log.m7178d("ScreenRecorderReceiver", "onReceive() action = ".concat(action));
        ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
        switch (action) {
            case "com.samsung.android.app.screenrecorder.sound_mute_checked":
                screenRecorderSharePreference.m7194g(context, "record_sound", "mute");
                break;
            case "com.samsung.android.app.screenrecorder.video_480_checked":
                screenRecorderSharePreference.m7194g(context, "video_quality", "480");
                break;
            case "com.samsung.android.app.screenrecorder.video_720_checked":
                screenRecorderSharePreference.m7194g(context, "video_quality", "720");
                break;
            case "com.samsung.android.app.screenrecorder.video_1080_checked":
                screenRecorderSharePreference.m7194g(context, "video_quality", "1080");
                break;
            case "com.samsung.android.app.screenrecorder.sound_media_checked":
                screenRecorderSharePreference.m7194g(context, "record_sound", "media_sound");
                break;
            case "com.samsung.intent.action.EMERGENCY_STATE_CHANGED":
                int intExtra = intent.getIntExtra("reason", 0);
                Log.m7178d("ScreenRecorderReceiver", "EMERGENCY_STATE_CHANGED, reason = " + intExtra);
                if (intExtra == 3 || intExtra == 2) {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    notificationManager.cancel(1334);
                    notificationManager.cancel(1332);
                    break;
                }
                break;
            case "com.samsung.android.app.screenrecorder.sound_all_checked":
                screenRecorderSharePreference.m7194g(context, "record_sound", "all_sounds_with_mic");
                break;
        }
    }
}
