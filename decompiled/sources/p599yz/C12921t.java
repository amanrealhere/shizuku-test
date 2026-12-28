package p599yz;

import java.math.BigInteger;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: yz.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C12921t extends AbstractC8774n {

    /* JADX INFO: renamed from: H */
    public BigInteger f47802H;

    /* JADX INFO: renamed from: L */
    public BigInteger f47803L;

    /* JADX INFO: renamed from: M */
    public AbstractC8801w f47804M = null;

    /* JADX INFO: renamed from: a */
    public BigInteger f47805a = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: b */
    public BigInteger f47806b;

    /* JADX INFO: renamed from: c */
    public BigInteger f47807c;

    /* JADX INFO: renamed from: d */
    public BigInteger f47808d;

    /* JADX INFO: renamed from: e */
    public BigInteger f47809e;

    /* JADX INFO: renamed from: f */
    public BigInteger f47810f;

    /* JADX INFO: renamed from: s */
    public BigInteger f47811s;

    public C12921t(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f47806b = bigInteger;
        this.f47807c = bigInteger2;
        this.f47808d = bigInteger3;
        this.f47809e = bigInteger4;
        this.f47810f = bigInteger5;
        this.f47811s = bigInteger6;
        this.f47802H = bigInteger7;
        this.f47803L = bigInteger8;
    }

    /* JADX INFO: renamed from: q */
    public static C12921t m22413q(Object obj) {
        if (obj instanceof C12921t) {
            return (C12921t) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12921t c12921t = new C12921t();
        c12921t.f47804M = null;
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        C8768l c8768l = (C8768l) enumerationMo18043G.nextElement();
        int iM18002H = c8768l.m18002H();
        if (iM18002H < 0 || iM18002H > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        c12921t.f47805a = c8768l.m17999D();
        c12921t.f47806b = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        c12921t.f47807c = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        c12921t.f47808d = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        c12921t.f47809e = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        c12921t.f47810f = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        c12921t.f47811s = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        c12921t.f47802H = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        c12921t.f47803L = ((C8768l) enumerationMo18043G.nextElement()).m17999D();
        if (enumerationMo18043G.hasMoreElements()) {
            c12921t.f47804M = (AbstractC8801w) enumerationMo18043G.nextElement();
        }
        return c12921t;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(10);
        c8756h.m17969a(new C8768l(this.f47805a));
        c8756h.m17969a(new C8768l(this.f47806b));
        c8756h.m17969a(new C8768l(this.f47807c));
        c8756h.m17969a(new C8768l(this.f47808d));
        c8756h.m17969a(new C8768l(this.f47809e));
        c8756h.m17969a(new C8768l(this.f47810f));
        c8756h.m17969a(new C8768l(this.f47811s));
        c8756h.m17969a(new C8768l(this.f47802H));
        c8756h.m17969a(new C8768l(this.f47803L));
        AbstractC8801w abstractC8801w = this.f47804M;
        if (abstractC8801w != null) {
            c8756h.m17969a(abstractC8801w);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
