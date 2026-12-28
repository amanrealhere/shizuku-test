package com.samsung.android.imagetranslation.data;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class MaskRequest {
    private Bitmap inputBitmap;
    private LttOcrResult lttOcrResult;

    public MaskRequest(Bitmap bitmap, LttOcrResult lttOcrResult) {
        this.inputBitmap = bitmap;
        this.lttOcrResult = lttOcrResult;
    }

    public Bitmap getInputBitmap() {
        return this.inputBitmap;
    }

    public LttOcrResult getLttOcrResult() {
        return this.lttOcrResult;
    }

    public void setInputBitmap(Bitmap bitmap) {
        this.inputBitmap = bitmap;
    }

    public void setLttOcrResult(LttOcrResult lttOcrResult) {
        this.lttOcrResult = lttOcrResult;
    }
}
