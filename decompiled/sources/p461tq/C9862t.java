package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4390k;
import p302m4.C7149a;
import p522w9.AbstractC11079gf;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;

/* JADX INFO: renamed from: tq.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C9862t implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4390k f40444b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f40445c;

    public /* synthetic */ C9862t(InterfaceC4390k interfaceC4390k, String str, int i11) {
        this.f40443a = i11;
        this.f40444b = interfaceC4390k;
        this.f40445c = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C9860s c9860s;
        C9818a0 c9818a0;
        int i11 = this.f40443a;
        Unit unit = Unit.f28134a;
        String str = this.f40445c;
        InterfaceC4390k interfaceC4390k = this.f40444b;
        switch (i11) {
            case 0:
                if (continuation instanceof C9860s) {
                    c9860s = (C9860s) continuation;
                    int i12 = c9860s.f40435f;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c9860s.f40435f = i12 - Integer.MIN_VALUE;
                    } else {
                        c9860s = new C9860s(this, continuation);
                    }
                } else {
                    c9860s = new C9860s(this, continuation);
                }
                Object obj2 = c9860s.f40434e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = c9860s.f40435f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj2);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj2);
                C9868w c9868w = C9868w.f40473a;
                Object objM15494c = ((C7149a) obj).m15494c(AbstractC11079gf.m20393b("tlog_disproved_bindings_" + AbstractC9875z0.m19102u(AbstractC12165o.m21670Y(str, '/'))));
                c9860s.f40435f = 1;
                return interfaceC4390k.mo2071h(objM15494c, c9860s) == enumC9174a ? enumC9174a : unit;
            default:
                if (continuation instanceof C9818a0) {
                    c9818a0 = (C9818a0) continuation;
                    int i14 = c9818a0.f40280f;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c9818a0.f40280f = i14 - Integer.MIN_VALUE;
                    } else {
                        c9818a0 = new C9818a0(this, continuation);
                    }
                } else {
                    c9818a0 = new C9818a0(this, continuation);
                }
                Object obj3 = c9818a0.f40279e;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = c9818a0.f40280f;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj3);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj3);
                C9833f0 c9833f0 = C9833f0.f40334a;
                Object objM15494c2 = ((C7149a) obj).m15494c(C9833f0.m19053e(str));
                c9818a0.f40280f = 1;
                return interfaceC4390k.mo2071h(objM15494c2, c9818a0) == enumC9174a2 ? enumC9174a2 : unit;
        }
    }
}
