package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p233j4.C6054f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.d1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9828d1 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: e */
    public int f40310e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ long f40311f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ boolean f40312s;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C9828d1 c9828d1 = new C9828d1(3, (Continuation) obj3);
        c9828d1.f40311f = jLongValue;
        c9828d1.f40312s = zBooleanValue;
        return c9828d1.invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f40310e;
        int i12 = 1;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            long j11 = this.f40311f;
            boolean z9 = this.f40312s;
            C9872y c9872y = AbstractC9837g1.f40347a;
            C6054f c6054f = new C6054f(i12, null, 1);
            this.f40310e = 1;
            if (c9872y.m19081a(j11, z9, c6054f, this) == enumC9174a) {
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
