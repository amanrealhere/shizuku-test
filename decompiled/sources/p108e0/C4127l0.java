package p108e0;

import kotlin.Unit;
import my.C7414b;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4127l0 implements InterfaceC10641b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC10641b f21118a;

    /* JADX INFO: renamed from: b */
    public boolean f21119b;

    /* JADX INFO: renamed from: c */
    public boolean f21120c;

    /* JADX INFO: renamed from: d */
    public final C7414b f21121d = new C7414b();

    public C4127l0(InterfaceC10641b interfaceC10641b) {
        this.f21118a = interfaceC10641b;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: D */
    public final float mo115D(int i11) {
        return this.f21118a.mo115D(i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: E */
    public final float mo116E(float f11) {
        return this.f21118a.mo116E(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f21118a.mo117J();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: N */
    public final float mo118N(float f11) {
        return this.f21118a.mo118N(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: T */
    public final int mo119T(float f11) {
        return this.f21118a.mo119T(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: X */
    public final long mo120X(long j11) {
        return this.f21118a.mo120X(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: Z */
    public final float mo121Z(long j11) {
        return this.f21118a.mo121Z(j11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m11557a(AbstractC9529c abstractC9529c) {
        C4121j0 c4121j0;
        if (abstractC9529c instanceof C4121j0) {
            c4121j0 = (C4121j0) abstractC9529c;
            int i11 = c4121j0.f21092H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4121j0.f21092H = i11 - Integer.MIN_VALUE;
            } else {
                c4121j0 = new C4121j0(this, abstractC9529c);
            }
        } else {
            c4121j0 = new C4121j0(this, abstractC9529c);
        }
        Object obj = c4121j0.f21094f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4121j0.f21092H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c4121j0.f21093e = this;
            c4121j0.f21092H = 1;
            if (this.f21121d.mo14314a(c4121j0) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c4121j0.f21093e;
            AbstractC11267qe.m20542b(obj);
        }
        this.f21119b = false;
        this.f21120c = false;
        return Unit.f28134a;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f21118a.mo122b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m11558d(AbstractC9529c abstractC9529c) {
        C4124k0 c4124k0;
        if (abstractC9529c instanceof C4124k0) {
            c4124k0 = (C4124k0) abstractC9529c;
            int i11 = c4124k0.f21106H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4124k0.f21106H = i11 - Integer.MIN_VALUE;
            } else {
                c4124k0 = new C4124k0(this, abstractC9529c);
            }
        } else {
            c4124k0 = new C4124k0(this, abstractC9529c);
        }
        Object obj = c4124k0.f21108f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4124k0.f21106H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (!this.f21119b && !this.f21120c) {
                c4124k0.f21107e = this;
                c4124k0.f21106H = 1;
                if (this.f21121d.mo14314a(c4124k0) == enumC9174a) {
                    return enumC9174a;
                }
            }
            return Boolean.valueOf(this.f21119b);
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c4124k0.f21107e;
        AbstractC11267qe.m20542b(obj);
        this.f21121d.mo14315d(null);
        return Boolean.valueOf(this.f21119b);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: j */
    public final long mo123j(float f11) {
        return this.f21118a.mo123j(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: o */
    public final float mo124o(long j11) {
        return this.f21118a.mo124o(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: y */
    public final long mo125y(float f11) {
        return this.f21118a.mo125y(f11);
    }
}
