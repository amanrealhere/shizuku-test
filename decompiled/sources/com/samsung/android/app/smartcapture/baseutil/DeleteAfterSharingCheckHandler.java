package com.samsung.android.app.smartcapture.baseutil;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import p232j3.C6030g;

/* JADX INFO: loaded from: classes.dex */
public class DeleteAfterSharingCheckHandler {

    /* JADX INFO: renamed from: a */
    public final Context f12825a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences f12826b;

    public DeleteAfterSharingCheckHandler(Context context) {
        this.f12825a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m6183a(boolean z9) {
        Context context = this.f12825a;
        if (SmartCaptureSettingsUtils.m6695a(context, 0, "delete_shared_screenshots") == 1) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("delete_after_sharing_preference", 0);
        this.f12826b = sharedPreferences;
        if (!z9) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("checked_count", 0);
            editorEdit.apply();
            return;
        }
        int i11 = sharedPreferences.getInt("checked_count", 0) + 1;
        SharedPreferences.Editor editorEdit2 = this.f12826b.edit();
        editorEdit2.putInt("checked_count", i11);
        editorEdit2.apply();
        if (i11 < 3 || this.f12826b.getInt("notify_count", 0) >= 2) {
            return;
        }
        Resources resources = context.getResources();
        ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(new NotificationChannel("samsung_capture", FeatureUtils.m6377a(context), 2));
        C6030g c6030g = new C6030g(context, "samsung_capture");
        c6030g.f26956e = C6030g.m13846b(resources.getString(R.string.samsung_capture));
        c6030g.f26969r.icon = R.drawable.stat_sys_capture;
        c6030g.m13848c(16);
        c6030g.f26957f = C6030g.m13846b(resources.getString(R.string.notification_content_change_setting_delete_after_sharing));
        Intent intent = new Intent();
        intent.setAction("com.samsung.android.app.START_SETTINGS");
        intent.putExtra(":settings:fragment_args_key", "key_delete_shared_screenshots");
        c6030g.f26958g = PendingIntent.getActivity(context, 0, intent, 335544320);
        Notification notificationM13847a = c6030g.m13847a();
        notificationM13847a.extras.putCharSequence("android.substName", FeatureUtils.m6377a(context));
        ((NotificationManager) context.getSystemService("notification")).notify(5756, notificationM13847a);
        int i12 = this.f12826b.getInt("notify_count", 0) + 1;
        SharedPreferences.Editor editorEdit3 = this.f12826b.edit();
        editorEdit3.putInt("notify_count", i12);
        editorEdit3.apply();
    }
}
