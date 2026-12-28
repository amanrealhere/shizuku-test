package com.samsung.android.app.settings;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import com.samsung.android.settings.search.provider.SecSearchIndexablesContract;
import com.samsung.android.settings.search.provider.SecSearchIndexablesProvider;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchIndexablesProvider extends SecSearchIndexablesProvider {

    /* JADX INFO: renamed from: a */
    public Context f9999a;

    /* JADX INFO: renamed from: a */
    public final void m5489a() {
        Context context = getContext();
        if (context == null || this.f9999a == context) {
            return;
        }
        this.f9999a = context;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // com.samsung.android.settings.search.provider.SearchIndexablesProvider
    public final Cursor queryNonIndexableKeys(String[] strArr) {
        return null;
    }

    @Override // com.samsung.android.settings.search.provider.SearchIndexablesProvider
    public final Cursor queryRawData(String[] strArr) {
        char c11;
        char c12;
        m5489a();
        if (this.f9999a == null) {
            return null;
        }
        String[] strArr2 = SecSearchIndexablesContract.INDEXABLES_RAW_COLUMNS;
        MatrixCursor matrixCursor = new MatrixCursor(strArr2);
        Object[] objArr = new Object[strArr2.length];
        boolean z9 = Rune.f13079p;
        if (z9) {
            objArr[1] = String.valueOf(R.string.screenshots_and_screen_recordings);
            objArr[12] = "key_screenshots_and_recorder";
            c11 = 2;
            objArr[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            c12 = 5;
            objArr[2] = this.f9999a.getString(R.string.screenshots_and_screen_recorder_summary);
            objArr[5] = this.f9999a.getString(R.string.screenshot_keyword_capture);
            objArr[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            objArr[10] = this.f9999a.getPackageName();
            objArr[11] = "com.samsung.android.app.settings.SettingsActivity";
        } else {
            c11 = 2;
            c12 = 5;
            objArr[1] = String.valueOf(R.string.screenshots);
            objArr[12] = "key_screenshots";
            objArr[6] = this.f9999a.getString(R.string.screenshots);
            objArr[2] = this.f9999a.getString(R.string.screenshots_setting_summary);
            objArr[5] = this.f9999a.getString(R.string.screenshot_keyword_capture);
            objArr[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            objArr[10] = this.f9999a.getPackageName();
            objArr[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
        }
        matrixCursor.addRow(objArr);
        Object[] objArr2 = new Object[strArr2.length];
        objArr2[1] = String.valueOf(R.string.settings_show_toolbar_after_capturing);
        objArr2[12] = "key_screenshot_toolbar";
        objArr2[c12] = this.f9999a.getString(R.string.screenshot_toolbar_keyword);
        objArr2[c11] = this.f9999a.getString(R.string.screenshot_toolbar_summary);
        objArr2[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
        objArr2[10] = this.f9999a.getPackageName();
        if (z9) {
            objArr2[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr2[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr2[11] = "com.samsung.android.app.settings.SettingsActivity";
        } else {
            objArr2[6] = this.f9999a.getString(R.string.screenshots);
            objArr2[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr2[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
        }
        matrixCursor.addRow(objArr2);
        Object[] objArr3 = new Object[strArr2.length];
        objArr3[1] = NavigationBarUtils.m6737c(this.f9999a) ? String.valueOf(R.string.hide_status_and_navigation_bars) : String.valueOf(R.string.hide_status_bar);
        objArr3[12] = "key_hide_status_and_navigation_bars";
        if (NavigationBarUtils.m6737c(this.f9999a)) {
            objArr3[c12] = this.f9999a.getString(R.string.hide_status_and_navigation_bars_keyword);
        }
        objArr3[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
        objArr3[10] = this.f9999a.getPackageName();
        if (z9) {
            objArr3[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr3[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr3[11] = "com.samsung.android.app.settings.SettingsActivity";
        } else {
            objArr3[6] = this.f9999a.getString(R.string.screenshots);
            objArr3[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr3[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
        }
        matrixCursor.addRow(objArr3);
        Object[] objArr4 = new Object[strArr2.length];
        objArr4[1] = String.valueOf(R.string.delete_shared_screenshots);
        objArr4[12] = "key_delete_shared_screenshots";
        objArr4[c12] = this.f9999a.getString(R.string.delete_shared_screenshots_keyword);
        objArr4[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
        objArr4[10] = this.f9999a.getPackageName();
        if (z9) {
            objArr4[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr4[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr4[11] = "com.samsung.android.app.settings.SettingsActivity";
        } else {
            objArr4[6] = this.f9999a.getString(R.string.screenshots);
            objArr4[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr4[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
        }
        matrixCursor.addRow(objArr4);
        if (SepWrapper$Build$VERSION.m6645a() > 140000) {
            Object[] objArr5 = new Object[strArr2.length];
            objArr5[1] = String.valueOf(R.string.save_original_screenshots);
            objArr5[12] = "key_save_original_screenshots";
            objArr5[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            objArr5[10] = this.f9999a.getPackageName();
            if (z9) {
                objArr5[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
                objArr5[7] = "com.samsung.android.app.settings.SettingsActivity";
                objArr5[11] = "com.samsung.android.app.settings.SettingsActivity";
            } else {
                objArr5[6] = this.f9999a.getString(R.string.screenshots);
                objArr5[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
                objArr5[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
            }
            matrixCursor.addRow(objArr5);
        }
        Object[] objArr6 = new Object[strArr2.length];
        objArr6[1] = String.valueOf(R.string.screenshot_format);
        objArr6[12] = "key_screenshot_format";
        objArr6[c12] = this.f9999a.getString(R.string.screenshot_format_keyword);
        objArr6[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
        objArr6[10] = this.f9999a.getPackageName();
        if (z9) {
            objArr6[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr6[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr6[11] = "com.samsung.android.app.settings.SettingsActivity";
        } else {
            objArr6[6] = this.f9999a.getString(R.string.screenshots);
            objArr6[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr6[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
        }
        matrixCursor.addRow(objArr6);
        if (SmartCaptureSettingsUtils.m6696b()) {
            Object[] objArr7 = new Object[strArr2.length];
            objArr7[1] = String.valueOf(R.string.settings_folder_picker_screenshots_in);
            objArr7[12] = "key_screenshot_folder_picker";
            objArr7[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            objArr7[10] = this.f9999a.getPackageName();
            if (z9) {
                objArr7[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
                objArr7[7] = "com.samsung.android.app.settings.SettingsActivity";
                objArr7[11] = "com.samsung.android.app.settings.SettingsActivity";
            } else {
                objArr7[6] = this.f9999a.getString(R.string.screenshots);
                objArr7[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
                objArr7[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
            }
            matrixCursor.addRow(objArr7);
        }
        Object[] objArr8 = new Object[strArr2.length];
        objArr8[1] = String.valueOf(R.string.permissions);
        objArr8[12] = "key_permissions";
        objArr8[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
        objArr8[10] = this.f9999a.getPackageName();
        if (z9) {
            objArr8[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr8[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr8[11] = "com.samsung.android.app.settings.SettingsActivity";
        } else {
            objArr8[6] = this.f9999a.getString(R.string.screenshots);
            objArr8[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr8[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
        }
        matrixCursor.addRow(objArr8);
        Object[] objArr9 = new Object[strArr2.length];
        objArr9[1] = this.f9999a.getString(R.string.about_samsung_capture);
        objArr9[12] = "key_about_samsung_capture";
        objArr9[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
        objArr9[10] = this.f9999a.getPackageName();
        if (z9) {
            objArr9[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr9[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr9[11] = "com.samsung.android.app.settings.SettingsActivity";
        } else {
            objArr9[6] = this.f9999a.getString(R.string.screenshots);
            objArr9[7] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr9[11] = "com.samsung.android.app.settings.SettingsAliasActivity";
        }
        matrixCursor.addRow(objArr9);
        if (z9) {
            Object[] objArr10 = new Object[strArr2.length];
            objArr10[1] = String.valueOf(R.string.record_sound);
            objArr10[12] = "key_screen_recorder_sound_settings";
            objArr10[c12] = this.f9999a.getString(R.string.sound_keyword);
            objArr10[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr10[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr10[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            objArr10[10] = this.f9999a.getPackageName();
            objArr10[11] = "com.samsung.android.app.settings.SettingsActivity";
            matrixCursor.addRow(objArr10);
            Object[] objArr11 = new Object[strArr2.length];
            objArr11[1] = String.valueOf(R.string.video_quality);
            objArr11[12] = "key_screen_recorder_video_settings";
            objArr11[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr11[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr11[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            objArr11[10] = this.f9999a.getPackageName();
            objArr11[11] = "com.samsung.android.app.settings.SettingsActivity";
            matrixCursor.addRow(objArr11);
            if (ScreenRecorderUtils.m7204j()) {
                Object[] objArr12 = new Object[strArr2.length];
                objArr12[1] = String.valueOf(R.string.selfie_video_size);
                objArr12[12] = "key_screen_recorder_profile_size_settings";
                objArr12[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
                objArr12[7] = "com.samsung.android.app.settings.SettingsActivity";
                objArr12[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
                objArr12[10] = this.f9999a.getPackageName();
                objArr12[11] = "com.samsung.android.app.settings.SettingsActivity";
                matrixCursor.addRow(objArr12);
            }
            Object[] objArr13 = new Object[strArr2.length];
            objArr13[1] = String.valueOf(R.string.show_taps_and_touches);
            objArr13[12] = "key_show_taps_and_touches";
            objArr13[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
            objArr13[7] = "com.samsung.android.app.settings.SettingsActivity";
            objArr13[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            objArr13[10] = this.f9999a.getPackageName();
            objArr13[11] = "com.samsung.android.app.settings.SettingsActivity";
            matrixCursor.addRow(objArr13);
            if (SmartCaptureSettingsUtils.m6696b()) {
                Object[] objArr14 = new Object[strArr2.length];
                objArr14[1] = String.valueOf(R.string.settings_folder_picker_screen_recordings_in);
                objArr14[12] = "key_screen_recorder_folder_picker";
                objArr14[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
                objArr14[7] = "com.samsung.android.app.settings.SettingsActivity";
                objArr14[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
                objArr14[10] = this.f9999a.getPackageName();
                objArr14[11] = "com.samsung.android.app.settings.SettingsActivity";
                matrixCursor.addRow(objArr14);
            }
            HashMap map = DeviceUtils.f12964a;
            if (Rune.f13069k) {
                Object[] objArr15 = new Object[strArr2.length];
                objArr15[1] = String.valueOf(R.string.record_top_flex_mode);
                objArr15[12] = "key_record_top_flex_mode";
                objArr15[6] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
                objArr15[7] = "com.samsung.android.app.settings.SettingsActivity";
                objArr15[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
                objArr15[10] = this.f9999a.getPackageName();
                objArr15[11] = "com.samsung.android.app.settings.SettingsActivity";
                matrixCursor.addRow(objArr15);
            }
        }
        return matrixCursor;
    }

    @Override // com.samsung.android.settings.search.provider.SecSearchIndexablesProvider, com.samsung.android.settings.search.provider.SearchIndexablesProvider
    public final Cursor querySiteMapPairs() {
        m5489a();
        if (this.f9999a == null) {
            return null;
        }
        String[] strArr = SecSearchIndexablesContract.SITE_MAP_COLUMNS;
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        Object[] objArr = new Object[strArr.length];
        boolean z9 = Rune.f13079p;
        if (z9) {
            objArr[0] = "com.samsung.android.settings.usefulfeature.Usefulfeature";
            objArr[1] = this.f9999a.getString(R.string.useful_feature_title);
            objArr[2] = "com.samsung.android.app.settings.SettingsActivity";
            objArr[3] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
        } else {
            objArr[0] = "com.samsung.android.settings.usefulfeature.Usefulfeature";
            objArr[1] = this.f9999a.getString(R.string.useful_feature_title);
            objArr[2] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr[3] = this.f9999a.getString(R.string.screenshots);
        }
        matrixCursor.addRow(objArr);
        Object[] objArr2 = new Object[strArr.length];
        if (z9) {
            objArr2[0] = "com.samsung.android.app.settings.SettingsActivity";
            objArr2[1] = this.f9999a.getString(R.string.screenshots_and_screen_recordings);
        } else {
            objArr2[0] = "com.samsung.android.app.settings.SettingsAliasActivity";
            objArr2[1] = this.f9999a.getString(R.string.screenshots);
        }
        objArr2[2] = PreferenceSettingsActivity.class.getName();
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    @Override // com.samsung.android.settings.search.provider.SearchIndexablesProvider
    public final Cursor queryXmlResources(String[] strArr) {
        return null;
    }

    @Override // com.samsung.android.settings.search.provider.SecSearchIndexablesProvider
    public final String secQueryGetFingerprint() {
        m5489a();
        Context context = this.f9999a;
        if (context == null) {
            Log.m6507g("SearchIndexablesProvider", "secQueryGetFingerprint() mContext is null");
            return "";
        }
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(this.f9999a.getPackageName(), 0).getLongVersionCode());
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m6502b("SearchIndexablesProvider", "NameNotFoundException = " + e2);
            return "";
        }
    }

    @Override // com.samsung.android.settings.search.provider.SecSearchIndexablesProvider
    public final Cursor secQueryNonIndexableKeys(String[] strArr, Bundle bundle) {
        boolean z9;
        m5489a();
        if (this.f9999a == null) {
            return null;
        }
        String[] strArr2 = SecSearchIndexablesContract.NON_INDEXABLES_KEYS_COLUMNS;
        MatrixCursor matrixCursor = new MatrixCursor(strArr2);
        if (SettingsUtils.m5501d(this.f9999a, "screenshots_and_screen_recorder")) {
            Object[] objArr = new Object[strArr2.length];
            if (Rune.f13079p) {
                objArr[0] = "key_screenshots_and_recorder";
            } else {
                objArr[0] = "key_screenshots";
            }
            matrixCursor.addRow(objArr);
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9 || SettingsUtils.m5501d(this.f9999a, "smartcapture_screenshot_toolbar")) {
            Object[] objArr2 = new Object[strArr2.length];
            objArr2[0] = "key_screenshot_toolbar";
            matrixCursor.addRow(objArr2);
        }
        if (z9 || SettingsUtils.m5501d(this.f9999a, "smartcapture_delete_shared_screenshots")) {
            Object[] objArr3 = new Object[strArr2.length];
            objArr3[0] = "key_delete_shared_screenshots";
            matrixCursor.addRow(objArr3);
        }
        if (z9 || SettingsUtils.m5501d(this.f9999a, "smartcapture_screenshot_format")) {
            Object[] objArr4 = new Object[strArr2.length];
            objArr4[0] = "key_screenshot_format";
            matrixCursor.addRow(objArr4);
        }
        if (z9) {
            Object[] objArr5 = new Object[strArr2.length];
            objArr5[0] = "key_screenshot_folder_picker";
            matrixCursor.addRow(objArr5);
            Object[] objArr6 = new Object[strArr2.length];
            objArr6[0] = "key_hide_status_and_navigation_bars";
            matrixCursor.addRow(objArr6);
            Object[] objArr7 = new Object[strArr2.length];
            objArr7[0] = "key_save_original_screenshots";
            matrixCursor.addRow(objArr7);
            if (Rune.f13079p) {
                Object[] objArr8 = new Object[strArr2.length];
                objArr8[0] = "key_screen_recorder_sound_settings";
                matrixCursor.addRow(objArr8);
                Object[] objArr9 = new Object[strArr2.length];
                objArr9[0] = "key_screen_recorder_video_settings";
                matrixCursor.addRow(objArr9);
                Object[] objArr10 = new Object[strArr2.length];
                objArr10[0] = "key_screen_recorder_profile_size_settings";
                matrixCursor.addRow(objArr10);
                Object[] objArr11 = new Object[strArr2.length];
                objArr11[0] = "key_show_taps_and_touches";
                matrixCursor.addRow(objArr11);
                Object[] objArr12 = new Object[strArr2.length];
                objArr12[0] = "key_screen_recorder_folder_picker";
                matrixCursor.addRow(objArr12);
                Object[] objArr13 = new Object[strArr2.length];
                objArr13[0] = "key_record_top_flex_mode";
                matrixCursor.addRow(objArr13);
            }
        }
        return matrixCursor;
    }
}
