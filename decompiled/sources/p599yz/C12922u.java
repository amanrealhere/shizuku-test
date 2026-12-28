package p599yz;

import java.math.BigInteger;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8768l;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: yz.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C12922u extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public BigInteger f47812a;

    /* JADX INFO: renamed from: b */
    public BigInteger f47813b;

    public C12922u(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f47812a = bigInteger;
        this.f47813b = bigInteger2;
    }

    /* JADX INFO: renamed from: q */
    public static C12922u m22414q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792t);
        C12922u c12922u = new C12922u();
        if (abstractC8801wM18046D.size() != 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c12922u.f47812a = C8768l.m17994B(enumerationMo18043G.nextElement()).m17998C();
        c12922u.f47813b = C8768l.m17994B(enumerationMo18043G.nextElement()).m17998C();
        return c12922u;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8737a1 c8737a1 = new C8737a1(new C8768l(this.f47812a), new C8768l(this.f47813b));
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
