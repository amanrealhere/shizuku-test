package com.samsung.android.aidrawing.view.spen;

import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.view.spen.DrawingViewTouchController$doOnActionUp$1", m18691f = "DrawingViewTouchController.kt", m18692l = {125}, m18693m = "invokeSuspend", m18694v = 1)
final class DrawingViewTouchController$doOnActionUp$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f9815e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ DrawingViewTouchController f9816f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawingViewTouchController$doOnActionUp$1(DrawingViewTouchController drawingViewTouchController, Continuation continuation) {
        super(2, continuation);
        this.f9816f = drawingViewTouchController;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new DrawingViewTouchController$doOnActionUp$1(this.f9816f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DrawingViewTouchController$doOnActionUp$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9815e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            FlowFactory.f8474a.getClass();
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SendMessageWhenDrawingChange.f8517a, "");
            this.f9815e = 1;
            if (AbstractC0878d0.m2373o(200L, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4830k(this.f9816f.f9803a.m5139h());
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4861a()) {
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
        }
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateToolbarSaveShareButtons.f8546a, "");
        return Unit.f28134a;
    }
}
