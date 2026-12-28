package p042c2;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0029g0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0052r;
import p494v2.C10646g;
import p494v2.EnumC10649j;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: c2.w0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1478w0 extends AbstractC1475v0 implements InterfaceC0032h0 {

    /* JADX INFO: renamed from: X */
    public final AbstractC1440j1 f5963X;

    /* JADX INFO: renamed from: Z */
    public LinkedHashMap f5965Z;

    /* JADX INFO: renamed from: h2 */
    public InterfaceC0037j0 f5966h2;

    /* JADX INFO: renamed from: Y */
    public long f5964Y = 0;

    /* JADX INFO: renamed from: V1 */
    public final C0029g0 f5962V1 = new C0029g0(this);

    /* JADX INFO: renamed from: i2 */
    public final LinkedHashMap f5967i2 = new LinkedHashMap();

    public AbstractC1478w0(AbstractC1440j1 abstractC1440j1) {
        this.f5963X = abstractC1440j1;
    }

    /* JADX INFO: renamed from: p0 */
    public static final void m3315p0(AbstractC1478w0 abstractC1478w0, InterfaceC0037j0 interfaceC0037j0) {
        Unit unit;
        LinkedHashMap linkedHashMap;
        if (interfaceC0037j0 != null) {
            abstractC1478w0.m134b0(AbstractC12396fa.m21909a(interfaceC0037j0.getWidth(), interfaceC0037j0.getHeight()));
            unit = Unit.f28134a;
        } else {
            unit = null;
        }
        if (unit == null) {
            abstractC1478w0.m134b0(0L);
        }
        if (!AbstractC6405j.m14274b(abstractC1478w0.f5966h2, interfaceC0037j0) && interfaceC0037j0 != null && ((((linkedHashMap = abstractC1478w0.f5965Z) != null && !linkedHashMap.isEmpty()) || !interfaceC0037j0.mo101a().isEmpty()) && !AbstractC6405j.m14274b(interfaceC0037j0.mo101a(), abstractC1478w0.f5965Z))) {
            C1454o0 c1454o0 = abstractC1478w0.f5963X.f5812X.f5764q2.f5927s;
            AbstractC6405j.m14275c(c1454o0);
            c1454o0.f5854i2.m3196f();
            LinkedHashMap linkedHashMap2 = abstractC1478w0.f5965Z;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                abstractC1478w0.f5965Z = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC0037j0.mo101a());
        }
        abstractC1478w0.f5966h2 = interfaceC0037j0;
    }

    @Override // p003a2.AbstractC0055s0, p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: B */
    public final Object mo89B() {
        return this.f5963X.mo89B();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f5963X.mo117J();
    }

    @Override // p042c2.AbstractC1475v0, p003a2.InterfaceC0042m
    /* JADX INFO: renamed from: M */
    public final boolean mo111M() {
        return true;
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: a0 */
    public final void mo108a0(long j11, float f11, Function1 function1) {
        m3316r0(j11);
        if (this.f5954s) {
            return;
        }
        mo3303q0();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f5963X.mo122b();
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: g0 */
    public final AbstractC1475v0 mo3231g0() {
        AbstractC1440j1 abstractC1440j1 = this.f5963X.f5813Y;
        if (abstractC1440j1 != null) {
            return abstractC1440j1.mo3078z0();
        }
        return null;
    }

    @Override // p003a2.InterfaceC0042m
    public final EnumC10649j getLayoutDirection() {
        return this.f5963X.f5812X.f5757j2;
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: h0 */
    public final InterfaceC0052r mo3232h0() {
        return this.f5962V1;
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: i0 */
    public final boolean mo3233i0() {
        return this.f5966h2 != null;
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: j0 */
    public final C1433h0 mo3234j0() {
        return this.f5963X.f5812X;
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: k0 */
    public final InterfaceC0037j0 mo3235k0() {
        InterfaceC0037j0 interfaceC0037j0 = this.f5966h2;
        if (interfaceC0037j0 != null) {
            return interfaceC0037j0;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: l0 */
    public final AbstractC1475v0 mo3236l0() {
        AbstractC1440j1 abstractC1440j1 = this.f5963X.f5814Z;
        if (abstractC1440j1 != null) {
            return abstractC1440j1.mo3078z0();
        }
        return null;
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: m0 */
    public final long mo3237m0() {
        return this.f5964Y;
    }

    @Override // p042c2.AbstractC1475v0
    /* JADX INFO: renamed from: o0 */
    public final void mo3238o0() {
        mo108a0(this.f5964Y, 0.0f, null);
    }

    /* JADX INFO: renamed from: q0 */
    public void mo3303q0() {
        mo3235k0().mo102b();
    }

    /* JADX INFO: renamed from: r0 */
    public final void m3316r0(long j11) {
        if (!C10646g.m19971a(this.f5964Y, j11)) {
            this.f5964Y = j11;
            AbstractC1440j1 abstractC1440j1 = this.f5963X;
            C1454o0 c1454o0 = abstractC1440j1.f5812X.f5764q2.f5927s;
            if (c1454o0 != null) {
                c1454o0.m3270g0();
            }
            AbstractC1475v0.m3313n0(abstractC1440j1);
        }
        if (this.f5949H) {
            return;
        }
        m3314f0(new C1476v1(mo3235k0(), this));
    }

    /* JADX INFO: renamed from: s0 */
    public final long m3317s0(AbstractC1478w0 abstractC1478w0, boolean z9) {
        long jM19973c = 0;
        while (!this.equals(abstractC1478w0)) {
            if (!this.f5953f || !z9) {
                jM19973c = C10646g.m19973c(jM19973c, this.f5964Y);
            }
            AbstractC1440j1 abstractC1440j1 = this.f5963X.f5814Z;
            AbstractC6405j.m14275c(abstractC1440j1);
            this = abstractC1440j1.mo3078z0();
            AbstractC6405j.m14275c(this);
        }
        return jM19973c;
    }
}
