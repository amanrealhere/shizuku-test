package com.samsung.android.sdk.pen.ocr;

/* JADX INFO: loaded from: classes2.dex */
enum SpenOrientation {
    Rotation_0(240),
    Rotation_90(241),
    Rotation_180(242),
    Rotation_270(243);

    private final int value;

    SpenOrientation(int i11) {
        this.value = i11;
    }

    public int getValue() {
        return this.value;
    }
}
