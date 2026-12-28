package com.samsung.android.sdk.ocr;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class RecognizerInternal_Testing extends RecognizerInternal {
    private static final String TAG = "RecognizerOnTesting";

    public RecognizerInternal_Testing(RecognizerParams recognizerParams) throws OCRException.UnsupportedRecognizerException {
        super(recognizerParams);
    }

    public boolean recognizeDetectedLines(Bitmap bitmap, OCRResult oCRResult) {
        return process(bitmap, new RecognizerInternal.ocr_processor() { // from class: com.samsung.android.sdk.ocr.RecognizerInternal_Testing.1
            @Override // com.samsung.android.sdk.ocr.RecognizerInternal.ocr_processor
            public boolean process(IOCRecognizer iOCRecognizer, Bitmap bitmap2, OCRResult oCRResult2) {
                Log.i(RecognizerInternal_Testing.TAG, "OCR Text Recognizing Detected Lines....");
                return iOCRecognizer.recognizeDetectedLines(bitmap2, oCRResult2);
            }
        }, oCRResult);
    }

    public RecognizerInternal_Testing(Context context, OCRType oCRType, OCRLanguage oCRLanguage) throws OCRException.UnsupportedRecognizerException {
        super(context, oCRType, oCRLanguage);
    }
}
