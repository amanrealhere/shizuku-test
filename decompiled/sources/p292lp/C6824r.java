package p292lp;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: lp.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C6824r extends AbstractC9534h implements Function1 {
    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new C6824r(1, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((C6824r) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
        return Boolean.TRUE;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        return Boolean.TRUE;
    }
}
