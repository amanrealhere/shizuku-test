package com.samsung.android.aidrawing.imagen.delegate;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.contentdto.ControlNetEditEventDto;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.imagen.data.factory.ScribbleControlNetFactory;
import com.samsung.android.aidrawing.imagen.data.param.Image;
import com.samsung.android.aidrawing.imagen.data.param.Prediction;
import com.samsung.android.aidrawing.imagen.data.param.controlnet.Condition;
import com.samsung.android.aidrawing.imagen.data.param.controlnet.ControlNetInstance;
import com.samsung.android.aidrawing.imagen.data.param.controlnet.ControlPluginConfig;
import com.samsung.android.aidrawing.imagen.data.param.controlnet.ScribbleParams;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.token.GoogleAuthTokenGetter;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import com.samsung.android.aidrawing.imagen.utils.ImageDecoder;
import com.samsung.android.aidrawing.imagen.vertex.ScribbleControlNetServiceImpl;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p484uq.C10397c;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12652tf;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/delegate/ControlNetDelegate;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ControlNetDelegate {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9182a;

    /* JADX INFO: renamed from: b */
    public final ControlNetFactory f9183b;

    /* JADX INFO: renamed from: c */
    public final ScribbleControlNetServiceImpl f9184c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f9185d;

    public ControlNetDelegate(DrawingActivity drawingActivity, ControlNetFactory controlNetFactory) {
        AbstractC6405j.m14278f(controlNetFactory, "controlNetFactory");
        this.f9182a = drawingActivity;
        this.f9183b = controlNetFactory;
        ScribbleControlNetServiceImpl.f9375b.getClass();
        this.f9184c = new ScribbleControlNetServiceImpl(AbstractC12652tf.m22174a(new C10397c(20)));
        Logger.f8663a.getClass();
        this.f9185d = Logger.Companion.m4849a("ControlNetDelegate");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX INFO: renamed from: a */
    public static void m4952a(ControlNetDelegate controlNetDelegate, GenerationImageDto generationImageDto, String fileName, String str, int i11) {
        String str2;
        String str3 = (i11 & 4) != 0 ? null : str;
        LoggerBase loggerBase = controlNetDelegate.f9185d;
        AbstractC6405j.m14278f(fileName, "fileName");
        int i12 = 0;
        for (Object obj : generationImageDto.getPredictions()) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            Prediction prediction = (Prediction) obj;
            try {
                ImageDecoder imageDecoder = ImageDecoder.f9331a;
                String bytesBase64Encoded = prediction.getBytesBase64Encoded();
                imageDecoder.getClass();
                Bitmap bitmapM4985a = ImageDecoder.m4985a(bytesBase64Encoded);
                if (bitmapM4985a != null) {
                    loggerBase.m4850a("success make bitmap", new Object[0]);
                    FlowFactory.f8474a.getClass();
                    if (((Boolean) FlowFactory.f8475b.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
                        str2 = fileName;
                        try {
                            BitmapSaveUtil.m4983c(BitmapSaveUtil.f9316a, controlNetDelegate.f9182a, bitmapM4985a, str2, str3, 16);
                        } catch (Exception e2) {
                            e = e2;
                            loggerBase.m4851b(e, AbstractC2834b.m8492i("saveAndShowResult error : ", prediction.getRaiFilteredReason()), new Object[0]);
                        }
                    } else {
                        str2 = fileName;
                    }
                } else {
                    str2 = fileName;
                }
            } catch (Exception e11) {
                e = e11;
                str2 = fileName;
            }
            fileName = str2;
            i12 = i13;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4953b(String str, String targetText) {
        AbstractC6405j.m14278f(targetText, "targetText");
        FlowFactory.f8474a.getClass();
        if (((Boolean) FlowFactory.f8475b.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ControlNetDelegate$savePrompt$1(this, str, targetText, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: c */
    public final Object m4954c(int i11, String sketchImage, String prompt, String negativePrompt, float f11, AbstractC9529c abstractC9529c) throws IOException {
        ControlNetDelegate$sketchToImage$1 controlNetDelegate$sketchToImage$1;
        Object objM4992a;
        ServerLogger serverLogger;
        if (abstractC9529c instanceof ControlNetDelegate$sketchToImage$1) {
            controlNetDelegate$sketchToImage$1 = (ControlNetDelegate$sketchToImage$1) abstractC9529c;
            int i12 = controlNetDelegate$sketchToImage$1.f9192H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                controlNetDelegate$sketchToImage$1.f9192H = i12 - Integer.MIN_VALUE;
            } else {
                controlNetDelegate$sketchToImage$1 = new ControlNetDelegate$sketchToImage$1(this, abstractC9529c);
            }
        } else {
            controlNetDelegate$sketchToImage$1 = new ControlNetDelegate$sketchToImage$1(this, abstractC9529c);
        }
        Object obj = controlNetDelegate$sketchToImage$1.f9194f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = controlNetDelegate$sketchToImage$1.f9192H;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            ServerLogger serverLogger2 = new ServerLogger(this.f9182a);
            serverLogger2.f9294d = "Sketch To Image :: Generate 1 Image.";
            serverLogger2.f9293c = System.currentTimeMillis();
            ScribbleControlNetFactory scribbleControlNetFactory = (ScribbleControlNetFactory) this.f9183b;
            scribbleControlNetFactory.getClass();
            String strM4973a = new GoogleAuthTokenGetter().m4973a(scribbleControlNetFactory.f9172a);
            scribbleControlNetFactory.getClass();
            AbstractC6405j.m14278f(prompt, "prompt");
            AbstractC6405j.m14278f(sketchImage, "sketchImage");
            AbstractC6405j.m14278f(negativePrompt, "negativePrompt");
            ControlNetEditEventDto controlNetEditEventDto = new ControlNetEditEventDto(AbstractC7333p.m15779i(new ControlNetInstance(prompt, new Image(sketchImage))), new ScribbleParams(i11, new ControlPluginConfig(AbstractC7333p.m15779i(new Condition(f11, 9))), negativePrompt, "allow_all", null, false, false, null, 240, null));
            controlNetDelegate$sketchToImage$1.f9193e = serverLogger2;
            controlNetDelegate$sketchToImage$1.f9192H = 1;
            objM4992a = this.f9184c.m4992a(strM4973a, controlNetEditEventDto, controlNetDelegate$sketchToImage$1);
            if (objM4992a == enumC9174a) {
                return enumC9174a;
            }
            serverLogger = serverLogger2;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            serverLogger = controlNetDelegate$sketchToImage$1.f9193e;
            AbstractC11267qe.m20542b(obj);
            objM4992a = ((Result) obj).f28133a;
        }
        Throwable thM14262a = Result.m14262a(objM4992a);
        LoggerBase loggerBase = this.f9185d;
        if (thM14262a != null) {
            loggerBase.m4852c(AbstractC2834b.m8492i("Fail: ", thM14262a.getMessage()), new Object[0]);
            serverLogger.m4966a();
            objM4992a = null;
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) objM4992a;
        if (generationImageDto != null) {
            serverLogger.m4966a();
            List<Prediction> predictions = generationImageDto.getPredictions();
            if (predictions != null && !predictions.isEmpty()) {
                loggerBase.m4850a(AbstractC8471a.m17545f(generationImageDto.getPredictions().size(), "success: "), new Object[0]);
                return generationImageDto;
            }
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new ControlNetDelegate$sketchToImage$ret$2$1(this, null)), null, null, 15);
        }
        return null;
    }
}
