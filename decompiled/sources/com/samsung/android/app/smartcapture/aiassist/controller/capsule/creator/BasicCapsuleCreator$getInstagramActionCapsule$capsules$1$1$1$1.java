package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p613zg.C13137e;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1", m18691f = "BasicCapsuleCreator.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BasicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C13137e f10932e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BasicCapsuleCreator f10933f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1(C13137e c13137e, BasicCapsuleCreator basicCapsuleCreator, Continuation continuation) {
        super(2, continuation);
        this.f10932e = c13137e;
        this.f10933f = basicCapsuleCreator;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BasicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1(this.f10932e, this.f10933f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BasicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1 basicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1 = (BasicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        basicCapsuleCreator$getInstagramActionCapsule$capsules$1$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        try {
            this.f10932e.invoke();
        } catch (Exception e2) {
            BasicCapsuleCreator basicCapsuleCreator = this.f10933f;
            basicCapsuleCreator.f10919j.mo6510b(AbstractC2834b.m8492i("Failed to launch Instagram: ", e2.getMessage()), new Object[0]);
        }
        return Unit.f28134a;
    }
}
