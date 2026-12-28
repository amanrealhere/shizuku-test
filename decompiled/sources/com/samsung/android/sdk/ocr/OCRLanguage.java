package com.samsung.android.sdk.ocr;

/* JADX INFO: loaded from: classes2.dex */
public enum OCRLanguage {
    AUTO,
    ENGLISH,
    FRENCH,
    GERMAN,
    ITALIAN,
    SPANISH,
    KOREAN,
    PORTUGUESE,
    CHINESE;

    public static OCRLanguage fromString(String str) {
        try {
            return valueOf(str);
        } catch (Exception unused) {
            return ENGLISH;
        }
    }
}
