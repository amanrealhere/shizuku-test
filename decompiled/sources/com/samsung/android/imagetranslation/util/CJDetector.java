package com.samsung.android.imagetranslation.util;

/* JADX INFO: loaded from: classes.dex */
class CJDetector {
    public static boolean isCJLanguage(String str) {
        String strReplaceAll = str.replaceAll("\\s", "");
        if (strReplaceAll.isEmpty()) {
            return false;
        }
        double d11 = 0.0d;
        for (char c11 : strReplaceAll.toCharArray()) {
            if (Character.UnicodeBlock.of(c11) == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || Character.UnicodeBlock.of(c11) == Character.UnicodeBlock.HIRAGANA || Character.UnicodeBlock.of(c11) == Character.UnicodeBlock.KATAKANA || Character.UnicodeBlock.of(c11) == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS || Character.UnicodeBlock.of(c11) == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION) {
                d11 += 1.0d;
            }
        }
        return d11 / ((double) strReplaceAll.length()) > 0.5d;
    }
}
