package p081d2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p106dy.AbstractC4065n;
import p106dy.InterfaceC4077z;
import p131ey.C4399n;
import p131ey.InterfaceC4390k;
import p134f0.C4457d;
import p134f0.C4458e;
import p134f0.C4463j;
import p134f0.C4464k;
import p134f0.C4465l;
import p134f0.InterfaceC4461h;
import p160fy.AbstractC4913c;
import p233j4.C6060h0;
import p233j4.C6093y;
import p450t0.C9691x0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: d2.m2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3773m2 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20119b;

    public /* synthetic */ C3773m2(int i11, Object obj) {
        this.f20118a = i11;
        this.f20119b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C4399n c4399n;
        Object objM13869f;
        switch (this.f20118a) {
            case 0:
                ((C3772m1) this.f20119b).f20117a.m18964g(((Number) obj).floatValue());
                return Unit.f28134a;
            case 1:
                if (continuation instanceof C4399n) {
                    c4399n = (C4399n) continuation;
                    int i11 = c4399n.f21848s;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c4399n.f21848s = i11 - Integer.MIN_VALUE;
                    } else {
                        c4399n = new C4399n(this, continuation);
                    }
                } else {
                    c4399n = new C4399n(this, continuation);
                }
                Object obj2 = c4399n.f21846e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c4399n.f21848s;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj2);
                    Object obj3 = (InterfaceC4077z) this.f20119b;
                    if (obj == null) {
                        obj = AbstractC4913c.f23364b;
                    }
                    c4399n.f21848s = 1;
                    if (((AbstractC4065n) obj3).f20954d.mo11474k(obj, c4399n) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj2);
                }
                return Unit.f28134a;
            case 2:
                C6093y c6093y = (C6093y) this.f20119b;
                return ((c6093y.f27167h.m11663T() instanceof C6060h0) || (objM13869f = C6093y.m13869f(c6093y, true, continuation)) != EnumC9174a.COROUTINE_SUSPENDED) ? Unit.f28134a : objM13869f;
            default:
                InterfaceC4461h interfaceC4461h = (InterfaceC4461h) obj;
                C9691x0 c9691x0 = (C9691x0) this.f20119b;
                if (interfaceC4461h instanceof C4464k ? true : interfaceC4461h instanceof C4457d) {
                    c9691x0.m18966g(c9691x0.m18965d() + 1);
                } else {
                    if (interfaceC4461h instanceof C4465l ? true : interfaceC4461h instanceof C4458e ? true : interfaceC4461h instanceof C4463j) {
                        c9691x0.m18966g(c9691x0.m18965d() - 1);
                    }
                }
                return Unit.f28134a;
        }
    }
}
