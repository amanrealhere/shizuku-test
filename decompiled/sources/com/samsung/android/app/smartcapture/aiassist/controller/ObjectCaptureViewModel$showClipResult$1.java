package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.RectF;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.aiassist.controller.state.ObjectCaptureUiState;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4410q1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$showClipResult$1", m18691f = "ObjectCaptureViewModel.kt", m18692l = {163}, m18693m = "invokeSuspend", m18694v = 1)
final class ObjectCaptureViewModel$showClipResult$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ MotionEvent f10536H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ClippedImageEntity f10537L;

    /* JADX INFO: renamed from: e */
    public int f10538e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ObjectCaptureViewModel f10539f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RectF f10540s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCaptureViewModel$showClipResult$1(ObjectCaptureViewModel objectCaptureViewModel, RectF rectF, MotionEvent motionEvent, ClippedImageEntity clippedImageEntity, Continuation continuation) {
        super(2, continuation);
        this.f10539f = objectCaptureViewModel;
        this.f10540s = rectF;
        this.f10536H = motionEvent;
        this.f10537L = clippedImageEntity;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ObjectCaptureViewModel$showClipResult$1(this.f10539f, this.f10540s, this.f10536H, this.f10537L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ObjectCaptureViewModel$showClipResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10538e;
        Unit unit = Unit.f28134a;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        C4410q1 c4410q1 = this.f10539f.f10526e;
        ObjectCaptureUiState.ShowClipResult showClipResult = new ObjectCaptureUiState.ShowClipResult(this.f10540s, this.f10536H, this.f10537L);
        this.f10538e = 1;
        c4410q1.getClass();
        c4410q1.m11857m(null, showClipResult);
        return unit == enumC9174a ? enumC9174a : unit;
    }
}
