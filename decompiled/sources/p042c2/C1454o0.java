package p042c2;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.AbstractC0055s0;
import p003a2.C0040l;
import p003a2.InterfaceC0032h0;
import p023b0.C0960d;
import p081d2.C3790r;
import p492v0.C10629d;
import p494v2.C10640a;
import p494v2.C10646g;
import p578y9.AbstractC12396fa;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: c2.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1454o0 extends AbstractC0055s0 implements InterfaceC0032h0, InterfaceC1408a, InterfaceC1418c1 {

    /* JADX INFO: renamed from: M */
    public boolean f5846M;

    /* JADX INFO: renamed from: Q */
    public boolean f5847Q;

    /* JADX INFO: renamed from: V1 */
    public Function1 f5848V1;

    /* JADX INFO: renamed from: X */
    public boolean f5849X;

    /* JADX INFO: renamed from: Y */
    public C10640a f5850Y;

    /* JADX INFO: renamed from: f */
    public boolean f5852f;

    /* JADX INFO: renamed from: h2 */
    public boolean f5853h2;

    /* JADX INFO: renamed from: l2 */
    public boolean f5857l2;

    /* JADX INFO: renamed from: n2 */
    public Object f5859n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f5860o2;

    /* JADX INFO: renamed from: p2 */
    public final /* synthetic */ C1466s0 f5861p2;

    /* JADX INFO: renamed from: s */
    public int f5862s = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: H */
    public int f5844H = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: L */
    public EnumC1427f0 f5845L = EnumC1427f0.NotUsed;

    /* JADX INFO: renamed from: Z */
    public long f5851Z = 0;

    /* JADX INFO: renamed from: i2 */
    public final C1436i0 f5854i2 = new C1436i0(this, 1);

    /* JADX INFO: renamed from: j2 */
    public final C10629d f5855j2 = new C10629d(new C1454o0[16]);

    /* JADX INFO: renamed from: k2 */
    public boolean f5856k2 = true;

    /* JADX INFO: renamed from: m2 */
    public boolean f5858m2 = true;

    public C1454o0(C1466s0 c1466s0) {
        this.f5861p2 = c1466s0;
        this.f5859n2 = c1466s0.f5926r.f5882i2;
    }

    @Override // p003a2.AbstractC0055s0, p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: B */
    public final Object mo89B() {
        return this.f5859n2;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: H */
    public final void mo3066H() {
        C10629d c10629dM3187w;
        int i11;
        this.f5857l2 = true;
        C1436i0 c1436i0 = this.f5854i2;
        c1436i0.m3198h();
        C1466s0 c1466s0 = this.f5861p2;
        boolean z9 = c1466s0.f5916h;
        C1433h0 c1433h0 = c1466s0.f5909a;
        if (z9 && (i11 = (c10629dM3187w = c1433h0.m3187w()).f42457c) > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                C1466s0 c1466s1 = c1433h1.f5764q2;
                if (c1466s1.f5915g && c1433h1.m3182r() == EnumC1427f0.InMeasureBlock) {
                    C1454o0 c1454o0 = c1466s1.f5927s;
                    AbstractC6405j.m14275c(c1454o0);
                    C1454o0 c1454o1 = c1466s1.f5927s;
                    C10640a c10640a = c1454o1 != null ? c1454o1.f5850Y : null;
                    AbstractC6405j.m14275c(c10640a);
                    if (c1454o0.m3274k0(c10640a.f42514a)) {
                        C1433h0.m3143R(c1433h0, false, 7);
                    }
                }
                i12++;
            } while (i12 < i11);
        }
        C1468t c1468t = mo3070g().f5945B2;
        AbstractC6405j.m14275c(c1468t);
        if (c1466s0.f5917i || (!this.f5846M && !c1468t.f5949H && c1466s0.f5916h)) {
            c1466s0.f5916h = false;
            EnumC1421d0 enumC1421d0 = c1466s0.f5911c;
            c1466s0.f5911c = EnumC1421d0.LookaheadLayingOut;
            InterfaceC1464r1 interfaceC1464r1M3248a = AbstractC1442k0.m3248a(c1433h0);
            c1466s0.m3301g(false);
            C1470t1 snapshotObserver = ((C3790r) interfaceC1464r1M3248a).getSnapshotObserver();
            C1448m0 c1448m0 = new C1448m0(this, c1468t, c1466s0, 0);
            snapshotObserver.getClass();
            if (c1433h0.f5751c != null) {
                snapshotObserver.m3304a(c1433h0, snapshotObserver.f5942h, c1448m0);
            } else {
                snapshotObserver.m3304a(c1433h0, snapshotObserver.f5939e, c1448m0);
            }
            c1466s0.f5911c = enumC1421d0;
            if (c1466s0.f5923o && c1468t.f5949H) {
                requestLayout();
            }
            c1466s0.f5917i = false;
        }
        if (c1436i0.f5789d) {
            c1436i0.f5790e = true;
        }
        if (c1436i0.f5787b && c1436i0.m3195e()) {
            c1436i0.m3197g();
        }
        this.f5857l2 = false;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: I */
    public final boolean mo3067I() {
        return this.f5853h2;
    }

    @Override // p042c2.InterfaceC1418c1
    /* JADX INFO: renamed from: O */
    public final void mo3105O(boolean z9) {
        AbstractC1478w0 abstractC1478w0Mo3078z0;
        C1466s0 c1466s0 = this.f5861p2;
        AbstractC1478w0 abstractC1478w0Mo3078z1 = c1466s0.m3295a().mo3078z0();
        if (Boolean.valueOf(z9).equals(abstractC1478w0Mo3078z1 != null ? Boolean.valueOf(abstractC1478w0Mo3078z1.f5953f) : null) || (abstractC1478w0Mo3078z0 = c1466s0.m3295a().mo3078z0()) == null) {
            return;
        }
        abstractC1478w0Mo3078z0.f5953f = z9;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: P */
    public final void mo3068P() {
        C1433h0.m3143R(this.f5861p2.f5909a, false, 7);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: R */
    public final int mo90R(int i11) {
        m3271h0();
        AbstractC1478w0 abstractC1478w0Mo3078z0 = this.f5861p2.m3295a().mo3078z0();
        AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
        return abstractC1478w0Mo3078z0.mo90R(i11);
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: S */
    public final int mo107S(C0040l c0040l) {
        C1466s0 c1466s0 = this.f5861p2;
        C1433h0 c1433h0M3184t = c1466s0.f5909a.m3184t();
        EnumC1421d0 enumC1421d0 = c1433h0M3184t != null ? c1433h0M3184t.f5764q2.f5911c : null;
        EnumC1421d0 enumC1421d1 = EnumC1421d0.LookaheadMeasuring;
        C1436i0 c1436i0 = this.f5854i2;
        if (enumC1421d0 == enumC1421d1) {
            c1436i0.f5788c = true;
        } else {
            C1433h0 c1433h0M3184t2 = c1466s0.f5909a.m3184t();
            if ((c1433h0M3184t2 != null ? c1433h0M3184t2.f5764q2.f5911c : null) == EnumC1421d0.LookaheadLayingOut) {
                c1436i0.f5789d = true;
            }
        }
        this.f5846M = true;
        AbstractC1478w0 abstractC1478w0Mo3078z0 = c1466s0.m3295a().mo3078z0();
        AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
        int iMo107S = abstractC1478w0Mo3078z0.mo107S(c0040l);
        this.f5846M = false;
        return iMo107S;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: a */
    public final C1436i0 mo3069a() {
        return this.f5854i2;
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: a0 */
    public final void mo108a0(long j11, float f11, Function1 function1) {
        m3273j0(j11, function1);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: d */
    public final int mo91d(int i11) {
        m3271h0();
        AbstractC1478w0 abstractC1478w0Mo3078z0 = this.f5861p2.m3295a().mo3078z0();
        AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
        return abstractC1478w0Mo3078z0.mo91d(i11);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3268d0() {
        boolean z9 = this.f5853h2;
        this.f5853h2 = true;
        C1466s0 c1466s0 = this.f5861p2;
        if (!z9 && c1466s0.f5915g) {
            C1433h0.m3143R(c1466s0.f5909a, true, 6);
        }
        C10629d c10629dM3187w = c1466s0.f5909a.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h0 = (C1433h0) objArr[i12];
                C1454o0 c1454o0 = c1433h0.f5764q2.f5927s;
                if (c1454o0 == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                }
                if (c1454o0.f5844H != Integer.MAX_VALUE) {
                    c1454o0.m3268d0();
                    C1433h0.m3145U(c1433h0);
                }
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m3269f0() {
        if (this.f5853h2) {
            int i11 = 0;
            this.f5853h2 = false;
            C10629d c10629dM3187w = this.f5861p2.f5909a.m3187w();
            int i12 = c10629dM3187w.f42457c;
            if (i12 > 0) {
                Object[] objArr = c10629dM3187w.f42455a;
                do {
                    C1454o0 c1454o0 = ((C1433h0) objArr[i11]).f5764q2.f5927s;
                    AbstractC6405j.m14275c(c1454o0);
                    c1454o0.m3269f0();
                    i11++;
                } while (i11 < i12);
            }
        }
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: g */
    public final C1471u mo3070g() {
        return (C1471u) this.f5861p2.f5909a.f5763p2.f386c;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m3270g0() {
        C10629d c10629dM3187w;
        int i11;
        C1466s0 c1466s0 = this.f5861p2;
        if (c1466s0.f5925q <= 0 || (i11 = (c10629dM3187w = c1466s0.f5909a.m3187w()).f42457c) <= 0) {
            return;
        }
        Object[] objArr = c10629dM3187w.f42455a;
        int i12 = 0;
        do {
            C1433h0 c1433h0 = (C1433h0) objArr[i12];
            C1466s0 c1466s1 = c1433h0.f5764q2;
            if ((c1466s1.f5923o || c1466s1.f5924p) && !c1466s1.f5916h) {
                c1433h0.m3161Q(false);
            }
            C1454o0 c1454o0 = c1466s1.f5927s;
            if (c1454o0 != null) {
                c1454o0.m3270g0();
            }
            i12++;
        } while (i12 < i11);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m3271h0() {
        EnumC1427f0 enumC1427f0;
        C1466s0 c1466s0 = this.f5861p2;
        C1433h0.m3143R(c1466s0.f5909a, false, 7);
        C1433h0 c1433h0 = c1466s0.f5909a;
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        if (c1433h0M3184t == null || c1433h0.f5760m2 != EnumC1427f0.NotUsed) {
            return;
        }
        int i11 = AbstractC1445l0.f5833a[c1433h0M3184t.f5764q2.f5911c.ordinal()];
        if (i11 != 2) {
            enumC1427f0 = i11 != 3 ? c1433h0M3184t.f5760m2 : EnumC1427f0.InLayoutBlock;
        } else {
            enumC1427f0 = EnumC1427f0.InMeasureBlock;
        }
        c1433h0.f5760m2 = enumC1427f0;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: i */
    public final InterfaceC1408a mo3071i() {
        C1466s0 c1466s0;
        C1433h0 c1433h0M3184t = this.f5861p2.f5909a.m3184t();
        if (c1433h0M3184t == null || (c1466s0 = c1433h0M3184t.f5764q2) == null) {
            return null;
        }
        return c1466s0.f5927s;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m3272i0() {
        C1466s0 c1466s0;
        EnumC1421d0 enumC1421d0;
        this.f5860o2 = true;
        C1433h0 c1433h0M3184t = this.f5861p2.f5909a.m3184t();
        if (!this.f5853h2) {
            m3268d0();
            if (this.f5852f && c1433h0M3184t != null) {
                c1433h0M3184t.m3161Q(false);
            }
        }
        if (c1433h0M3184t == null) {
            this.f5844H = 0;
        } else if (!this.f5852f && ((enumC1421d0 = (c1466s0 = c1433h0M3184t.f5764q2).f5911c) == EnumC1421d0.LayingOut || enumC1421d0 == EnumC1421d0.LookaheadLayingOut)) {
            if (this.f5844H != Integer.MAX_VALUE) {
                AbstractC12687ve.m22203b("Place was called on a node which was placed already");
                throw null;
            }
            int i11 = c1466s0.f5918j;
            this.f5844H = i11;
            c1466s0.f5918j = i11 + 1;
        }
        mo3066H();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m3273j0(long j11, Function1 function1) {
        C1466s0 c1466s0 = this.f5861p2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        C1433h0 c1433h1 = c1466s0.f5909a;
        if (c1433h0.f5772x2) {
            AbstractC12687ve.m22202a("place is called on a deactivated node");
            throw null;
        }
        c1466s0.f5911c = EnumC1421d0.LookaheadLayingOut;
        this.f5847Q = true;
        this.f5860o2 = false;
        if (!C10646g.m19971a(j11, this.f5851Z)) {
            if (c1466s0.f5924p || c1466s0.f5923o) {
                c1466s0.f5916h = true;
            }
            m3270g0();
        }
        InterfaceC1464r1 interfaceC1464r1M3248a = AbstractC1442k0.m3248a(c1433h1);
        if (c1466s0.f5916h || !this.f5853h2) {
            c1466s0.m3300f(false);
            this.f5854i2.f5792g = false;
            C1470t1 snapshotObserver = ((C3790r) interfaceC1464r1M3248a).getSnapshotObserver();
            C1451n0 c1451n0 = new C1451n0(c1466s0, interfaceC1464r1M3248a, j11);
            snapshotObserver.getClass();
            if (c1433h1.f5751c != null) {
                snapshotObserver.m3304a(c1433h1, snapshotObserver.f5941g, c1451n0);
            } else {
                snapshotObserver.m3304a(c1433h1, snapshotObserver.f5940f, c1451n0);
            }
        } else {
            AbstractC1478w0 abstractC1478w0Mo3078z0 = c1466s0.m3295a().mo3078z0();
            AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
            abstractC1478w0Mo3078z0.m3316r0(C10646g.m19973c(j11, abstractC1478w0Mo3078z0.f108e));
            m3272i0();
        }
        this.f5851Z = j11;
        this.f5848V1 = function1;
        c1466s0.f5911c = EnumC1421d0.Idle;
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m3274k0(long j11) {
        C1466s0 c1466s0 = this.f5861p2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        C1433h0 c1433h1 = c1466s0.f5909a;
        if (c1433h0.f5772x2) {
            AbstractC12687ve.m22202a("measure is called on a deactivated node");
            throw null;
        }
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        c1433h1.f5762o2 = c1433h1.f5762o2 || (c1433h0M3184t != null && c1433h0M3184t.f5762o2);
        if (!c1433h1.f5764q2.f5915g) {
            C10640a c10640a = this.f5850Y;
            if (c10640a == null ? false : C10640a.m19959b(c10640a.f42514a, j11)) {
                InterfaceC1464r1 interfaceC1464r1 = c1433h1.f5742L;
                if (interfaceC1464r1 != null) {
                    ((C3790r) interfaceC1464r1).f20164B2.m3328f(c1433h1, true);
                }
                c1433h1.m3163V();
                return false;
            }
        }
        this.f5850Y = new C10640a(j11);
        m135c0(j11);
        this.f5854i2.f5791f = false;
        C10629d c10629dM3187w = c1433h1.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1454o0 c1454o0 = ((C1433h0) objArr[i12]).f5764q2.f5927s;
                AbstractC6405j.m14275c(c1454o0);
                c1454o0.f5854i2.f5788c = false;
                i12++;
            } while (i12 < i11);
        }
        long jM21909a = this.f5849X ? this.f106c : AbstractC12396fa.m21909a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f5849X = true;
        AbstractC1478w0 abstractC1478w0Mo3078z0 = c1466s0.m3295a().mo3078z0();
        if (!(abstractC1478w0Mo3078z0 != null)) {
            AbstractC12687ve.m22203b("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        c1466s0.f5911c = EnumC1421d0.LookaheadMeasuring;
        c1466s0.f5915g = false;
        C1470t1 snapshotObserver = ((C3790r) AbstractC1442k0.m3248a(c1433h1)).getSnapshotObserver();
        C1463r0 c1463r0 = new C1463r0(c1466s0, j11);
        snapshotObserver.getClass();
        if (c1433h1.f5751c != null) {
            snapshotObserver.m3304a(c1433h1, snapshotObserver.f5936b, c1463r0);
        } else {
            snapshotObserver.m3304a(c1433h1, snapshotObserver.f5937c, c1463r0);
        }
        c1466s0.f5916h = true;
        c1466s0.f5917i = true;
        if (AbstractC1426f.m3133r(c1433h1)) {
            c1466s0.f5913e = true;
            c1466s0.f5914f = true;
        } else {
            c1466s0.f5912d = true;
        }
        c1466s0.f5911c = EnumC1421d0.Idle;
        m134b0(AbstractC12396fa.m21909a(abstractC1478w0Mo3078z0.f104a, abstractC1478w0Mo3078z0.f105b));
        return (((int) (jM21909a >> 32)) == abstractC1478w0Mo3078z0.f104a && ((int) (SeslTokenColorPrimitives.basic_token_gray_white & jM21909a)) == abstractC1478w0Mo3078z0.f105b) ? false : true;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: r */
    public final void mo3072r(C0960d c0960d) {
        C10629d c10629dM3187w = this.f5861p2.f5909a.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1454o0 c1454o0 = ((C1433h0) objArr[i12]).f5764q2.f5927s;
                AbstractC6405j.m14275c(c1454o0);
                c0960d.invoke(c1454o0);
                i12++;
            } while (i12 < i11);
        }
    }

    @Override // p042c2.InterfaceC1408a
    public final void requestLayout() {
        this.f5861p2.f5909a.m3161Q(false);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: w */
    public final int mo92w(int i11) {
        m3271h0();
        AbstractC1478w0 abstractC1478w0Mo3078z0 = this.f5861p2.m3295a().mo3078z0();
        AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
        return abstractC1478w0Mo3078z0.mo92w(i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: x */
    public final int mo93x(int i11) {
        m3271h0();
        AbstractC1478w0 abstractC1478w0Mo3078z0 = this.f5861p2.m3295a().mo3078z0();
        AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
        return abstractC1478w0Mo3078z0.mo93x(i11);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: z */
    public final AbstractC0055s0 mo94z(long j11) {
        EnumC1427f0 enumC1427f0;
        C1466s0 c1466s0 = this.f5861p2;
        C1433h0 c1433h0M3184t = c1466s0.f5909a.m3184t();
        if ((c1433h0M3184t != null ? c1433h0M3184t.f5764q2.f5911c : null) == EnumC1421d0.LookaheadMeasuring) {
            c1466s0.f5910b = false;
        } else {
            C1433h0 c1433h0M3184t2 = c1466s0.f5909a.m3184t();
            if ((c1433h0M3184t2 != null ? c1433h0M3184t2.f5764q2.f5911c : null) == EnumC1421d0.LookaheadLayingOut) {
                c1466s0.f5910b = false;
            }
        }
        C1433h0 c1433h0 = c1466s0.f5909a;
        C1433h0 c1433h0M3184t3 = c1433h0.m3184t();
        if (c1433h0M3184t3 != null) {
            C1466s0 c1466s1 = c1433h0M3184t3.f5764q2;
            if (this.f5845L != EnumC1427f0.NotUsed && !c1433h0.f5762o2) {
                AbstractC12687ve.m22203b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            int i11 = AbstractC1445l0.f5833a[c1466s1.f5911c.ordinal()];
            if (i11 == 1 || i11 == 2) {
                enumC1427f0 = EnumC1427f0.InMeasureBlock;
            } else {
                if (i11 != 3 && i11 != 4) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + c1466s1.f5911c);
                }
                enumC1427f0 = EnumC1427f0.InLayoutBlock;
            }
            this.f5845L = enumC1427f0;
        } else {
            this.f5845L = EnumC1427f0.NotUsed;
        }
        C1433h0 c1433h1 = c1466s0.f5909a;
        if (c1433h1.f5760m2 == EnumC1427f0.NotUsed) {
            c1433h1.m3171f();
        }
        m3274k0(j11);
        return this;
    }
}
