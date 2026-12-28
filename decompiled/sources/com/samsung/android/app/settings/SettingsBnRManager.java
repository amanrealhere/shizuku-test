package com.samsung.android.app.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.lib.episode.Scene;
import com.samsung.android.lib.episode.SceneResult;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SettingsBnRManager extends BackupNRestoreManager {
    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: a */
    public final ArrayList mo5468a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("/SamsungCapture/Screenshots/ScreenshotToolbar");
        arrayList.add("/SamsungCapture/Screenshots/HideStatusAndNavigationBars");
        arrayList.add("/SamsungCapture/Screenshots/DeleteSharedScreenshots");
        arrayList.add("/SamsungCapture/Screenshots/SaveOriginalScreenshots");
        arrayList.add("/SamsungCapture/Screenshots/ScreenshotFormat");
        if (SmartCaptureSettingsUtils.m6696b()) {
            arrayList.add("/SamsungCapture/Screenshots/ScreenshotSavePath");
        }
        arrayList.add("/SamsungCapture/Screenshots/PenInfo");
        arrayList.add("/SamsungCapture/Screenshots/FavPenInfo");
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: b */
    public final Scene.Builder mo5469b(Context context, String str) {
        boolean z9;
        Scene.Builder builder = new Scene.Builder(str);
        str.getClass();
        switch (str) {
            case "/SamsungCapture/Screenshots/FavPenInfo":
                String string = context.getSharedPreferences("drawingSettingView", 0).getString("KEY_SETTING_FAVORITEPEN_INFO", "");
                builder.setValue(string);
                Log.m6504d("SettingsBnRManager", "backup, favPenInfo is " + string);
                if (string.isEmpty()) {
                    builder.setDefault(true);
                }
                return builder;
            case "/SamsungCapture/Screenshots/SaveOriginalScreenshots":
                z9 = Settings.System.getInt(context.getContentResolver(), "save_original_screenshots", 0) != 0;
                builder.setValue(Boolean.valueOf(z9));
                Log.m6504d("SettingsBnRManager", "backup, isSaveOriginalScreenshots is " + z9);
                if (!z9) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/Screenshots/DeleteSharedScreenshots":
                z9 = Settings.System.getInt(context.getContentResolver(), "delete_shared_screenshots", 0) != 0;
                builder.setValue(Boolean.valueOf(z9));
                Log.m6504d("SettingsBnRManager", "backup, isDeleteSharedScreenshots is " + z9);
                if (!z9) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/Screenshots/ScreenshotFormat":
                String string2 = Settings.System.getString(context.getContentResolver(), "smart_capture_screenshot_format");
                if (string2 == null) {
                    string2 = "JPG";
                }
                builder.setValue(string2);
                Log.m6504d("SettingsBnRManager", "backup, screenshotFormat is ".concat(string2));
                if ("JPG".equals(string2)) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/Screenshots/HideStatusAndNavigationBars":
                z9 = Settings.System.getInt(context.getContentResolver(), "exclude_systemui_screenshots", 0) != 0;
                builder.setValue(Boolean.valueOf(z9));
                Log.m6504d("SettingsBnRManager", "backup, isHideStatusAndNavigationBar is " + z9);
                if (!z9) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/Screenshots/ScreenshotToolbar":
                z9 = Settings.System.getInt(context.getContentResolver(), "enable_smart_capture", 1) != 0;
                builder.setValue(Boolean.valueOf(z9));
                Log.m6504d("SettingsBnRManager", "backup, isShowScreenshotToolbar is " + z9);
                if (z9) {
                    builder.setDefault(true);
                    return builder;
                }
                return builder;
            case "/SamsungCapture/Screenshots/ScreenshotSavePath":
                if (SmartCaptureSettingsUtils.m6696b()) {
                    String strM6424g = MediaSaveUtil.m6424g(context);
                    builder.setValue(strM6424g);
                    Log.m6504d("SettingsBnRManager", "backup, screenshotSavePath is ".concat(strM6424g));
                    if ("external_primary:DCIM/Screenshots".equals(strM6424g)) {
                        builder.setDefault(true);
                        return builder;
                    }
                }
                return builder;
            case "/SamsungCapture/Screenshots/PenInfo":
                String string3 = context.getSharedPreferences("drawingSettingView", 0).getString("KEY_SETTING_PEN_INFO", "");
                builder.setValue(string3);
                Log.m6504d("SettingsBnRManager", "backup, penInfo is " + string3);
                if (string3.isEmpty()) {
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
            case "/SamsungCapture/Screenshots/FavPenInfo":
                String value = scene.getValue("");
                Log.m6504d("SettingsBnRManager", "restore, favPenInfo is " + value);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("SettingsBnRManager", "restore, favPenInfo is saved");
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("drawingSettingView", 0).edit();
                editorEdit.putString("KEY_SETTING_FAVORITEPEN_INFO", value);
                editorEdit.apply();
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/Screenshots/SaveOriginalScreenshots":
                boolean valueBoolean = scene.getValueBoolean(false);
                Log.m6504d("SettingsBnRManager", "restore, isSaveOriginalScreenshots is " + valueBoolean);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("SettingsBnRManager", "restore, isSaveOriginalScreenshots is saved");
                Settings.System.putInt(context.getContentResolver(), "save_original_screenshots", valueBoolean ? 1 : 0);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/Screenshots/DeleteSharedScreenshots":
                boolean valueBoolean2 = scene.getValueBoolean(false);
                Log.m6504d("SettingsBnRManager", "restore, isDeleteSharedScreenshots is " + valueBoolean2);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("SettingsBnRManager", "restore, isDeleteSharedScreenshots is saved");
                Settings.System.putInt(context.getContentResolver(), "delete_shared_screenshots", valueBoolean2 ? 1 : 0);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/Screenshots/ScreenshotFormat":
                String value2 = scene.getValue("JPG");
                Log.m6504d("SettingsBnRManager", "restore, screenshotFormat is " + value2);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("SettingsBnRManager", "restore, screenshotFormat is saved");
                Settings.System.putString(context.getContentResolver(), "smart_capture_screenshot_format", value2);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/Screenshots/HideStatusAndNavigationBars":
                boolean valueBoolean3 = scene.getValueBoolean(false);
                Log.m6504d("SettingsBnRManager", "restore, isHideStatusAndNavigationBar is " + valueBoolean3);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("SettingsBnRManager", "restore, isHideStatusAndNavigationBar is saved");
                Settings.System.putInt(context.getContentResolver(), "exclude_systemui_screenshots", valueBoolean3 ? 1 : 0);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/Screenshots/ScreenshotToolbar":
                boolean valueBoolean4 = scene.getValueBoolean(true);
                Log.m6504d("SettingsBnRManager", "restore, isShowScreenshotToolbar is " + valueBoolean4);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("SettingsBnRManager", "restore, isShowScreenshotToolbar is saved");
                Settings.System.putInt(context.getContentResolver(), "enable_smart_capture", valueBoolean4 ? 1 : 0);
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            case "/SamsungCapture/Screenshots/ScreenshotSavePath":
                if (SmartCaptureSettingsUtils.m6696b()) {
                    String value3 = scene.getValue("external_primary:DCIM/Screenshots");
                    Log.m6504d("SettingsBnRManager", "restore, screenshotSavePath is " + value3);
                    if (scene.isDefault()) {
                        builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                        return builder;
                    }
                    Log.m6504d("SettingsBnRManager", "restore, screenshotSavePath is saved");
                    MediaSaveUtil.m6428k(context, value3);
                    builder.setResult(SceneResult.ResultType.RESULT_OK);
                }
                return builder;
            case "/SamsungCapture/Screenshots/PenInfo":
                String value4 = scene.getValue("");
                Log.m6504d("SettingsBnRManager", "restore, penInfo is " + value4);
                if (scene.isDefault()) {
                    builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
                    return builder;
                }
                Log.m6504d("SettingsBnRManager", "restore, penInfo is saved");
                SharedPreferences.Editor editorEdit2 = context.getSharedPreferences("drawingSettingView", 0).edit();
                editorEdit2.putString("KEY_SETTING_PEN_INFO", value4);
                editorEdit2.apply();
                builder.setResult(SceneResult.ResultType.RESULT_OK);
                return builder;
            default:
                return null;
        }
    }
}
