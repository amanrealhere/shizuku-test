package com.samsung.android.aidrawing.imagen.executor;

import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiPrompt;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import com.samsung.android.aidrawing.widget.DebugToast;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.executor.SketchToImageExecutor$execute$1", m18691f = "SketchToImageExecutor.kt", m18692l = {52}, m18693m = "invokeSuspend", m18694v = 1)
final class SketchToImageExecutor$execute$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9235H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ GeminiPrompt f9236L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ String f9237M;

    /* JADX INFO: renamed from: e */
    public int f9238e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9239f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ SketchToImageExecutor f9240s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SketchToImageExecutor$execute$1(SketchToImageExecutor sketchToImageExecutor, String str, GeminiPrompt geminiPrompt, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9240s = sketchToImageExecutor;
        this.f9235H = str;
        this.f9236L = geminiPrompt;
        this.f9237M = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        SketchToImageExecutor$execute$1 sketchToImageExecutor$execute$1 = new SketchToImageExecutor$execute$1(this.f9240s, this.f9235H, this.f9236L, this.f9237M, continuation);
        sketchToImageExecutor$execute$1.f9239f = obj;
        return sketchToImageExecutor$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SketchToImageExecutor$execute$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        SketchToImageExecutor sketchToImageExecutor = this.f9240s;
        DrawingActivity drawingActivity = sketchToImageExecutor.f9228b;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9239f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9238e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            GeminiDelegate geminiDelegate = sketchToImageExecutor.f9230d;
            this.f9239f = coroutineScope;
            this.f9238e = 1;
            obj = geminiDelegate.m4955a(coroutineScope, this.f9235H, this.f9236L, this);
            if (obj == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        String str = (String) obj;
        Unit unit = Unit.f28134a;
        if (str == null || str.length() == 0) {
            sketchToImageExecutor.f9234h.m4852c("requestSketchToImage failed, sketchDescription is null", new Object[0]);
            Toast.makeText(drawingActivity, "Failed", 0).show();
            LoadingViewDelegate.f9753a.getClass();
            LoadingViewDelegate.m5096a();
            ImagenExecutor.m4957a(Views.GenerateView.f8573a, 0);
            ImagenExecutor.m4957a(Views.StyleSpinner.f8578a, 0);
            FlowFactory.f8474a.getClass();
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
            return unit;
        }
        DebugToast debugToast = DebugToast.f9881a;
        String strConcat = "Success : ".concat(str);
        debugToast.getClass();
        DebugToast.m5176a(drawingActivity, strConcat);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        stateFlowDelegate.f8631P.m4827h(str);
        AbstractC0878d0.m2345C(coroutineScope, null, null, new SketchToImageExecutor$makeImageBySketch$1(sketchToImageExecutor, str, this.f9237M, null), 3);
        stateFlowDelegate.f8631P.m4828i(false);
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateDescription.f8537a, "");
        return unit;
    }
}
