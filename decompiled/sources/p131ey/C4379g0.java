package p131ey;

import androidx.fragment.app.C0436e0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p233j4.AbstractC6047c1;
import p233j4.C6048d;
import p233j4.C6050d1;
import p233j4.C6060h0;
import p233j4.C6073o;
import p233j4.C6082s0;
import p233j4.C6084t0;
import p302m4.C7149a;
import p461tq.C9835g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4379g0 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21799a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4390k f21800b;

    public /* synthetic */ C4379g0(InterfaceC4390k interfaceC4390k, int i11) {
        this.f21799a = i11;
        this.f21800b = interfaceC4390k;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public Object m11854a(InterfaceC4387j interfaceC4387j, Continuation continuation) throws Throwable {
        C4376f0 c4376f0;
        if (continuation instanceof C4376f0) {
            c4376f0 = (C4376f0) continuation;
            int i11 = c4376f0.f21793s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4376f0.f21793s = i11 - Integer.MIN_VALUE;
            } else {
                c4376f0 = new C4376f0(this, continuation);
            }
        } else {
            c4376f0 = new C4376f0(this, continuation);
        }
        Object obj = c4376f0.f21791e;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4376f0.f21793s;
        Object obj3 = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c4376f0.f21793s = 1;
            InterfaceC4390k interfaceC4390k = this.f21800b;
            if (interfaceC4390k instanceof C4416s1) {
                throw ((C4416s1) interfaceC4390k).f21908a;
            }
            Object objMo2086c = interfaceC4387j.mo2086c(interfaceC4390k, c4376f0);
            if (objMo2086c != obj2) {
                objMo2086c = obj3;
            }
            if (objMo2086c == obj2) {
                return obj2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return obj3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) throws Throwable {
        C6073o c6073o;
        C9835g c9835g;
        switch (this.f21799a) {
            case 0:
                return m11854a((InterfaceC4387j) obj, continuation);
            case 1:
                if (continuation instanceof C6073o) {
                    c6073o = (C6073o) continuation;
                    int i11 = c6073o.f27083f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c6073o.f27083f = i11 - Integer.MIN_VALUE;
                    } else {
                        c6073o = new C6073o(this, continuation);
                    }
                } else {
                    c6073o = new C6073o(this, continuation);
                }
                Object obj2 = c6073o.f27082e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c6073o.f27083f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj2);
                    AbstractC6047c1 abstractC6047c1 = (AbstractC6047c1) obj;
                    if (abstractC6047c1 instanceof C6084t0) {
                        throw ((C6084t0) abstractC6047c1).f27127b;
                    }
                    if (!(abstractC6047c1 instanceof C6048d)) {
                        if ((abstractC6047c1 instanceof C6060h0) || (abstractC6047c1 instanceof C6050d1) || (abstractC6047c1 instanceof C6082s0)) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new C0436e0(7);
                    }
                    Object obj3 = ((C6048d) abstractC6047c1).f27004b;
                    c6073o.f27083f = 1;
                    if (this.f21800b.mo2071h(obj3, c6073o) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj2);
                }
                return Unit.f28134a;
            default:
                if (continuation instanceof C9835g) {
                    c9835g = (C9835g) continuation;
                    int i13 = c9835g.f40341f;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c9835g.f40341f = i13 - Integer.MIN_VALUE;
                    } else {
                        c9835g = new C9835g(this, continuation);
                    }
                } else {
                    c9835g = new C9835g(this, continuation);
                }
                Object obj4 = c9835g.f40340e;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c9835g.f40341f;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(obj4);
                    c9835g.f40341f = 1;
                    if (this.f21800b.mo2071h((C7149a) obj, c9835g) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj4);
                }
                return Unit.f28134a;
        }
    }
}
