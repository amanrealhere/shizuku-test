package com.samsung.android.app.settings;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/settings/SideButtonProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "Companion", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SideButtonProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public static final LoggerBase f10042a;

    /* JADX INFO: renamed from: b */
    public static final Intent f10043b;

    /* JADX INFO: renamed from: c */
    public static final Intent f10044c;

    /* JADX INFO: renamed from: d */
    public static final Intent f10045d;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/app/settings/SideButtonProvider$Companion;", "", "<init>", "()V", "", "SIDE_BUTTON_CALL_METHOD", "Ljava/lang/String;", "SIDE_BUTTON_CALL_EXTRA_KEY", "SIDE_BUTTON_TAKE_SCREENSHOT", "SIDE_BUTTON_RECORD_SCREEN", "SIDE_BUTTON_SMART_SELECT", "SIDE_BUTTON_BUNDLE_KEY_IS_AVAILABLE", "SIDE_BUTTON_BUNDLE_KEY_INTENT_TYPE", "SIDE_BUTTON_BUNDLE_KEY_TITLE", "SIDE_BUTTON_BUNDLE_KEY_INTENT_URI", "SIDE_BUTTON_BUNDLE_KEY_SHOW_ON_KEYGUARD", "SIDE_BUTTON_BUNDLE_KEY_OPERATION_METHOD", "SIDE_BUTTON_BUNDLE_KEY_OPERATION_METHOD_POWER_KEY", "DEFAULT_TITLE_TAKE_SCREENSHOT", "DEFAULT_TITLE_RECORD_SCREEN", "DEFAULT_TITLE_SMART_SELECT", "DEFAULT_TITLE_AI_SELECT", "Landroid/content/Intent;", "SIDE_BUTTON_STARTER_INTENT_TAKE_SCREENSHOT", "Landroid/content/Intent;", "SIDE_BUTTON_STARTER_INTENT_RECORD_SCREEN", "SIDE_BUTTON_STARTER_INTENT_SMART_SELECT", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        Logger.f13199a.getClass();
        f10042a = Logger.Companion.m6513b("SideButtonProvider");
        Intent intent = new Intent();
        intent.setAction("smartcapture.intent.action.side_button_action");
        intent.putExtra("selected_action", "take_screenshot");
        C6417v c6417v = AbstractC6416u.f28156a;
        String strMo14266i = c6417v.mo14287b(SideButtonStarterService.class).mo14266i();
        AbstractC6405j.m14275c(strMo14266i);
        intent.setComponent(new ComponentName("com.samsung.android.app.smartcapture", strMo14266i));
        f10043b = intent;
        Intent intent2 = new Intent();
        intent2.setAction("smartcapture.intent.action.side_button_action");
        intent2.putExtra("selected_action", "record_screen");
        String strMo14266i2 = c6417v.mo14287b(SideButtonStarterService.class).mo14266i();
        AbstractC6405j.m14275c(strMo14266i2);
        intent2.setComponent(new ComponentName("com.samsung.android.app.smartcapture", strMo14266i2));
        f10044c = intent2;
        Intent intent3 = new Intent();
        intent3.setAction("smartcapture.intent.action.side_button_action");
        intent3.putExtra("selected_action", "smart_select");
        intent3.putExtra("smart_select_operation_method", "POWER_KEY");
        String strMo14266i3 = c6417v.mo14287b(SideButtonStarterService.class).mo14266i();
        AbstractC6405j.m14275c(strMo14266i3);
        intent3.setComponent(new ComponentName("com.samsung.android.app.smartcapture", strMo14266i3));
        f10045d = intent3;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0105 A[REMOVE] */
    @Override // android.content.ContentProvider
    public final Bundle call(String method, String str, Bundle bundle) {
        String uri;
        String string;
        Resources resources;
        String string2;
        Resources resources2;
        String string3;
        Resources resources3;
        Resources resources4;
        AbstractC6405j.m14278f(method, "method");
        LoggerBase loggerBase = f10042a;
        loggerBase.m6514d("call, ".concat(method), new Object[0]);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("intentType", 3);
        if (!TextUtils.equals("sidebutton/getInfo", method)) {
            throw new IllegalArgumentException("Unknown method: ".concat(method));
        }
        Intent intent = null;
        String string4 = bundle != null ? bundle.getString("key") : null;
        loggerBase.m6514d(String.valueOf(string4), new Object[0]);
        if (string4 == null) {
            bundle2.putBoolean("isAvailable", false);
        } else {
            int iHashCode = string4.hashCode();
            if (iHashCode != -2020888002) {
                if (iHashCode != -989044166) {
                    if (iHashCode == -303131118 && string4.equals("key_smart_select")) {
                        HashMap map = DeviceUtils.f12964a;
                        if (Rune.f13075n) {
                            if (Rune.f13062g0) {
                                Context context = getContext();
                                if (context == null || (resources4 = context.getResources()) == null || (string3 = resources4.getString(R.string.ai_select)) == null) {
                                    string3 = "AI select";
                                }
                            } else {
                                Context context2 = getContext();
                                if (context2 == null || (resources3 = context2.getResources()) == null || (string3 = resources3.getString(R.string.smart_select)) == null) {
                                    string3 = "Smart select";
                                }
                            }
                            bundle2.putString("title", string3);
                            bundle2.putBoolean("isAvailable", true);
                            intent = f10045d;
                        } else {
                            bundle2.putBoolean("isAvailable", false);
                        }
                    } else {
                        bundle2.putBoolean("isAvailable", false);
                    }
                } else if (string4.equals("key_record_screen") && Rune.f13079p) {
                    Context context3 = getContext();
                    if (context3 == null || (resources2 = context3.getResources()) == null || (string2 = resources2.getString(R.string.screen_recorder)) == null) {
                        string2 = "Screen recorder";
                    }
                    bundle2.putString("title", string2);
                    bundle2.putBoolean("isAvailable", true);
                    intent = f10044c;
                } else {
                    bundle2.putBoolean("isAvailable", false);
                }
            } else if (string4.equals("key_take_screenshot")) {
                Context context4 = getContext();
                if (context4 == null || (resources = context4.getResources()) == null || (string = resources.getString(R.string.screenshots)) == null) {
                    string = "Screenshots";
                }
                bundle2.putString("title", string);
                bundle2.putBoolean("isAvailable", true);
                bundle2.putBoolean("show_on_keyguard", true);
                intent = f10043b;
            } else {
                bundle2.putBoolean("isAvailable", false);
            }
        }
        if (intent != null && (uri = intent.toUri(1)) != null) {
            bundle2.putString("intentUri", uri);
        }
        return bundle2;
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
        f10042a.mo6511c("onCreate", new Object[0]);
        return true;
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
