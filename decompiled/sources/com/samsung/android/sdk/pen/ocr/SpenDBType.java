package com.samsung.android.sdk.pen.ocr;

/* JADX INFO: loaded from: classes2.dex */
public enum SpenDBType {
    OCR(61440),
    BlockAnalyzer(3844),
    MoireDetector(240);

    private final int value;

    SpenDBType(int i11) {
        this.value = i11;
    }

    public int getValue() {
        return this.value;
    }
}
