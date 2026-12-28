package com.samsung.android.sdk.pen.ocr;

import android.graphics.Bitmap;
import android.graphics.Point;

/* JADX INFO: loaded from: classes2.dex */
public interface SpenIOcrRecognizer {
    void cancelRequest();

    void close();

    SpenOcrError detect(Bitmap bitmap);

    SpenOcrError detect(Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener);

    String getVersion();

    SpenOcrError recognize(Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener);

    SpenOcrError recognizeBlockAt(Bitmap bitmap, Point point, boolean z9, SpenRecogConfig spenRecogConfig, SpenOcrRecognitionListener spenOcrRecognitionListener);

    SpenOcrError recognize_line(Bitmap bitmap, SpenRecogConfig spenRecogConfig, SpenOcrLineData spenOcrLineData);

    void setConfiguration(String str, String str2);

    void setConfiguration(String[] strArr, String[] strArr2);
}
