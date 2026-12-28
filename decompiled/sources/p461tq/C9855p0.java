package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4390k;
import p302m4.C7149a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: tq.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9855p0 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40412a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4390k f40413b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9847l0 f40414c;

    public /* synthetic */ C9855p0(InterfaceC4390k interfaceC4390k, C9847l0 c9847l0, int i11) {
        this.f40412a = i11;
        this.f40413b = interfaceC4390k;
        this.f40414c = c9847l0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C9853o0 c9853o0;
        C9869w0 c9869w0;
        switch (this.f40412a) {
            case 0:
                if (continuation instanceof C9853o0) {
                    c9853o0 = (C9853o0) continuation;
                    int i11 = c9853o0.f40405f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c9853o0.f40405f = i11 - Integer.MIN_VALUE;
                    } else {
                        c9853o0 = new C9853o0(this, continuation);
                    }
                } else {
                    c9853o0 = new C9853o0(this, continuation);
                }
                Object obj2 = c9853o0.f40404e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c9853o0.f40405f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj2);
                    Object objM15494c = ((C7149a) obj).m15494c(AbstractC9875z0.m19090i(this.f40414c.m19074e()));
                    c9853o0.f40405f = 1;
                    if (this.f40413b.mo2071h(objM15494c, c9853o0) == enumC9174a) {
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
                if (continuation instanceof C9869w0) {
                    c9869w0 = (C9869w0) continuation;
                    int i13 = c9869w0.f40477f;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c9869w0.f40477f = i13 - Integer.MIN_VALUE;
                    } else {
                        c9869w0 = new C9869w0(this, continuation);
                    }
                } else {
                    c9869w0 = new C9869w0(this, continuation);
                }
                Object obj3 = c9869w0.f40476e;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c9869w0.f40477f;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(obj3);
                    Object objM15494c2 = ((C7149a) obj).m15494c(AbstractC9875z0.m19090i(this.f40414c.m19074e()));
                    c9869w0.f40477f = 1;
                    if (this.f40413b.mo2071h(objM15494c2, c9869w0) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj3);
                }
                return Unit.f28134a;
        }
    }
}
