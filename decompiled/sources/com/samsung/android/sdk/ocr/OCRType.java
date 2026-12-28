package com.samsung.android.sdk.ocr;

/* JADX INFO: loaded from: classes2.dex */
public enum OCRType {
    OCR_ALL(0),
    OCR_PRINTED(1),
    OCR_HANDWRITTEN(2);

    private final int value;

    OCRType(int i11) {
        this.value = i11;
    }

    public int getValue() {
        return this.value;
    }
}
