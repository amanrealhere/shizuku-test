package com.samsung.android.app.settings;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SemEnterpriseDeviceManagerWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class SettingsUtils {
    /* JADX INFO: renamed from: a */
    public static Bundle m5498a(Context context) {
        Bundle bundleM6627a = new SemEnterpriseDeviceManagerWrapper(context).m6627a();
        if (bundleM6627a == null || bundleM6627a.isEmpty()) {
            return null;
        }
        return bundleM6627a;
    }

    /* JADX INFO: renamed from: b */
    public static Intent m5499b(Context context, String str) {
        Intent intent = new Intent("com.sec.android.app.myfiles.PICK_SELECT_PATH");
        intent.putExtra("uri", str);
        intent.putExtra("ONLY_FOLDER", true);
        intent.putExtra("EXCLUDE_REMOVABLE_STORAGE", true);
        String str2 = MediaSaveUtil.f13104a;
        if (MediaStore.getExternalVolumeNames(context).size() > 1) {
            return intent;
        }
        intent.putExtra("TOP_PATH", Environment.getExternalStorageDirectory().toString());
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5500c(BaseScreenshotSettingsActivity baseScreenshotSettingsActivity) {
        if (SepWrapper$Build$VERSION.m6645a() < 130000) {
            return false;
        }
        return baseScreenshotSettingsActivity.getResources().getConfiguration().semIsPopOver();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5501d(Context context, String str) {
        Bundle bundle;
        Bundle bundleM5498a = m5498a(context);
        if (bundleM5498a == null || !bundleM5498a.containsKey(str) || (bundle = bundleM5498a.getBundle(str)) == null) {
            return false;
        }
        return bundle.getBoolean("hide") || bundle.getBoolean("grayout");
    }

    /* JADX INFO: renamed from: e */
    public static void m5502e(Context context) {
        Log.m6504d("SettingsUtils", "resetSettings");
        boolean zM6696b = SmartCaptureSettingsUtils.m6696b();
        ContentResolver contentResolver = context.getContentResolver();
        Settings.System.putInt(contentResolver, "enable_smart_capture", 1);
        Settings.System.putInt(contentResolver, "exclude_systemui_screenshots", 0);
        Settings.System.putInt(contentResolver, "delete_shared_screenshots", 0);
        Settings.System.putString(contentResolver, "smart_capture_screenshot_format", "JPG");
        if (zM6696b) {
            MediaSaveUtil.m6428k(context, "external_primary:DCIM/Screenshots");
        }
        if (SepWrapper$Build$VERSION.m6645a() > 140000) {
            Settings.System.putInt(contentResolver, "save_original_screenshots", 0);
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("drawingSettingView", 0).edit();
        editorEdit.clear();
        editorEdit.apply();
        SharedPreferences.Editor editorEdit2 = context.getSharedPreferences(context.getPackageName() + "_preferences", 4).edit();
        editorEdit2.remove("is_first_time_usage");
        editorEdit2.apply();
        SharedPreferences sharedPreferences = context.getSharedPreferences("smart_capture_guided_tour_popup", 4);
        SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
        editorEdit3.remove("doNotShowAgainPopup");
        editorEdit3.apply();
        Log.m6504d("SettingsUtils", "preference for showing tooltip first time is cleared, result = " + sharedPreferences.contains("doNotShowAgainPopup"));
        synchronized (ScreenRecorderSharePreference.f14444c.f14447b) {
            SharedPreferences.Editor editorEdit4 = context.getSharedPreferences(ScreenRecorderSharePreference.f14445d, 0).edit();
            editorEdit4.clear();
            editorEdit4.apply();
        }
        ScreenRecorderUtils.m7209o(context, 2);
        if (zM6696b) {
            MediaSaveUtil.m6427j(context, "external_primary:DCIM/Screen recordings");
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m5503f(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
        boolean z9 = Settings.System.getInt(contentResolver, "enable_smart_capture", 1) != 0;
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4092", z9);
        SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4093", Settings.System.getInt(contentResolver, "exclude_systemui_screenshots", 0) != 0);
        SmartCaptureSamsungAnalyticsUtils.m6199e(context, "4094", Settings.System.getInt(contentResolver, "delete_shared_screenshots", 0) != 0);
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4095", Settings.System.getString(contentResolver, "smart_capture_screenshot_format"));
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4191", screenRecorderSharePreference.m7191d(context, "record_sound", "media_sound"));
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4194", screenRecorderSharePreference.m7191d(context, "video_quality", "1080"));
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4197", String.valueOf(ScreenRecorderUtils.m7198d(context)));
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4198", String.valueOf(screenRecorderSharePreference.m7189b(context, "show_taps_and_touches", false) ? 1 : 0));
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4202", String.valueOf(screenRecorderSharePreference.m7189b(context, "record_top_flex_mode", false) ? 1 : 0));
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("samsung_capture_sa_status_shared_prefs", 0).edit();
        editorEdit.putBoolean("key_samsung_capture_status_log_written", true);
        editorEdit.apply();
    }
}
