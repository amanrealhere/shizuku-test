package com.samsung.android.sdk.ocr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.Log;
import com.samsung.android.sdk.pen.ocr.SpenIOcrEngine;

/* JADX INFO: loaded from: classes2.dex */
public class SOCRecognizer_OneUI41 extends SOCRecognizerBase implements IOCRecognizer {
    private static final String TAG = "SOCRecognizer_OneUI41";

    public SOCRecognizer_OneUI41(SpenIOcrEngine spenIOcrEngine, RecognizerParams recognizerParams) {
        super(spenIOcrEngine, recognizerParams);
        Log.i(TAG, "SpenRecognizer(SOCRecognizer_OneUI41) is created!");
    }

    @Override // com.samsung.android.sdk.ocr.SOCRecognizerBase, com.samsung.android.sdk.ocr.IOCRecognizer
    public void cancel() {
        Log.w(TAG, "Cancel operation is not supported on SOCR OneUI41");
    }

    @Override // com.samsung.android.sdk.ocr.SOCRecognizerBase
    public void createMoireDetector(Context context, SpenIOcrEngine spenIOcrEngine) {
        Log.i(TAG, "Moire Detector is not Used");
    }

    @Override // com.samsung.android.sdk.ocr.SOCRecognizerBase
    public void destroyMoireDetector() {
        Log.i(TAG, "Moire Detector is not Used");
    }

    @Override // com.samsung.android.sdk.ocr.SOCRecognizerBase
    public void detectMoire(Bitmap bitmap) {
        Log.i(TAG, "Moire Detector is not Used");
    }

    @Override // com.samsung.android.sdk.ocr.SOCRecognizerBase, com.samsung.android.sdk.ocr.IOCRecognizer
    public boolean recognizeBlockAt(Bitmap bitmap, Point point, boolean z9, OCRResult oCRResult) {
        Log.i(TAG, "recognizeBlockAt is not supported at OneUI4.1, use recognize() instead!");
        return recognizeBase(bitmap, oCRResult);
    }
}
