package com.samsung.android.aidrawing.imagen.vertex;

import android.graphics.Bitmap;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.param.Prediction;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.delegate.ImageExecutor;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import com.samsung.android.aidrawing.imagen.utils.ImageDecoder;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.C0884f0;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.vertex.ImagenDelegate$editImage$editImageJob$1", m18691f = "ImagenDelegate.kt", m18692l = {142}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenDelegate$editImage$editImageJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImagenDelegate f9345H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ServerLogger f9346L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9347M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ String f9348Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C6415t f9349X;

    /* JADX INFO: renamed from: e */
    public long f9350e;

    /* JADX INFO: renamed from: f */
    public int f9351f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f9352s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenDelegate$editImage$editImageJob$1(ServerLogger serverLogger, ImagenDelegate imagenDelegate, String str, String str2, Continuation continuation, C6415t c6415t) {
        super(2, continuation);
        this.f9345H = imagenDelegate;
        this.f9346L = serverLogger;
        this.f9347M = str;
        this.f9348Q = str2;
        this.f9349X = c6415t;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenDelegate$editImage$editImageJob$1 imagenDelegate$editImage$editImageJob$1 = new ImagenDelegate$editImage$editImageJob$1(this.f9346L, this.f9345H, this.f9347M, this.f9348Q, continuation, this.f9349X);
        imagenDelegate$editImage$editImageJob$1.f9352s = obj;
        return imagenDelegate$editImage$editImageJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenDelegate$editImage$editImageJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j11;
        Object objM2433u;
        ImagenDelegate imagenDelegate = this.f9345H;
        DrawingActivity drawingActivity = imagenDelegate.f9341a;
        LoggerBase loggerBase = imagenDelegate.f9342b;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9352s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9351f;
        ServerLogger serverLogger = this.f9346L;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ImageExecutor.m4956a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, ExecutorC6236e.f27668c, null, new ImagenDelegate$editImage$editImageJob$1$deferred$1(serverLogger, imagenDelegate, this.f9347M, this.f9348Q, null, this.f9349X), 2);
            loggerBase.m4850a("complete make dto", new Object[0]);
            this.f9352s = coroutineScope;
            j11 = jCurrentTimeMillis;
            this.f9350e = j11;
            this.f9351f = 1;
            objM2433u = c0884f0M2365g.m2433u(this);
            if (objM2433u == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = this.f9350e;
            AbstractC11267qe.m20542b(obj);
            objM2433u = obj;
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) objM2433u;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j11;
        serverLogger.m4966a();
        loggerBase.m4850a("complete imagePrediction", new Object[0]);
        ArrayList arrayList = new ArrayList();
        if (generationImageDto != null) {
            loggerBase.m4850a(AbstractC8471a.m17545f(generationImageDto.getPredictions().size(), "predictions.size : "), new Object[0]);
            int i12 = 0;
            for (Object obj2 : generationImageDto.getPredictions()) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                ImageDecoder imageDecoder = ImageDecoder.f9331a;
                String bytesBase64Encoded = ((Prediction) obj2).getBytesBase64Encoded();
                imageDecoder.getClass();
                Bitmap bitmapM4985a = ImageDecoder.m4985a(bytesBase64Encoded);
                if (bitmapM4985a != null) {
                    FlowFactory.f8474a.getClass();
                    if (((Boolean) FlowFactory.f8475b.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
                        BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
                        String[] strArr = {String.valueOf(jCurrentTimeMillis2), "006_inpainting-insert", this.f9347M};
                        bitmapSaveUtil.getClass();
                        BitmapSaveUtil.m4983c(bitmapSaveUtil, imagenDelegate.f9341a, bitmapM4985a, BitmapSaveUtil.m4981a(false, strArr), null, 24);
                    }
                    arrayList.add(bitmapM4985a);
                }
                i12 = i13;
            }
        } else {
            loggerBase.m4852c("editImage failed, result is null", new Object[0]);
            Toast.makeText(drawingActivity, "Failed: result is null", 0).show();
        }
        if (arrayList.isEmpty()) {
            loggerBase.m4852c("editImage failed, bitmapList is empty", new Object[0]);
            Toast.makeText(drawingActivity, "Failed", 0).show();
            FlowFactory.f8474a.getClass();
            SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
            sharedFlowDelegate.f8552d.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
            sharedFlowDelegate.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
        } else {
            FlowFactory flowFactory = FlowFactory.f8474a;
            flowFactory.getClass();
            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
            StateFlow stateFlow = stateFlowDelegate.f8632Q;
            StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
            if (((Bitmap) stateFlow.f8596g.f21943a.getValue()) != null) {
                arrayList.add(0, null);
            }
            emitter.m4813C(arrayList);
            Views.RevealResultView targetView = Views.RevealResultView.f8577a;
            AbstractC6405j.m14278f(targetView, "targetView");
            flowFactory.getClass();
            SharedFlowDelegate sharedFlowDelegate2 = FlowFactory.f8476c;
            SharedFlowDelegate.Emitter.m4807c(sharedFlowDelegate2.f8552d, new ViewEvent.UpdateViewContent(targetView));
            emitter.m4815E((Bitmap) arrayList.get(1));
            emitter.m4823d(1);
            SharedFlowDelegate.Emitter emitter2 = sharedFlowDelegate2.f8552d;
            emitter2.m4809a(FlowEvent.UpdateResultPage.f8542a, "");
            emitter2.m4809a(FlowEvent.ReleasePenMode.f8504a, "");
            emitter.m4822c(2);
            emitter2.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
        }
        Views.MaskView maskView = Views.MaskView.f8575a;
        FlowFactory.f8474a.getClass();
        SharedFlowDelegate.Emitter.m4807c(FlowFactory.f8476c.f8552d, new ViewEvent.ResetViewEvent(maskView));
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5096a();
        return Unit.f28134a;
    }
}
