package com.samsung.android.ocr;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MOCRLang {
    public static final int AFRIKAANS = 32;
    public static final int ALBANIAN = 2;
    public static final int ARABIC = 80;
    public static final int ARMENIAN = 210;
    public static final int AUTO = 1001;
    public static final int BASQUE = 3;
    public static final int BENGALI = 140;
    public static final int BULGARIAN = 51;
    public static final int CATALAN = 4;
    public static final int CHINESE = 60;
    public static final int CROATIAN = 5;
    public static final int CYRILLIC = 50;
    public static final int CZECH = 6;
    public static final int DANISH = 7;
    public static final int DEVANAGARI = 90;
    public static final int DUTCH = 8;
    public static final int ENGLISH = 1;
    public static final int ESTONIAN = 9;
    public static final int FINNISH = 10;
    public static final int FRENCH = 11;
    public static final int GALICIAN = 12;
    public static final int GERMAN = 13;
    public static final int GREEK = 190;
    public static final int GUJARATI = 150;
    public static final int GURMUKHI = 160;
    public static final int HEBREW = 200;
    public static final int HINDI = 91;
    public static final int HUNGARIAN = 14;
    public static final int ICELANDIC = 15;
    public static final int INDONESIAN = 16;
    public static final int IRISH = 17;
    public static final int ITALIAN = 18;
    public static final int JAPANESE = 70;
    public static final int KANNADA = 120;
    public static final int KHMER = 180;
    public static final int KOREAN = 40;
    public static final int LAO = 220;
    public static final int LATIN = 0;
    public static final int LATVIAN = 19;
    public static final int LITHUANIAN = 20;
    public static final int MACEDONIAN = 52;
    public static final int MALAY = 21;
    public static final int MALAYALAM = 170;
    public static final int MARATHI = 92;
    public static final int NEPALI = 93;
    public static final int NORWEGIAN = 22;
    public static final int POLISH = 23;
    public static final int PORTUGUESE = 24;
    public static final int PUNJABI = 161;
    public static final int ROMANIAN = 25;
    public static final int RUSSIAN = 53;
    public static final int SERBIAN = 54;
    public static final int SLOVAK = 27;
    public static final int SLOVENIAN = 28;
    public static final int SPANISH = 26;
    public static final int SWEDISH = 29;
    public static final int TAMIL = 100;
    public static final int TELUGU = 110;
    public static final int THAI = 130;
    public static final int TURKISH = 30;
    public static final int UKRAINIAN = 55;
    public static final int UZBEK = 31;
    public static final int VIETNAMESE = 34;
    private static Map<String, Integer> localeMap = new HashMap<String, Integer>() { // from class: com.samsung.android.ocr.MOCRLang.1
        {
            AbstractC2834b.m8503t(0, this, "la", 1, "en");
            AbstractC2834b.m8503t(2, this, "sq", 3, "eu");
            AbstractC2834b.m8503t(4, this, "ca", 5, "hr");
            AbstractC2834b.m8503t(6, this, "cs", 7, "da");
            AbstractC2834b.m8503t(8, this, "nl", 9, "et");
            AbstractC2834b.m8503t(10, this, "fi", 11, "fr");
            AbstractC2834b.m8503t(12, this, "gl", 13, "de");
            AbstractC2834b.m8503t(14, this, "hu", 15, "is");
            AbstractC2834b.m8503t(16, this, "id", 17, "ga");
            AbstractC2834b.m8503t(18, this, "it", 19, "lv");
            AbstractC2834b.m8503t(20, this, "lt", 21, "ms");
            put("no", 22);
            put("nb", 22);
            put("nn", 22);
            AbstractC2834b.m8503t(23, this, "pl", 24, "pt");
            AbstractC2834b.m8503t(25, this, "ro", 26, "es");
            AbstractC2834b.m8503t(27, this, "sk", 28, "sl");
            AbstractC2834b.m8503t(29, this, "sv", 30, "tr");
            AbstractC2834b.m8503t(31, this, "uz", 32, "af");
            AbstractC2834b.m8503t(34, this, "vi", 40, "ko");
            AbstractC2834b.m8503t(51, this, "bg", 52, "mk");
            AbstractC2834b.m8503t(53, this, "ru", 54, "sr");
            AbstractC2834b.m8503t(55, this, "uk", 60, "zh");
            AbstractC2834b.m8503t(70, this, "ja", 80, "ar");
            AbstractC2834b.m8503t(MOCRLang.THAI, this, "th", 91, "hi");
            AbstractC2834b.m8503t(92, this, "mr", 93, "ne");
            AbstractC2834b.m8503t(MOCRLang.PUNJABI, this, "pa", 100, "ta");
            AbstractC2834b.m8503t(MOCRLang.TELUGU, this, "te", MOCRLang.KANNADA, "kn");
            AbstractC2834b.m8503t(MOCRLang.BENGALI, this, "bn", 150, "gu");
            AbstractC2834b.m8503t(MOCRLang.MALAYALAM, this, "ml", 180, "km");
            put("el", Integer.valueOf(MOCRLang.GREEK));
            put("he", 200);
            put("iw", 200);
            put("hy", Integer.valueOf(MOCRLang.ARMENIAN));
            put("lo", Integer.valueOf(MOCRLang.LAO));
        }
    };

    public static int getLangFromLocale(Locale locale) {
        if (locale == null) {
            return 0;
        }
        String language = locale.getLanguage();
        String script = locale.getScript();
        for (Map.Entry<String, Integer> entry : localeMap.entrySet()) {
            if (isLocaleEquals(language, entry.getKey())) {
                return entry.getValue().intValue();
            }
        }
        if (script.equals("Kore") || script.equals("Hang")) {
            return 40;
        }
        if (script.equals("Jpan") || script.equals("Hani") || script.equals("Hira") || script.equals("Kana")) {
            return 70;
        }
        if (script.equals("Hans") || script.equals("Hant")) {
            return 60;
        }
        if (script.equals("Cyrl")) {
            return 50;
        }
        if (script.equals("Arab")) {
            return 80;
        }
        if (script.equals("Thai")) {
            return THAI;
        }
        if (script.equals("Deva")) {
            return 90;
        }
        if (script.equals("Taml")) {
            return 100;
        }
        if (script.equals("Telu")) {
            return TELUGU;
        }
        if (script.equals("Knda")) {
            return KANNADA;
        }
        if (script.equals("Beng")) {
            return BENGALI;
        }
        if (script.equals("Gujr")) {
            return 150;
        }
        if (script.equals("Guru")) {
            return GURMUKHI;
        }
        if (script.equals("Mlym")) {
            return MALAYALAM;
        }
        if (script.equals("Khmr")) {
            return 180;
        }
        if (script.equals("Grek")) {
            return GREEK;
        }
        if (script.equals("Hebr")) {
            return 200;
        }
        if (script.equals("Armn")) {
            return ARMENIAN;
        }
        if (script.equals("Laoo")) {
            return LAO;
        }
        return 0;
    }

    public static int getLangScript(int i11) {
        if (i11 >= 0 && i11 < 40) {
            return 0;
        }
        if (i11 >= 40 && i11 < 50) {
            return 40;
        }
        if (i11 >= 50 && i11 < 60) {
            return 50;
        }
        if (i11 >= 60 && i11 < 70) {
            return 60;
        }
        if (i11 >= 70 && i11 < 80) {
            return 70;
        }
        if (i11 >= 80 && i11 < 90) {
            return 80;
        }
        if (i11 >= 90 && i11 < 100) {
            return 90;
        }
        if (i11 >= 100 && i11 < 110) {
            return 100;
        }
        if (i11 >= 110 && i11 < 120) {
            return TELUGU;
        }
        if (i11 >= 120 && i11 < 130) {
            return KANNADA;
        }
        if (i11 >= 130 && i11 < 140) {
            return THAI;
        }
        if (i11 >= 140 && i11 < 150) {
            return BENGALI;
        }
        if (i11 >= 150 && i11 < 160) {
            return 150;
        }
        if (i11 >= 160 && i11 < 170) {
            return GURMUKHI;
        }
        if (i11 >= 170 && i11 < 180) {
            return MALAYALAM;
        }
        if (i11 >= 180 && i11 < 190) {
            return 180;
        }
        if (i11 >= 190 && i11 < 200) {
            return GREEK;
        }
        if (i11 >= 200 && i11 < 210) {
            return 200;
        }
        if (i11 >= 210 && i11 < 220) {
            return ARMENIAN;
        }
        if (i11 < 220 || i11 >= 230) {
            return -1;
        }
        return LAO;
    }

    public static boolean isArabic(int i11) {
        return getLangScript(i11) == 80;
    }

    public static boolean isChinese(int i11) {
        return getLangScript(i11) == 60;
    }

    public static boolean isCyrillic(int i11) {
        return getLangScript(i11) == 50;
    }

    public static boolean isDevanagari(int i11) {
        return getLangScript(i11) == 91;
    }

    public static boolean isJapanese(int i11) {
        return getLangScript(i11) == 70;
    }

    public static boolean isKorean(int i11) {
        return getLangScript(i11) == 40;
    }

    public static boolean isLatin(int i11) {
        return getLangScript(i11) == 0;
    }

    private static boolean isLocaleEquals(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.startsWith(str2 + "-")) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("_");
        return str.startsWith(sb2.toString());
    }
}
