package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4151u0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21193e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21194f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f21195s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4151u0(long j11, int i11, Continuation continuation) {
        super(2, continuation);
        this.f21193e = i11;
        this.f21195s = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f21193e) {
            case 0:
                C4151u0 c4151u0 = new C4151u0(this.f21195s, 0, continuation);
                c4151u0.f21194f = obj;
                return c4151u0;
            default:
                C4151u0 c4151u1 = new C4151u0(this.f21195s, 1, continuation);
                c4151u1.f21194f = obj;
                return c4151u1;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C4098b1 c4098b1 = (C4098b1) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f21193e) {
            case 0:
                C4151u0 c4151u0 = (C4151u0) create(c4098b1, continuation);
                Unit unit = Unit.f28134a;
                c4151u0.invokeSuspend(unit);
                return unit;
            default:
                C4151u0 c4151u1 = (C4151u0) create(c4098b1, continuation);
                Unit unit2 = Unit.f28134a;
                c4151u1.invokeSuspend(unit2);
                return unit2;
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f21193e;
        Unit unit = Unit.f28134a;
        long j11 = this.f21195s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C4104d1 c4104d1 = ((C4098b1) this.f21194f).f21013a;
                C4104d1.m11545a(c4104d1, c4104d1.f21032h, j11, 1);
                break;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C4104d1 c4104d2 = ((C4098b1) this.f21194f).f21013a;
                C4104d1.m11545a(c4104d2, c4104d2.f21032h, j11, 1);
                break;
        }
        return unit;
    }
}
