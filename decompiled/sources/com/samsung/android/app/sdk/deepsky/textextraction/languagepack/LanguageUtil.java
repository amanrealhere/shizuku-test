package com.samsung.android.app.sdk.deepsky.textextraction.languagepack;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.pen.ocr.SpenRecogConfig;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0010R&\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LanguageUtil;", "", "<init>", "()V", "", "language", TextConst.KEY_PARAM_COUNTRY, "", "isCountryImportant", "(Ljava/lang/String;Ljava/lang/String;)Z", SpenRecogConfig.OCR_RECOGNIZER_CONFIGURATION_KEY_SYSTEM_LANGUAGE, "Lkotlin/Pair;", "createK05LanguagePair", "(Ljava/lang/String;)Lkotlin/Pair;", "langCode", "isK05Language", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "getDisplayNameFromLangCode", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "createTargetLanguage", "()Ljava/lang/String;", "createSourceLanguage", "(Ljava/lang/String;)Ljava/lang/String;", "isNormalLanguage", "", "", "SUPPORTED_COUNTRIES_MAP", "Ljava/util/Map;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LanguageUtil {
    public static final LanguageUtil INSTANCE = new LanguageUtil();
    private static final Map<String, List<String>> SUPPORTED_COUNTRIES_MAP = AbstractC7313b0.m15640g(new Pair("zh", AbstractC7333p.m15780j("hk", "tw")), new Pair("pt", AbstractC7333p.m15779i("br")), new Pair("es", AbstractC7333p.m15780j("mx", "us")), new Pair("fr", AbstractC7333p.m15779i("ca")));

    private LanguageUtil() {
    }

    public static /* synthetic */ Pair createK05LanguagePair$default(LanguageUtil languageUtil, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = Locale.getDefault().getLanguage();
        }
        return languageUtil.createK05LanguagePair(str);
    }

    private final boolean isCountryImportant(String language, String country) {
        List<String> list = SUPPORTED_COUNTRIES_MAP.get(language);
        if (list != null) {
            return list.contains(country);
        }
        return false;
    }

    public final Pair createK05LanguagePair(String systemLanguage) {
        AbstractC6405j.m14278f(systemLanguage, "systemLanguage");
        return systemLanguage.equals("en") ? new Pair("ko", "en") : new Pair("en", "ko");
    }

    public final String createSourceLanguage(String langCode) {
        AbstractC6405j.m14278f(langCode, "langCode");
        if (isNormalLanguage(langCode) && langCode.length() > 2) {
            Set<String> setKeySet = SUPPORTED_COUNTRIES_MAP.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (AbstractC12172v.m21694o(langCode, (String) it.next(), false)) {
                    }
                }
            }
            String strSubstring = langCode.substring(0, 2);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            return strSubstring;
        }
        return langCode;
    }

    public final String createTargetLanguage() {
        String language = Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        AbstractC6405j.m14277e(country, "getCountry(...)");
        Locale locale = Locale.ROOT;
        String lowerCase = country.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        AbstractC6405j.m14275c(language);
        if (isCountryImportant(language, lowerCase)) {
            String lowerCase2 = lowerCase.toLowerCase(locale);
            AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
            language = language.concat(lowerCase2);
        }
        LibLogger.m5344i("LanguageUtil", "target language: \"" + language + "\"");
        AbstractC6405j.m14277e(language, "also(...)");
        return language;
    }

    public final String getDisplayNameFromLangCode(Context context, String langCode) {
        String displayName;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(langCode, "langCode");
        if (langCode.equals("Auto")) {
            String string = context.getString(R$string.lang_auto_detected);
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

    public final boolean isK05Language(String langCode) {
        AbstractC6405j.m14278f(langCode, "langCode");
        return langCode.equals("en") || langCode.equals("ko");
    }

    public final boolean isNormalLanguage(String langCode) {
        AbstractC6405j.m14278f(langCode, "langCode");
        return (langCode.equals(C2paManifestList.UNKNOWN_VALUE) || langCode.equals("<neutral>")) ? false : true;
    }
}
