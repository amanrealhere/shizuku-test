package com.samsung.android.app.smartcapture.aiassist.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/PreferenceUtil;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PreferenceUtil {

    /* JADX INFO: renamed from: a */
    public static final PreferenceUtil f12448a = new PreferenceUtil();

    /* JADX INFO: renamed from: b */
    public static final int f12449b;

    static {
        Rune.f13043a.getClass();
        f12449b = Rune.f13032U0 ? 5 : 4;
    }

    private PreferenceUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m6100a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 4);
        AbstractC6405j.m14277e(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6101b(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        int i11 = m6100a(aiAssistSmartSelectActivity).getInt("ftu_redisplayed", 0);
        if (i11 == -1) {
            return false;
        }
        if (i11 == f12449b) {
            return true;
        }
        m6103d(i11 + 1, aiAssistSmartSelectActivity);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6102c(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return m6100a(context).getBoolean("first_user_interaction", false);
    }

    /* JADX INFO: renamed from: d */
    public static void m6103d(int i11, AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        SharedPreferences.Editor editorEdit = m6100a(aiAssistSmartSelectActivity).edit();
        editorEdit.putInt("ftu_redisplayed", i11).apply();
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: e */
    public static void m6104e(Context context) {
        AbstractC6405j.m14278f(context, "context");
        if (m6102c(context)) {
            return;
        }
        SharedPreferences.Editor editorEdit = m6100a(context).edit();
        editorEdit.putBoolean("first_user_interaction", true).apply();
        editorEdit.apply();
    }
}
