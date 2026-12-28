package com.samsung.android.app.sdk.deepsky.textextraction;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Looper;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.OcrEntityExtractor;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.OcrDataConverter;
import com.samsung.android.app.sdk.deepsky.textextraction.ocrwrapper.TextExtractionOCRLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.vexfwk.param.VexFwkOcrProcessMode;
import com.samsung.android.vexfwk.param.VexFwkOcrRecognizeOptions;
import com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.C7339v;
import mu.C7340w;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ3\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u000b\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\u001eJ#\u0010$\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b$\u0010\u0019JE\u0010&\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\r2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u001eJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u001c\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/VexRecognizerImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/Recognizer;", "Landroid/content/Context;", "context", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2;", "imageOcr", "<init>", "(Landroid/content/Context;Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2;)V", "", "language", "", ScpmApiContract.Method.INITIALIZE, "(I)V", "", "keepOpen", "(IZ)V", "", "", "initOptions", "(IZLjava/util/Map;)V", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Rect;", "validRect", "detectText", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "extractOcrDataOnly", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "cancelExtract", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "extractEntityData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "release", "hasTextInternal", OCRServiceConstant.KEY_PARAM_RUN_OPTIONS, "extractTextDataInternal", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;ZLjava/util/Map;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "checkThread", "checkIfRecognizerValid", "Landroid/content/Context;", "Lcom/samsung/android/vexfwk/sdk/ocr/VexFwkImageOcrV2;", "Ljava/util/concurrent/Future;", "runningFuture", "Ljava/util/concurrent/Future;", "", "lock", "Ljava/lang/Object;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VexRecognizerImpl implements Recognizer {
    private final Context context;
    private volatile VexFwkImageOcrV2 imageOcr;
    private final Object lock;
    private volatile Future<?> runningFuture;

    public VexRecognizerImpl(Context context, VexFwkImageOcrV2 vexFwkImageOcrV2) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.imageOcr = vexFwkImageOcrV2;
        this.lock = new Object();
    }

    private final void checkIfRecognizerValid() {
        if (this.imageOcr == null) {
            throw new IllegalStateException("DeepSky Recognizer is not initialized");
        }
    }

    private final void checkThread() {
        if (AbstractC6405j.m14274b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Should be called on worker thread");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    private final TextData extractTextDataInternal(Bitmap bitmap, Rect validRect, boolean extractOcrDataOnly, Map<String, String> runOptions) {
        Object objM20541a;
        OcrData ocrData;
        ListenableFuture listenableFutureRecognize;
        VexFwkImageOcrV2.Result result;
        checkThread();
        checkIfRecognizerValid();
        Rect rect = validRect == null ? new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()) : validRect;
        if (bitmap.isRecycled()) {
            LibLogger.m5345w("VexRecognizerImpl", "bitmap has been already recycled!");
            return new TextData(new OcrData(null, C7339v.f30921a, null, null, 13, null), null, 2, null);
        }
        synchronized (this.lock) {
            try {
                try {
                    if (validRect != null && runOptions != null) {
                        VexFwkImageOcrV2 vexFwkImageOcrV2 = this.imageOcr;
                        if (vexFwkImageOcrV2 != null) {
                            listenableFutureRecognize = vexFwkImageOcrV2.recognize(bitmap, new VexFwkOcrRecognizeOptions.C3199V2(runOptions, validRect));
                        } else {
                            listenableFutureRecognize = null;
                        }
                    } else if (validRect != null) {
                        VexFwkImageOcrV2 vexFwkImageOcrV3 = this.imageOcr;
                        if (vexFwkImageOcrV3 != null) {
                            listenableFutureRecognize = vexFwkImageOcrV3.recognize(bitmap, new VexFwkOcrRecognizeOptions.C3198V1(validRect));
                        } else {
                            listenableFutureRecognize = null;
                        }
                    } else if (runOptions != null) {
                        VexFwkImageOcrV2 vexFwkImageOcrV4 = this.imageOcr;
                        if (vexFwkImageOcrV4 != null) {
                            listenableFutureRecognize = vexFwkImageOcrV4.recognize(bitmap, new VexFwkOcrRecognizeOptions.C3199V2(runOptions, null, 2, null));
                        } else {
                            listenableFutureRecognize = null;
                        }
                    } else {
                        VexFwkImageOcrV2 vexFwkImageOcrV5 = this.imageOcr;
                        if (vexFwkImageOcrV5 != null) {
                            listenableFutureRecognize = vexFwkImageOcrV5.recognize(bitmap);
                        } else {
                            listenableFutureRecognize = null;
                        }
                    }
                    this.runningFuture = listenableFutureRecognize;
                    if (listenableFutureRecognize != null) {
                        try {
                            result = (VexFwkImageOcrV2.Result) listenableFutureRecognize.get(10000L, TimeUnit.MILLISECONDS);
                        } catch (Throwable th2) {
                            this.runningFuture = null;
                            throw th2;
                        }
                    } else {
                        result = null;
                    }
                    if (result instanceof VexFwkImageOcrV2.Result.SuccessWithData) {
                        LibLogger.m5344i("VexRecognizerImpl", "recognize success");
                        objM20541a = OcrDataConverter.INSTANCE.toOcrData(((VexFwkImageOcrV2.Result.SuccessWithData) result).getOcrResult(), rect);
                    } else {
                        if (result instanceof VexFwkImageOcrV2.Result.Error) {
                            LibLogger.m5345w("VexRecognizerImpl", "recognize failed: " + ((VexFwkImageOcrV2.Result.Error) result).getResultCode());
                        }
                        objM20541a = null;
                    }
                    this.runningFuture = null;
                } catch (Throwable th3) {
                    throw th3;
                }
            } catch (Throwable th4) {
                objM20541a = AbstractC11267qe.m20541a(th4);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                LibLogger.m5343e("VexRecognizerImpl", "VexFwkImageOcrV2 failed", thM14262a);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            ocrData = (OcrData) objM20541a;
        }
        if (ocrData != null) {
            return extractOcrDataOnly ? new TextData(ocrData, null, 2, null) : new TextData(ocrData, extractEntityData(ocrData).getEntityData());
        }
        LibLogger.m5344i("VexRecognizerImpl", "extractTextDataInternal empty result");
        return new TextData(new OcrData(null, C7339v.f30921a, rect, null, 9, null), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextData extractTextDataInternal$default(VexRecognizerImpl vexRecognizerImpl, Bitmap bitmap, Rect rect, boolean z9, Map map, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            rect = null;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        if ((i11 & 8) != 0) {
            map = null;
        }
        return vexRecognizerImpl.extractTextDataInternal(bitmap, rect, z9, map);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    private final boolean hasTextInternal(Bitmap bitmap, Rect validRect) {
        Object objM20541a;
        boolean zBooleanValue;
        ListenableFuture listenableFutureHasText;
        Boolean bool;
        checkThread();
        checkIfRecognizerValid();
        if (bitmap.isRecycled()) {
            LibLogger.m5345w("VexRecognizerImpl", "bitmap has been already recycled!");
            return false;
        }
        synchronized (this.lock) {
            Object obj = null;
            try {
                try {
                    if (validRect == null) {
                        VexFwkImageOcrV2 vexFwkImageOcrV2 = this.imageOcr;
                        if (vexFwkImageOcrV2 != null) {
                            listenableFutureHasText = vexFwkImageOcrV2.hasText(bitmap);
                        } else {
                            listenableFutureHasText = null;
                        }
                    } else {
                        VexFwkImageOcrV2 vexFwkImageOcrV3 = this.imageOcr;
                        if (vexFwkImageOcrV3 != null) {
                            listenableFutureHasText = vexFwkImageOcrV3.hasText(bitmap, new VexFwkOcrRecognizeOptions.C3198V1(validRect));
                        } else {
                            listenableFutureHasText = null;
                        }
                    }
                    boolean zBooleanValue2 = (listenableFutureHasText == null || (bool = (Boolean) listenableFutureHasText.get(10000L, TimeUnit.MILLISECONDS)) == null) ? false : bool.booleanValue();
                    LibLogger.m5344i("VexRecognizerImpl", "hasTextInternal hasText=" + zBooleanValue2);
                    objM20541a = Boolean.valueOf(zBooleanValue2);
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    LibLogger.m5343e("VexRecognizerImpl", "VexFwkImageOcrV2 failed", thM14262a);
                }
                if (!(objM20541a instanceof C6864m)) {
                    obj = objM20541a;
                }
                Boolean bool2 = (Boolean) obj;
                zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zBooleanValue;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public void cancelExtract() {
        Object objM20541a;
        LibLogger.m5344i("VexRecognizerImpl", "cancelExtract");
        checkThread();
        checkIfRecognizerValid();
        try {
            Future<?> future = this.runningFuture;
            objM20541a = future != null ? Boolean.valueOf(future.cancel(true)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("VexRecognizerImpl", "VexFwkImageOcrV2 cancelExtract failed", thM14262a);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public boolean detectText(Bitmap bitmap, Rect validRect) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(validRect, "validRect");
        LibLogger.m5344i("VexRecognizerImpl", "detectText with " + LogUtil.INSTANCE.logString(bitmap) + ", validRect=" + validRect);
        return hasTextInternal(bitmap, validRect);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public TextData extractEntityData(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        LibLogger.m5344i("VexRecognizerImpl", "extractEntityData with " + ocrData.getBlockList().size() + " blocks");
        return new TextData(ocrData, OcrDataConverter.INSTANCE.toEntityData(OcrEntityExtractor.INSTANCE.extractEntity(ocrData, EntityType.INSTANCE.listOfEntityType(), ocrData.getValidRect(), new TextClassificationHelper(this.context)), ocrData.getValidRect()));
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public TextData extractOcrDataOnly(Bitmap bitmap, Rect validRect) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(validRect, "validRect");
        LibLogger.m5344i("VexRecognizerImpl", "extractOcrDataOnly with " + LogUtil.INSTANCE.logString(bitmap) + ", validRect=" + validRect);
        return extractTextDataInternal$default(this, bitmap, validRect, true, null, 8, null);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public void initialize(int language) {
        initialize(language, false);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.Recognizer
    public void release() {
        Object objM20541a;
        checkThread();
        synchronized (this.lock) {
            try {
                try {
                    VexFwkImageOcrV2 vexFwkImageOcrV2 = this.imageOcr;
                    if (vexFwkImageOcrV2 != null) {
                        vexFwkImageOcrV2.close();
                        objM20541a = Unit.f28134a;
                    } else {
                        objM20541a = null;
                    }
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    LibLogger.m5343e("VexRecognizerImpl", "VexFwkImageOcrV2 failed", thM14262a);
                }
                this.imageOcr = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void initialize(int language, boolean keepOpen) {
        initialize(language, keepOpen, C7340w.f30922a);
    }

    public void initialize(int language, boolean keepOpen, Map<String, String> initOptions) {
        Object objM20541a;
        ListenableFuture listenableFutureConfigure;
        AbstractC6405j.m14278f(initOptions, "initOptions");
        LibLogger.m5344i("VexRecognizerImpl", "initialize VexFwkImageOcrV2 with language=" + TextExtractionOCRLanguage.INSTANCE.getByValue(language).name() + " keepOpen=" + keepOpen + " initOptions=" + initOptions.keySet());
        checkThread();
        synchronized (this.lock) {
            try {
                if (this.imageOcr == null) {
                    Object obj = null;
                    try {
                        VexFwkImageOcrV2 vexFwkImageOcrV2 = new VexFwkImageOcrV2(this.context);
                        try {
                            VexFwkOcrProcessMode vexFwkOcrProcessMode = keepOpen ? VexFwkOcrProcessMode.CONTINUOUS : VexFwkOcrProcessMode.SINGLE;
                            if (initOptions.isEmpty()) {
                                listenableFutureConfigure = vexFwkImageOcrV2.configure(vexFwkOcrProcessMode);
                            } else {
                                listenableFutureConfigure = vexFwkImageOcrV2.configure(vexFwkOcrProcessMode, new VexFwkOcrRecognizeOptions.C3199V2(initOptions, null));
                            }
                            LibLogger.m5344i("VexRecognizerImpl", "VexFwkImageOcrV2 configured successfully");
                            objM20541a = vexFwkImageOcrV2;
                        } catch (Exception e2) {
                            vexFwkImageOcrV2.close();
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    Throwable thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        LibLogger.m5343e("VexRecognizerImpl", "VexFwkImageOcrV2 initialization failed", thM14262a);
                    }
                    if (!(objM20541a instanceof C6864m)) {
                        obj = objM20541a;
                    }
                    this.imageOcr = (VexFwkImageOcrV2) obj;
                } else {
                    throw new IllegalStateException("Recognizer already initialized");
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public /* synthetic */ VexRecognizerImpl(Context context, VexFwkImageOcrV2 vexFwkImageOcrV2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : vexFwkImageOcrV2);
    }
}
