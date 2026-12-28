package p599yz;

import b50.AbstractC1062b;
import f00.C4469b;
import java.util.Enumeration;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8778o0;
import p410qz.C8805x0;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: yz.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C12918q extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8768l f47789a;

    /* JADX INFO: renamed from: b */
    public C4469b f47790b;

    /* JADX INFO: renamed from: c */
    public AbstractC8786r f47791c;

    /* JADX INFO: renamed from: d */
    public AbstractC8804x f47792d;

    /* JADX INFO: renamed from: e */
    public AbstractC8741c f47793e;

    public C12918q(C4469b c4469b, AbstractC8774n abstractC8774n, AbstractC8804x abstractC8804x, byte[] bArr) {
        this(c4469b, abstractC8774n.mo2505f().m18007m("DER"), abstractC8804x, bArr);
    }

    /* JADX INFO: renamed from: q */
    public static C12918q m22409q(Object obj) {
        if (obj instanceof C12918q) {
            return (C12918q) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12918q c12918q = new C12918q();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        C8768l c8768lM17994B = C8768l.m17994B(enumerationMo18043G.nextElement());
        c12918q.f47789a = c8768lM17994B;
        int iM18002H = c8768lM17994B.m18002H();
        if (iM18002H < 0 || iM18002H > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        c12918q.f47790b = C4469b.m11870q(enumerationMo18043G.nextElement());
        c12918q.f47791c = AbstractC8786r.m18027B(enumerationMo18043G.nextElement());
        int i11 = -1;
        while (enumerationMo18043G.hasMoreElements()) {
            AbstractC8808z abstractC8808z = (AbstractC8808z) enumerationMo18043G.nextElement();
            int i12 = abstractC8808z.f36750c;
            if (i12 <= i11) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (i12 == 0) {
                AbstractC11757i7.m21070a(abstractC8808z);
                C8735a c8735a = AbstractC8804x.f36744c;
                AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C);
                c12918q.f47792d = (AbstractC8804x) abstractC8792tM18058C;
            } else {
                if (i12 != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (iM18002H < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                AbstractC11757i7.m21070a(abstractC8808z);
                C8735a c8735a2 = AbstractC8741c.f36623b;
                AbstractC8792t abstractC8792tM18058C2 = abstractC8808z.m18058C(false, c8735a2);
                c8735a2.m2700J0(abstractC8792tM18058C2);
                c12918q.f47793e = (AbstractC8741c) abstractC8792tM18058C2;
            }
            i11 = i12;
        }
        return c12918q;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(5);
        c8756h.m17969a(this.f47789a);
        c8756h.m17969a(this.f47790b);
        c8756h.m17969a(this.f47791c);
        AbstractC8804x abstractC8804x = this.f47792d;
        if (abstractC8804x != null) {
            c8756h.m17969a(new C8746d1(false, 0, abstractC8804x));
        }
        AbstractC8741c abstractC8741c = this.f47793e;
        if (abstractC8741c != null) {
            c8756h.m17969a(new C8746d1(false, 1, abstractC8741c));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC8786r m22410r() {
        return new C8805x0(this.f47791c.f36714a);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC8792t m22411s() {
        return AbstractC8792t.m18030y(this.f47791c.f36714a);
    }

    public C12918q(C4469b c4469b, byte[] bArr, AbstractC8804x abstractC8804x, byte[] bArr2) {
        this.f47789a = new C8768l(bArr2 != null ? AbstractC1062b.f4800b : AbstractC1062b.f4799a);
        this.f47790b = c4469b;
        this.f47791c = new C8805x0(bArr);
        this.f47792d = abstractC8804x;
        this.f47793e = bArr2 == null ? null : new C8778o0(bArr2, 0);
    }
}
