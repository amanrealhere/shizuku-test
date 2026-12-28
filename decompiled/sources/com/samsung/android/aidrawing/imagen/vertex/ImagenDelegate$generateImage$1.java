package com.samsung.android.aidrawing.imagen.vertex;

import android.graphics.Bitmap;
import android.widget.Toast;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.param.Prediction;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.delegate.ImageExecutor;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.utils.ImageDecoder;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.vertex.ImagenDelegate$generateImage$1", m18691f = "ImagenDelegate.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenDelegate$generateImage$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ServerLogger f9359H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9360L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9361M;

    /* JADX INFO: renamed from: e */
    public int f9362e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9363f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ImagenDelegate f9364s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenDelegate$generateImage$1(ServerLogger serverLogger, ImagenDelegate imagenDelegate, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9364s = imagenDelegate;
        this.f9359H = serverLogger;
        this.f9360L = str;
        this.f9361M = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenDelegate$generateImage$1 imagenDelegate$generateImage$1 = new ImagenDelegate$generateImage$1(this.f9359H, this.f9364s, this.f9360L, this.f9361M, continuation);
        imagenDelegate$generateImage$1.f9363f = obj;
        return imagenDelegate$generateImage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenDelegate$generateImage$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ImagenDelegate imagenDelegate = this.f9364s;
        LoggerBase loggerBase = imagenDelegate.f9342b;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9363f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9362e;
        ServerLogger serverLogger = this.f9359H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ImageExecutor.m4956a();
            C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, ExecutorC6236e.f27668c, null, new ImagenDelegate$generateImage$1$deferred$1(serverLogger, imagenDelegate, this.f9360L, this.f9361M, null), 2);
            loggerBase.m4850a("complete make dto", new Object[0]);
            this.f9363f = coroutineScope;
            this.f9362e = 1;
            obj = c0884f0M2365g.m2433u(this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) obj;
        loggerBase.m4850a("complete imagePrediction", new Object[0]);
        serverLogger.m4966a();
        if (generationImageDto != null) {
            loggerBase.m4850a(AbstractC8471a.m17545f(((Prediction) AbstractC7332o.m15720H(generationImageDto.getPredictions())).getBytesBase64Encoded().length(), "byte length : "), new Object[0]);
            ImageDecoder imageDecoder = ImageDecoder.f9331a;
            String bytesBase64Encoded = ((Prediction) AbstractC7332o.m15720H(generationImageDto.getPredictions())).getBytesBase64Encoded();
            imageDecoder.getClass();
            Bitmap bitmapM4985a = ImageDecoder.m4985a(bytesBase64Encoded);
            if (bitmapM4985a != null) {
                loggerBase.m4850a("success make bitmap", new Object[0]);
                FlowFactory flowFactory = FlowFactory.f8474a;
                flowFactory.getClass();
                FlowFactory.f8475b.f8631P.m4815E(bitmapM4985a);
                Views.ResultView targetView = Views.ResultView.f8576a;
                AbstractC6405j.m14278f(targetView, "targetView");
                flowFactory.getClass();
                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                SharedFlowDelegate.Emitter.m4807c(sharedFlowDelegate.f8552d, new ViewEvent.UpdateViewContent(targetView));
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
            }
        } else {
            loggerBase.m4852c("generateImage failed, imagePrediction is null", new Object[0]);
            Toast.makeText(imagenDelegate.f9341a, "Failed", 0).show();
        }
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5096a();
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4832m();
        return Unit.f28134a;
    }
}
