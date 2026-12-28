package com.samsung.android.aidrawing.imagen;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.executor.SketchToImageWeightBatchTestExecutor;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$sketchToImageWeightBatchTest$1", m18691f = "ImagenComponent.kt", m18692l = {237}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$sketchToImageWeightBatchTest$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImagenComponent f9034H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ int f9035L;

    /* JADX INFO: renamed from: e */
    public SketchToImageWeightBatchTestExecutor f9036e;

    /* JADX INFO: renamed from: f */
    public String f9037f;

    /* JADX INFO: renamed from: s */
    public int f9038s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$sketchToImageWeightBatchTest$1(ImagenComponent imagenComponent, int i11, Continuation continuation) {
        super(2, continuation);
        this.f9034H = imagenComponent;
        this.f9035L = i11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImagenComponent$sketchToImageWeightBatchTest$1(this.f9034H, this.f9035L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenComponent$sketchToImageWeightBatchTest$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SketchToImageWeightBatchTestExecutor sketchToImageWeightBatchTestExecutor;
        String str;
        ImagenComponent imagenComponent = this.f9034H;
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = imagenComponent.f8985d;
        DrawingActivity drawingActivity = imagenComponent.f8397a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9038s;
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
            sketchToImageWeightBatchTestExecutor = new SketchToImageWeightBatchTestExecutor(drawingActivity, (ControlNetDelegate) imagenComponent.f8992k.getValue(), (GeminiDelegate) imagenComponent.f8990i.getValue());
            this.f9036e = sketchToImageWeightBatchTestExecutor;
            this.f9037f = strM4947b;
            this.f9038s = 1;
            obj = c0884f0M4946a.m2433u(this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
            str = strM4947b;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f9037f;
            sketchToImageWeightBatchTestExecutor = this.f9036e;
            AbstractC11267qe.m20542b(obj);
        }
        sketchToImageWeightBatchTestExecutor.m4963c(this.f9035L, str, (String) obj);
        return Unit.f28134a;
    }
}
