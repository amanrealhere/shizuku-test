package com.samsung.android.aidrawing.imagen;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.executor.SketchToImageExecutor;
import com.samsung.android.aidrawing.scs.ScsService;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.C0884f0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$requestSketchToImage$sketchToImageJob$1", m18691f = "ImagenComponent.kt", m18692l = {207}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$requestSketchToImage$sketchToImageJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f9001H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f9002L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ImagenComponent f9003M;

    /* JADX INFO: renamed from: e */
    public SketchToImageExecutor f9004e;

    /* JADX INFO: renamed from: f */
    public CoroutineScope f9005f;

    /* JADX INFO: renamed from: s */
    public String f9006s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$requestSketchToImage$sketchToImageJob$1(ImagenComponent imagenComponent, Continuation continuation) {
        super(2, continuation);
        this.f9003M = imagenComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenComponent$requestSketchToImage$sketchToImageJob$1 imagenComponent$requestSketchToImage$sketchToImageJob$1 = new ImagenComponent$requestSketchToImage$sketchToImageJob$1(this.f9003M, continuation);
        imagenComponent$requestSketchToImage$sketchToImageJob$1.f9002L = obj;
        return imagenComponent$requestSketchToImage$sketchToImageJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenComponent$requestSketchToImage$sketchToImageJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        SketchToImageExecutor sketchToImageExecutor;
        ImagenComponent imagenComponent = this.f9003M;
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = imagenComponent.f8985d;
        DrawingActivity drawingActivity = imagenComponent.f8397a;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9002L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9001H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AiDrawingRune.f8676a.getClass();
            if (AiDrawingRune.f8679d) {
                imagenComponent.f8986e.m4853d("Request to SCS Service", new Object[0]);
                ScsService scsService = imagenComponent.f8994m;
                BitmapProvider bitmapProvider = BitmapProvider.f9156a;
                SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
                AbstractC6405j.m14277e(spenDrawingView, "spenDrawingView");
                scsService.m5024d(coroutineScope, BitmapProvider.m4948c(bitmapProvider, drawingActivity, spenDrawingView));
            } else {
                BitmapProvider bitmapProvider2 = BitmapProvider.f9156a;
                ControlNetFactory controlNetFactoryM4939d = imagenComponent.m4939d();
                SpenDrawingView spenDrawingView2 = aiDrawingBodyLayoutBinding.f8783x2;
                AbstractC6405j.m14277e(spenDrawingView2, "spenDrawingView");
                bitmapProvider2.getClass();
                C0884f0 c0884f0M4946a = BitmapProvider.m4946a(drawingActivity, controlNetFactoryM4939d, spenDrawingView2, null, null);
                SpenDrawingView spenDrawingView3 = aiDrawingBodyLayoutBinding.f8783x2;
                AbstractC6405j.m14277e(spenDrawingView3, "spenDrawingView");
                String strM4947b = BitmapProvider.m4947b(drawingActivity, spenDrawingView3, null);
                SketchToImageExecutor sketchToImageExecutor2 = new SketchToImageExecutor(drawingActivity, (ControlNetDelegate) imagenComponent.f8992k.getValue(), (GeminiDelegate) imagenComponent.f8990i.getValue(), imagenComponent.f8995n, imagenComponent.f8987f, imagenComponent.f8399c);
                this.f9002L = null;
                this.f9004e = sketchToImageExecutor2;
                this.f9005f = coroutineScope;
                this.f9006s = strM4947b;
                this.f9001H = 1;
                obj = c0884f0M4946a.m2433u(this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
                str = strM4947b;
                sketchToImageExecutor = sketchToImageExecutor2;
            }
            return Unit.f28134a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = this.f9006s;
        coroutineScope = this.f9005f;
        sketchToImageExecutor = this.f9004e;
        AbstractC11267qe.m20542b(obj);
        sketchToImageExecutor.m4961c(coroutineScope, str, (String) obj);
        return Unit.f28134a;
    }
}
