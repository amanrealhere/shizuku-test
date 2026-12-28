package com.samsung.android.app.smartcapture.aiassist.view;

import com.samsung.android.app.smartcapture.aiassist.controller.event.ActivityEvent;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4371d1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView$tapEntity$1", m18691f = "PreInteractionView.kt", m18692l = {MOCRLang.LAO}, m18693m = "invokeSuspend", m18694v = 1)
final class PreInteractionView$tapEntity$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12795e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ PreInteractionView f12796f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ OnScreenEntity f12797s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreInteractionView$tapEntity$1(PreInteractionView preInteractionView, OnScreenEntity onScreenEntity, Continuation continuation) {
        super(2, continuation);
        this.f12796f = preInteractionView;
        this.f12797s = onScreenEntity;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreInteractionView$tapEntity$1(this.f12796f, this.f12797s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreInteractionView$tapEntity$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12795e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4371d1 c4371d1 = this.f12796f.f12767k2;
            OnScreenEntity entity = this.f12797s;
            AbstractC6405j.m14278f(entity, "entity");
            ActivityEvent.TapEntity tapEntity = new ActivityEvent.TapEntity(0);
            tapEntity.f11299a = entity;
            this.f12795e = 1;
            if (c4371d1.mo2071h(tapEntity, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
