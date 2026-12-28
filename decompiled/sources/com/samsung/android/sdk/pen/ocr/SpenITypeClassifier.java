package com.samsung.android.sdk.pen.ocr;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public interface SpenITypeClassifier {
    void close();

    boolean isHandwrittenImage(Bitmap bitmap);

    boolean isPrintedImage(Bitmap bitmap);
}
