package p042c2;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.AbstractC0053r0;
import p004a3.C0080h;
import p008a7.C0138j0;
import p081d2.C3782p;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p299m1.C7048f0;
import p492v0.C10629d;
import p494v2.C10640a;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: c2.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1487z0 {

    /* JADX INFO: renamed from: a */
    public final C1433h0 f5973a;

    /* JADX INFO: renamed from: c */
    public boolean f5975c;

    /* JADX INFO: renamed from: d */
    public boolean f5976d;

    /* JADX INFO: renamed from: i */
    public C10640a f5981i;

    /* JADX INFO: renamed from: b */
    public final C0080h f5974b = new C0080h(11);

    /* JADX INFO: renamed from: e */
    public final C0080h f5977e = new C0080h(14);

    /* JADX INFO: renamed from: f */
    public final C10629d f5978f = new C10629d(new C1433h0[16]);

    /* JADX INFO: renamed from: g */
    public final long f5979g = 1;

    /* JADX INFO: renamed from: h */
    public final C10629d f5980h = new C10629d(new C1481x0[16]);

    public C1487z0(C1433h0 c1433h0) {
        this.f5973a = c1433h0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: b */
    public static boolean m3322b(C1433h0 c1433h0, C10640a c10640a) {
        boolean zM3274k0;
        C1433h0 c1433h1 = c1433h0.f5751c;
        C1466s0 c1466s0 = c1433h0.f5764q2;
        if (c1433h1 == null) {
            return false;
        }
        if (c10640a == null) {
            C1454o0 c1454o0 = c1466s0.f5927s;
            C10640a c10640a2 = c1454o0 != null ? c1454o0.f5850Y : null;
            if (c10640a2 == null || c1433h1 == null) {
                zM3274k0 = false;
            } else {
                AbstractC6405j.m14275c(c1454o0);
                zM3274k0 = c1454o0.m3274k0(c10640a2.f42514a);
            }
        } else if (c1433h1 != null) {
            C1454o0 c1454o1 = c1466s0.f5927s;
            AbstractC6405j.m14275c(c1454o1);
            zM3274k0 = c1454o1.m3274k0(c10640a.f42514a);
        } else {
            zM3274k0 = false;
        }
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        if (zM3274k0 && c1433h0M3184t != null) {
            if (c1433h0M3184t.f5751c == null) {
                C1433h0.m3144T(c1433h0M3184t, false, 3);
                return zM3274k0;
            }
            if (c1433h0.m3182r() == EnumC1427f0.InMeasureBlock) {
                C1433h0.m3143R(c1433h0M3184t, false, 3);
                return zM3274k0;
            }
            if (c1433h0.m3182r() == EnumC1427f0.InLayoutBlock) {
                c1433h0M3184t.m3161Q(false);
            }
        }
        return zM3274k0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3323c(C1433h0 c1433h0, C10640a c10640a) {
        boolean zM3157L = c10640a != null ? c1433h0.m3157L(c10640a) : C1433h0.m3142M(c1433h0);
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        if (zM3157L && c1433h0M3184t != null) {
            EnumC1427f0 enumC1427f0 = c1433h0.f5764q2.f5926r.f5875Q;
            if (enumC1427f0 == EnumC1427f0.InMeasureBlock) {
                C1433h0.m3144T(c1433h0M3184t, false, 3);
                return zM3157L;
            }
            if (enumC1427f0 == EnumC1427f0.InLayoutBlock) {
                c1433h0M3184t.m3162S(false);
            }
        }
        return zM3157L;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3324h(C1433h0 c1433h0) {
        C1460q0 c1460q0 = c1433h0.f5764q2.f5926r;
        return c1460q0.f5875Q == EnumC1427f0.InMeasureBlock || c1460q0.f5885l2.m3195e();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m3325a(boolean z9) {
        Object[] objArr;
        C0080h c0080h = this.f5977e;
        if (z9) {
            C10629d c10629d = (C10629d) c0080h.f202b;
            c10629d.m19935h();
            C1433h0 c1433h0 = this.f5973a;
            c10629d.m19930b(c1433h0);
            c1433h0.f5771w2 = true;
        }
        C10629d c10629d2 = (C10629d) c0080h.f202b;
        c10629d2.m19944q(C1458p1.f5866b);
        int i11 = c10629d2.f42457c;
        C1433h0[] c1433h0Arr = (C1433h0[]) c0080h.f203c;
        if (c1433h0Arr != null) {
            int length = c1433h0Arr.length;
            objArr = c1433h0Arr;
            if (length < i11) {
                objArr = new C1433h0[Math.max(16, i11)];
            }
        } else {
            objArr = new C1433h0[Math.max(16, i11)];
        }
        c0080h.f203c = null;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = c10629d2.f42455a[i12];
        }
        c10629d2.m19935h();
        for (int i13 = i11 - 1; -1 < i13; i13--) {
            C1433h0 c1433h1 = objArr[i13];
            AbstractC6405j.m14275c(c1433h1);
            if (c1433h1.f5771w2) {
                C0080h.m256y(c1433h1);
            }
        }
        c0080h.f203c = objArr;
    }

    /* JADX INFO: renamed from: d */
    public final void m3326d() {
        C10629d c10629d = this.f5980h;
        if (c10629d.m19940m()) {
            int i11 = c10629d.f42457c;
            if (i11 > 0) {
                Object[] objArr = c10629d.f42455a;
                int i12 = 0;
                do {
                    C1481x0 c1481x0 = (C1481x0) objArr[i12];
                    C1433h0 c1433h0 = c1481x0.f5968a;
                    boolean z9 = c1481x0.f5970c;
                    C1433h0 c1433h1 = c1481x0.f5968a;
                    if (c1433h0.m3150E()) {
                        if (c1481x0.f5969b) {
                            C1433h0.m3143R(c1433h1, z9, 2);
                        } else {
                            C1433h0.m3144T(c1433h1, z9, 2);
                        }
                    }
                    i12++;
                } while (i12 < i11);
            }
            c10629d.m19935h();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3327e(C1433h0 c1433h0) {
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if (AbstractC6405j.m14274b(c1433h1.m3152G(), Boolean.TRUE) && !c1433h1.f5772x2) {
                    if (this.f5974b.m287w(c1433h1, true)) {
                        c1433h1.m3153H();
                    }
                    m3327e(c1433h1);
                }
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3328f(C1433h0 c1433h0, boolean z9) {
        C0080h c0080h = this.f5974b;
        if (((C1419c2) ((C0080h) (z9 ? c0080h.f202b : c0080h.f203c)).f203c).isEmpty()) {
            return;
        }
        if (!this.f5975c) {
            AbstractC12687ve.m22203b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        C1466s0 c1466s0 = c1433h0.f5764q2;
        if (z9 ? c1466s0.f5915g : c1466s0.f5912d) {
            AbstractC12687ve.m22202a("node not yet measured");
            throw null;
        }
        m3329g(c1433h0, z9);
    }

    /* JADX INFO: renamed from: g */
    public final void m3329g(C1433h0 c1433h0, boolean z9) {
        C1454o0 c1454o0;
        C1436i0 c1436i0;
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        C0080h c0080h = this.f5974b;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if ((!z9 && m3324h(c1433h1)) || (z9 && (c1433h1.m3182r() == EnumC1427f0.InMeasureBlock || ((c1454o0 = c1433h1.f5764q2.f5927s) != null && (c1436i0 = c1454o0.f5854i2) != null && c1436i0.m3195e())))) {
                    boolean zM3133r = AbstractC1426f.m3133r(c1433h1);
                    C1466s0 c1466s0 = c1433h1.f5764q2;
                    if (zM3133r && !z9) {
                        if (c1466s0.f5915g && c0080h.m287w(c1433h1, true)) {
                            m3333l(c1433h1, true, false);
                        } else {
                            m3328f(c1433h1, true);
                        }
                    }
                    if ((z9 ? c1466s0.f5915g : c1466s0.f5912d) && c0080h.m287w(c1433h1, z9)) {
                        m3333l(c1433h1, z9, false);
                    }
                    if (!(z9 ? c1466s0.f5915g : c1466s0.f5912d)) {
                        m3329g(c1433h1, z9);
                    }
                }
                i12++;
            } while (i12 < i11);
        }
        C1466s0 c1466s1 = c1433h0.f5764q2;
        if ((z9 ? c1466s1.f5915g : c1466s1.f5912d) && c0080h.m287w(c1433h0, z9)) {
            m3333l(c1433h0, z9, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX INFO: renamed from: i */
    public final boolean m3330i(C3782p c3782p) {
        boolean z9;
        AbstractC4518k abstractC4518k;
        C1433h0 c1433h0;
        C0080h c0080h = this.f5974b;
        C1433h0 c1433h1 = this.f5973a;
        if (!c1433h1.m3150E()) {
            AbstractC12687ve.m22202a("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!c1433h1.m3151F()) {
            AbstractC12687ve.m22202a("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.f5975c) {
            AbstractC12687ve.m22202a("performMeasureAndLayout called during measure layout");
            throw null;
        }
        if (this.f5981i != null) {
            this.f5975c = true;
            this.f5976d = true;
            try {
                if (c0080h.m259C()) {
                    z9 = false;
                    while (true) {
                        boolean zM259C = c0080h.m259C();
                        C0080h c0080h2 = (C0080h) c0080h.f202b;
                        if (!zM259C) {
                            break;
                        }
                        boolean zIsEmpty = ((C1419c2) c0080h2.f203c).isEmpty();
                        boolean z11 = !zIsEmpty;
                        if (zIsEmpty) {
                            C0080h c0080h3 = (C0080h) c0080h.f203c;
                            C1433h0 c1433h2 = (C1433h0) ((C1419c2) c0080h3.f203c).first();
                            c0080h3.m263G(c1433h2);
                            c1433h0 = c1433h2;
                        } else {
                            c1433h0 = (C1433h0) ((C1419c2) c0080h2.f203c).first();
                            c0080h2.m263G(c1433h0);
                        }
                        boolean zM3333l = m3333l(c1433h0, z11, true);
                        if (c1433h0 == c1433h1 && zM3333l) {
                            z9 = true;
                        }
                    }
                    if (c3782p != null) {
                        c3782p.invoke();
                    }
                } else {
                    z9 = false;
                }
                this.f5975c = false;
                this.f5976d = false;
            } catch (Throwable th2) {
                this.f5975c = false;
                this.f5976d = false;
                throw th2;
            }
        } else {
            z9 = false;
        }
        C10629d c10629d = this.f5978f;
        int i11 = c10629d.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629d.f42455a;
            int i12 = 0;
            do {
                C0138j0 c0138j0 = ((C1433h0) objArr[i12]).f5763p2;
                C1471u c1471u = (C1471u) c0138j0.f386c;
                boolean zM3256h = AbstractC1443k1.m3256h(128);
                if (zM3256h) {
                    abstractC4518k = c1471u.f5944A2;
                } else {
                    abstractC4518k = c1471u.f5944A2.f22178e;
                    if (abstractC4518k == null) {
                        break;
                    }
                    i12++;
                }
                C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
                AbstractC4518k abstractC4518kM3212D0 = c1471u.m3212D0(zM3256h);
                while (true) {
                    if (abstractC4518kM3212D0 != null && (abstractC4518kM3212D0.f22177d & 128) != 0) {
                        if ((abstractC4518kM3212D0.f22176c & 128) != 0) {
                            ?? M3121f = abstractC4518kM3212D0;
                            ?? c10629d2 = 0;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC1480x) {
                                    ((InterfaceC1480x) M3121f).mo3086R((C1471u) c0138j0.f386c);
                                } else if ((M3121f.f22176c & 128) != 0 && (M3121f instanceof AbstractC1450n)) {
                                    AbstractC4518k abstractC4518k2 = ((AbstractC1450n) M3121f).f5839V1;
                                    int i13 = 0;
                                    M3121f = M3121f;
                                    c10629d2 = c10629d2;
                                    while (abstractC4518k2 != null) {
                                        if ((abstractC4518k2.f22176c & 128) != 0) {
                                            i13++;
                                            c10629d2 = c10629d2;
                                            if (i13 == 1) {
                                                M3121f = abstractC4518k2;
                                            } else {
                                                if (c10629d2 == 0) {
                                                    c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (M3121f != 0) {
                                                    c10629d2.m19930b(M3121f);
                                                    M3121f = 0;
                                                }
                                                c10629d2.m19930b(abstractC4518k2);
                                            }
                                        }
                                        abstractC4518k2 = abstractC4518k2.f22179f;
                                        M3121f = M3121f;
                                        c10629d2 = c10629d2;
                                    }
                                    if (i13 != 1) {
                                        M3121f = AbstractC1426f.m3121f(c10629d2);
                                    }
                                }
                                M3121f = AbstractC1426f.m3121f(c10629d2);
                            }
                        }
                        if (abstractC4518kM3212D0 == abstractC4518k) {
                            break;
                        }
                        abstractC4518kM3212D0 = abstractC4518kM3212D0.f22179f;
                    } else {
                        break;
                        break;
                    }
                }
                i12++;
            } while (i12 < i11);
        }
        c10629d.m19935h();
        return z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [c2.h0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: j */
    public final void m3331j(C1433h0 c1433h0, long j11) {
        AbstractC4518k abstractC4518k;
        boolean z9 = c1433h0.f5772x2;
        C1466s0 c1466s0 = c1433h0.f5764q2;
        if (z9) {
            return;
        }
        C1433h0 c1433h1 = this.f5973a;
        if (c1433h0.equals(c1433h1)) {
            AbstractC12687ve.m22202a("measureAndLayout called on root");
            throw null;
        }
        if (!c1433h1.m3150E()) {
            AbstractC12687ve.m22202a("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!c1433h1.m3151F()) {
            AbstractC12687ve.m22202a("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.f5975c) {
            AbstractC12687ve.m22202a("performMeasureAndLayout called during measure layout");
            throw null;
        }
        if (this.f5981i != null) {
            this.f5975c = true;
            this.f5976d = false;
            try {
                C0080h c0080h = this.f5974b;
                ((C0080h) c0080h.f202b).m263G(c1433h0);
                ((C0080h) c0080h.f203c).m263G(c1433h0);
                if (m3322b(c1433h0, new C10640a(j11)) || c1466s0.f5916h) {
                    if (AbstractC6405j.m14274b(c1433h0.m3152G(), Boolean.TRUE)) {
                        c1433h0.m3153H();
                    }
                }
                m3327e(c1433h0);
                m3323c(c1433h0, new C10640a(j11));
                if (c1466s0.f5913e && c1433h0.m3151F()) {
                    c1433h0.m3160P();
                    ((C10629d) this.f5977e.f202b).m19930b(c1433h0);
                    c1433h0.f5771w2 = true;
                }
                m3326d();
                this.f5975c = false;
                this.f5976d = false;
            } catch (Throwable th2) {
                this.f5975c = false;
                this.f5976d = false;
                throw th2;
            }
        }
        C10629d c10629d = this.f5978f;
        int i11 = c10629d.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629d.f42455a;
            int i12 = 0;
            do {
                C0138j0 c0138j0 = ((C1433h0) objArr[i12]).f5763p2;
                C1471u c1471u = (C1471u) c0138j0.f386c;
                boolean zM3256h = AbstractC1443k1.m3256h(128);
                if (zM3256h) {
                    abstractC4518k = c1471u.f5944A2;
                } else {
                    abstractC4518k = c1471u.f5944A2.f22178e;
                    if (abstractC4518k != null) {
                    }
                    i12++;
                }
                C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
                for (AbstractC4518k abstractC4518kM3212D0 = c1471u.m3212D0(zM3256h); abstractC4518kM3212D0 != null && (abstractC4518kM3212D0.f22177d & 128) != 0; abstractC4518kM3212D0 = abstractC4518kM3212D0.f22179f) {
                    if ((abstractC4518kM3212D0.f22176c & 128) != 0) {
                        ?? M3121f = abstractC4518kM3212D0;
                        ?? c10629d2 = 0;
                        while (M3121f != 0) {
                            if (M3121f instanceof InterfaceC1480x) {
                                ((InterfaceC1480x) M3121f).mo3086R((C1471u) c0138j0.f386c);
                            } else if ((M3121f.f22176c & 128) != 0 && (M3121f instanceof AbstractC1450n)) {
                                AbstractC4518k abstractC4518k2 = ((AbstractC1450n) M3121f).f5839V1;
                                int i13 = 0;
                                M3121f = M3121f;
                                c10629d2 = c10629d2;
                                while (abstractC4518k2 != null) {
                                    if ((abstractC4518k2.f22176c & 128) != 0) {
                                        i13++;
                                        c10629d2 = c10629d2;
                                        if (i13 == 1) {
                                            M3121f = abstractC4518k2;
                                        } else {
                                            if (c10629d2 == 0) {
                                                c10629d2 = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (M3121f != 0) {
                                                c10629d2.m19930b(M3121f);
                                                M3121f = 0;
                                            }
                                            c10629d2.m19930b(abstractC4518k2);
                                        }
                                    }
                                    abstractC4518k2 = abstractC4518k2.f22179f;
                                    M3121f = M3121f;
                                    c10629d2 = c10629d2;
                                }
                                if (i13 == 1) {
                                }
                            }
                            M3121f = AbstractC1426f.m3121f(c10629d2);
                        }
                    }
                    if (abstractC4518kM3212D0 == abstractC4518k) {
                        break;
                    }
                }
                i12++;
            } while (i12 < i11);
        }
        c10629d.m19935h();
    }

    /* JADX INFO: renamed from: k */
    public final void m3332k() {
        C0080h c0080h = this.f5974b;
        if (c0080h.m259C()) {
            C1433h0 c1433h0 = this.f5973a;
            if (!c1433h0.m3150E()) {
                AbstractC12687ve.m22202a("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!c1433h0.m3151F()) {
                AbstractC12687ve.m22202a("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (this.f5975c) {
                AbstractC12687ve.m22202a("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f5981i != null) {
                this.f5975c = true;
                this.f5976d = false;
                try {
                    if (!((C1419c2) ((C0080h) c0080h.f202b).f203c).isEmpty()) {
                        if (c1433h0.f5751c != null) {
                            m3335n(c1433h0, true);
                        } else {
                            m3334m(c1433h0);
                        }
                    }
                    m3335n(c1433h0, false);
                } finally {
                    this.f5975c = false;
                    this.f5976d = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3333l(C1433h0 c1433h0, boolean z9, boolean z11) {
        C10640a c10640a;
        boolean zM3322b;
        AbstractC0053r0 placementScope;
        C1471u c1471u;
        C1433h0 c1433h0M3184t;
        C1454o0 c1454o0;
        C1436i0 c1436i0;
        C1454o0 c1454o1;
        C1436i0 c1436i1;
        boolean z12 = c1433h0.f5772x2;
        C1466s0 c1466s0 = c1433h0.f5764q2;
        if (z12 || (!c1433h0.m3151F() && !c1466s0.f5926r.f5884k2 && ((!c1466s0.f5912d || !m3324h(c1433h0)) && !AbstractC6405j.m14274b(c1433h0.m3152G(), Boolean.TRUE) && ((!c1466s0.f5915g || (c1433h0.m3182r() != EnumC1427f0.InMeasureBlock && ((c1454o1 = c1466s0.f5927s) == null || (c1436i1 = c1454o1.f5854i2) == null || !c1436i1.m3195e()))) && !c1466s0.f5926r.f5885l2.m3195e() && ((c1454o0 = c1466s0.f5927s) == null || (c1436i0 = c1454o0.f5854i2) == null || !c1436i0.m3195e()))))) {
            return false;
        }
        C1433h0 c1433h1 = this.f5973a;
        if (c1433h0 == c1433h1) {
            c10640a = this.f5981i;
            AbstractC6405j.m14275c(c10640a);
        } else {
            c10640a = null;
        }
        if (z9) {
            zM3322b = c1466s0.f5915g ? m3322b(c1433h0, c10640a) : false;
            if (z11 && ((zM3322b || c1466s0.f5916h) && AbstractC6405j.m14274b(c1433h0.m3152G(), Boolean.TRUE))) {
                c1433h0.m3153H();
            }
        } else {
            boolean zM3323c = c1466s0.f5912d ? m3323c(c1433h0, c10640a) : false;
            if (z11 && c1466s0.f5913e && (c1433h0 == c1433h1 || ((c1433h0M3184t = c1433h0.m3184t()) != null && c1433h0M3184t.m3151F() && c1466s0.f5926r.f5884k2))) {
                if (c1433h0 == c1433h1) {
                    if (c1433h0.f5760m2 == EnumC1427f0.NotUsed) {
                        c1433h0.m3172g();
                    }
                    C1433h0 c1433h0M3184t2 = c1433h0.m3184t();
                    if (c1433h0M3184t2 == null || (c1471u = (C1471u) c1433h0M3184t2.f5763p2.f386c) == null || (placementScope = c1471u.f5950L) == null) {
                        placementScope = ((C3790r) AbstractC1442k0.m3248a(c1433h0)).getPlacementScope();
                    }
                    AbstractC0053r0.m129f(placementScope, c1466s0.f5926r, 0, 0);
                } else {
                    c1433h0.m3160P();
                }
                ((C10629d) this.f5977e.f202b).m19930b(c1433h0);
                c1433h0.f5771w2 = true;
            }
            zM3322b = zM3323c;
        }
        m3326d();
        return zM3322b;
    }

    /* JADX INFO: renamed from: m */
    public final void m3334m(C1433h0 c1433h0) {
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                C1433h0 c1433h1 = (C1433h0) objArr[i12];
                if (m3324h(c1433h1)) {
                    if (AbstractC1426f.m3133r(c1433h1)) {
                        m3335n(c1433h1, true);
                    } else {
                        m3334m(c1433h1);
                    }
                }
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3335n(C1433h0 c1433h0, boolean z9) {
        C10640a c10640a;
        if (c1433h0.f5772x2) {
            return;
        }
        if (c1433h0 == this.f5973a) {
            c10640a = this.f5981i;
            AbstractC6405j.m14275c(c10640a);
        } else {
            c10640a = null;
        }
        if (z9) {
            m3322b(c1433h0, c10640a);
        } else {
            m3323c(c1433h0, c10640a);
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m3336o(C1433h0 c1433h0, boolean z9) {
        C1466s0 c1466s0 = c1433h0.f5764q2;
        C1466s0 c1466s1 = c1433h0.f5764q2;
        int i11 = AbstractC1484y0.f5971a[c1466s0.f5911c.ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3 || i11 == 4) {
                this.f5980h.m19930b(new C1481x0(c1433h0, false, z9));
            } else {
                if (i11 != 5) {
                    throw new C0436e0(7);
                }
                if (!c1466s1.f5912d || z9) {
                    c1466s1.f5912d = true;
                    if (c1433h0.f5772x2 || (!c1433h0.m3151F() && (!c1466s1.f5912d || !m3324h(c1433h0)))) {
                        return false;
                    }
                    C1433h0 c1433h0M3184t = c1433h0.m3184t();
                    if (c1433h0M3184t == null || !c1433h0M3184t.f5764q2.f5912d) {
                        this.f5974b.m284t(c1433h0, false);
                    }
                    if (!this.f5976d) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m3337p(long j11) {
        C10640a c10640a = this.f5981i;
        if (c10640a == null ? false : C10640a.m19959b(c10640a.f42514a, j11)) {
            return;
        }
        if (this.f5975c) {
            AbstractC12687ve.m22202a("updateRootConstraints called while measuring");
            throw null;
        }
        this.f5981i = new C10640a(j11);
        C1433h0 c1433h0 = this.f5973a;
        C1433h0 c1433h1 = c1433h0.f5751c;
        C1466s0 c1466s0 = c1433h0.f5764q2;
        if (c1433h1 != null) {
            c1466s0.f5915g = true;
        }
        c1466s0.f5912d = true;
        this.f5974b.m284t(c1433h0, c1433h1 != null);
    }
}
