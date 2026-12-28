package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p233j4.AbstractC6047c1;
import p233j4.C6060h0;
import p450t0.EnumC9644h1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4398m1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21844e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21845f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4398m1(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f21844e = i12;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21844e) {
            case 0:
                C4398m1 c4398m1 = new C4398m1(2, continuation, 0);
                c4398m1.f21845f = obj;
                return c4398m1;
            case 1:
                C4398m1 c4398m2 = new C4398m1(2, continuation, 1);
                c4398m2.f21845f = obj;
                return c4398m2;
            default:
                C4398m1 c4398m3 = new C4398m1(2, continuation, 2);
                c4398m3.f21845f = obj;
                return c4398m3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21844e) {
            case 0:
                return ((C4398m1) create((EnumC4380g1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C4398m1) create((AbstractC6047c1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C4398m1) create((EnumC9644h1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f21844e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return Boolean.valueOf(((EnumC4380g1) this.f21845f) != EnumC4380g1.START);
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return Boolean.valueOf(!(((AbstractC6047c1) this.f21845f) instanceof C6060h0));
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return Boolean.valueOf(((EnumC9644h1) this.f21845f) == EnumC9644h1.ShutDown);
        }
    }
}
