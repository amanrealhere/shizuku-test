package com.samsung.android.aidrawing.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/provider/AiDrawingConfigProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingConfigProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9382a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/provider/AiDrawingConfigProvider$Companion;", "", "<init>", "()V", "DRAWING_ASSIST_CONFIG_SET", "", "DRAWING_ASSIST_CONFIG_GET", "IS_ENABLED", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public AiDrawingConfigProvider() {
        Logger.f8663a.getClass();
        this.f9382a = Logger.Companion.m4849a("AiDrawingConfigProvider");
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String method, String str, Bundle bundle) {
        AbstractC6405j.m14278f(method, "method");
        Context context = getContext();
        if (context != null) {
            boolean zEquals = method.equals("drawing_assist_config_get");
            LoggerBase loggerBase = this.f9382a;
            if (zEquals) {
                loggerBase.m4853d(AbstractC0073a.m164p("getValue = ", new AiDrawingSettingsProvider(context).m5035a()), new Object[0]);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("is_enabled", new AiDrawingSettingsProvider(context).m5035a());
                return bundle2;
            }
            if (method.equals("drawing_assist_config_set")) {
                Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_enabled")) : null;
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    loggerBase.m4853d("setValue = " + boolValueOf, new Object[0]);
                    new AiDrawingSettingsProvider(context).m5038d(zBooleanValue);
                    if (zBooleanValue) {
                        new AiDrawingSettingsProvider(context).f9482c.edit().putBoolean("PREF_KEY_NEED_FTU_DIALOG", false).apply();
                    }
                }
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        AbstractC6405j.m14278f(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        AbstractC6405j.m14278f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        AbstractC6405j.m14278f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        AbstractC6405j.m14278f(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        AbstractC6405j.m14278f(uri, "uri");
        return 0;
    }
}
