package com.samsung.android.aidrawing.settings;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.MatrixCursor;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.settings.utils.SettingUtils;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import com.samsung.android.settings.search.provider.SecSearchIndexablesContract;
import com.samsung.android.settings.search.provider.SecSearchIndexablesProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingSearchIndexablesProvider;", "Lcom/samsung/android/settings/search/provider/SecSearchIndexablesProvider;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingSearchIndexablesProvider extends SecSearchIndexablesProvider {

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingSearchIndexablesProvider$Companion;", "", "<init>", "()V", "SEARCH_INDEXABLE_INTENT", "", "SETTINGS_ACTIVITY", "TOP_LEVEL_AI_DRAWING_SETTINGS", "AI_DRAWING_MENU_ABOUT_AI_DRAWING", "AI_DRAWING_MENU_MORE_ADVANCED_INTELLIGENCE_FEATURES", "SKETCHBOOK_PACKAGE_NAME", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // com.samsung.android.settings.search.provider.SearchIndexablesProvider
    public final Cursor queryNonIndexableKeys(String[] strArr) {
        String[] strArr2 = SecSearchIndexablesContract.NON_INDEXABLES_KEYS_COLUMNS;
        MatrixCursor matrixCursor = new MatrixCursor(strArr2);
        AiDrawingRune.f8676a.getClass();
        if (!AiDrawingRune.f8677b) {
            Object[] objArr = new Object[strArr2.length];
            objArr[0] = "top_level_ai_drawing_settings";
            matrixCursor.addRow(objArr);
            Object[] objArr2 = new Object[strArr2.length];
            objArr2[0] = "ai_drawing_menu_about_ai_drawing";
            matrixCursor.addRow(objArr2);
            Object[] objArr3 = new Object[strArr2.length];
            objArr3[0] = "ai_drawing_menu_more_advanced_intelligence_features";
            matrixCursor.addRow(objArr3);
        }
        return matrixCursor;
    }

    @Override // com.samsung.android.settings.search.provider.SearchIndexablesProvider
    public final Cursor queryRawData(String[] strArr) {
        if (getContext() == null) {
            return null;
        }
        try {
            Context context = getContext();
            AbstractC6405j.m14275c(context);
            context.getPackageManager().getPackageInfo(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME, 0);
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            String[] strArr2 = SecSearchIndexablesContract.INDEXABLES_RAW_COLUMNS;
            MatrixCursor matrixCursor = new MatrixCursor(strArr2);
            Object[] objArr = new Object[strArr2.length];
            objArr[12] = "top_level_ai_drawing_settings";
            Context context2 = getContext();
            AbstractC6405j.m14275c(context2);
            objArr[1] = context2.getString(R.string.settings_ai_drawing_title);
            objArr[8] = Integer.valueOf(R.drawable.ai_drawing_icon);
            Context context3 = getContext();
            AbstractC6405j.m14275c(context3);
            objArr[6] = context3.getString(R.string.settings_ai_drawing_title);
            objArr[7] = "com.samsung.android.aidrawing.settings.AiDrawingSettingsActivity";
            objArr[9] = "android.intent.action.MAIN";
            Context context4 = getContext();
            AbstractC6405j.m14275c(context4);
            objArr[10] = context4.getPackageName();
            objArr[11] = "com.samsung.android.aidrawing.settings.AiDrawingSettingsActivity";
            matrixCursor.addRow(objArr);
            Object[] objArr2 = new Object[strArr2.length];
            SettingUtils settingUtils = SettingUtils.f9484a;
            Context context5 = getContext();
            AbstractC6405j.m14275c(context5);
            settingUtils.getClass();
            objArr2[1] = SettingUtils.m5040a(context5);
            objArr2[12] = "ai_drawing_menu_about_ai_drawing";
            Context context6 = getContext();
            AbstractC6405j.m14275c(context6);
            objArr2[6] = context6.getString(R.string.settings_ai_drawing_title);
            objArr2[7] = "com.samsung.android.aidrawing.settings.AiDrawingSettingsActivity";
            objArr2[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            Context context7 = getContext();
            AbstractC6405j.m14275c(context7);
            objArr2[10] = context7.getPackageName();
            objArr2[11] = "com.samsung.android.aidrawing.settings.AiDrawingSettingsActivity";
            matrixCursor.addRow(objArr2);
            Object[] objArr3 = new Object[strArr2.length];
            Context context8 = getContext();
            AbstractC6405j.m14275c(context8);
            objArr3[1] = context8.getString(R.string.settings_ai_drawing_menu_more_advanced_intelligence_features);
            objArr3[12] = "ai_drawing_menu_more_advanced_intelligence_features";
            Context context9 = getContext();
            AbstractC6405j.m14275c(context9);
            objArr3[6] = context9.getString(R.string.settings_ai_drawing_title);
            objArr3[7] = "com.samsung.android.aidrawing.settings.AiDrawingSettingsActivity";
            objArr3[9] = SearchIndexablesContract.PROVIDER_INTERFACE;
            Context context10 = getContext();
            AbstractC6405j.m14275c(context10);
            objArr3[10] = context10.getPackageName();
            objArr3[11] = "com.samsung.android.aidrawing.settings.AiDrawingSettingsActivity";
            matrixCursor.addRow(objArr3);
            return matrixCursor;
        }
    }

    @Override // com.samsung.android.settings.search.provider.SearchIndexablesProvider
    public final Cursor queryXmlResources(String[] strArr) {
        return null;
    }

    @Override // com.samsung.android.settings.search.provider.SecSearchIndexablesProvider
    public final String secQueryGetFingerprint() {
        if (getContext() == null) {
            return "";
        }
        try {
            Context context = getContext();
            AbstractC6405j.m14275c(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = getContext();
            AbstractC6405j.m14275c(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            AbstractC6405j.m14277e(packageInfo, "getPackageInfo(...)");
            return String.valueOf(packageInfo.getLongVersionCode());
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }
}
