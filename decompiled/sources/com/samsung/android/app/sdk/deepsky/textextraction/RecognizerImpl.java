package com.samsung.android.app.sdk.deepsky.textextraction;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Looper;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.OcrEntityExtractor;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.OcrDataConverter;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.util.BitmapUtil;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.ocr.OCRResult;
import com.samsung.android.sdk.ocr.OCRType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.C7339v;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u0017J#\u0010 \u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b \u0010\u0015J-\u0010!\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\u0017J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010&¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/RecognizerImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "Landroid/content/Context;", "context", "Lcom/samsung/android/sdk/ocr/Recognizer;", "recognizer", "<init>", "(Landroid/content/Context;Lcom/samsung/android/sdk/ocr/Recognizer;)V", "", "language", "", ScpmApiContract.Method.INITIALIZE, "(I)V", "", "keepOpen", "(IZ)V", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Rect;", "validRect", "detectText", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Z", "cancelExtract", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "extractOcrDataOnly", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "extractEntityData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "release", "detectTextInternal", "extractTextDataInternal", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Z)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "checkThread", "checkIfRecognizerValid", "Landroid/content/Context;", "Lcom/samsung/android/sdk/ocr/Recognizer;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RecognizerImpl implements Recognizer {
    private final Context context;
    private com.samsung.android.sdk.ocr.Recognizer recognizer;

    public RecognizerImpl(Context context, com.samsung.android.sdk.ocr.Recognizer recognizer) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.recognizer = recognizer;
    }

    private final void checkIfRecognizerValid() {
        if (this.recognizer == null) {
            throw new IllegalStateException("DeepSky Recognizer is not initialized");
        }
    }

    private final void checkThread() {
        if (AbstractC6405j.m14274b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Should be called on worker thread");
        }
    }

    private final boolean detectTextInternal(Bitmap bitmap, Rect validRect) {
        Object objM20541a;
        Bitmap croppedBitmap;
        checkThread();
        checkIfRecognizerValid();
        if (bitmap.isRecycled()) {
            LibLogger.m5345w("RecognizerImpl", "bitmap has been already recycled!");
            return false;
        }
        try {
            if (validRect == null) {
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                croppedBitmap = bitmap.copy(config, true);
            } else {
                croppedBitmap = BitmapUtil.INSTANCE.getCroppedBitmap(bitmap, validRect);
            }
            com.samsung.android.sdk.ocr.Recognizer recognizer = this.recognizer;
            boolean zDetectText = recognizer != null ? recognizer.detectText(croppedBitmap) : false;
            LibLogger.m5344i("RecognizerImpl", "detectTextInternal detectText=" + zDetectText);
            objM20541a = Boolean.valueOf(zDetectText);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("RecognizerImpl", "Recognizer failed", thM14262a);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Boolean bool = (Boolean) objM20541a;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final TextData extractTextDataInternal(Bitmap bitmap, Rect validRect, boolean extractOcrDataOnly) {
        Bitmap croppedBitmap;
        Object objM20541a;
        checkThread();
        checkIfRecognizerValid();
        boolean zIsRecycled = bitmap.isRecycled();
        C7339v c7339v = C7339v.f30921a;
        if (zIsRecycled) {
            LibLogger.m5345w("RecognizerImpl", "bitmap has been already recycled!");
            return new TextData(new OcrData(null, c7339v, null, null, 13, null), null, 2, null);
        }
        if (validRect == null) {
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            croppedBitmap = bitmap.copy(config, true);
        } else {
            croppedBitmap = BitmapUtil.INSTANCE.getCroppedBitmap(bitmap, validRect);
        }
        OCRResult oCRResult = new OCRResult();
        try {
            com.samsung.android.sdk.ocr.Recognizer recognizer = this.recognizer;
            objM20541a = recognizer != null ? Boolean.valueOf(recognizer.recognize(croppedBitmap, oCRResult)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("RecognizerImpl", "Recognizer failed", thM14262a);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Boolean bool = (Boolean) objM20541a;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        LibLogger.m5344i("RecognizerImpl", "recognized: " + zBooleanValue);
        if (validRect == null) {
            validRect = new Rect(0, 0, croppedBitmap.getWidth(), croppedBitmap.getHeight());
        }
        Rect rect = validRect;
        if (zBooleanValue) {
            OcrData ocrData = OcrDataConverter.INSTANCE.toOcrData(oCRResult, rect);
            return extractOcrDataOnly ? new TextData(ocrData, null, 2, null) : new TextData(ocrData, extractEntityData(ocrData).getEntityData());
        }
        LibLogger.m5344i("RecognizerImpl", "extractTextInternal empty result");
        return new TextData(new OcrData(null, c7339v, rect, null, 9, null), null, 2, null);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public void cancelExtract() {
        LibLogger.m5345w("RecognizerImpl", "cancelExtract is supported from OneUI9.5");
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public boolean detectText(Bitmap bitmap, Rect validRect) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(validRect, "validRect");
        LibLogger.m5344i("RecognizerImpl", "detectText with " + LogUtil.INSTANCE.logString(bitmap) + ", validRect=" + validRect);
        return detectTextInternal(bitmap, validRect);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public TextData extractEntityData(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        LibLogger.m5344i("RecognizerImpl", "extractEntityData with " + ocrData.getBlockList().size() + " blocks");
        return new TextData(ocrData, OcrDataConverter.INSTANCE.toEntityData(OcrEntityExtractor.INSTANCE.extractEntity(ocrData, EntityType.INSTANCE.listOfEntityType(), ocrData.getValidRect(), new TextClassificationHelper(this.context)), ocrData.getValidRect()));
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public TextData extractOcrDataOnly(Bitmap bitmap, Rect validRect) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(validRect, "validRect");
        LibLogger.m5344i("RecognizerImpl", "extractOcrDataOnly with " + LogUtil.INSTANCE.logString(bitmap) + ", validRect=" + validRect);
        return extractTextDataInternal(bitmap, validRect, true);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public void initialize(int language) {
        initialize(language, false);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public void release() {
        Object objM20541a;
        checkThread();
        try {
            com.samsung.android.sdk.ocr.Recognizer recognizer = this.recognizer;
            objM20541a = null;
            if (recognizer != null) {
                recognizer.close();
                this.recognizer = null;
                objM20541a = Unit.f28134a;
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("RecognizerImpl", "Recognizer failed", thM14262a);
        }
    }

    public void initialize(int language, boolean keepOpen) {
        Object objM20541a;
        TextExtractionOCRLanguage byValue = TextExtractionOCRLanguage.INSTANCE.getByValue(language);
        LibLogger.m5344i("RecognizerImpl", "initialize Recognizer with language=" + byValue.name() + " keepOpen=" + keepOpen);
        checkThread();
        if (this.recognizer != null) {
            throw new IllegalStateException("Recognizer already initialized");
        }
        try {
            objM20541a = new com.samsung.android.sdk.ocr.Recognizer(this.context, OCRType.OCR_ALL, byValue.getConvertedId$deepsky_sdk_textextraction_9_5_40_release(), keepOpen);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("RecognizerImpl", "Recognizer failed", thM14262a);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        this.recognizer = (com.samsung.android.sdk.ocr.Recognizer) objM20541a;
    }

    public /* synthetic */ RecognizerImpl(Context context, com.samsung.android.sdk.ocr.Recognizer recognizer, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : recognizer);
    }
}
