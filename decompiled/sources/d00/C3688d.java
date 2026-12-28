package d00;

import b50.AbstractC1064d;
import e00.C4163b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.InterfaceC8750f;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10107e7;
import p474u9.AbstractC10118f7;

/* JADX INFO: renamed from: d00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3688d extends AbstractC8774n implements InterfaceC8750f {

    /* JADX INFO: renamed from: f */
    public static final C4163b f19784f = C4163b.f21248e;

    /* JADX INFO: renamed from: a */
    public boolean f19785a;

    /* JADX INFO: renamed from: b */
    public int f19786b;

    /* JADX INFO: renamed from: c */
    public AbstractC10107e7 f19787c;

    /* JADX INFO: renamed from: d */
    public C3687c[] f19788d;

    /* JADX INFO: renamed from: e */
    public C8737a1 f19789e;

    public C3688d(AbstractC10107e7 abstractC10107e7, AbstractC8801w abstractC8801w) {
        int size = abstractC8801w.size();
        this.f19787c = abstractC10107e7;
        this.f19788d = new C3687c[size];
        boolean z9 = true;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(i11);
            C3687c c3687cM10910r = C3687c.m10910r(interfaceC8753gMo18042F);
            z9 &= c3687cM10910r == interfaceC8753gMo18042F;
            this.f19788d[i11] = c3687cM10910r;
        }
        this.f19789e = z9 ? (C8737a1) abstractC8801w.mo17943z() : new C8737a1(this.f19788d);
    }

    /* JADX INFO: renamed from: q */
    public static C3688d m10913q(Object obj) {
        if (obj instanceof C3688d) {
            return (C3688d) obj;
        }
        if (obj == null) {
            return null;
        }
        return new C3688d(f19784f, AbstractC8801w.m18046D(obj));
    }

    /* JADX INFO: renamed from: r */
    public static C3688d m10914r(AbstractC10107e7 abstractC10107e7, Object obj) {
        if (!(obj instanceof C3688d)) {
            if (obj != null) {
                return new C3688d(abstractC10107e7, AbstractC8801w.m18046D(obj));
            }
            return null;
        }
        C3688d c3688d = (C3688d) obj;
        C3688d c3688d2 = new C3688d();
        c3688d2.f19787c = abstractC10107e7;
        c3688d2.f19788d = c3688d.f19788d;
        c3688d2.f19789e = c3688d.f19789e;
        return c3688d2;
    }

    @Override // p410qz.AbstractC8774n
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3688d) && !(obj instanceof AbstractC8801w)) {
            return false;
        }
        if (this.f19789e.m18033x(((InterfaceC8753g) obj).mo2505f())) {
            return true;
        }
        try {
            return this.f19787c.mo11566a(this, m10913q(obj));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f19789e;
    }

    @Override // p410qz.AbstractC8774n
    public final int hashCode() {
        if (this.f19785a) {
            return this.f19786b;
        }
        this.f19785a = true;
        this.f19787c.getClass();
        C3687c[] c3687cArrM10915s = m10915s();
        int iM2664y = 0;
        for (int i11 = 0; i11 != c3687cArrM10915s.length; i11++) {
            C3687c c3687c = c3687cArrM10915s[i11];
            if (c3687c.f19783a.f36745a.length > 1) {
                C3685a[] c3685aArrM10912s = c3687c.m10912s();
                for (int i12 = 0; i12 != c3685aArrM10912s.length; i12++) {
                    iM2664y = (iM2664y ^ AbstractC1064d.m2664y(c3685aArrM10912s[i12].f19780a.f36700a)) ^ AbstractC10118f7.m19360c(c3685aArrM10912s[i12].f19781b).hashCode();
                }
            } else {
                C3685a c3685aM10911q = c3687c.m10911q();
                iM2664y = (iM2664y ^ AbstractC1064d.m2664y(c3685aM10911q.f19780a.f36700a)) ^ AbstractC10118f7.m19360c(c3685aM10911q.f19781b).hashCode();
            }
        }
        this.f19786b = iM2664y;
        return iM2664y;
    }

    /* JADX INFO: renamed from: s */
    public final C3687c[] m10915s() {
        return (C3687c[]) this.f19788d.clone();
    }

    public final String toString() {
        return this.f19787c.mo11567c(this);
    }
}
