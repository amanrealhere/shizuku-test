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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$showObjectCaptureResult$1", m18691f = "ObjectCaptureViewModel.kt", m18692l = {169}, m18693m = "invokeSuspend", m18694v = 1)
final class ObjectCaptureViewModel$showObjectCaptureResult$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ MotionEvent f10544H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ClippedImageEntity f10545L;

    /* JADX INFO: renamed from: e */
    public int f10546e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ObjectCaptureViewModel f10547f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RectF f10548s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCaptureViewModel$showObjectCaptureResult$1(ObjectCaptureViewModel objectCaptureViewModel, RectF rectF, MotionEvent motionEvent, ClippedImageEntity clippedImageEntity, Continuation continuation) {
        super(2, continuation);
        this.f10547f = objectCaptureViewModel;
        this.f10548s = rectF;
        this.f10544H = motionEvent;
        this.f10545L = clippedImageEntity;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ObjectCaptureViewModel$showObjectCaptureResult$1(this.f10547f, this.f10548s, this.f10544H, this.f10545L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ObjectCaptureViewModel$showObjectCaptureResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10546e;
        Unit unit = Unit.f28134a;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        C4410q1 c4410q1 = this.f10547f.f10526e;
        ObjectCaptureUiState.ShowObjectCaptureResult showObjectCaptureResult = new ObjectCaptureUiState.ShowObjectCaptureResult(this.f10548s, this.f10544H, this.f10545L);
        this.f10546e = 1;
        c4410q1.getClass();
        c4410q1.m11857m(null, showObjectCaptureResult);
        return unit == enumC9174a ? enumC9174a : unit;
    }
}
