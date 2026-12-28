package p042c2;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p003a2.C0023e0;
import p003a2.C0069z0;
import p003a2.InterfaceC0035i0;
import p004a3.C0080h;
import p005a4.C0091c;
import p008a7.C0138j0;
import p040c0.C1275f;
import p081d2.AbstractC3763k0;
import p081d2.C3790r;
import p081d2.InterfaceC3820z1;
import p135f1.AbstractC4518k;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p208i2.AbstractC5613j;
import p208i2.C5612i;
import p230j1.C5978b;
import p299m1.C7048f0;
import p299m1.InterfaceC7062n;
import p364p1.C8100b;
import p450t0.C9619a1;
import p450t0.C9678t;
import p450t0.InterfaceC9648j;
import p450t0.InterfaceC9681u;
import p492v0.C10626a;
import p492v0.C10629d;
import p494v2.C10640a;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: c2.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1433h0 implements InterfaceC9648j, InterfaceC1467s1, InterfaceC1441k {

    /* JADX INFO: renamed from: H */
    public C1433h0 f5741H;

    /* JADX INFO: renamed from: L */
    public InterfaceC1464r1 f5742L;

    /* JADX INFO: renamed from: M */
    public int f5743M;

    /* JADX INFO: renamed from: Q */
    public boolean f5744Q;

    /* JADX INFO: renamed from: V1 */
    public InterfaceC0035i0 f5745V1;

    /* JADX INFO: renamed from: X */
    public C5612i f5746X;

    /* JADX INFO: renamed from: Y */
    public final C10629d f5747Y;

    /* JADX INFO: renamed from: Z */
    public boolean f5748Z;

    /* JADX INFO: renamed from: a */
    public final boolean f5749a;

    /* JADX INFO: renamed from: b */
    public int f5750b;

    /* JADX INFO: renamed from: c */
    public C1433h0 f5751c;

    /* JADX INFO: renamed from: d */
    public int f5752d;

    /* JADX INFO: renamed from: e */
    public final C0080h f5753e;

    /* JADX INFO: renamed from: f */
    public C10629d f5754f;

    /* JADX INFO: renamed from: h2 */
    public C0080h f5755h2;

    /* JADX INFO: renamed from: i2 */
    public InterfaceC10641b f5756i2;

    /* JADX INFO: renamed from: j2 */
    public EnumC10649j f5757j2;

    /* JADX INFO: renamed from: k2 */
    public InterfaceC3820z1 f5758k2;

    /* JADX INFO: renamed from: l2 */
    public InterfaceC9681u f5759l2;

    /* JADX INFO: renamed from: m2 */
    public EnumC1427f0 f5760m2;

    /* JADX INFO: renamed from: n2 */
    public EnumC1427f0 f5761n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f5762o2;

    /* JADX INFO: renamed from: p2 */
    public final C0138j0 f5763p2;

    /* JADX INFO: renamed from: q2 */
    public final C1466s0 f5764q2;

    /* JADX INFO: renamed from: r2 */
    public C0023e0 f5765r2;

    /* JADX INFO: renamed from: s */
    public boolean f5766s;

    /* JADX INFO: renamed from: s2 */
    public AbstractC1440j1 f5767s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f5768t2;

    /* JADX INFO: renamed from: u2 */
    public InterfaceC4519l f5769u2;

    /* JADX INFO: renamed from: v2 */
    public InterfaceC4519l f5770v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f5771w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f5772x2;

    /* JADX INFO: renamed from: y2 */
    public static final C1417c0 f5739y2 = new C1417c0("Undefined intrinsics block and it is required");

    /* JADX INFO: renamed from: z2 */
    public static final C1413b0 f5740z2 = new C1413b0();

    /* JADX INFO: renamed from: A2 */
    public static final C0091c f5738A2 = new C0091c(3);

    public C1433h0(int i11) {
        this(AbstractC5613j.f25618a.addAndGet(1), (i11 & 1) == 0);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m3142M(C1433h0 c1433h0) {
        C1460q0 c1460q0 = c1433h0.f5764q2.f5926r;
        return c1433h0.m3157L(c1460q0.f5873L ? new C10640a(c1460q0.f107d) : null);
    }

    /* JADX INFO: renamed from: R */
    public static void m3143R(C1433h0 c1433h0, boolean z9, int i11) {
        C1433h0 c1433h0M3184t;
        if ((i11 & 1) != 0) {
            z9 = false;
        }
        boolean z11 = (i11 & 2) != 0;
        boolean z12 = (i11 & 4) != 0;
        if (c1433h0.f5751c == null) {
            AbstractC12687ve.m22203b("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        InterfaceC1464r1 interfaceC1464r1 = c1433h0.f5742L;
        if (interfaceC1464r1 == null || c1433h0.f5744Q || c1433h0.f5749a) {
            return;
        }
        ((C3790r) interfaceC1464r1).m11142t(c1433h0, true, z9, z11);
        if (z12) {
            C1454o0 c1454o0 = c1433h0.f5764q2.f5927s;
            AbstractC6405j.m14275c(c1454o0);
            C1466s0 c1466s0 = c1454o0.f5861p2;
            C1433h0 c1433h0M3184t2 = c1466s0.f5909a.m3184t();
            EnumC1427f0 enumC1427f0 = c1466s0.f5909a.f5760m2;
            if (c1433h0M3184t2 == null || enumC1427f0 == EnumC1427f0.NotUsed) {
                return;
            }
            while (c1433h0M3184t2.f5760m2 == enumC1427f0 && (c1433h0M3184t = c1433h0M3184t2.m3184t()) != null) {
                c1433h0M3184t2 = c1433h0M3184t;
            }
            int i12 = AbstractC1445l0.f5834b[enumC1427f0.ordinal()];
            if (i12 == 1) {
                if (c1433h0M3184t2.f5751c != null) {
                    m3143R(c1433h0M3184t2, z9, 6);
                    return;
                } else {
                    m3144T(c1433h0M3184t2, z9, 6);
                    return;
                }
            }
            if (i12 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (c1433h0M3184t2.f5751c != null) {
                c1433h0M3184t2.m3161Q(z9);
            } else {
                c1433h0M3184t2.m3162S(z9);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m3144T(C1433h0 c1433h0, boolean z9, int i11) {
        InterfaceC1464r1 interfaceC1464r1;
        C1433h0 c1433h0M3184t;
        if ((i11 & 1) != 0) {
            z9 = false;
        }
        boolean z11 = (i11 & 2) != 0;
        boolean z12 = (i11 & 4) != 0;
        if (c1433h0.f5744Q || c1433h0.f5749a || (interfaceC1464r1 = c1433h0.f5742L) == null) {
            return;
        }
        ((C3790r) interfaceC1464r1).m11142t(c1433h0, false, z9, z11);
        if (z12) {
            C1433h0 c1433h1 = c1433h0.f5764q2.f5926r.f5898x2.f5909a;
            C1433h0 c1433h0M3184t2 = c1433h1.m3184t();
            EnumC1427f0 enumC1427f0 = c1433h1.f5760m2;
            if (c1433h0M3184t2 == null || enumC1427f0 == EnumC1427f0.NotUsed) {
                return;
            }
            while (c1433h0M3184t2.f5760m2 == enumC1427f0 && (c1433h0M3184t = c1433h0M3184t2.m3184t()) != null) {
                c1433h0M3184t2 = c1433h0M3184t;
            }
            int i12 = AbstractC1457p0.f5865b[enumC1427f0.ordinal()];
            if (i12 == 1) {
                m3144T(c1433h0M3184t2, z9, 6);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                c1433h0M3184t2.m3162S(z9);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public static void m3145U(C1433h0 c1433h0) {
        C1466s0 c1466s0 = c1433h0.f5764q2;
        if (AbstractC1430g0.f5725a[c1466s0.f5911c.ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + c1466s0.f5911c);
        }
        if (c1466s0.f5915g) {
            m3143R(c1433h0, true, 6);
            return;
        }
        if (c1466s0.f5916h) {
            c1433h0.m3161Q(true);
        }
        if (c1466s0.f5912d) {
            m3144T(c1433h0, true, 6);
        } else if (c1466s0.f5913e) {
            c1433h0.m3162S(true);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m3146A() {
        C0138j0 c0138j0 = this.f5763p2;
        AbstractC1440j1 abstractC1440j1 = (AbstractC1440j1) c0138j0.f387d;
        C1471u c1471u = (C1471u) c0138j0.f386c;
        while (abstractC1440j1 != c1471u) {
            AbstractC6405j.m14276d(abstractC1440j1, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C1409a0 c1409a0 = (C1409a0) abstractC1440j1;
            InterfaceC1461q1 interfaceC1461q1 = c1409a0.f5829v2;
            if (interfaceC1461q1 != null) {
                interfaceC1461q1.invalidate();
            }
            abstractC1440j1 = c1409a0.f5813Y;
        }
        InterfaceC1461q1 interfaceC1461q2 = ((C1471u) c0138j0.f386c).f5829v2;
        if (interfaceC1461q2 != null) {
            interfaceC1461q2.invalidate();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m3147B() {
        if (this.f5751c != null) {
            m3143R(this, false, 7);
        } else {
            m3144T(this, false, 7);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m3148C() {
        this.f5746X = null;
        ((C3790r) AbstractC1442k0.m3248a(this)).m11144v();
    }

    /* JADX INFO: renamed from: D */
    public final void m3149D() {
        C1433h0 c1433h0;
        if (this.f5752d > 0) {
            this.f5766s = true;
        }
        if (!this.f5749a || (c1433h0 = this.f5741H) == null) {
            return;
        }
        c1433h0.m3149D();
    }

    /* JADX INFO: renamed from: E */
    public final boolean m3150E() {
        return this.f5742L != null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m3151F() {
        return this.f5764q2.f5926r.f5883j2;
    }

    /* JADX INFO: renamed from: G */
    public final Boolean m3152G() {
        C1454o0 c1454o0 = this.f5764q2.f5927s;
        if (c1454o0 != null) {
            return Boolean.valueOf(c1454o0.f5853h2);
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public final void m3153H() {
        C1433h0 c1433h0M3184t;
        if (this.f5760m2 == EnumC1427f0.NotUsed) {
            m3172g();
        }
        C1454o0 c1454o0 = this.f5764q2.f5927s;
        AbstractC6405j.m14275c(c1454o0);
        try {
            c1454o0.f5852f = true;
            if (!c1454o0.f5847Q) {
                AbstractC12687ve.m22203b("replace() called on item that was not placed");
                throw null;
            }
            c1454o0.f5860o2 = false;
            boolean z9 = c1454o0.f5853h2;
            c1454o0.m3273j0(c1454o0.f5851Z, c1454o0.f5848V1);
            if (z9 && !c1454o0.f5860o2 && (c1433h0M3184t = c1454o0.f5861p2.f5909a.m3184t()) != null) {
                c1433h0M3184t.m3161Q(false);
            }
            c1454o0.f5852f = false;
        } catch (Throwable th2) {
            c1454o0.f5852f = false;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m3154I(int i11, int i12, int i13) throws NoSuchMethodException, ClassNotFoundException {
        if (i11 == i12) {
            return;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i11 > i12 ? i11 + i14 : i11;
            int i16 = i11 > i12 ? i12 + i14 : (i12 + i13) - 2;
            C0080h c0080h = this.f5753e;
            C10629d c10629d = (C10629d) c0080h.f202b;
            C0069z0 c0069z0 = (C0069z0) c0080h.f203c;
            Object objM19942o = c10629d.m19942o(i15);
            c0069z0.invoke();
            ((C10629d) c0080h.f202b).m19929a(i16, (C1433h0) objM19942o);
            c0069z0.invoke();
        }
        m3156K();
        m3149D();
        m3147B();
    }

    /* JADX INFO: renamed from: J */
    public final void m3155J(C1433h0 c1433h0) {
        if (c1433h0.f5764q2.f5922n > 0) {
            C1466s0 c1466s0 = this.f5764q2;
            c1466s0.m3296b(c1466s0.f5922n - 1);
        }
        if (this.f5742L != null) {
            c1433h0.m3174i();
        }
        c1433h0.f5741H = null;
        ((AbstractC1440j1) c1433h0.f5763p2.f387d).f5814Z = null;
        if (c1433h0.f5749a) {
            this.f5752d--;
            C10629d c10629d = (C10629d) c1433h0.f5753e.f202b;
            int i11 = c10629d.f42457c;
            if (i11 > 0) {
                Object[] objArr = c10629d.f42455a;
                int i12 = 0;
                do {
                    ((AbstractC1440j1) ((C1433h0) objArr[i12]).f5763p2.f387d).f5814Z = null;
                    i12++;
                } while (i12 < i11);
            }
        }
        m3149D();
        m3156K();
    }

    /* JADX INFO: renamed from: K */
    public final void m3156K() {
        if (!this.f5749a) {
            this.f5748Z = true;
            return;
        }
        C1433h0 c1433h0M3184t = m3184t();
        if (c1433h0M3184t != null) {
            c1433h0M3184t.m3156K();
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m3157L(C10640a c10640a) {
        if (c10640a == null) {
            return false;
        }
        if (this.f5760m2 == EnumC1427f0.NotUsed) {
            m3171f();
        }
        return this.f5764q2.f5926r.m3282l0(c10640a.f42514a);
    }

    /* JADX INFO: renamed from: N */
    public final void m3158N() {
        C0080h c0080h = this.f5753e;
        C10629d c10629d = (C10629d) c0080h.f202b;
        C10629d c10629d2 = (C10629d) c0080h.f202b;
        int i11 = c10629d.f42457c;
        while (true) {
            i11--;
            if (-1 >= i11) {
                c10629d2.m19935h();
                ((C0069z0) c0080h.f203c).invoke();
                return;
            }
            m3155J((C1433h0) c10629d2.f42455a[i11]);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m3159O(int i11, int i12) throws NoSuchMethodException, ClassNotFoundException {
        if (i12 < 0) {
            AbstractC12687ve.m22202a("count (" + i12 + ") must be greater than 0");
            throw null;
        }
        int i13 = (i12 + i11) - 1;
        if (i11 > i13) {
            return;
        }
        while (true) {
            C0080h c0080h = this.f5753e;
            m3155J((C1433h0) ((C10629d) c0080h.f202b).f42455a[i13]);
            Object objM19942o = ((C10629d) c0080h.f202b).m19942o(i13);
            ((C0069z0) c0080h.f203c).invoke();
            if (i13 == i11) {
                return;
            } else {
                i13--;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m3160P() {
        C1433h0 c1433h0M3184t;
        if (this.f5760m2 == EnumC1427f0.NotUsed) {
            m3172g();
        }
        C1460q0 c1460q0 = this.f5764q2.f5926r;
        c1460q0.getClass();
        try {
            c1460q0.f5880f = true;
            if (!c1460q0.f5874M) {
                AbstractC12687ve.m22203b("replace called on unplaced item");
                throw null;
            }
            boolean z9 = c1460q0.f5883j2;
            c1460q0.m3281k0(c1460q0.f5878Y, c1460q0.f5876V1, c1460q0.f5879Z);
            if (z9 && !c1460q0.f5891r2 && (c1433h0M3184t = c1460q0.f5898x2.f5909a.m3184t()) != null) {
                c1433h0M3184t.m3162S(false);
            }
            c1460q0.f5880f = false;
        } catch (Throwable th2) {
            c1460q0.f5880f = false;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m3161Q(boolean z9) {
        InterfaceC1464r1 interfaceC1464r1;
        if (this.f5749a || (interfaceC1464r1 = this.f5742L) == null) {
            return;
        }
        ((C3790r) interfaceC1464r1).m11143u(this, true, z9);
    }

    /* JADX INFO: renamed from: S */
    public final void m3162S(boolean z9) {
        InterfaceC1464r1 interfaceC1464r1;
        if (this.f5749a || (interfaceC1464r1 = this.f5742L) == null) {
            return;
        }
        ((C3790r) interfaceC1464r1).m11143u(this, false, z9);
    }

    /* JADX INFO: renamed from: V */
    public final void m3163V() {
        C10629d c10629dM3187w = m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h0 = (C1433h0) objArr[i12];
                EnumC1427f0 enumC1427f0 = c1433h0.f5761n2;
                c1433h0.f5760m2 = enumC1427f0;
                if (enumC1427f0 != EnumC1427f0.NotUsed) {
                    c1433h0.m3163V();
                }
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m3164W(InterfaceC10641b interfaceC10641b) {
        if (AbstractC6405j.m14274b(this.f5756i2, interfaceC10641b)) {
            return;
        }
        this.f5756i2 = interfaceC10641b;
        m3147B();
        C1433h0 c1433h0M3184t = m3184t();
        if (c1433h0M3184t != null) {
            c1433h0M3184t.m3190z();
        }
        m3146A();
        for (AbstractC4518k abstractC4518k = (AbstractC4518k) this.f5763p2.f389f; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            if ((abstractC4518k.f22176c & 16) != 0) {
                ((InterfaceC1479w1) abstractC4518k).mo3318I();
            } else if (abstractC4518k instanceof C5978b) {
                ((C5978b) abstractC4518k).m13681v0();
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m3165X(C1433h0 c1433h0) {
        if (AbstractC6405j.m14274b(c1433h0, this.f5751c)) {
            return;
        }
        this.f5751c = c1433h0;
        if (c1433h0 != null) {
            C1466s0 c1466s0 = this.f5764q2;
            if (c1466s0.f5927s == null) {
                c1466s0.f5927s = new C1454o0(c1466s0);
            }
            C0138j0 c0138j0 = this.f5763p2;
            AbstractC1440j1 abstractC1440j1 = ((C1471u) c0138j0.f386c).f5813Y;
            for (AbstractC1440j1 abstractC1440j2 = (AbstractC1440j1) c0138j0.f387d; !AbstractC6405j.m14274b(abstractC1440j2, abstractC1440j1) && abstractC1440j2 != null; abstractC1440j2 = abstractC1440j2.f5813Y) {
                abstractC1440j2.mo3077w0();
            }
        }
        m3147B();
    }

    /* JADX INFO: renamed from: Y */
    public final void m3166Y(InterfaceC0035i0 interfaceC0035i0) {
        if (AbstractC6405j.m14274b(this.f5745V1, interfaceC0035i0)) {
            return;
        }
        this.f5745V1 = interfaceC0035i0;
        C0080h c0080h = this.f5755h2;
        if (c0080h != null) {
            ((C9619a1) c0080h.f203c).setValue(interfaceC0035i0);
        }
        m3147B();
    }

    /* JADX INFO: renamed from: Z */
    public final void m3167Z(InterfaceC4519l interfaceC4519l) {
        if (this.f5749a && this.f5769u2 != C4516i.f22167a) {
            AbstractC12687ve.m22202a("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (this.f5772x2) {
            AbstractC12687ve.m22202a("modifier is updated when deactivated");
            throw null;
        }
        if (m3150E()) {
            m3169d(interfaceC4519l);
        } else {
            this.f5770v2 = interfaceC4519l;
        }
    }

    @Override // p450t0.InterfaceC9648j
    /* JADX INFO: renamed from: a */
    public final void mo70a() {
        C0023e0 c0023e0 = this.f5765r2;
        if (c0023e0 != null) {
            c0023e0.mo70a();
        }
        C0138j0 c0138j0 = this.f5763p2;
        AbstractC1440j1 abstractC1440j1 = ((C1471u) c0138j0.f386c).f5813Y;
        for (AbstractC1440j1 abstractC1440j2 = (AbstractC1440j1) c0138j0.f387d; !AbstractC6405j.m14274b(abstractC1440j2, abstractC1440j1) && abstractC1440j2 != null; abstractC1440j2 = abstractC1440j2.f5813Y) {
            abstractC1440j2.f5811V1 = true;
            abstractC1440j2.f5827t2.invoke();
            if (abstractC1440j2.f5829v2 != null) {
                abstractC1440j2.m3228U0(null, false);
                abstractC1440j2.f5812X.m3162S(false);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m3168a0() {
        if (this.f5752d <= 0 || !this.f5766s) {
            return;
        }
        int i11 = 0;
        this.f5766s = false;
        C10629d c10629d = this.f5754f;
        if (c10629d == null) {
            c10629d = new C10629d(new C1433h0[16]);
            this.f5754f = c10629d;
        }
        c10629d.m19935h();
        C10629d c10629d2 = (C10629d) this.f5753e.f202b;
        int i12 = c10629d2.f42457c;
        if (i12 > 0) {
            Object[] objArr = c10629d2.f42455a;
            do {
                C1433h0 c1433h0 = (C1433h0) objArr[i11];
                if (c1433h0.f5749a) {
                    c10629d.m19932e(c10629d.f42457c, c1433h0.m3187w());
                } else {
                    c10629d.m19930b(c1433h0);
                }
                i11++;
            } while (i11 < i12);
        }
        C1466s0 c1466s0 = this.f5764q2;
        c1466s0.f5926r.f5887n2 = true;
        C1454o0 c1454o0 = c1466s0.f5927s;
        if (c1454o0 != null) {
            c1454o0.f5856k2 = true;
        }
    }

    @Override // p450t0.InterfaceC9648j
    /* JADX INFO: renamed from: b */
    public final void mo71b() {
        C0023e0 c0023e0 = this.f5765r2;
        if (c0023e0 != null) {
            c0023e0.m75f(true);
        }
        this.f5772x2 = true;
        AbstractC4518k abstractC4518k = (C1488z1) this.f5763p2.f388e;
        for (AbstractC4518k abstractC4518k2 = abstractC4518k; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22178e) {
            if (abstractC4518k2.f22173Y) {
                abstractC4518k2.mo3259q0();
            }
        }
        for (AbstractC4518k abstractC4518k3 = abstractC4518k; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22178e) {
            if (abstractC4518k3.f22173Y) {
                abstractC4518k3.mo3261s0();
            }
        }
        while (abstractC4518k != null) {
            if (abstractC4518k.f22173Y) {
                abstractC4518k.mo3258m0();
            }
            abstractC4518k = abstractC4518k.f22178e;
        }
        if (m3150E()) {
            m3148C();
        }
    }

    @Override // p450t0.InterfaceC9648j
    /* JADX INFO: renamed from: c */
    public final void mo72c() {
        if (!m3150E()) {
            AbstractC12687ve.m22202a("onReuse is only expected on attached node");
            throw null;
        }
        C0023e0 c0023e0 = this.f5765r2;
        if (c0023e0 != null) {
            c0023e0.m75f(false);
        }
        boolean z9 = this.f5772x2;
        C0138j0 c0138j0 = this.f5763p2;
        if (z9) {
            this.f5772x2 = false;
            m3148C();
        } else {
            AbstractC4518k abstractC4518k = (C1488z1) c0138j0.f388e;
            for (AbstractC4518k abstractC4518k2 = abstractC4518k; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22178e) {
                if (abstractC4518k2.f22173Y) {
                    abstractC4518k2.mo3259q0();
                }
            }
            for (AbstractC4518k abstractC4518k3 = abstractC4518k; abstractC4518k3 != null; abstractC4518k3 = abstractC4518k3.f22178e) {
                if (abstractC4518k3.f22173Y) {
                    abstractC4518k3.mo3261s0();
                }
            }
            while (abstractC4518k != null) {
                if (abstractC4518k.f22173Y) {
                    abstractC4518k.mo3258m0();
                }
                abstractC4518k = abstractC4518k.f22178e;
            }
        }
        this.f5750b = AbstractC5613j.f25618a.addAndGet(1);
        for (AbstractC4518k abstractC4518k4 = (AbstractC4518k) c0138j0.f389f; abstractC4518k4 != null; abstractC4518k4 = abstractC4518k4.f22179f) {
            abstractC4518k4.mo3257l0();
        }
        c0138j0.m368j();
        m3145U(this);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4271. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: d */
    public final void m3169d(p135f1.InterfaceC4519l r17) {
        /*
            Method dump skipped, instruction units count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p042c2.C1433h0.m3169d(f1.l):void");
    }

    /* JADX INFO: renamed from: e */
    public final void m3170e(InterfaceC1464r1 interfaceC1464r1) {
        C1433h0 c1433h0;
        if (this.f5742L != null) {
            AbstractC12687ve.m22203b("Cannot attach " + this + " as it already is attached.  Tree: " + m3173h(0));
            throw null;
        }
        C1433h0 c1433h1 = this.f5741H;
        if (c1433h1 != null && !AbstractC6405j.m14274b(c1433h1.f5742L, interfaceC1464r1)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(interfaceC1464r1);
            sb2.append(") than the parent's owner(");
            C1433h0 c1433h0M3184t = m3184t();
            sb2.append(c1433h0M3184t != null ? c1433h0M3184t.f5742L : null);
            sb2.append("). This tree: ");
            sb2.append(m3173h(0));
            sb2.append(" Parent tree: ");
            C1433h0 c1433h2 = this.f5741H;
            sb2.append(c1433h2 != null ? c1433h2.m3173h(0) : null);
            AbstractC12687ve.m22203b(sb2.toString());
            throw null;
        }
        C1433h0 c1433h0M3184t2 = m3184t();
        C1466s0 c1466s0 = this.f5764q2;
        if (c1433h0M3184t2 == null) {
            c1466s0.f5926r.f5883j2 = true;
            C1454o0 c1454o0 = c1466s0.f5927s;
            if (c1454o0 != null) {
                c1454o0.f5853h2 = true;
            }
        }
        C0138j0 c0138j0 = this.f5763p2;
        ((AbstractC1440j1) c0138j0.f387d).f5814Z = c1433h0M3184t2 != null ? (C1471u) c1433h0M3184t2.f5763p2.f386c : null;
        this.f5742L = interfaceC1464r1;
        this.f5743M = (c1433h0M3184t2 != null ? c1433h0M3184t2.f5743M : -1) + 1;
        InterfaceC4519l interfaceC4519l = this.f5770v2;
        if (interfaceC4519l != null) {
            m3169d(interfaceC4519l);
        }
        this.f5770v2 = null;
        if (c0138j0.m365g(8)) {
            m3148C();
        }
        interfaceC1464r1.getClass();
        C1433h0 c1433h3 = this.f5741H;
        if (c1433h3 == null || (c1433h0 = c1433h3.f5751c) == null) {
            c1433h0 = this.f5751c;
        }
        m3165X(c1433h0);
        if (this.f5751c == null && c0138j0.m365g(512)) {
            m3165X(this);
        }
        if (!this.f5772x2) {
            for (AbstractC4518k abstractC4518k = (AbstractC4518k) c0138j0.f389f; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
                abstractC4518k.mo3257l0();
            }
        }
        C10629d c10629d = (C10629d) this.f5753e.f202b;
        int i11 = c10629d.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629d.f42455a;
            int i12 = 0;
            do {
                ((C1433h0) objArr[i12]).m3170e(interfaceC1464r1);
                i12++;
            } while (i12 < i11);
        }
        if (!this.f5772x2) {
            c0138j0.m368j();
        }
        m3147B();
        if (c1433h0M3184t2 != null) {
            c1433h0M3184t2.m3147B();
        }
        AbstractC1440j1 abstractC1440j1 = ((C1471u) c0138j0.f386c).f5813Y;
        for (AbstractC1440j1 abstractC1440j2 = (AbstractC1440j1) c0138j0.f387d; !AbstractC6405j.m14274b(abstractC1440j2, abstractC1440j1) && abstractC1440j2 != null; abstractC1440j2 = abstractC1440j2.f5813Y) {
            abstractC1440j2.m3228U0(abstractC1440j2.f5816i2, true);
            InterfaceC1461q1 interfaceC1461q1 = abstractC1440j2.f5829v2;
            if (interfaceC1461q1 != null) {
                interfaceC1461q1.invalidate();
            }
        }
        c1466s0.m3302h();
        if (this.f5772x2) {
            return;
        }
        AbstractC4518k abstractC4518k2 = (AbstractC4518k) c0138j0.f389f;
        if ((abstractC4518k2.f22177d & 7168) != 0) {
            while (abstractC4518k2 != null) {
                int i13 = abstractC4518k2.f22176c;
                if (((i13 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) | ((i13 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) | ((i13 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0)) {
                    AbstractC1443k1.m3249a(abstractC4518k2);
                }
                abstractC4518k2 = abstractC4518k2.f22179f;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3171f() {
        this.f5761n2 = this.f5760m2;
        this.f5760m2 = EnumC1427f0.NotUsed;
        C10629d c10629dM3187w = m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h0 = (C1433h0) objArr[i12];
                if (c1433h0.f5760m2 != EnumC1427f0.NotUsed) {
                    c1433h0.m3171f();
                }
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3172g() {
        this.f5761n2 = this.f5760m2;
        this.f5760m2 = EnumC1427f0.NotUsed;
        C10629d c10629dM3187w = m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h0 = (C1433h0) objArr[i12];
                if (c1433h0.f5760m2 == EnumC1427f0.InLayoutBlock) {
                    c1433h0.m3172g();
                }
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m3173h(int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        C10629d c10629dM3187w = m3187w();
        int i13 = c10629dM3187w.f42457c;
        if (i13 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i14 = 0;
            do {
                sb2.append(((C1433h0) objArr[i14]).m3173h(i11 + 1));
                i14++;
            } while (i14 < i13);
        }
        String string = sb2.toString();
        if (i11 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: i */
    public final void m3174i() {
        C1436i0 c1436i0;
        InterfaceC1464r1 interfaceC1464r1 = this.f5742L;
        if (interfaceC1464r1 == null) {
            StringBuilder sb2 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            C1433h0 c1433h0M3184t = m3184t();
            sb2.append(c1433h0M3184t != null ? c1433h0M3184t.m3173h(0) : null);
            AbstractC12687ve.m22204c(sb2.toString());
            throw null;
        }
        C1433h0 c1433h0M3184t2 = m3184t();
        C1466s0 c1466s0 = this.f5764q2;
        if (c1433h0M3184t2 != null) {
            c1433h0M3184t2.m3190z();
            c1433h0M3184t2.m3147B();
            C1460q0 c1460q0 = c1466s0.f5926r;
            EnumC1427f0 enumC1427f0 = EnumC1427f0.NotUsed;
            c1460q0.f5875Q = enumC1427f0;
            C1454o0 c1454o0 = c1466s0.f5927s;
            if (c1454o0 != null) {
                c1454o0.f5845L = enumC1427f0;
            }
        }
        C1436i0 c1436i1 = c1466s0.f5926r.f5885l2;
        c1436i1.f5787b = true;
        c1436i1.f5788c = false;
        c1436i1.f5790e = false;
        c1436i1.f5789d = false;
        c1436i1.f5791f = false;
        c1436i1.f5792g = false;
        c1436i1.f5793h = null;
        C1454o0 c1454o1 = c1466s0.f5927s;
        if (c1454o1 != null && (c1436i0 = c1454o1.f5854i2) != null) {
            c1436i0.f5787b = true;
            c1436i0.f5788c = false;
            c1436i0.f5790e = false;
            c1436i0.f5789d = false;
            c1436i0.f5791f = false;
            c1436i0.f5792g = false;
            c1436i0.f5793h = null;
        }
        C0138j0 c0138j0 = this.f5763p2;
        boolean zM365g = c0138j0.m365g(8);
        AbstractC4518k abstractC4518k = (C1488z1) c0138j0.f388e;
        if (zM365g) {
            m3148C();
        }
        for (AbstractC4518k abstractC4518k2 = abstractC4518k; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22178e) {
            if (abstractC4518k2.f22173Y) {
                abstractC4518k2.mo3261s0();
            }
        }
        this.f5744Q = true;
        C10629d c10629d = (C10629d) this.f5753e.f202b;
        int i11 = c10629d.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629d.f42455a;
            int i12 = 0;
            do {
                ((C1433h0) objArr[i12]).m3174i();
                i12++;
            } while (i12 < i11);
        }
        this.f5744Q = false;
        while (abstractC4518k != null) {
            if (abstractC4518k.f22173Y) {
                abstractC4518k.mo3258m0();
            }
            abstractC4518k = abstractC4518k.f22178e;
        }
        C3790r c3790r = (C3790r) interfaceC1464r1;
        C1487z0 c1487z0 = c3790r.f20164B2;
        C0080h c0080h = c1487z0.f5974b;
        ((C0080h) c0080h.f202b).m263G(this);
        ((C0080h) c0080h.f203c).m263G(this);
        ((C10629d) c1487z0.f5977e.f202b).m19941n(this);
        c3790r.f20228t2 = true;
        this.f5742L = null;
        m3165X(null);
        this.f5743M = 0;
        C1460q0 c1460q1 = c1466s0.f5926r;
        c1460q1.f5872H = EnumC1814f0.EDITION_MAX_VALUE;
        c1460q1.f5892s = EnumC1814f0.EDITION_MAX_VALUE;
        c1460q1.f5883j2 = false;
        C1454o0 c1454o2 = c1466s0.f5927s;
        if (c1454o2 != null) {
            c1454o2.f5844H = EnumC1814f0.EDITION_MAX_VALUE;
            c1454o2.f5862s = EnumC1814f0.EDITION_MAX_VALUE;
            c1454o2.f5853h2 = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3175j(InterfaceC7062n interfaceC7062n, C8100b c8100b) {
        ((AbstractC1440j1) this.f5763p2.f387d).m3243t0(interfaceC7062n, c8100b);
    }

    /* JADX INFO: renamed from: k */
    public final void m3176k() {
        if (this.f5751c != null) {
            m3143R(this, false, 5);
        } else {
            m3144T(this, false, 5);
        }
        C1460q0 c1460q0 = this.f5764q2.f5926r;
        C10640a c10640a = c1460q0.f5873L ? new C10640a(c1460q0.f107d) : null;
        if (c10640a != null) {
            InterfaceC1464r1 interfaceC1464r1 = this.f5742L;
            if (interfaceC1464r1 != null) {
                ((C3790r) interfaceC1464r1).m11137o(this, c10640a.f42514a);
                return;
            }
            return;
        }
        InterfaceC1464r1 interfaceC1464r2 = this.f5742L;
        if (interfaceC1464r2 != null) {
            ((C3790r) interfaceC1464r2).m11136n(true);
        }
    }

    @Override // p042c2.InterfaceC1467s1
    /* JADX INFO: renamed from: l */
    public final boolean mo3096l() {
        return m3150E();
    }

    /* JADX INFO: renamed from: m */
    public final List m3177m() {
        C1454o0 c1454o0 = this.f5764q2.f5927s;
        AbstractC6405j.m14275c(c1454o0);
        C10629d c10629d = c1454o0.f5855j2;
        C1466s0 c1466s0 = c1454o0.f5861p2;
        c1466s0.f5909a.m3179o();
        if (!c1454o0.f5856k2) {
            return c10629d.m19934g();
        }
        C1433h0 c1433h0 = c1466s0.f5909a;
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if (c10629d.f42457c <= i12) {
                    C1454o0 c1454o1 = c1433h1.f5764q2.f5927s;
                    AbstractC6405j.m14275c(c1454o1);
                    c10629d.m19930b(c1454o1);
                } else {
                    C1454o0 c1454o2 = c1433h1.f5764q2.f5927s;
                    AbstractC6405j.m14275c(c1454o2);
                    Object[] objArr2 = c10629d.f42455a;
                    Object obj = objArr2[i12];
                    objArr2[i12] = c1454o2;
                }
                i12++;
            } while (i12 < i11);
        }
        c10629d.m19943p(((C10626a) c1433h0.m3179o()).f42449a.f42457c, c10629d.f42457c);
        c1454o0.f5856k2 = false;
        return c10629d.m19934g();
    }

    /* JADX INFO: renamed from: n */
    public final List m3178n() {
        return this.f5764q2.f5926r.m3275d0();
    }

    /* JADX INFO: renamed from: o */
    public final List m3179o() {
        return m3187w().m19934g();
    }

    /* JADX INFO: renamed from: p */
    public final C5612i m3180p() {
        if (!m3150E() || this.f5772x2) {
            return null;
        }
        if (!this.f5763p2.m365g(8) || this.f5746X != null) {
            return this.f5746X;
        }
        C6415t c6415t = new C6415t();
        c6415t.f28155a = new C5612i();
        C1470t1 snapshotObserver = ((C3790r) AbstractC1442k0.m3248a(this)).getSnapshotObserver();
        snapshotObserver.m3304a(this, snapshotObserver.f5938d, new C1275f(1, this, c6415t));
        C5612i c5612i = (C5612i) c6415t.f28155a;
        this.f5746X = c5612i;
        return c5612i;
    }

    /* JADX INFO: renamed from: q */
    public final List m3181q() {
        return ((C10629d) this.f5753e.f202b).m19934g();
    }

    /* JADX INFO: renamed from: r */
    public final EnumC1427f0 m3182r() {
        EnumC1427f0 enumC1427f0;
        C1454o0 c1454o0 = this.f5764q2.f5927s;
        return (c1454o0 == null || (enumC1427f0 = c1454o0.f5845L) == null) ? EnumC1427f0.NotUsed : enumC1427f0;
    }

    /* JADX INFO: renamed from: s */
    public final C0080h m3183s() {
        C0080h c0080h = this.f5755h2;
        if (c0080h != null) {
            return c0080h;
        }
        C0080h c0080h2 = new C0080h(this, this.f5745V1);
        this.f5755h2 = c0080h2;
        return c0080h2;
    }

    /* JADX INFO: renamed from: t */
    public final C1433h0 m3184t() {
        C1433h0 c1433h0 = this.f5741H;
        while (c1433h0 != null && c1433h0.f5749a) {
            c1433h0 = c1433h0.f5741H;
        }
        return c1433h0;
    }

    public final String toString() {
        return AbstractC3763k0.m11101s(this) + " children: " + ((C10626a) m3179o()).f42449a.f42457c + " measurePolicy: " + this.f5745V1;
    }

    /* JADX INFO: renamed from: u */
    public final int m3185u() {
        return this.f5764q2.f5926r.f5872H;
    }

    /* JADX INFO: renamed from: v */
    public final C10629d m3186v() {
        boolean z9 = this.f5748Z;
        C10629d c10629d = this.f5747Y;
        if (z9) {
            c10629d.m19935h();
            c10629d.m19932e(c10629d.f42457c, m3187w());
            c10629d.m19944q(f5738A2);
            this.f5748Z = false;
        }
        return c10629d;
    }

    /* JADX INFO: renamed from: w */
    public final C10629d m3187w() {
        m3168a0();
        if (this.f5752d == 0) {
            return (C10629d) this.f5753e.f202b;
        }
        C10629d c10629d = this.f5754f;
        AbstractC6405j.m14275c(c10629d);
        return c10629d;
    }

    /* JADX INFO: renamed from: x */
    public final void m3188x(long j11, C1465s c1465s, boolean z9, boolean z11) {
        C0138j0 c0138j0 = this.f5763p2;
        AbstractC1440j1 abstractC1440j1 = (AbstractC1440j1) c0138j0.f387d;
        C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
        ((AbstractC1440j1) c0138j0.f387d).m3214F0(AbstractC1440j1.f5809y2, abstractC1440j1.m3247y0(j11), c1465s, z9, z11);
    }

    /* JADX INFO: renamed from: y */
    public final void m3189y(int i11, C1433h0 c1433h0) throws NoSuchMethodException, ClassNotFoundException {
        if (c1433h0.f5741H != null) {
            StringBuilder sb2 = new StringBuilder("Cannot insert ");
            sb2.append(c1433h0);
            sb2.append(" because it already has a parent. This tree: ");
            sb2.append(m3173h(0));
            sb2.append(" Other tree: ");
            C1433h0 c1433h1 = c1433h0.f5741H;
            sb2.append(c1433h1 != null ? c1433h1.m3173h(0) : null);
            AbstractC12687ve.m22203b(sb2.toString());
            throw null;
        }
        if (c1433h0.f5742L != null) {
            AbstractC12687ve.m22203b("Cannot insert " + c1433h0 + " because it already has an owner. This tree: " + m3173h(0) + " Other tree: " + c1433h0.m3173h(0));
            throw null;
        }
        c1433h0.f5741H = this;
        C0080h c0080h = this.f5753e;
        ((C10629d) c0080h.f202b).m19929a(i11, c1433h0);
        ((C0069z0) c0080h.f203c).invoke();
        m3156K();
        if (c1433h0.f5749a) {
            this.f5752d++;
        }
        m3149D();
        InterfaceC1464r1 interfaceC1464r1 = this.f5742L;
        if (interfaceC1464r1 != null) {
            c1433h0.m3170e(interfaceC1464r1);
        }
        if (c1433h0.f5764q2.f5922n > 0) {
            C1466s0 c1466s0 = this.f5764q2;
            c1466s0.m3296b(c1466s0.f5922n + 1);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m3190z() {
        if (this.f5768t2) {
            C0138j0 c0138j0 = this.f5763p2;
            AbstractC1440j1 abstractC1440j1 = (C1471u) c0138j0.f386c;
            AbstractC1440j1 abstractC1440j2 = ((AbstractC1440j1) c0138j0.f387d).f5814Z;
            this.f5767s2 = null;
            while (!AbstractC6405j.m14274b(abstractC1440j1, abstractC1440j2)) {
                if ((abstractC1440j1 != null ? abstractC1440j1.f5829v2 : null) != null) {
                    this.f5767s2 = abstractC1440j1;
                    break;
                }
                abstractC1440j1 = abstractC1440j1 != null ? abstractC1440j1.f5814Z : null;
            }
        }
        AbstractC1440j1 abstractC1440j3 = this.f5767s2;
        if (abstractC1440j3 != null && abstractC1440j3.f5829v2 == null) {
            AbstractC12687ve.m22204c("layer was not set");
            throw null;
        }
        if (abstractC1440j3 != null) {
            abstractC1440j3.m3216H0();
            return;
        }
        C1433h0 c1433h0M3184t = m3184t();
        if (c1433h0M3184t != null) {
            c1433h0M3184t.m3190z();
        }
    }

    public C1433h0(int i11, boolean z9) {
        this.f5749a = z9;
        this.f5750b = i11;
        this.f5753e = new C0080h(13, new C10629d(new C1433h0[16]), new C0069z0(4, this));
        this.f5747Y = new C10629d(new C1433h0[16]);
        this.f5748Z = true;
        this.f5745V1 = f5739y2;
        this.f5756i2 = AbstractC1442k0.f5831a;
        this.f5757j2 = EnumC10649j.Ltr;
        this.f5758k2 = f5740z2;
        InterfaceC9681u.f40001M0.getClass();
        this.f5759l2 = C9678t.f39999b;
        EnumC1427f0 enumC1427f0 = EnumC1427f0.NotUsed;
        this.f5760m2 = enumC1427f0;
        this.f5761n2 = enumC1427f0;
        this.f5763p2 = new C0138j0(this);
        this.f5764q2 = new C1466s0(this);
        this.f5768t2 = true;
        this.f5769u2 = C4516i.f22167a;
    }
}
