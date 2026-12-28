package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p160fy.AbstractC4913c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ey.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4378g implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21796a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4390k f21797b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6415t f21798c;

    public C4378g(C4381h c4381h, C6415t c6415t, InterfaceC4390k interfaceC4390k) {
        this.f21798c = c6415t;
        this.f21797b = interfaceC4390k;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C4375f c4375f;
        C4419u c4419u;
        switch (this.f21796a) {
            case 0:
                if (continuation instanceof C4375f) {
                    c4375f = (C4375f) continuation;
                    int i11 = c4375f.f21790s;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c4375f.f21790s = i11 - Integer.MIN_VALUE;
                    } else {
                        c4375f = new C4375f(this, continuation);
                    }
                } else {
                    c4375f = new C4375f(this, continuation);
                }
                Object obj2 = c4375f.f21788e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c4375f.f21790s;
                Unit unit = Unit.f28134a;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj2);
                    C6415t c6415t = this.f21798c;
                    Object obj3 = c6415t.f28155a;
                    if (obj3 == AbstractC4913c.f23364b || !AbstractC6405j.m14274b(obj3, obj)) {
                        c6415t.f28155a = obj;
                        c4375f.f21790s = 1;
                        if (this.f21797b.mo2071h(obj, c4375f) == enumC9174a) {
                            return enumC9174a;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj2);
                }
                return unit;
            default:
                if (continuation instanceof C4419u) {
                    c4419u = (C4419u) continuation;
                    int i13 = c4419u.f21918H;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c4419u.f21918H = i13 - Integer.MIN_VALUE;
                    } else {
                        c4419u = new C4419u(this, continuation);
                    }
                } else {
                    c4419u = new C4419u(this, continuation);
                }
                Object obj4 = c4419u.f21920f;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c4419u.f21918H;
                try {
                    if (i14 == 0) {
                        AbstractC11267qe.m20542b(obj4);
                        InterfaceC4390k interfaceC4390k = this.f21797b;
                        c4419u.f21919e = this;
                        c4419u.f21918H = 1;
                        Object objMo2071h = interfaceC4390k.mo2071h(obj, c4419u);
                        this = objMo2071h;
                        if (objMo2071h == enumC9174a2) {
                            return enumC9174a2;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C4378g c4378g = c4419u.f21919e;
                        AbstractC11267qe.m20542b(obj4);
                        this = c4378g;
                    }
                    return Unit.f28134a;
                } catch (Throwable th2) {
                    this.f21798c.f28155a = th2;
                    throw th2;
                }
        }
    }

    public C4378g(InterfaceC4390k interfaceC4390k, C6415t c6415t) {
        this.f21797b = interfaceC4390k;
        this.f21798c = c6415t;
    }
}
