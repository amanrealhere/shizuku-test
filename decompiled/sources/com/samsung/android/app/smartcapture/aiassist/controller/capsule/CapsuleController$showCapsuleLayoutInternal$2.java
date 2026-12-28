package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController$showCapsuleLayoutInternal$2", m18691f = "CapsuleController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class CapsuleController$showCapsuleLayoutInternal$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ CapsuleController f10805e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleController$showCapsuleLayoutInternal$2(CapsuleController capsuleController, Continuation continuation) {
        super(2, continuation);
        this.f10805e = capsuleController;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new CapsuleController$showCapsuleLayoutInternal$2(this.f10805e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CapsuleController$showCapsuleLayoutInternal$2 capsuleController$showCapsuleLayoutInternal$2 = (CapsuleController$showCapsuleLayoutInternal$2) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        capsuleController$showCapsuleLayoutInternal$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f10805e.f10794y.run();
        return Unit.f28134a;
    }
}
