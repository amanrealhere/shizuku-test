package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator$getCustomActionCapsule$1$1$1", m18691f = "BasicCapsuleCreator.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BasicCapsuleCreator$getCustomActionCapsule$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2284c f10922e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BasicCapsuleCreator f10923f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicCapsuleCreator$getCustomActionCapsule$1$1$1(C2284c c2284c, BasicCapsuleCreator basicCapsuleCreator, Continuation continuation) {
        super(2, continuation);
        this.f10922e = c2284c;
        this.f10923f = basicCapsuleCreator;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BasicCapsuleCreator$getCustomActionCapsule$1$1$1(this.f10922e, this.f10923f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BasicCapsuleCreator$getCustomActionCapsule$1$1$1 basicCapsuleCreator$getCustomActionCapsule$1$1$1 = (BasicCapsuleCreator$getCustomActionCapsule$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        basicCapsuleCreator$getCustomActionCapsule$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        if (((Boolean) this.f10922e.invoke(null)).booleanValue()) {
            this.f10923f.f10909e.invoke(Boolean.TRUE);
        }
        return Unit.f28134a;
    }
}
