package com.samsung.android.aidrawing.imagen.delegate;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.contentdto.ImageToTextDto;
import com.samsung.android.aidrawing.imagen.data.factory.GeminiFactory;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiCandidate;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiConfig;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiContent;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiInlineData;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiInlineImage;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiPrompt;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiSafety;
import com.samsung.android.aidrawing.imagen.data.param.gemini.ResultText;
import com.samsung.android.aidrawing.imagen.data.resultdto.GeminiResultDto;
import com.samsung.android.aidrawing.imagen.gemini.GeminiService;
import com.samsung.android.aidrawing.imagen.gemini.GeminiServiceImpl;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.prompt.PrePromptProcessor;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.C6866o;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0884f0;
import p233j4.C6078q0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p478ue.C10374a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12652tf;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/delegate/GeminiDelegate;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GeminiDelegate {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9197a;

    /* JADX INFO: renamed from: b */
    public final C6866o f9198b;

    /* JADX INFO: renamed from: c */
    public final GeminiServiceImpl f9199c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f9200d;

    public GeminiDelegate(DrawingActivity drawingActivity) {
        this.f9197a = drawingActivity;
        C6866o c6866oM20529b = AbstractC11248pe.m20529b(new C6078q0(14, this));
        this.f9198b = c6866oM20529b;
        GeminiFactory geminiFactory = (GeminiFactory) c6866oM20529b.getValue();
        geminiFactory.getClass();
        GeminiService.Companion companion = GeminiService.f9283a;
        LoggerBase log = geminiFactory.f9174b;
        companion.getClass();
        AbstractC6405j.m14278f(log, "log");
        this.f9199c = new GeminiServiceImpl(AbstractC12652tf.m22174a(new C10374a(log, 0)));
        Logger.f8663a.getClass();
        this.f9200d = Logger.Companion.m4849a("GeminiDelegate");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: a */
    public final Object m4955a(CoroutineScope coroutineScope, String image, GeminiPrompt prompt, AbstractC9529c abstractC9529c) throws Throwable {
        GeminiDelegate$getSketchDescription$1 geminiDelegate$getSketchDescription$1;
        ServerLogger serverLogger;
        if (abstractC9529c instanceof GeminiDelegate$getSketchDescription$1) {
            geminiDelegate$getSketchDescription$1 = (GeminiDelegate$getSketchDescription$1) abstractC9529c;
            int i11 = geminiDelegate$getSketchDescription$1.f9201H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                geminiDelegate$getSketchDescription$1.f9201H = i11 - Integer.MIN_VALUE;
            } else {
                geminiDelegate$getSketchDescription$1 = new GeminiDelegate$getSketchDescription$1(this, abstractC9529c);
            }
        } else {
            geminiDelegate$getSketchDescription$1 = new GeminiDelegate$getSketchDescription$1(this, abstractC9529c);
        }
        Object objM2433u = geminiDelegate$getSketchDescription$1.f9203f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = geminiDelegate$getSketchDescription$1.f9201H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2433u);
            ((GeminiFactory) this.f9198b.getValue()).getClass();
            AbstractC6405j.m14278f(prompt, "prompt");
            AbstractC6405j.m14278f(image, "image");
            ImageToTextDto imageToTextDto = new ImageToTextDto(new GeminiContent(null, AbstractC7333p.m15780j(new GeminiInlineData(new GeminiInlineImage("image/jpeg", image)), prompt), 1, null), new GeminiSafety(null, null, 3, null), new GeminiConfig(0.0f, 0, 0, 0, 0, 31, null));
            serverLogger = new ServerLogger(this.f9197a);
            C6237f c6237f = AbstractC0899k0.f3948a;
            C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, ExecutorC6236e.f27668c, null, new GeminiDelegate$getSketchDescription$deferred$1(serverLogger, this, imageToTextDto, null), 2);
            geminiDelegate$getSketchDescription$1.f9202e = serverLogger;
            geminiDelegate$getSketchDescription$1.f9201H = 1;
            objM2433u = c0884f0M2365g.m2433u(geminiDelegate$getSketchDescription$1);
            if (objM2433u == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            serverLogger = geminiDelegate$getSketchDescription$1.f9202e;
            AbstractC11267qe.m20542b(objM2433u);
        }
        GeminiResultDto geminiResultDto = (GeminiResultDto) objM2433u;
        LoggerBase loggerBase = this.f9200d;
        loggerBase.m4850a("complete image to text", new Object[0]);
        serverLogger.m4966a();
        if (geminiResultDto != null) {
            try {
                String text = ((ResultText) AbstractC7332o.m15720H(((GeminiCandidate) AbstractC7332o.m15720H(geminiResultDto.getCandidates())).getContent().getParts())).getText();
                PrePromptProcessor.f9297a.getClass();
                return PrePromptProcessor.m4967a(text);
            } catch (Exception e2) {
                loggerBase.m4852c(AbstractC2834b.m8492i("Exception during get Description : ", e2.getMessage()), new Object[0]);
            }
        }
        return null;
    }
}
