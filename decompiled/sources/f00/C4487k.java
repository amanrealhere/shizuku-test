package f00;

import java.math.BigInteger;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4487k extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8768l f22048a;

    /* JADX INFO: renamed from: b */
    public C8768l f22049b;

    /* JADX INFO: renamed from: c */
    public C8768l f22050c;

    public C4487k(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f22048a = new C8768l(bigInteger);
        this.f22049b = new C8768l(bigInteger2);
        this.f22050c = new C8768l(bigInteger3);
    }

    /* JADX INFO: renamed from: q */
    public static C4487k m11903q(Object obj) {
        if (obj instanceof C4487k) {
            return (C4487k) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4487k c4487k = new C4487k();
        if (abstractC8801wM18046D.size() != 3) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c4487k.f22048a = C8768l.m17994B(enumerationMo18043G.nextElement());
        c4487k.f22049b = C8768l.m17994B(enumerationMo18043G.nextElement());
        c4487k.f22050c = C8768l.m17994B(enumerationMo18043G.nextElement());
        return c4487k;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f22048a);
        c8756h.m17969a(this.f22049b);
        c8756h.m17969a(this.f22050c);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
