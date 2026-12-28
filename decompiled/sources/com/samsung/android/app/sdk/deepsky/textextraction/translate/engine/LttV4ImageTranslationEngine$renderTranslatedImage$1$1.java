package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher;
import com.samsung.android.imagetranslation.LttEngineClient;
import com.samsung.android.imagetranslation.LttEngineListener;
import com.samsung.android.imagetranslation.inpainting.InpainterResult;
import com.samsung.android.vexfwk.sdk.imagetranslator.C3261e;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u000f"}, m14256d2 = {"com/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttV4ImageTranslationEngine$renderTranslatedImage$1$1", "Lcom/samsung/android/imagetranslation/LttEngineListener;", "onInPaintingSuccess", "", "p0", "", "p1", "Lcom/samsung/android/imagetranslation/inpainting/InpainterResult;", "onRenderSuccess", "Landroid/graphics/Bitmap;", "onFailure", "bitmap", "onRenderFailure", Contract.MESSAGE, "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LttV4ImageTranslationEngine$renderTranslatedImage$1$1 implements LttEngineListener {
    final /* synthetic */ ImageTranslateListener $listener;
    final /* synthetic */ LttEngineClient $lttEngineClient;
    final /* synthetic */ CountDownLatch $renderCountDownLatch;
    final /* synthetic */ LttV4ImageTranslationEngine this$0;

    public LttV4ImageTranslationEngine$renderTranslatedImage$1$1(LttV4ImageTranslationEngine lttV4ImageTranslationEngine, LttEngineClient lttEngineClient, ImageTranslateListener imageTranslateListener, CountDownLatch countDownLatch) {
        this.this$0 = lttV4ImageTranslationEngine;
        this.$lttEngineClient = lttEngineClient;
        this.$listener = imageTranslateListener;
        this.$renderCountDownLatch = countDownLatch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRenderFailure$lambda$1(LttV4ImageTranslationEngine lttV4ImageTranslationEngine, LttEngineClient lttEngineClient, String str, ImageTranslateListener imageTranslateListener, CountDownLatch countDownLatch, Unit it) {
        AbstractC6405j.m14278f(it, "it");
        if (lttV4ImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClient)) {
            LibLogger.m5342e("LttV4ImageTranslationEngine", "Render Failure from LTT : " + str);
            imageTranslateListener.onImageTranslateFail(new ImageTranslationResult.Error.RendererFail(0, 1, null));
            countDownLatch.countDown();
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRenderSuccess$lambda$0(LttV4ImageTranslationEngine lttV4ImageTranslationEngine, LttEngineClient lttEngineClient, Bitmap bitmap, ImageTranslateListener imageTranslateListener, CountDownLatch countDownLatch, Unit it) {
        AbstractC6405j.m14278f(it, "it");
        if (lttV4ImageTranslationEngine.releaseLttEngineClientIfCurrent(lttEngineClient)) {
            LibLogger.m5344i("LttV4ImageTranslationEngine", "Render Success from LTT");
            lttV4ImageTranslationEngine.setRenderedBitmap(bitmap);
            imageTranslateListener.onImageTranslateSuccess();
            countDownLatch.countDown();
        }
        return Unit.f28134a;
    }

    @Override // com.samsung.android.imagetranslation.LttEngineListener
    public void onFailure(int p3, int p11) {
    }

    @Override // com.samsung.android.imagetranslation.LttEngineListener
    public void onInPaintingSuccess(int p3, InpainterResult p11) {
    }

    @Override // com.samsung.android.imagetranslation.LttEngineListener
    public void onRenderFailure(String message) {
        SingleThreadCoroutineSwitcher.Chain.start$default(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onMain(new C3261e(this.this$0, this.$lttEngineClient, message, this.$listener, this.$renderCountDownLatch)), null, null, 3, null);
    }

    @Override // com.samsung.android.imagetranslation.LttEngineListener
    public void onRenderSuccess(int p3, Bitmap p11) {
    }

    @Override // com.samsung.android.imagetranslation.LttEngineListener
    public void onRenderSuccess(Bitmap bitmap) {
        SingleThreadCoroutineSwitcher.Chain.start$default(SingleThreadCoroutineSwitcher.INSTANCE.newChain().onMain(new C3261e(this.this$0, this.$lttEngineClient, bitmap, this.$listener, this.$renderCountDownLatch, 2)), null, null, 3, null);
    }
}
