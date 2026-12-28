package p382q0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p274l1.C6518c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: q0.j2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8406j2 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ long f35642e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C8418m2 f35643f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8406j2(C8418m2 c8418m2, Continuation continuation) {
        super(3, continuation);
        this.f35643f = c8418m2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j11 = ((C6518c) obj2).f28596a;
        C8406j2 c8406j2 = new C8406j2(this.f35643f, (Continuation) obj3);
        c8406j2.f35642e = j11;
        Unit unit = Unit.f28134a;
        c8406j2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        long j11 = this.f35642e;
        C8418m2 c8418m2 = this.f35643f;
        c8418m2.f35708l.m18964g((c8418m2.f35702f ? c8418m2.f35701e.m18965d() - C6518c.m14522d(j11) : C6518c.m14522d(j11)) - c8418m2.f35707k.m18963d());
        return Unit.f28134a;
    }
}
