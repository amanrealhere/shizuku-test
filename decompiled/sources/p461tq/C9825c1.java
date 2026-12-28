package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9825c1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f40301e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ long f40302f;

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C9825c1 c9825c1 = new C9825c1(2, continuation);
        c9825c1.f40302f = ((Number) obj).longValue();
        return c9825c1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9825c1) create(Long.valueOf(((Number) obj).longValue()), (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f40301e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        long j11 = this.f40302f;
        this.f40301e = 1;
        Object objM19058c = AbstractC9837g1.m19058c(j11, this);
        return objM19058c == enumC9174a ? enumC9174a : objM19058c;
    }
}
