package com.samsung.android.app.smartcapture.baseutil.file;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
import java.util.HashMap;
import p004a3.AbstractC0073a;
import p288lj.C6742c;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaSaveUtil {

    /* JADX INFO: renamed from: a */
    public static final String f13104a = "external_primary:" + Environment.DIRECTORY_DCIM;

    /* JADX INFO: renamed from: b */
    public static final Uri f13105b = Uri.parse("content://com.samsung.android.app.screenrecorder.provider/screen_recorder_settings/recording_save_path");

    public static class MediaSaveInfo {

        /* JADX INFO: renamed from: a */
        public String f13106a;

        /* JADX INFO: renamed from: b */
        public String f13107b;

        public MediaSaveInfo(String str) {
            String[] strArrSplit = str.split(":", 2);
            this.f13106a = strArrSplit[0];
            this.f13107b = strArrSplit[1];
        }

        public final String toString() {
            return this.f13106a + ":" + this.f13107b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6418a(MediaSaveInfo mediaSaveInfo) {
        String strM168t;
        String str = mediaSaveInfo.f13106a;
        if (str.equals("external_primary")) {
            strM168t = Environment.getExternalStorageDirectory().toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            String str2 = File.separator;
            strM168t = AbstractC0073a.m168t(sb2, str2, "storage", str2, str);
        }
        String str3 = mediaSaveInfo.f13107b;
        return !str3.isEmpty() ? AbstractC0073a.m167s(AbstractC0073a.m170v(strM168t), File.separator, str3) : strM168t;
    }

    /* JADX INFO: renamed from: b */
    public static String m6419b(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(f13105b, null, null, null, null);
        String strConcat = null;
        while (cursorQuery != null && cursorQuery.moveToNext()) {
            try {
                strConcat = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("value"));
            } catch (IllegalArgumentException unused) {
                cursorQuery.close();
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        AbstractC0073a.m148D("getRecordingSaveInfoDB : ", strConcat, "MediaSaveUtil");
        Uri uri = f13105b;
        if (strConcat == null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", "recording_save_path");
            contentValues.put("value", "external_primary:DCIM/Screen recordings");
            context.getContentResolver().insert(uri, contentValues);
            strConcat = "external_primary:DCIM/Screen recordings";
        } else if (!strConcat.contains(":")) {
            strConcat = "external_primary:".concat(strConcat);
        }
        String str = strConcat.split(":")[0];
        if (str.equals("external_primary") || MediaStore.getExternalVolumeNames(context).contains(str.toLowerCase())) {
            return strConcat;
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("id", "recording_save_path");
        contentValues2.put("value", "external_primary:DCIM/Screen recordings");
        context.getContentResolver().update(uri, contentValues2, null, null);
        return "external_primary:DCIM/Screen recordings";
    }

    /* JADX INFO: renamed from: c */
    public static String m6420c(String str, String str2) {
        if (str.equals(str2)) {
            return "Do not change";
        }
        String str3 = f13104a;
        if (str.startsWith(str3) && str2.startsWith(str3)) {
            return "Change (Internal storage> within DCIM";
        }
        return (str.startsWith("external_primary") && str2.startsWith("external_primary")) ? "Change (in the internal storage, DCIM, etc." : "Change (in addition to internal storage, SD";
    }

    /* JADX INFO: renamed from: d */
    public static String m6421d(Context context) {
        String str = new MediaSaveInfo(m6419b(context)).f13106a;
        if (str.equals("external_primary")) {
            return Environment.getExternalStorageDirectory().toString();
        }
        StringBuilder sb2 = new StringBuilder();
        String str2 = File.separator;
        return AbstractC0073a.m168t(sb2, str2, "storage", str2, str);
    }

    /* JADX INFO: renamed from: e */
    public static String m6422e(Context context) {
        String strM168t;
        MediaSaveInfo mediaSaveInfoM6423f = m6423f(context);
        String str = mediaSaveInfoM6423f.f13106a;
        String str2 = mediaSaveInfoM6423f.f13107b;
        if (str.equals("external_primary")) {
            strM168t = Environment.getExternalStorageDirectory().toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            String str3 = File.separator;
            strM168t = AbstractC0073a.m168t(sb2, str3, "storage", str3, str);
        }
        return !str2.isEmpty() ? AbstractC0073a.m167s(AbstractC0073a.m170v(strM168t), File.separator, str2) : strM168t;
    }

    /* JADX INFO: renamed from: f */
    public static MediaSaveInfo m6423f(Context context) {
        return new MediaSaveInfo(m6424g(context));
    }

    /* JADX INFO: renamed from: g */
    public static String m6424g(Context context) {
        String string;
        try {
            string = Settings.System.getString(context.getContentResolver(), "screenshot_current_save_dir");
        } catch (Exception e2) {
            Log.m6503c("MediaSaveUtil", "getScreenshotSaveInfoDB() Settings.System", e2);
            string = null;
        }
        AbstractC0073a.m148D("getScreenshotSaveInfoDB : ", string, "MediaSaveUtil");
        if (string == null || !string.contains(":")) {
            string = "external_primary:DCIM/Screenshots";
        }
        String str = string.split(":")[0];
        if (str.equals("external_primary") || MediaStore.getExternalVolumeNames(context).contains(str.toLowerCase())) {
            return string;
        }
        try {
            Settings.System.putString(context.getContentResolver(), "screenshot_current_save_dir", "external_primary:DCIM/Screenshots");
            return "external_primary:DCIM/Screenshots";
        } catch (Exception e11) {
            Log.m6503c("MediaSaveUtil", "setScreenshotSaveInfoDB() Settings.System", e11);
            return "external_primary:DCIM/Screenshots";
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m6425h(Context context, ContentResolver contentResolver, ContentValues contentValues, SmartClipDataExtractor.WebData webData, String str) {
        contentValues.put("is_pending", (Integer) 0);
        contentValues.put("_data", str);
        if (webData != null) {
            contentValues.put("captured_url", webData.f12926a);
            contentValues.put("captured_app", webData.f12927b);
        } else {
            contentValues.put("captured_app", DeviceUtils.m6282G(context));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("android:query-arg-legacy-view", true);
        contentResolver.insert(Uri.parse("content://secmedia/media"), contentValues, bundle);
        MediaScannerConnection.scanFile(context.getApplicationContext(), new String[]{str}, null, new C6742c(1));
    }

    /* JADX INFO: renamed from: i */
    public static Uri m6426i(Context context, ContentValues contentValues) {
        MediaSaveInfo mediaSaveInfoM6423f = m6423f(context);
        String str = mediaSaveInfoM6423f.f13107b;
        if (str.isEmpty()) {
            str = File.separator;
        }
        contentValues.put("relative_path", str);
        return context.getContentResolver().insert(MediaStore.Images.Media.getContentUri(mediaSaveInfoM6423f.f13106a.toLowerCase()), contentValues);
    }

    /* JADX INFO: renamed from: j */
    public static void m6427j(Context context, String str) {
        String strM6419b = m6419b(context);
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", "recording_save_path");
        contentValues.put("value", str);
        context.getContentResolver().update(f13105b, contentValues, null, null);
        Log.m6504d("MediaSaveUtil", "setRecordingSaveInfoDB : " + str);
        String strM6420c = m6420c(strM6419b, str);
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4021", strM6420c);
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4201", strM6420c);
    }

    /* JADX INFO: renamed from: k */
    public static void m6428k(Context context, String str) {
        String strM6424g = m6424g(context);
        try {
            Settings.System.putString(context.getContentResolver(), "screenshot_current_save_dir", str);
        } catch (Exception e2) {
            Log.m6503c("MediaSaveUtil", "setScreenshotSaveInfoDB() Settings.System", e2);
        }
        String strM6420c = m6420c(strM6424g, str);
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6196b("400", "4020", strM6420c);
        SmartCaptureSamsungAnalyticsUtils.m6198d(context, "4200", strM6420c);
    }

    /* JADX INFO: renamed from: l */
    public static void m6429l(Context context, Uri uri, String str) {
        boolean z9;
        if (uri == null) {
            return;
        }
        long length = new File(str).length();
        ContentValues contentValues = new ContentValues();
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.hardware.usb.action.USB_STATE"));
        if (intentRegisterReceiver == null) {
            z9 = false;
        } else {
            z9 = intentRegisterReceiver.getBooleanExtra("connected", false) && intentRegisterReceiver.getBooleanExtra("configured", false) && (intentRegisterReceiver.getBooleanExtra("mtp", false) || intentRegisterReceiver.getBooleanExtra("ptp", false));
            Log.m6504d("FileUtils", "isMTPHostConnected: " + z9);
        }
        if (z9) {
            contentValues.put("is_pending", (Integer) 1);
            m6430m(context, uri, contentValues);
            contentValues.put("is_pending", (Integer) 0);
        }
        contentValues.put(IParameterKey.SIZE, Long.valueOf(length));
        m6430m(context, uri, contentValues);
    }

    /* JADX INFO: renamed from: m */
    public static void m6430m(Context context, Uri uri, ContentValues contentValues) {
        String str = m6423f(context).f13107b;
        if (str.isEmpty()) {
            str = File.separator;
        }
        contentValues.put("relative_path", str);
        try {
            context.getContentResolver().update(uri, contentValues, null, null);
        } catch (Exception e2) {
            Log.m6503c("MediaSaveUtil", "updateMetadataToMediaStore: failed to update " + uri, e2);
        }
    }
}
