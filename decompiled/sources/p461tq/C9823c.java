package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4390k;
import p302m4.C7149a;
import p302m4.C7154f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: tq.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9823c implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4390k f40295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7154f f40296c;

    public /* synthetic */ C9823c(InterfaceC4390k interfaceC4390k, C7154f c7154f, int i11) {
        this.f40294a = i11;
        this.f40295b = interfaceC4390k;
        this.f40296c = c7154f;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C9820b c9820b;
        C9832f c9832f;
        C9851n0 c9851n0;
        C9873y0 c9873y0;
        switch (this.f40294a) {
            case 0:
                if (continuation instanceof C9820b) {
                    c9820b = (C9820b) continuation;
                    int i11 = c9820b.f40286f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c9820b.f40286f = i11 - Integer.MIN_VALUE;
                    } else {
                        c9820b = new C9820b(this, continuation);
                    }
                } else {
                    c9820b = new C9820b(this, continuation);
                }
                Object obj2 = c9820b.f40285e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c9820b.f40286f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj2);
                    Object objM15494c = ((C7149a) obj).m15494c(this.f40296c);
                    c9820b.f40286f = 1;
                    if (this.f40295b.mo2071h(objM15494c, c9820b) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj2);
                }
                return Unit.f28134a;
            case 1:
                if (continuation instanceof C9832f) {
                    c9832f = (C9832f) continuation;
                    int i13 = c9832f.f40332f;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c9832f.f40332f = i13 - Integer.MIN_VALUE;
                    } else {
                        c9832f = new C9832f(this, continuation);
                    }
                } else {
                    c9832f = new C9832f(this, continuation);
                }
                Object obj3 = c9832f.f40331e;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c9832f.f40332f;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(obj3);
                    Object objM15494c2 = ((C7149a) obj).m15494c(this.f40296c);
                    c9832f.f40332f = 1;
                    if (this.f40295b.mo2071h(objM15494c2, c9832f) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj3);
                }
                return Unit.f28134a;
            case 2:
                if (continuation instanceof C9851n0) {
                    c9851n0 = (C9851n0) continuation;
                    int i15 = c9851n0.f40398f;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c9851n0.f40398f = i15 - Integer.MIN_VALUE;
                    } else {
                        c9851n0 = new C9851n0(this, continuation);
                    }
                } else {
                    c9851n0 = new C9851n0(this, continuation);
                }
                Object obj4 = c9851n0.f40397e;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = c9851n0.f40398f;
                if (i16 == 0) {
                    AbstractC11267qe.m20542b(obj4);
                    Object objM15494c3 = ((C7149a) obj).m15494c(this.f40296c);
                    c9851n0.f40398f = 1;
                    if (this.f40295b.mo2071h(objM15494c3, c9851n0) == enumC9174a3) {
                        return enumC9174a3;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj4);
                }
                return Unit.f28134a;
            default:
                if (continuation instanceof C9873y0) {
                    c9873y0 = (C9873y0) continuation;
                    int i17 = c9873y0.f40495f;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        c9873y0.f40495f = i17 - Integer.MIN_VALUE;
                    } else {
                        c9873y0 = new C9873y0(this, continuation);
                    }
                } else {
                    c9873y0 = new C9873y0(this, continuation);
                }
                Object obj5 = c9873y0.f40494e;
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i18 = c9873y0.f40495f;
                if (i18 == 0) {
                    AbstractC11267qe.m20542b(obj5);
                    Object objM15494c4 = ((C7149a) obj).m15494c(this.f40296c);
                    c9873y0.f40495f = 1;
                    if (this.f40295b.mo2071h(objM15494c4, c9873y0) == enumC9174a4) {
                        return enumC9174a4;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj5);
                }
                return Unit.f28134a;
        }
    }
}
