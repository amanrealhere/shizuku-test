package com.samsung.android.sdk.ocr;

import android.content.Context;
import android.util.Log;
import com.samsung.android.sdk.pen.ocr.SpenOcrEngine;

/* JADX INFO: loaded from: classes2.dex */
public class RecognizerSupporter {
    private static final String TAG = "RecognizerSupporter";
    public boolean isMOCRSupported;
    public boolean isSOCRSupported;

    public RecognizerSupporter(Context context) {
        this.isMOCRSupported = false;
        this.isSOCRSupported = false;
        this.isMOCRSupported = MOCRecognizer.isSupported();
        this.isSOCRSupported = SpenOcrEngine.isSupported(context);
    }

    public static boolean isSupported(Context context, OCRType oCRType) {
        if (OCRType.OCR_ALL == oCRType) {
            return MOCRecognizer.isSupported() && SpenOcrEngine.isSupported(context);
        }
        if (OCRType.OCR_PRINTED == oCRType) {
            return MOCRecognizer.isSupported();
        }
        if (OCRType.OCR_HANDWRITTEN == oCRType) {
            return SpenOcrEngine.isSupported(context);
        }
        Log.e(TAG, "Undefined OCR Type : " + oCRType);
        return false;
    }

    public void checkRecognizerSupportedType(OCRType oCRType) {
        boolean z9 = this.isMOCRSupported;
        if (!z9 && !this.isSOCRSupported) {
            throw new OCRException.UnsupportedRecognizerException("OCR Recognizer is not supported");
        }
        if (!z9 && (oCRType == OCRType.OCR_PRINTED || oCRType == OCRType.OCR_ALL)) {
            throw new OCRException.UnsupportedRecognizerException("OCR Recognizer is not supported MOCR Type");
        }
        if (this.isSOCRSupported) {
            return;
        }
        if (oCRType == OCRType.OCR_HANDWRITTEN || oCRType == OCRType.OCR_ALL) {
            throw new OCRException.UnsupportedRecognizerException("OCR Recognizer is not supported SOCR Type");
        }
    }
}
