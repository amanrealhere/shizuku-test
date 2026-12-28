package com.samsung.android.aidrawing.imagen.executor;

import android.graphics.Bitmap;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.data.FileNameSet;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.param.Prediction;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.prompt.PromptGenerator;
import com.samsung.android.aidrawing.imagen.prompt.StyleSet;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import com.samsung.android.aidrawing.imagen.utils.ImageDecoder;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0884f0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.executor.SketchToImageExecutor$makeImageBySketch$1", m18691f = "SketchToImageExecutor.kt", m18692l = {98}, m18693m = "invokeSuspend", m18694v = 1)
final class SketchToImageExecutor$makeImageBySketch$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public String f9241H;

    /* JADX INFO: renamed from: L */
    public long f9242L;

    /* JADX INFO: renamed from: M */
    public int f9243M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f9244Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ SketchToImageExecutor f9245X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ String f9246Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ String f9247Z;

    /* JADX INFO: renamed from: e */
    public ServerLogger f9248e;

    /* JADX INFO: renamed from: f */
    public StyleSet f9249f;

    /* JADX INFO: renamed from: s */
    public String f9250s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SketchToImageExecutor$makeImageBySketch$1(SketchToImageExecutor sketchToImageExecutor, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9245X = sketchToImageExecutor;
        this.f9246Y = str;
        this.f9247Z = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        SketchToImageExecutor$makeImageBySketch$1 sketchToImageExecutor$makeImageBySketch$1 = new SketchToImageExecutor$makeImageBySketch$1(this.f9245X, this.f9246Y, this.f9247Z, continuation);
        sketchToImageExecutor$makeImageBySketch$1.f9244Q = obj;
        return sketchToImageExecutor$makeImageBySketch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SketchToImageExecutor$makeImageBySketch$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ServerLogger serverLogger;
        StyleSet styleSet;
        Object objM2433u;
        String str;
        String str2;
        long j11;
        List<Prediction> predictions;
        SketchToImageExecutor sketchToImageExecutor = this.f9245X;
        DrawingActivity drawingActivity = sketchToImageExecutor.f9228b;
        LoggerBase loggerBase = sketchToImageExecutor.f9234h;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9244Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9243M;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            serverLogger = new ServerLogger(drawingActivity);
            long jCurrentTimeMillis = System.currentTimeMillis();
            serverLogger.f9294d = "Imagen :: Request Sketch To Image";
            serverLogger.f9293c = System.currentTimeMillis();
            PromptGenerator.f9301b.getClass();
            PromptGenerator promptGeneratorM4972a = PromptGenerator.Companion.m4972a(drawingActivity);
            styleSet = (StyleSet) sketchToImageExecutor.f9231e.f9310a.get(sketchToImageExecutor.f9232f.m5037c());
            String str3 = styleSet.f9313a;
            String strM4970c = promptGeneratorM4972a.m4970c(this.f9246Y, str3);
            String strM4969b = promptGeneratorM4972a.m4969b(str3);
            loggerBase.m4850a(AbstractC2834b.m8493j("makeImageBySketch styleName :", str3, ", scale :0.8"), new Object[0]);
            loggerBase.m4850a("\t prompt :" + strM4970c, new Object[0]);
            loggerBase.m4850a("\t negativePrompt :" + strM4969b, new Object[0]);
            C6237f c6237f = AbstractC0899k0.f3948a;
            C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, ExecutorC6236e.f27668c, null, new SketchToImageExecutor$makeImageBySketch$1$deferred$1(sketchToImageExecutor, this.f9247Z, strM4970c, strM4969b, styleSet, null), 2);
            this.f9244Q = null;
            this.f9248e = serverLogger;
            this.f9249f = styleSet;
            this.f9250s = strM4970c;
            this.f9241H = strM4969b;
            this.f9242L = jCurrentTimeMillis;
            this.f9243M = 1;
            objM2433u = c0884f0M2365g.m2433u(this);
            if (objM2433u == enumC9174a) {
                return enumC9174a;
            }
            str = strM4969b;
            str2 = strM4970c;
            j11 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = this.f9242L;
            str = this.f9241H;
            str2 = this.f9250s;
            styleSet = this.f9249f;
            ServerLogger serverLogger2 = this.f9248e;
            AbstractC11267qe.m20542b(obj);
            serverLogger = serverLogger2;
            objM2433u = obj;
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) objM2433u;
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5096a();
        serverLogger.m4966a();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j11;
        ArrayList arrayList = new ArrayList();
        if (generationImageDto != null && (predictions = generationImageDto.getPredictions()) != null) {
            for (Prediction prediction : predictions) {
                ImageDecoder imageDecoder = ImageDecoder.f9331a;
                String bytesBase64Encoded = prediction.getBytesBase64Encoded();
                imageDecoder.getClass();
                Bitmap bitmapM4985a = ImageDecoder.m4985a(bytesBase64Encoded);
                if (bitmapM4985a != null) {
                    String str4 = styleSet.f9313a;
                    new FileNameSet(str4, str2, str);
                    if (((Boolean) sketchToImageExecutor.f9233g.f8587H.f21943a.getValue()).booleanValue()) {
                        BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
                        String[] strArr = {String.valueOf(jCurrentTimeMillis2), str4, str2, str};
                        bitmapSaveUtil.getClass();
                        BitmapSaveUtil.m4983c(bitmapSaveUtil, sketchToImageExecutor.f9228b, bitmapM4985a, BitmapSaveUtil.m4981a(false, strArr), null, 24);
                    }
                    arrayList.add(bitmapM4985a);
                }
            }
        }
        if (arrayList.isEmpty()) {
            loggerBase.m4852c("makeImageBySketch failed, bitmapList is empty", new Object[0]);
            Toast.makeText(drawingActivity, "Failed", 0).show();
            LoadingViewDelegate.f9753a.getClass();
            LoadingViewDelegate.m5096a();
            ImagenExecutor.m4957a(Views.GenerateView.f8573a, 0);
            ImagenExecutor.m4957a(Views.StyleSpinner.f8578a, 0);
        } else {
            arrayList.add(0, null);
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
            stateFlowDelegate.f8631P.m4813C(arrayList);
            Views.RevealResultView targetView = Views.RevealResultView.f8577a;
            AbstractC6405j.m14278f(targetView, "targetView");
            SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
            SharedFlowDelegate.Emitter.m4807c(sharedFlowDelegate.f8552d, new ViewEvent.UpdateViewContent(targetView));
            StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
            emitter.m4815E((Bitmap) arrayList.get(1));
            emitter.m4823d(1);
            SharedFlowDelegate.Emitter emitter2 = sharedFlowDelegate.f8552d;
            emitter2.m4809a(FlowEvent.UpdateResultPage.f8542a, "");
            emitter2.m4809a(FlowEvent.ReleasePenMode.f8504a, "");
            emitter.m4822c(1);
            emitter2.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
        }
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4832m();
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5096a();
        return Unit.f28134a;
    }
}
