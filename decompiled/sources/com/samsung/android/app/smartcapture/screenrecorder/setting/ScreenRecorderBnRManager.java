package com.samsung.android.app.smartcapture.screenrecorder.setting;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.lib.episode.Scene;
import com.samsung.android.lib.episode.SceneResult;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderBnRManager extends BackupNRestoreManager {
    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: a */
    public final ArrayList mo5468a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("/SamsungCapture/ScreenRecorder/Sound");
        arrayList.add("/SamsungCapture/ScreenRecorder/VideoQuality");
        arrayList.add("/SamsungCapture/ScreenRecorder/SelfieVideoSize");
        arrayList.add("/SamsungCapture/ScreenRecorder/ShowTapsAndTouches");
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13069k) {
            arrayList.add("/SamsungCapture/ScreenRecorder/RecordTopFlexMode");
        }
        if (SmartCaptureSettingsUtils.m6696b()) {
            arrayList.add("/SamsungCapture/ScreenRecorder/ScreenRecorderSavePath");
        }
        arrayList.add("/SamsungCapture/ScreenRecorder/PenColorIndex");
        arrayList.add("/SamsungCapture/ScreenRecorder/PenSize");
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: b */
    public final Scene.Builder mo5469b(Context context, String str) {
        Scene.Builder builder = new Scene.Builder(str);
        ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
        str.getClass();
        switch (str) {
            case "/SamsungCapture/ScreenRecorder/ShowTapsAndTouches":
                boolean zM7189b = screenRecorderSharePreference.m7189b(context, "show_taps_and_touches", false);
                builder.setValue(Boolean.valueOf(zM7189b));
                Log.m6504d("ScreenRecorderBnRManager", "backup, show taps is " + zM7189b);
                if (!zM7189b) {
                    builder.setDefault(true);
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/PenSize":
                int iM7190c = screenRecorderSharePreference.m7190c(context, 50, "pen_size");
                builder.setValue(Integer.valueOf(iM7190c));
                Log.m6504d("ScreenRecorderBnRManager", "backup, pen size is " + iM7190c);
                if (iM7190c == 50) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/ScreenRecorderSavePath":
                if (SmartCaptureSettingsUtils.m6696b()) {
                    String strM6419b = MediaSaveUtil.m6419b(context);
                    builder.setValue(strM6419b);
                    Log.m6504d("ScreenRecorderBnRManager", "backup, recordingSavePath is ".concat(strM6419b));
                    if (strM6419b.equals("external_primary:DCIM/Screen recordings")) {
                        builder.setDefault(true);
                        return builder;
                    }
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/VideoQuality":
                String strM7191d = screenRecorderSharePreference.m7191d(context, "video_quality", "1080");
                builder.setValue(strM7191d);
                Log.m6504d("ScreenRecorderBnRManager", "backup, videoQuality is " + strM7191d);
                if ("1080".equals(strM7191d)) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/RecordTopFlexMode":
                HashMap map = DeviceUtils.f12964a;
                if (Rune.f13069k) {
                    boolean zM7189b2 = screenRecorderSharePreference.m7189b(context, "record_top_flex_mode", true);
                    builder.setValue(Boolean.valueOf(zM7189b2));
                    Log.m6504d("ScreenRecorderBnRManager", "backup, record top in flex mode is " + zM7189b2);
                    if (zM7189b2) {
                        builder.setDefault(true);
                        return builder;
                    }
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/SelfieVideoSize":
                int iM7198d = ScreenRecorderUtils.m7198d(context);
                builder.setValue(Integer.valueOf(iM7198d));
                Log.m6504d("ScreenRecorderBnRManager", "backup, selfie size is " + iM7198d);
                if (iM7198d == 2) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/PenColorIndex":
                int iM7190c2 = screenRecorderSharePreference.m7190c(context, 5, "pen_color_index");
                builder.setValue(Integer.valueOf(iM7190c2));
                Log.m6504d("ScreenRecorderBnRManager", "backup, penColorIndex is " + iM7190c2);
                if (iM7190c2 == 5) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/Sound":
                String strM7191d2 = screenRecorderSharePreference.m7191d(context, "record_sound", "media_sound");
                builder.setValue(strM7191d2);
                Log.m6504d("ScreenRecorderBnRManager", "backup, recordSound is " + strM7191d2);
                if ("media_sound".equals(strM7191d2)) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            default:
                return null;
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: c */
    public final SceneResult.Builder mo5470c(Context context, Scene scene) {
        SceneResult.Builder builder = new SceneResult.Builder(scene.getKey());
        String key = scene.getKey();
        key.getClass();
        switch (key) {
            case "/SamsungCapture/ScreenRecorder/ShowTapsAndTouches":
                boolean valueBoolean = scene.getValueBoolean(false);
                Log.m6504d("ScreenRecorderBnRManager", "restore, show taps is " + valueBoolean);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("ScreenRecorderBnRManager", "restore, show taps is " + valueBoolean + " saved");
                ScreenRecorderSharePreference.f14444c.m7192e(context, "show_taps_and_touches", valueBoolean);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/ScreenRecorder/PenSize":
                int valueInt = scene.getValueInt(50);
                Log.m6504d("ScreenRecorderBnRManager", "restore, pen size is " + valueInt);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("ScreenRecorderBnRManager", "restore, pen size  is " + valueInt + " saved");
                ScreenRecorderSharePreference.f14444c.m7193f(context, valueInt, "pen_size");
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/ScreenRecorder/ScreenRecorderSavePath":
                if (SmartCaptureSettingsUtils.m6696b()) {
                    String value = scene.getValue("external_primary:DCIM/Screen recordings");
                    Log.m6504d("ScreenRecorderBnRManager", "restore, recordingSavePath is " + value);
                    if (scene.isDefault()) {
                        builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                        return builder;
                    }
                    Log.m6504d("ScreenRecorderBnRManager", "restore, recordingSavePath is " + value);
                    MediaSaveUtil.m6427j(context, value);
                    builder.setResult(SceneResult.ResultType.RESULT_OK);
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/VideoQuality":
                String value2 = scene.getValue("1080");
                Log.m6504d("ScreenRecorderBnRManager", "restore, videoQuality is " + value2);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("ScreenRecorderBnRManager", "restore, videoQuality is " + value2 + " saved");
                ScreenRecorderSharePreference.f14444c.m7194g(context, "video_quality", value2);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/ScreenRecorder/RecordTopFlexMode":
                HashMap map = DeviceUtils.f12964a;
                if (Rune.f13069k) {
                    boolean valueBoolean2 = scene.getValueBoolean(true);
                    Log.m6504d("ScreenRecorderBnRManager", "restore, record top in flex mode is " + valueBoolean2);
                    if (scene.isDefault()) {
                        builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                        return builder;
                    }
                    Log.m6504d("ScreenRecorderBnRManager", "restore, record top in flex mode is " + valueBoolean2 + " saved");
                    ScreenRecorderSharePreference.f14444c.m7192e(context, "record_top_flex_mode", valueBoolean2);
                    builder.setResult(SceneResult.ResultType.RESULT_OK);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/ScreenRecorder/SelfieVideoSize":
                int valueInt2 = scene.getValueInt(2);
                Log.m6504d("ScreenRecorderBnRManager", "restore, selfie size is " + valueInt2);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("ScreenRecorderBnRManager", "restore, selfie size is " + valueInt2 + " saved");
                ScreenRecorderUtils.m7209o(context, valueInt2);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/ScreenRecorder/PenColorIndex":
                int valueInt3 = scene.getValueInt(5);
                Log.m6504d("ScreenRecorderBnRManager", "restore, penColorIndex is " + valueInt3);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("ScreenRecorderBnRManager", "restore, penColorIndex is " + valueInt3 + " saved");
                ScreenRecorderSharePreference.f14444c.m7193f(context, valueInt3, "pen_color_index");
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/ScreenRecorder/Sound":
                String value3 = scene.getValue("media_sound");
                Log.m6504d("ScreenRecorderBnRManager", "restore, recordSound is " + value3);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("ScreenRecorderBnRManager", "restore, recordSound is " + value3 + " saved");
                ScreenRecorderSharePreference.f14444c.m7194g(context, "record_sound", value3);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            default:
                return null;
        }
    }
}
