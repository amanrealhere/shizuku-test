package com.samsung.android.sdk.ocr;

import android.graphics.Bitmap;
import android.graphics.Point;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IRecognizer {
    void cancel();

    void close();

    OCRResult decode(String str, int i11, int i12);

    boolean detect(Bitmap bitmap, OCRResult oCRResult);

    boolean detectBlock(Bitmap bitmap, Point point, Point[] pointArr);

    boolean detectBlock(Bitmap bitmap, Point[] pointArr);

    boolean detectText(Bitmap bitmap);

    String encode(String[] strArr, OCRResult oCRResult, int i11, int i12);

    boolean hasText(Bitmap bitmap);

    boolean hasText(Bitmap bitmap, boolean z9);

    boolean isHandwritten(Bitmap bitmap);

    boolean isPrinted(Bitmap bitmap);

    boolean recognize(Bitmap bitmap, OCRResult oCRResult);

    boolean recognize(Bitmap bitmap, Map<String, Object> map, OCRResult oCRResult);

    boolean recognizeBlockAt(Bitmap bitmap, Point point, boolean z9, OCRResult oCRResult);
}
