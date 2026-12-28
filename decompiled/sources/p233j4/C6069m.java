package p233j4;

import aq.C0726b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.C0919r;
import p081d2.C3773m2;
import p115e8.C4208e;
import p131ey.AbstractC4374e1;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j4.m */
/* JADX INFO: loaded from: classes.dex */
public final class C6069m extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27068e;

    /* JADX INFO: renamed from: f */
    public int f27069f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6093y f27070s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6069m(C6093y c6093y, Continuation continuation, int i11) {
        super(2, continuation);
        this.f27068e = i11;
        this.f27070s = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f27068e) {
            case 0:
                return new C6069m(this.f27070s, continuation, 0);
            case 1:
                return new C6069m(this.f27070s, continuation, 1);
            default:
                return new C6069m(this.f27070s, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27068e) {
            case 0:
                return ((C6069m) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C6069m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C6069m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f27068e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f27069f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f27069f = 1;
                    if (C6093y.m13867d(this.f27070s, this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f27069f;
                Unit unit = Unit.f28134a;
                C6093y c6093y = this.f27070s;
                if (i12 != 0) {
                    if (i12 == 1) {
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C0726b0 c0726b0 = c6093y.f27168i;
                this.f27069f = 1;
                Object objM2433u = ((C0919r) c0726b0.f3520c).m2433u(this);
                if (objM2433u != enumC9174a2) {
                    objM2433u = unit;
                }
                if (objM2433u == enumC9174a2) {
                    return enumC9174a2;
                }
                InterfaceC4387j interfaceC4387jM11840g = AbstractC4374e1.m11840g(c6093y.m13871h().mo13855e(), -1);
                C3773m2 c3773m2 = new C3773m2(2, c6093y);
                this.f27069f = 2;
                if (interfaceC4387jM11840g.mo2086c(c3773m2, this) == enumC9174a2) {
                    return enumC9174a2;
                }
                return unit;
            default:
                C6093y c6093y2 = this.f27070s;
                C4208e c4208e = c6093y2.f27167h;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f27069f;
                try {
                    if (i13 != 0) {
                        if (i13 == 1) {
                            AbstractC11267qe.m20542b(obj);
                        } else {
                            if (i13 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC11267qe.m20542b(obj);
                        }
                        return (AbstractC6047c1) obj;
                    }
                    AbstractC11267qe.m20542b(obj);
                    if (c4208e.m11663T() instanceof C6060h0) {
                        return c4208e.m11663T();
                    }
                    this.f27069f = 1;
                    if (C6093y.m13868e(c6093y2, this) == enumC9174a3) {
                        return enumC9174a3;
                    }
                    this.f27069f = 2;
                    obj = C6093y.m13869f(c6093y2, false, this);
                    if (obj == enumC9174a3) {
                        return enumC9174a3;
                    }
                    return (AbstractC6047c1) obj;
                } catch (Throwable th2) {
                    return new C6084t0(th2, -1);
                }
        }
    }
}
