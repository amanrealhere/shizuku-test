package f00;

import b50.AbstractC1068h;
import d00.C3688d;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: f00.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4488k0 extends AbstractC8774n {

    /* JADX INFO: renamed from: H */
    public C4478f0 f22051H;

    /* JADX INFO: renamed from: L */
    public AbstractC8741c f22052L;

    /* JADX INFO: renamed from: M */
    public AbstractC8741c f22053M;

    /* JADX INFO: renamed from: Q */
    public C4499r f22054Q;

    /* JADX INFO: renamed from: a */
    public AbstractC8801w f22055a;

    /* JADX INFO: renamed from: b */
    public C8768l f22056b;

    /* JADX INFO: renamed from: c */
    public C8768l f22057c;

    /* JADX INFO: renamed from: d */
    public C4469b f22058d;

    /* JADX INFO: renamed from: e */
    public C3688d f22059e;

    /* JADX INFO: renamed from: f */
    public C4492m0 f22060f;

    /* JADX INFO: renamed from: s */
    public C3688d f22061s;

    /* JADX INFO: renamed from: q */
    public static C4488k0 m11904q(Object obj) {
        int i11;
        boolean z9;
        boolean z11;
        C4492m0 c4492m0;
        if (obj instanceof C4488k0) {
            return (C4488k0) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4488k0 c4488k0 = new C4488k0();
        c4488k0.f22055a = abstractC8801wM18046D;
        if (abstractC8801wM18046D.mo18042F(0) instanceof AbstractC8808z) {
            c4488k0.f22056b = (C8768l) C8768l.f36672c.m2707Q0((AbstractC8808z) abstractC8801wM18046D.mo18042F(0), true);
            i11 = 0;
        } else {
            c4488k0.f22056b = C8768l.f36674e;
            i11 = -1;
        }
        if (c4488k0.f22056b.m18000E(0)) {
            z11 = false;
            z9 = true;
        } else if (c4488k0.f22056b.m18000E(1)) {
            z9 = false;
            z11 = true;
        } else {
            if (!c4488k0.f22056b.m18000E(2)) {
                m11905r("version number not recognised");
                throw null;
            }
            z9 = false;
            z11 = false;
        }
        c4488k0.f22057c = C8768l.m17994B(abstractC8801wM18046D.mo18042F(i11 + 1));
        c4488k0.f22058d = C4469b.m11870q(abstractC8801wM18046D.mo18042F(i11 + 2));
        C3688d c3688dM10913q = C3688d.m10913q(abstractC8801wM18046D.mo18042F(i11 + 3));
        c4488k0.f22059e = c3688dM10913q;
        if (c3688dM10913q.f19788d.length == 0) {
            m11905r("certificate issuer is an empty distinguished name");
            throw null;
        }
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(i11 + 4);
        if (interfaceC8753gMo18042F instanceof C4492m0) {
            c4492m0 = (C4492m0) interfaceC8753gMo18042F;
        } else {
            c4492m0 = interfaceC8753gMo18042F != null ? new C4492m0(AbstractC8801w.m18046D(interfaceC8753gMo18042F)) : null;
        }
        c4488k0.f22060f = c4492m0;
        c4488k0.f22061s = C3688d.m10913q(abstractC8801wM18046D.mo18042F(i11 + 5));
        int i12 = i11 + 6;
        c4488k0.f22051H = C4478f0.m11895q(abstractC8801wM18046D.mo18042F(i12));
        int size = (abstractC8801wM18046D.size() - i12) - 1;
        if (size != 0 && z9) {
            m11905r("version 1 certificate contains extra data");
            throw null;
        }
        while (size > 0) {
            AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8801wM18046D.mo18042F(i12 + size);
            int i13 = abstractC8808z.f36750c;
            C8735a c8735a = AbstractC8741c.f36623b;
            if (i13 == 1) {
                AbstractC11757i7.m21070a(abstractC8808z);
                AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C);
                c4488k0.f22052L = (AbstractC8741c) abstractC8792tM18058C;
            } else if (i13 == 2) {
                AbstractC11757i7.m21070a(abstractC8808z);
                AbstractC8792t abstractC8792tM18058C2 = abstractC8808z.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C2);
                c4488k0.f22053M = (AbstractC8741c) abstractC8792tM18058C2;
            } else {
                if (i13 != 3) {
                    m11905r("Unknown tag encountered in structure: " + abstractC8808z.f36750c);
                    throw null;
                }
                if (z11) {
                    m11905r("version 2 certificate cannot contain extensions");
                    throw null;
                }
                AbstractC11757i7.m21070a(abstractC8808z);
                C8735a c8735a2 = AbstractC8801w.f36739b;
                AbstractC8792t abstractC8792tM18058C3 = abstractC8808z.m18058C(true, c8735a2);
                c8735a2.m2700J0(abstractC8792tM18058C3);
                c4488k0.f22054Q = C4499r.m11919s((AbstractC8801w) abstractC8792tM18058C3);
            }
            size--;
        }
        return c4488k0;
    }

    /* JADX INFO: renamed from: r */
    public static void m11905r(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        if (this.f22055a == null || (AbstractC1068h.m2668b("org.bouncycastle.x509.allow_non-der_tbscert") != null && !AbstractC1068h.m2669c("org.bouncycastle.x509.allow_non-der_tbscert"))) {
            C8756h c8756h = new C8756h(10);
            if (!this.f22056b.m18000E(0)) {
                c8756h.m17969a(new C8746d1(true, 0, this.f22056b));
            }
            c8756h.m17969a(this.f22057c);
            c8756h.m17969a(this.f22058d);
            c8756h.m17969a(this.f22059e);
            c8756h.m17969a(this.f22060f);
            c8756h.m17969a(this.f22061s);
            c8756h.m17969a(this.f22051H);
            AbstractC8741c abstractC8741c = this.f22052L;
            if (abstractC8741c != null) {
                c8756h.m17969a(new C8746d1(false, 1, abstractC8741c));
            }
            AbstractC8741c abstractC8741c2 = this.f22053M;
            if (abstractC8741c2 != null) {
                c8756h.m17969a(new C8746d1(false, 2, abstractC8741c2));
            }
            C4499r c4499r = this.f22054Q;
            if (c4499r != null) {
                c8756h.m17969a(new C8746d1(true, 3, c4499r));
            }
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            return c8737a1;
        }
        return this.f22055a;
    }
}
