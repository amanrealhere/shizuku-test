package com.samsung.android.imagetranslation.data;

import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public class MaskResponse {
    private int[] maskData;
    private Size maskSize;
    private int requestId;

    public int[] getMaskData() {
        return this.maskData;
    }

    public Size getMaskSize() {
        return this.maskSize;
    }

    public int getRequestId() {
        return this.requestId;
    }

    public void setMaskData(int[] iArr) {
        this.maskData = iArr;
    }

    public void setMaskSize(Size size) {
        this.maskSize = size;
    }

    public void setRequestId(int i11) {
        this.requestId = i11;
    }
}
