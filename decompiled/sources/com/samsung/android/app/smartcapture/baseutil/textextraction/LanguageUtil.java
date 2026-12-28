package com.samsung.android.app.smartcapture.baseutil.textextraction;

import android.content.Context;
import com.samsung.android.app.smartcapture.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/textextraction/LanguageUtil;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LanguageUtil {

    /* JADX INFO: renamed from: a */
    public static final LanguageUtil f13438a = new LanguageUtil();

    private LanguageUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static Pair m6704a(LanguageUtil languageUtil) {
        String language = Locale.getDefault().getLanguage();
        AbstractC6405j.m14277e(language, "getLanguage(...)");
        languageUtil.getClass();
        return language.equals("en") ? new Pair("ko", "en") : new Pair("en", "ko");
    }

    /* JADX INFO: renamed from: b */
    public static String m6705b(Context context, String langCode) {
        String displayName;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(langCode, "langCode");
        if (m6706c(langCode)) {
            String string = context.getString(R.string.lang_auto_detected);
            AbstractC6405j.m14277e(string, "getString(...)");
            return string;
        }
        if (langCode.length() == 4) {
            String strSubstring = langCode.substring(0, 2);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            String strSubstring2 = langCode.substring(2);
            AbstractC6405j.m14277e(strSubstring2, "substring(...)");
            displayName = new Locale(strSubstring, strSubstring2).getDisplayName();
        } else {
            displayName = new Locale(langCode).getDisplayName();
        }
        AbstractC6405j.m14275c(displayName);
        return displayName;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6706c(String langCode) {
        AbstractC6405j.m14278f(langCode, "langCode");
        return langCode.equals("Auto");
    }
}
