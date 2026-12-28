package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import p160fy.C4910a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4394l0 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21827a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function2 f21828b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6415t f21829c;

    public /* synthetic */ C4394l0(Function2 function2, C6415t c6415t, int i11) {
        this.f21827a = i11;
        this.f21828b = function2;
        this.f21829c = c6415t;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C4391k0 c4391k0;
        C4403o0 c4403o0;
        switch (this.f21827a) {
            case 0:
                if (continuation instanceof C4391k0) {
                    c4391k0 = (C4391k0) continuation;
                    int i11 = c4391k0.f21818s;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c4391k0.f21818s = i11 - Integer.MIN_VALUE;
                    } else {
                        c4391k0 = new C4391k0(this, continuation);
                    }
                } else {
                    c4391k0 = new C4391k0(this, continuation);
                }
                Object objInvoke = c4391k0.f21817f;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c4391k0.f21818s;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(objInvoke);
                    c4391k0.f21816e = this;
                    c4391k0.f21815L = obj;
                    c4391k0.f21818s = 1;
                    objInvoke = this.f21828b.invoke(obj, c4391k0);
                    if (objInvoke == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c4391k0.f21815L;
                    this = c4391k0.f21816e;
                    AbstractC11267qe.m20542b(objInvoke);
                }
                if (!((Boolean) objInvoke).booleanValue()) {
                    return Unit.f28134a;
                }
                this.f21829c.f28155a = obj;
                throw new C4910a(this);
            default:
                if (continuation instanceof C4403o0) {
                    c4403o0 = (C4403o0) continuation;
                    int i13 = c4403o0.f21866s;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c4403o0.f21866s = i13 - Integer.MIN_VALUE;
                    } else {
                        c4403o0 = new C4403o0(this, continuation);
                    }
                } else {
                    c4403o0 = new C4403o0(this, continuation);
                }
                Object objInvoke2 = c4403o0.f21865f;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c4403o0.f21866s;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(objInvoke2);
                    c4403o0.f21864e = this;
                    c4403o0.f21863L = obj;
                    c4403o0.f21866s = 1;
                    objInvoke2 = this.f21828b.invoke(obj, c4403o0);
                    if (objInvoke2 == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c4403o0.f21863L;
                    this = c4403o0.f21864e;
                    AbstractC11267qe.m20542b(objInvoke2);
                }
                if (!((Boolean) objInvoke2).booleanValue()) {
                    return Unit.f28134a;
                }
                this.f21829c.f28155a = obj;
                throw new C4910a(this);
        }
    }
}
