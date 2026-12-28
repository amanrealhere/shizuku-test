package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.C0915p1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator$searchAndPlay$1$1", m18691f = "BasicCapsuleCreator.kt", m18692l = {221}, m18693m = "invokeSuspend", m18694v = 1)
final class BasicCapsuleCreator$searchAndPlay$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10934e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0915p1 f10935f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicCapsuleCreator$searchAndPlay$1$1(C0915p1 c0915p1, Continuation continuation) {
        super(2, continuation);
        this.f10935f = c0915p1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BasicCapsuleCreator$searchAndPlay$1$1(this.f10935f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BasicCapsuleCreator$searchAndPlay$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10934e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            this.f10934e = 1;
            if (this.f10935f.mo2426l(this) == enumC9174a) {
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
