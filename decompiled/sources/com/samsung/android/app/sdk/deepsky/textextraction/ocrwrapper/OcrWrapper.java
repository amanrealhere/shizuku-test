package com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.BitmapUtil;
import com.samsung.android.sdk.ocr.OCRLanguage;
import com.samsung.android.sdk.ocr.OCRResult;
import com.samsung.android.sdk.ocr.OCRType;
import com.samsung.android.sdk.ocr.Recognizer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/ocrwrapper/OcrWrapper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/sdk/ocr/OCRLanguage;", "language", "Landroid/graphics/Rect;", "validRect", "Lcom/samsung/android/sdk/ocr/OCRType;", "ocrType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "extractTextInternal", "(Landroid/content/Context;Landroid/graphics/Bitmap;Lcom/samsung/android/sdk/ocr/OCRLanguage;Landroid/graphics/Rect;Lcom/samsung/android/sdk/ocr/OCRType;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "extractText", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "", "isSupported", "(Landroid/content/Context;Lcom/samsung/android/sdk/ocr/OCRType;)Z", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OcrWrapper {
    public static final OcrWrapper INSTANCE = new OcrWrapper();

    private OcrWrapper() {
    }

    private final OcrResult extractTextInternal(Context context, Bitmap bitmap, OCRLanguage language, Rect validRect, OCRType ocrType) {
        Recognizer recognizer = new Recognizer(context, ocrType, language);
        OCRResult oCRResult = new OCRResult();
        boolean zRecognize = recognizer.recognize(BitmapUtil.INSTANCE.getCroppedBitmap(bitmap, validRect), oCRResult);
        recognizer.close();
        if (zRecognize) {
            return OcrResultConverter.toOcrResult$default(OcrResultConverter.INSTANCE, oCRResult, context, validRect, false, 4, null);
        }
        LibLogger.m5344i("OcrWrapper", "extractTextInternal not recognized");
        return new OcrResult(C7339v.f30921a, null, null, 6, null);
    }

    public static /* synthetic */ OcrResult extractTextInternal$default(OcrWrapper ocrWrapper, Context context, Bitmap bitmap, OCRLanguage oCRLanguage, Rect rect, OCRType oCRType, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
        Rect rect2 = rect;
        if ((i11 & 16) != 0) {
            oCRType = OCRType.OCR_ALL;
        }
        return ocrWrapper.extractTextInternal(context, bitmap, oCRLanguage, rect2, oCRType);
    }

    public static /* synthetic */ boolean isSupported$default(OcrWrapper ocrWrapper, Context context, OCRType oCRType, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            oCRType = OCRType.OCR_ALL;
        }
        return ocrWrapper.isSupported(context, oCRType);
    }

    public final OcrResult extractText(Context context, Bitmap bitmap) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return extractTextInternal$default(this, context, bitmap, OCRLanguage.AUTO, null, null, 24, null);
    }

    public final boolean isSupported(Context context, OCRType ocrType) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(ocrType, "ocrType");
        return Recognizer.isSupported(context, ocrType);
    }
}
