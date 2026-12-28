package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttV5ImageTranslationEngine;
import com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher;
import com.samsung.android.imagetranslation.LttEngineClient;
import com.samsung.android.imagetranslation.LttEngineListener;
import com.samsung.android.imagetranslation.data.RenderParam;
import com.samsung.android.imagetranslation.data.Session;
import com.samsung.android.imagetranslation.inpainting.InpainterResult;
import com.samsung.android.vexfwk.sdk.imagetranslator.C3261e;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J(\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J.\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u000bH\u0016J\u0012\u0010\u001c\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\u001d\u001a\u00020\u000b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttV5ImageTranslationEngine;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttImageTranslationEngine;", "context", "Landroid/content/Context;", "textTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "inPaintedBitmap", "Landroid/graphics/Bitmap;", "init", "", "bitmap", "ocrData", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "initLttEngineClient", "lttEngineClient", "Lcom/samsung/android/imagetranslation/LttEngineClient;", "listener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "inPaintCountDownLatch", "Ljava/util/concurrent/CountDownLatch;", "renderCountDownLatch", "renderTranslatedImage", "translatedTextList", "", "", "release", "setInPaintedBitmap", "clearInPaintedBitmap", "except", "releaseLttEngineClient", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LttV5ImageTranslationEngine extends LttImageTranslationEngine {
    private Bitmap inPaintedBitmap;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttV5ImageTranslationEngine$initLttEngineClient$1 */
    @Metadata(m14255d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, m14256d2 = {"com/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttV5ImageTranslationEngine$initLttEngineClient$1", "Lcom/samsung/android/imagetranslation/LttEngineListener;", "onInPaintingSuccess", "", "requestId", "", "result", "Lcom/samsung/android/imagetranslation/inpainting/InpainterResult;", "onRenderSuccess", "Landroid/graphics/Bitmap;", "onFailure", "errorCode", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class C22101 implements LttEngineListener {
        final /* synthetic */ CountDownLatch $inPaintCountDownLatch;
        final /* synthetic */ ImageTranslateListener $listener;
        final /* synthetic */ LttEngineClient $lttEngineClient;
        final /* synthetic */ CountDownLatch $renderCountDownLatch;

        public C22101(LttEngineClient lttEngineClient, CountDownLatch countDownLatch, ImageTranslateListener imageTranslateListener, CountDownLatch countDownLatch2) {
            this.$lttEngineClient = lttEngineClient;
            this.$inPaintCountDownLatch = countDownLatch;
            this.$listener = imageTranslateListener;
            this.$renderCountDownLatch = countDownLatch2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object onFailure$lambda$1(int i11, LttV5ImageTranslationEngine lttV5ImageTranslationEngine, LttEngineClient lttEngineClient, ImageTranslateListener imageTranslateListener, CountDownLatch countDownLatch, CountDownLatch countDownLatch2, Unit it) {
            AbstractC6405j.m14278f(it, "it");
            Unit unit = Unit.f28134a;
            if (i11 == -400) {
                if (lttV5ImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClient)) {
                    LttV5ImageTranslationEngine.clearInPaintedBitmap$default(lttV5ImageTranslationEngine, null, 1, null);
                    LibLogger.m5342e("LttV5ImageTranslationEngine", "LttEngineClient - ERROR_HARD_ERROR");
                    imageTranslateListener.onImageTranslateFail(new ImageTranslationResult.Error.RendererFail(0, 1, null));
                    countDownLatch.countDown();
                    countDownLatch2.countDown();
                }
                return unit;
            }
            if (i11 == -300) {
                return Integer.valueOf(LibLogger.m5345w("LttV5ImageTranslationEngine", "LttEngineClient - ERROR_RENDERER_SOFT_ERROR"));
            }
            if (i11 == -200) {
                if (lttV5ImageTranslationEngine.isCurrentLttEngineClient(lttEngineClient)) {
                    LibLogger.m5345w("LttV5ImageTranslationEngine", "LttEngineClient - ERROR_INPAINTER_SOFT_ERROR");
                    LttV5ImageTranslationEngine.clearInPaintedBitmap$default(lttV5ImageTranslationEngine, null, 1, null);
                    countDownLatch.countDown();
                }
                return unit;
            }
            if (lttV5ImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClient)) {
                LttV5ImageTranslationEngine.clearInPaintedBitmap$default(lttV5ImageTranslationEngine, null, 1, null);
                LibLogger.m5342e("LttV5ImageTranslationEngine", "LttEngineClient - ERROR_UNKNOWN_ERROR");
                imageTranslateListener.onImageTranslateFail(new ImageTranslationResult.Error.RendererFail(0, 1, null));
                countDownLatch.countDown();
                countDownLatch2.countDown();
            }
            return unit;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onRenderSuccess$lambda$0(LttV5ImageTranslationEngine lttV5ImageTranslationEngine, LttEngineClient lttEngineClient, Bitmap bitmap, ImageTranslateListener imageTranslateListener, CountDownLatch countDownLatch, Unit it) {
            AbstractC6405j.m14278f(it, "it");
            if (lttV5ImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClient)) {
                lttV5ImageTranslationEngine.setRenderedBitmap(bitmap);
                lttV5ImageTranslationEngine.clearInPaintedBitmap(bitmap);
                LibLogger.m5344i("LttV5ImageTranslationEngine", "Render Success from LTT");
                imageTranslateListener.onImageTranslateSuccess();
                countDownLatch.countDown();
            }
            return Unit.f28134a;
        }

        @Override // com.samsung.android.imagetranslation.LttEngineListener
        public void onFailure(int requestId, final int errorCode) {
            SingleThreadCoroutineSwitcher.Chain<Unit> chainNewChain = SingleThreadCoroutineSwitcher.INSTANCE.newChain();
            final LttV5ImageTranslationEngine lttV5ImageTranslationEngine = LttV5ImageTranslationEngine.this;
            final LttEngineClient lttEngineClient = this.$lttEngineClient;
            final ImageTranslateListener imageTranslateListener = this.$listener;
            final CountDownLatch countDownLatch = this.$inPaintCountDownLatch;
            final CountDownLatch countDownLatch2 = this.$renderCountDownLatch;
            SingleThreadCoroutineSwitcher.Chain.start$default(chainNewChain.onMain(new Function1() { // from class: ng.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LttV5ImageTranslationEngine.C22101.onFailure$lambda$1(errorCode, lttV5ImageTranslationEngine, lttEngineClient, imageTranslateListener, countDownLatch, countDownLatch2, (Unit) obj);
                }
            }), null, null, 3, null);
        }

        @Override // com.samsung.android.imagetranslation.LttEngineListener
        public void onInPaintingSuccess(int requestId, InpainterResult result) {
            if (LttV5ImageTranslationEngine.this.isCurrentLttEngineClient(this.$lttEngineClient)) {
                LibLogger.m5344i("LttV5ImageTranslationEngine", "InPainting Success from LTT");
                LttV5ImageTranslationEngine.this.setInPaintedBitmap(result != null ? result.getInpaintedBitmap() : null);
                this.$inPaintCountDownLatch.countDown();
            }
        }

        @Override // com.samsung.android.imagetranslation.LttEngineListener
        public void onRenderSuccess(int requestId, Bitmap result) {
            SingleThreadCoroutineSwitcher.Chain.start$default(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onMain(new C3261e(LttV5ImageTranslationEngine.this, this.$lttEngineClient, result, this.$listener, this.$renderCountDownLatch, 3)), null, null, 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LttV5ImageTranslationEngine(Context context, TextTranslator textTranslator) {
        super(context, textTranslator);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearInPaintedBitmap(Bitmap except) {
        Bitmap bitmap = this.inPaintedBitmap;
        if (bitmap != null && bitmap != except && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        this.inPaintedBitmap = null;
    }

    public static /* synthetic */ void clearInPaintedBitmap$default(LttV5ImageTranslationEngine lttV5ImageTranslationEngine, Bitmap bitmap, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bitmap = null;
        }
        lttV5ImageTranslationEngine.clearInPaintedBitmap(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInPaintedBitmap(Bitmap bitmap) {
        if (this.inPaintedBitmap != bitmap) {
            clearInPaintedBitmap$default(this, null, 1, null);
        }
        this.inPaintedBitmap = bitmap;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine, com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void init(Bitmap bitmap, OcrData ocrData) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(ocrData, "ocrData");
        clearInPaintedBitmap$default(this, null, 1, null);
        super.init(bitmap, ocrData);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine
    public void initLttEngineClient(LttEngineClient lttEngineClient, ImageTranslateListener listener, CountDownLatch inPaintCountDownLatch, CountDownLatch renderCountDownLatch) {
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(inPaintCountDownLatch, "inPaintCountDownLatch");
        AbstractC6405j.m14278f(renderCountDownLatch, "renderCountDownLatch");
        LibLogger.m5344i("LttV5ImageTranslationEngine", "initialize LttEngineClient version 5.x");
        lttEngineClient.initialize(new Session(getContext(), new C22101(lttEngineClient, inPaintCountDownLatch, listener, renderCountDownLatch)));
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine, com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine
    public void release() {
        super.release();
        clearInPaintedBitmap$default(this, null, 1, null);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine
    public void releaseLttEngineClient(LttEngineClient lttEngineClient) {
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        lttEngineClient.release();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine
    public void renderTranslatedImage(LttEngineClient lttEngineClient, List<String> translatedTextList, ImageTranslateListener listener, CountDownLatch renderCountDownLatch) {
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        AbstractC6405j.m14278f(translatedTextList, "translatedTextList");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(renderCountDownLatch, "renderCountDownLatch");
        RenderParam renderParam = new RenderParam();
        renderParam.setInputBitmap(getOriginalBitmap());
        renderParam.setInPaintedBitmap(this.inPaintedBitmap);
        renderParam.setDestLanguage(getTextTranslator().getTargetLanguage());
        renderParam.setLttOcrResult(getLttOcrResult());
        renderParam.setTrlResult(translatedTextList);
        lttEngineClient.renderImage(0, renderParam);
    }
}
