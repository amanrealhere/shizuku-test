package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.imagetranslation.LttEngineClient;
import com.samsung.android.imagetranslation.data.RenderParam;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J.\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttV4ImageTranslationEngine;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/LttImageTranslationEngine;", "context", "Landroid/content/Context;", "textTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "initLttEngineClient", "", "lttEngineClient", "Lcom/samsung/android/imagetranslation/LttEngineClient;", "listener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "inPaintCountDownLatch", "Ljava/util/concurrent/CountDownLatch;", "renderCountDownLatch", "renderTranslatedImage", "translatedTextList", "", "", "releaseLttEngineClient", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LttV4ImageTranslationEngine extends LttImageTranslationEngine {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LttV4ImageTranslationEngine(Context context, TextTranslator textTranslator) {
        super(context, textTranslator);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine
    public void initLttEngineClient(LttEngineClient lttEngineClient, ImageTranslateListener listener, CountDownLatch inPaintCountDownLatch, CountDownLatch renderCountDownLatch) {
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(inPaintCountDownLatch, "inPaintCountDownLatch");
        AbstractC6405j.m14278f(renderCountDownLatch, "renderCountDownLatch");
        LibLogger.m5344i("LttV4ImageTranslationEngine", "initialize LttEngineClient version 4.x");
        lttEngineClient.initialize4x(getContext());
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine
    public void releaseLttEngineClient(LttEngineClient lttEngineClient) {
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        lttEngineClient.release4x();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine
    public void renderTranslatedImage(LttEngineClient lttEngineClient, List<String> translatedTextList, ImageTranslateListener listener, CountDownLatch renderCountDownLatch) {
        AbstractC6405j.m14278f(lttEngineClient, "lttEngineClient");
        AbstractC6405j.m14278f(translatedTextList, "translatedTextList");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(renderCountDownLatch, "renderCountDownLatch");
        RenderParam renderParam = new RenderParam();
        renderParam.setInputBitmap(getOriginalBitmap());
        renderParam.setLttOcrResult(getLttOcrResult());
        renderParam.setTrlResult(translatedTextList);
        renderParam.setDestLanguage(getTextTranslator().getTargetLanguage());
        renderParam.setLttEngineListener(new LttV4ImageTranslationEngine$renderTranslatedImage$1$1(this, lttEngineClient, listener, renderCountDownLatch));
        lttEngineClient.renderImage(renderParam);
    }
}
