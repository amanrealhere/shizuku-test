package com.samsung.android.aidrawing.imagen;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.executor.SketchToImageStyleBatchTestExecutor;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$sketchToImageStyleBatchTest$1", m18691f = "ImagenComponent.kt", m18692l = {223}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$sketchToImageStyleBatchTest$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImagenComponent f9030H;

    /* JADX INFO: renamed from: e */
    public SketchToImageStyleBatchTestExecutor f9031e;

    /* JADX INFO: renamed from: f */
    public String f9032f;

    /* JADX INFO: renamed from: s */
    public int f9033s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$sketchToImageStyleBatchTest$1(ImagenComponent imagenComponent, Continuation continuation) {
        super(2, continuation);
        this.f9030H = imagenComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImagenComponent$sketchToImageStyleBatchTest$1(this.f9030H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenComponent$sketchToImageStyleBatchTest$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SketchToImageStyleBatchTestExecutor sketchToImageStyleBatchTestExecutor;
        String str;
        ImagenComponent imagenComponent = this.f9030H;
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = imagenComponent.f8985d;
        DrawingActivity drawingActivity = imagenComponent.f8397a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9033s;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            BitmapProvider bitmapProvider = BitmapProvider.f9156a;
            SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
            AbstractC6405j.m14277e(spenDrawingView, "spenDrawingView");
            bitmapProvider.getClass();
            String strM4947b = BitmapProvider.m4947b(drawingActivity, spenDrawingView, null);
            ControlNetFactory controlNetFactoryM4939d = imagenComponent.m4939d();
            SpenDrawingView spenDrawingView2 = aiDrawingBodyLayoutBinding.f8783x2;
            AbstractC6405j.m14277e(spenDrawingView2, "spenDrawingView");
            C0884f0 c0884f0M4946a = BitmapProvider.m4946a(drawingActivity, controlNetFactoryM4939d, spenDrawingView2, null, null);
            SketchToImageStyleBatchTestExecutor sketchToImageStyleBatchTestExecutor2 = new SketchToImageStyleBatchTestExecutor(drawingActivity, (ControlNetDelegate) imagenComponent.f8992k.getValue(), (GeminiDelegate) imagenComponent.f8990i.getValue());
            this.f9031e = sketchToImageStyleBatchTestExecutor2;
            this.f9032f = strM4947b;
            this.f9033s = 1;
            obj = c0884f0M4946a.m2433u(this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
            sketchToImageStyleBatchTestExecutor = sketchToImageStyleBatchTestExecutor2;
            str = strM4947b;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f9032f;
            sketchToImageStyleBatchTestExecutor = this.f9031e;
            AbstractC11267qe.m20542b(obj);
        }
        sketchToImageStyleBatchTestExecutor.m4962c(str, (String) obj);
        return Unit.f28134a;
    }
}
