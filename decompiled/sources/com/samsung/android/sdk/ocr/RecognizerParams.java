package com.samsung.android.sdk.ocr;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class RecognizerParams {
    public Context context;
    public boolean keepOpen;
    public OCRLanguage language;
    public OCRType ocrType;

    public RecognizerParams(Context context, OCRType oCRType, OCRLanguage oCRLanguage) {
        this.context = context;
        this.ocrType = oCRType;
        this.language = oCRLanguage;
        this.keepOpen = false;
    }

    public RecognizerParams(Context context, OCRType oCRType, OCRLanguage oCRLanguage, boolean z9) {
        this.context = context;
        this.ocrType = oCRType;
        this.language = oCRLanguage;
        this.keepOpen = z9;
    }
}
