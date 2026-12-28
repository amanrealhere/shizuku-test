package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p517w1.C10916u;
import p517w1.EnumC10903h;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9533g;

/* JADX INFO: renamed from: e0.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4125k1 extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: f */
    public int f21110f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f21111s;

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C4125k1 c4125k1 = new C4125k1(2, continuation);
        c4125k1.f21111s = obj;
        return c4125k1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4125k1) create((C10916u) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f21110f;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        C10916u c10916u = (C10916u) this.f21111s;
        this.f21110f = 1;
        Object objM11563d = AbstractC4134n1.m11563d(c10916u, EnumC10903h.Main, this);
        return objM11563d == enumC9174a ? enumC9174a : objM11563d;
    }
}
