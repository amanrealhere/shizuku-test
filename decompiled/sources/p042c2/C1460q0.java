package p042c2;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.C0040l;
import p003a2.C0069z0;
import p003a2.InterfaceC0032h0;
import p008a7.C0138j0;
import p023b0.C0960d;
import p040c0.C1275f;
import p081d2.C3790r;
import p492v0.C10626a;
import p492v0.C10629d;
import p494v2.C10640a;
import p494v2.C10646g;
import p494v2.C10648i;
import p578y9.AbstractC12396fa;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: c2.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1460q0 extends AbstractC0055s0 implements InterfaceC0032h0, InterfaceC1408a, InterfaceC1418c1 {

    /* JADX INFO: renamed from: L */
    public boolean f5873L;

    /* JADX INFO: renamed from: M */
    public boolean f5874M;

    /* JADX INFO: renamed from: V1 */
    public float f5876V1;

    /* JADX INFO: renamed from: X */
    public boolean f5877X;

    /* JADX INFO: renamed from: Z */
    public Function1 f5879Z;

    /* JADX INFO: renamed from: f */
    public boolean f5880f;

    /* JADX INFO: renamed from: i2 */
    public Object f5882i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f5883j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f5884k2;

    /* JADX INFO: renamed from: o2 */
    public boolean f5888o2;

    /* JADX INFO: renamed from: q2 */
    public float f5890q2;

    /* JADX INFO: renamed from: r2 */
    public boolean f5891r2;

    /* JADX INFO: renamed from: s2 */
    public Function1 f5893s2;

    /* JADX INFO: renamed from: u2 */
    public float f5895u2;

    /* JADX INFO: renamed from: v2 */
    public final C1275f f5896v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f5897w2;

    /* JADX INFO: renamed from: x2 */
    public final /* synthetic */ C1466s0 f5898x2;

    /* JADX INFO: renamed from: s */
    public int f5892s = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: H */
    public int f5872H = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: Q */
    public EnumC1427f0 f5875Q = EnumC1427f0.NotUsed;

    /* JADX INFO: renamed from: Y */
    public long f5878Y = 0;

    /* JADX INFO: renamed from: h2 */
    public boolean f5881h2 = true;

    /* JADX INFO: renamed from: l2 */
    public final C1436i0 f5885l2 = new C1436i0(this, 0);

    /* JADX INFO: renamed from: m2 */
    public final C10629d f5886m2 = new C10629d(new C1460q0[16]);

    /* JADX INFO: renamed from: n2 */
    public boolean f5887n2 = true;

    /* JADX INFO: renamed from: p2 */
    public final C0069z0 f5889p2 = new C0069z0(5, this);

    /* JADX INFO: renamed from: t2 */
    public long f5894t2 = 0;

    public C1460q0(C1466s0 c1466s0) {
        this.f5898x2 = c1466s0;
        this.f5896v2 = new C1275f(2, c1466s0, this);
    }

    @Override // p003a2.AbstractC0055s0, p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: B */
    public final Object mo89B() {
        return this.f5882i2;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: H */
    public final void mo3066H() {
        C10629d c10629dM3187w;
        int i11;
        this.f5888o2 = true;
        C1436i0 c1436i0 = this.f5885l2;
        c1436i0.m3198h();
        C1466s0 c1466s0 = this.f5898x2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        if (c1466s0.f5913e && (i11 = (c10629dM3187w = c1433h0.m3187w()).f42457c) > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                C1466s0 c1466s1 = c1433h1.f5764q2;
                if (c1466s1.f5912d && c1466s1.f5926r.f5875Q == EnumC1427f0.InMeasureBlock && C1433h0.m3142M(c1433h1)) {
                    C1433h0.m3144T(c1433h0, false, 7);
                }
                i12++;
            } while (i12 < i11);
        }
        if (c1466s0.f5914f || (!this.f5877X && !mo3070g().f5949H && c1466s0.f5913e)) {
            c1466s0.f5913e = false;
            EnumC1421d0 enumC1421d0 = c1466s0.f5911c;
            c1466s0.f5911c = EnumC1421d0.LayingOut;
            c1466s0.m3299e(false);
            C1470t1 snapshotObserver = ((C3790r) AbstractC1442k0.m3248a(c1433h0)).getSnapshotObserver();
            snapshotObserver.m3304a(c1433h0, snapshotObserver.f5939e, this.f5889p2);
            c1466s0.f5911c = enumC1421d0;
            if (mo3070g().f5949H && c1466s0.f5920l) {
                requestLayout();
            }
            c1466s0.f5914f = false;
        }
        if (c1436i0.f5789d) {
            c1436i0.f5790e = true;
        }
        if (c1436i0.f5787b && c1436i0.m3195e()) {
            c1436i0.m3197g();
        }
        this.f5888o2 = false;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: I */
    public final boolean mo3067I() {
        return this.f5883j2;
    }

    @Override // p042c2.InterfaceC1418c1
    /* JADX INFO: renamed from: O */
    public final void mo3105O(boolean z9) {
        C1466s0 c1466s0 = this.f5898x2;
        boolean z11 = c1466s0.m3295a().f5953f;
        if (z9 != z11) {
            c1466s0.m3295a().f5953f = z11;
            this.f5897w2 = true;
        }
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: P */
    public final void mo3068P() {
        C1433h0.m3144T(this.f5898x2.f5909a, false, 7);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: R */
    public final int mo90R(int i11) {
        m3279i0();
        return this.f5898x2.m3295a().mo90R(i11);
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: S */
    public final int mo107S(C0040l c0040l) {
        C1466s0 c1466s0 = this.f5898x2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        EnumC1421d0 enumC1421d0 = c1433h0M3184t != null ? c1433h0M3184t.f5764q2.f5911c : null;
        EnumC1421d0 enumC1421d1 = EnumC1421d0.Measuring;
        C1436i0 c1436i0 = this.f5885l2;
        if (enumC1421d0 == enumC1421d1) {
            c1436i0.f5788c = true;
        } else {
            C1433h0 c1433h0M3184t2 = c1433h0.m3184t();
            if ((c1433h0M3184t2 != null ? c1433h0M3184t2.f5764q2.f5911c : null) == EnumC1421d0.LayingOut) {
                c1436i0.f5789d = true;
            }
        }
        this.f5877X = true;
        int iMo107S = c1466s0.m3295a().mo107S(c0040l);
        this.f5877X = false;
        return iMo107S;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: a */
    public final C1436i0 mo3069a() {
        return this.f5885l2;
    }

    @Override // p003a2.AbstractC0055s0
    /* JADX INFO: renamed from: a0 */
    public final void mo108a0(long j11, float f11, Function1 function1) {
        AbstractC0053r0 placementScope;
        C1466s0 c1466s0 = this.f5898x2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        this.f5884k2 = true;
        if (!C10646g.m19971a(j11, this.f5878Y) || this.f5897w2) {
            if (c1466s0.f5921m || c1466s0.f5920l || this.f5897w2) {
                c1466s0.f5913e = true;
                this.f5897w2 = false;
            }
            m3278h0();
        }
        if (AbstractC1426f.m3133r(c1433h0)) {
            AbstractC1440j1 abstractC1440j1 = c1466s0.m3295a().f5814Z;
            if (abstractC1440j1 == null || (placementScope = abstractC1440j1.f5950L) == null) {
                placementScope = ((C3790r) AbstractC1442k0.m3248a(c1433h0)).getPlacementScope();
            }
            C1454o0 c1454o0 = c1466s0.f5927s;
            AbstractC6405j.m14275c(c1454o0);
            C1433h0 c1433h0M3184t = c1433h0.m3184t();
            if (c1433h0M3184t != null) {
                c1433h0M3184t.f5764q2.f5918j = 0;
            }
            c1454o0.f5844H = EnumC1814f0.EDITION_MAX_VALUE;
            AbstractC0053r0.m127d(placementScope, c1454o0, (int) (j11 >> 32), (int) (SeslTokenColorPrimitives.basic_token_gray_white & j11));
        }
        C1454o0 c1454o1 = c1466s0.f5927s;
        if (c1454o1 == null || c1454o1.f5847Q) {
            m3281k0(j11, f11, function1);
        } else {
            AbstractC12687ve.m22203b("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: d */
    public final int mo91d(int i11) {
        m3279i0();
        return this.f5898x2.m3295a().mo91d(i11);
    }

    /* JADX INFO: renamed from: d0 */
    public final List m3275d0() {
        C1433h0 c1433h0 = this.f5898x2.f5909a;
        c1433h0.m3168a0();
        boolean z9 = this.f5887n2;
        C10629d c10629d = this.f5886m2;
        if (!z9) {
            return c10629d.m19934g();
        }
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if (c10629d.f42457c <= i12) {
                    c10629d.m19930b(c1433h1.f5764q2.f5926r);
                } else {
                    C1460q0 c1460q0 = c1433h1.f5764q2.f5926r;
                    Object[] objArr2 = c10629d.f42455a;
                    Object obj = objArr2[i12];
                    objArr2[i12] = c1460q0;
                }
                i12++;
            } while (i12 < i11);
        }
        c10629d.m19943p(((C10626a) c1433h0.m3179o()).f42449a.f42457c, c10629d.f42457c);
        this.f5887n2 = false;
        return c10629d.m19934g();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m3276f0() {
        boolean z9 = this.f5883j2;
        this.f5883j2 = true;
        C1433h0 c1433h0 = this.f5898x2.f5909a;
        if (!z9) {
            C1466s0 c1466s0 = c1433h0.f5764q2;
            if (c1466s0.f5912d) {
                C1433h0.m3144T(c1433h0, true, 6);
            } else if (c1466s0.f5915g) {
                C1433h0.m3143R(c1433h0, true, 6);
            }
        }
        C0138j0 c0138j0 = c1433h0.f5763p2;
        AbstractC1440j1 abstractC1440j1 = ((C1471u) c0138j0.f386c).f5813Y;
        for (AbstractC1440j1 abstractC1440j2 = (AbstractC1440j1) c0138j0.f387d; !AbstractC6405j.m14274b(abstractC1440j2, abstractC1440j1) && abstractC1440j2 != null; abstractC1440j2 = abstractC1440j2.f5813Y) {
            if (abstractC1440j2.f5828u2) {
                abstractC1440j2.m3216H0();
            }
        }
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if (c1433h1.m3185u() != Integer.MAX_VALUE) {
                    c1433h1.f5764q2.f5926r.m3276f0();
                    C1433h0.m3145U(c1433h1);
                }
                i12++;
            } while (i12 < i11);
        }
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: g */
    public final C1471u mo3070g() {
        return (C1471u) this.f5898x2.f5909a.f5763p2.f386c;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m3277g0() {
        C1433h0 c1433h0 = this.f5898x2.f5909a;
        if (this.f5883j2) {
            int i11 = 0;
            this.f5883j2 = false;
            C0138j0 c0138j0 = c1433h0.f5763p2;
            AbstractC1440j1 abstractC1440j1 = ((C1471u) c0138j0.f386c).f5813Y;
            for (AbstractC1440j1 abstractC1440j2 = (AbstractC1440j1) c0138j0.f387d; !AbstractC6405j.m14274b(abstractC1440j2, abstractC1440j1) && abstractC1440j2 != null; abstractC1440j2 = abstractC1440j2.f5813Y) {
                if (abstractC1440j2.f5829v2 != null) {
                    abstractC1440j2.m3228U0(null, false);
                    abstractC1440j2.f5812X.m3162S(false);
                }
            }
            C10629d c10629dM3187w = c1433h0.m3187w();
            int i12 = c10629dM3187w.f42457c;
            if (i12 > 0) {
                Object[] objArr = c10629dM3187w.f42455a;
                do {
                    ((C1433h0) objArr[i11]).f5764q2.f5926r.m3277g0();
                    i11++;
                } while (i11 < i12);
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m3278h0() {
        C10629d c10629dM3187w;
        int i11;
        C1466s0 c1466s0 = this.f5898x2;
        if (c1466s0.f5922n <= 0 || (i11 = (c10629dM3187w = c1466s0.f5909a.m3187w()).f42457c) <= 0) {
            return;
        }
        Object[] objArr = c10629dM3187w.f42455a;
        int i12 = 0;
        do {
            C1433h0 c1433h0 = (C1433h0) objArr[i12];
            C1466s0 c1466s1 = c1433h0.f5764q2;
            if ((c1466s1.f5920l || c1466s1.f5921m) && !c1466s1.f5913e) {
                c1433h0.m3162S(false);
            }
            c1466s1.f5926r.m3278h0();
            i12++;
        } while (i12 < i11);
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: i */
    public final InterfaceC1408a mo3071i() {
        C1466s0 c1466s0;
        C1433h0 c1433h0M3184t = this.f5898x2.f5909a.m3184t();
        if (c1433h0M3184t == null || (c1466s0 = c1433h0M3184t.f5764q2) == null) {
            return null;
        }
        return c1466s0.f5926r;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m3279i0() {
        EnumC1427f0 enumC1427f0;
        C1433h0 c1433h0 = this.f5898x2.f5909a;
        C1433h0.m3144T(c1433h0, false, 7);
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        if (c1433h0M3184t == null || c1433h0.f5760m2 != EnumC1427f0.NotUsed) {
            return;
        }
        int i11 = AbstractC1457p0.f5864a[c1433h0M3184t.f5764q2.f5911c.ordinal()];
        if (i11 != 1) {
            enumC1427f0 = i11 != 2 ? c1433h0M3184t.f5760m2 : EnumC1427f0.InLayoutBlock;
        } else {
            enumC1427f0 = EnumC1427f0.InMeasureBlock;
        }
        c1433h0.f5760m2 = enumC1427f0;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m3280j0() {
        this.f5891r2 = true;
        C1433h0 c1433h0 = this.f5898x2.f5909a;
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        float f11 = mo3070g().f5823p2;
        C0138j0 c0138j0 = c1433h0.f5763p2;
        AbstractC1440j1 abstractC1440j1 = (AbstractC1440j1) c0138j0.f387d;
        C1471u c1471u = (C1471u) c0138j0.f386c;
        while (abstractC1440j1 != c1471u) {
            AbstractC6405j.m14276d(abstractC1440j1, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C1409a0 c1409a0 = (C1409a0) abstractC1440j1;
            f11 += c1409a0.f5823p2;
            abstractC1440j1 = c1409a0.f5813Y;
        }
        if (f11 != this.f5890q2) {
            this.f5890q2 = f11;
            if (c1433h0M3184t != null) {
                c1433h0M3184t.m3156K();
            }
            if (c1433h0M3184t != null) {
                c1433h0M3184t.m3190z();
            }
        }
        if (!this.f5883j2) {
            if (c1433h0M3184t != null) {
                c1433h0M3184t.m3190z();
            }
            m3276f0();
            if (this.f5880f && c1433h0M3184t != null) {
                c1433h0M3184t.m3162S(false);
            }
        }
        if (c1433h0M3184t == null) {
            this.f5872H = 0;
        } else if (!this.f5880f) {
            C1466s0 c1466s0 = c1433h0M3184t.f5764q2;
            if (c1466s0.f5911c == EnumC1421d0.LayingOut) {
                if (this.f5872H != Integer.MAX_VALUE) {
                    AbstractC12687ve.m22203b("Place was called on a node which was placed already");
                    throw null;
                }
                int i11 = c1466s0.f5919k;
                this.f5872H = i11;
                c1466s0.f5919k = i11 + 1;
            }
        }
        mo3066H();
    }

    /* JADX INFO: renamed from: k0 */
    public final void m3281k0(long j11, float f11, Function1 function1) {
        C1466s0 c1466s0 = this.f5898x2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        if (c1433h0.f5772x2) {
            AbstractC12687ve.m22202a("place is called on a deactivated node");
            throw null;
        }
        c1466s0.f5911c = EnumC1421d0.LayingOut;
        this.f5878Y = j11;
        this.f5876V1 = f11;
        this.f5879Z = function1;
        this.f5874M = true;
        this.f5891r2 = false;
        InterfaceC1464r1 interfaceC1464r1M3248a = AbstractC1442k0.m3248a(c1433h0);
        if (c1466s0.f5913e || !this.f5883j2) {
            this.f5885l2.f5792g = false;
            c1466s0.m3298d(false);
            this.f5893s2 = function1;
            this.f5894t2 = j11;
            this.f5895u2 = f11;
            C1470t1 snapshotObserver = ((C3790r) interfaceC1464r1M3248a).getSnapshotObserver();
            snapshotObserver.m3304a(c1433h0, snapshotObserver.f5940f, this.f5896v2);
        } else {
            AbstractC1440j1 abstractC1440j1M3295a = c1466s0.m3295a();
            abstractC1440j1M3295a.m3223P0(C10646g.m19973c(j11, abstractC1440j1M3295a.f108e), f11, function1);
            m3280j0();
        }
        c1466s0.f5911c = EnumC1421d0.Idle;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m3282l0(long j11) {
        C1466s0 c1466s0 = this.f5898x2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        if (c1433h0.f5772x2) {
            AbstractC12687ve.m22202a("measure is called on a deactivated node");
            throw null;
        }
        InterfaceC1464r1 interfaceC1464r1M3248a = AbstractC1442k0.m3248a(c1433h0);
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        boolean z9 = true;
        c1433h0.f5762o2 = c1433h0.f5762o2 || (c1433h0M3184t != null && c1433h0M3184t.f5762o2);
        if (!c1433h0.f5764q2.f5912d && C10640a.m19959b(this.f107d, j11)) {
            ((C3790r) interfaceC1464r1M3248a).f20164B2.m3328f(c1433h0, false);
            c1433h0.m3163V();
            return false;
        }
        this.f5885l2.f5791f = false;
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                ((C1433h0) objArr[i12]).f5764q2.f5926r.f5885l2.f5788c = false;
                i12++;
            } while (i12 < i11);
        }
        this.f5873L = true;
        long j12 = c1466s0.m3295a().f106c;
        m135c0(j11);
        EnumC1421d0 enumC1421d0 = c1466s0.f5911c;
        EnumC1421d0 enumC1421d1 = EnumC1421d0.Idle;
        if (enumC1421d0 != enumC1421d1) {
            AbstractC12687ve.m22203b("layout state is not idle before measure starts");
            throw null;
        }
        EnumC1421d0 enumC1421d2 = EnumC1421d0.Measuring;
        c1466s0.f5911c = enumC1421d2;
        c1466s0.f5912d = false;
        c1466s0.f5928t = j11;
        C1470t1 snapshotObserver = ((C3790r) AbstractC1442k0.m3248a(c1433h0)).getSnapshotObserver();
        snapshotObserver.m3304a(c1433h0, snapshotObserver.f5937c, c1466s0.f5929u);
        if (c1466s0.f5911c == enumC1421d2) {
            c1466s0.f5913e = true;
            c1466s0.f5914f = true;
            c1466s0.f5911c = enumC1421d1;
        }
        if (C10648i.m19975a(c1466s0.m3295a().f106c, j12) && c1466s0.m3295a().f104a == this.f104a && c1466s0.m3295a().f105b == this.f105b) {
            z9 = false;
        }
        m134b0(AbstractC12396fa.m21909a(c1466s0.m3295a().f104a, c1466s0.m3295a().f105b));
        return z9;
    }

    @Override // p042c2.InterfaceC1408a
    /* JADX INFO: renamed from: r */
    public final void mo3072r(C0960d c0960d) {
        C10629d c10629dM3187w = this.f5898x2.f5909a.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                c0960d.invoke(((C1433h0) objArr[i12]).f5764q2.f5926r);
                i12++;
            } while (i12 < i11);
        }
    }

    @Override // p042c2.InterfaceC1408a
    public final void requestLayout() {
        this.f5898x2.f5909a.m3162S(false);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: w */
    public final int mo92w(int i11) {
        m3279i0();
        return this.f5898x2.m3295a().mo92w(i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: x */
    public final int mo93x(int i11) {
        m3279i0();
        return this.f5898x2.m3295a().mo93x(i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: z */
    public final AbstractC0055s0 mo94z(long j11) {
        EnumC1427f0 enumC1427f0;
        C1466s0 c1466s0 = this.f5898x2;
        C1433h0 c1433h0 = c1466s0.f5909a;
        EnumC1427f0 enumC1427f1 = c1433h0.f5760m2;
        EnumC1427f0 enumC1427f2 = EnumC1427f0.NotUsed;
        if (enumC1427f1 == enumC1427f2) {
            c1433h0.m3171f();
        }
        if (AbstractC1426f.m3133r(c1466s0.f5909a)) {
            C1454o0 c1454o0 = c1466s0.f5927s;
            AbstractC6405j.m14275c(c1454o0);
            c1454o0.f5845L = enumC1427f2;
            c1454o0.mo94z(j11);
        }
        C1433h0 c1433h1 = c1466s0.f5909a;
        C1433h0 c1433h0M3184t = c1433h1.m3184t();
        if (c1433h0M3184t != null) {
            C1466s0 c1466s1 = c1433h0M3184t.f5764q2;
            if (this.f5875Q != enumC1427f2 && !c1433h1.f5762o2) {
                AbstractC12687ve.m22203b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            int i11 = AbstractC1457p0.f5864a[c1466s1.f5911c.ordinal()];
            if (i11 == 1) {
                enumC1427f0 = EnumC1427f0.InMeasureBlock;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + c1466s1.f5911c);
                }
                enumC1427f0 = EnumC1427f0.InLayoutBlock;
            }
            this.f5875Q = enumC1427f0;
        } else {
            this.f5875Q = enumC1427f2;
        }
        m3282l0(j11);
        return this;
    }
}
