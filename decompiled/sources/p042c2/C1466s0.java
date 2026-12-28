package p042c2;

import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0069z0;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: c2.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1466s0 {

    /* JADX INFO: renamed from: a */
    public final C1433h0 f5909a;

    /* JADX INFO: renamed from: b */
    public boolean f5910b;

    /* JADX INFO: renamed from: d */
    public boolean f5912d;

    /* JADX INFO: renamed from: e */
    public boolean f5913e;

    /* JADX INFO: renamed from: f */
    public boolean f5914f;

    /* JADX INFO: renamed from: g */
    public boolean f5915g;

    /* JADX INFO: renamed from: h */
    public boolean f5916h;

    /* JADX INFO: renamed from: i */
    public boolean f5917i;

    /* JADX INFO: renamed from: j */
    public int f5918j;

    /* JADX INFO: renamed from: k */
    public int f5919k;

    /* JADX INFO: renamed from: l */
    public boolean f5920l;

    /* JADX INFO: renamed from: m */
    public boolean f5921m;

    /* JADX INFO: renamed from: n */
    public int f5922n;

    /* JADX INFO: renamed from: o */
    public boolean f5923o;

    /* JADX INFO: renamed from: p */
    public boolean f5924p;

    /* JADX INFO: renamed from: q */
    public int f5925q;

    /* JADX INFO: renamed from: s */
    public C1454o0 f5927s;

    /* JADX INFO: renamed from: c */
    public EnumC1421d0 f5911c = EnumC1421d0.Idle;

    /* JADX INFO: renamed from: r */
    public final C1460q0 f5926r = new C1460q0(this);

    /* JADX INFO: renamed from: t */
    public long f5928t = AbstractC12324ba.m21847b(0, 0, 15);

    /* JADX INFO: renamed from: u */
    public final C0069z0 f5929u = new C0069z0(6, this);

    public C1466s0(C1433h0 c1433h0) {
        this.f5909a = c1433h0;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1440j1 m3295a() {
        return (AbstractC1440j1) this.f5909a.f5763p2.f387d;
    }

    /* JADX INFO: renamed from: b */
    public final void m3296b(int i11) {
        int i12 = this.f5922n;
        this.f5922n = i11;
        if ((i12 == 0) != (i11 == 0)) {
            C1433h0 c1433h0M3184t = this.f5909a.m3184t();
            C1466s0 c1466s0 = c1433h0M3184t != null ? c1433h0M3184t.f5764q2 : null;
            if (c1466s0 != null) {
                if (i11 == 0) {
                    c1466s0.m3296b(c1466s0.f5922n - 1);
                } else {
                    c1466s0.m3296b(c1466s0.f5922n + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3297c(int i11) {
        int i12 = this.f5925q;
        this.f5925q = i11;
        if ((i12 == 0) != (i11 == 0)) {
            C1433h0 c1433h0M3184t = this.f5909a.m3184t();
            C1466s0 c1466s0 = c1433h0M3184t != null ? c1433h0M3184t.f5764q2 : null;
            if (c1466s0 != null) {
                if (i11 == 0) {
                    c1466s0.m3297c(c1466s0.f5925q - 1);
                } else {
                    c1466s0.m3297c(c1466s0.f5925q + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3298d(boolean z9) {
        if (this.f5921m != z9) {
            this.f5921m = z9;
            if (z9 && !this.f5920l) {
                m3296b(this.f5922n + 1);
            } else {
                if (z9 || this.f5920l) {
                    return;
                }
                m3296b(this.f5922n - 1);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3299e(boolean z9) {
        if (this.f5920l != z9) {
            this.f5920l = z9;
            if (z9 && !this.f5921m) {
                m3296b(this.f5922n + 1);
            } else {
                if (z9 || this.f5921m) {
                    return;
                }
                m3296b(this.f5922n - 1);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3300f(boolean z9) {
        if (this.f5924p != z9) {
            this.f5924p = z9;
            if (z9 && !this.f5923o) {
                m3297c(this.f5925q + 1);
            } else {
                if (z9 || this.f5923o) {
                    return;
                }
                m3297c(this.f5925q - 1);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3301g(boolean z9) {
        if (this.f5923o != z9) {
            this.f5923o = z9;
            if (z9 && !this.f5924p) {
                m3297c(this.f5925q + 1);
            } else {
                if (z9 || this.f5924p) {
                    return;
                }
                m3297c(this.f5925q - 1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3302h() {
        C1460q0 c1460q0 = this.f5926r;
        C1466s0 c1466s0 = c1460q0.f5898x2;
        Object obj = c1460q0.f5882i2;
        C1433h0 c1433h0 = this.f5909a;
        if ((obj != null || c1466s0.m3295a().mo89B() != null) && c1460q0.f5881h2) {
            c1460q0.f5881h2 = false;
            c1460q0.f5882i2 = c1466s0.m3295a().mo89B();
            C1433h0 c1433h0M3184t = c1433h0.m3184t();
            if (c1433h0M3184t != null) {
                C1433h0.m3144T(c1433h0M3184t, false, 7);
            }
        }
        C1454o0 c1454o0 = this.f5927s;
        if (c1454o0 != null) {
            C1466s0 c1466s1 = c1454o0.f5861p2;
            if (c1454o0.f5859n2 == null) {
                AbstractC1478w0 abstractC1478w0Mo3078z0 = c1466s1.m3295a().mo3078z0();
                AbstractC6405j.m14275c(abstractC1478w0Mo3078z0);
                if (abstractC1478w0Mo3078z0.f5963X.mo89B() == null) {
                    return;
                }
            }
            if (c1454o0.f5858m2) {
                c1454o0.f5858m2 = false;
                AbstractC1478w0 abstractC1478w0Mo3078z1 = c1466s1.m3295a().mo3078z0();
                AbstractC6405j.m14275c(abstractC1478w0Mo3078z1);
                c1454o0.f5859n2 = abstractC1478w0Mo3078z1.f5963X.mo89B();
                if (AbstractC1426f.m3133r(c1433h0)) {
                    C1433h0 c1433h0M3184t2 = c1433h0.m3184t();
                    if (c1433h0M3184t2 != null) {
                        C1433h0.m3144T(c1433h0M3184t2, false, 7);
                        return;
                    }
                    return;
                }
                C1433h0 c1433h0M3184t3 = c1433h0.m3184t();
                if (c1433h0M3184t3 != null) {
                    C1433h0.m3143R(c1433h0M3184t3, false, 7);
                }
            }
        }
    }
}
