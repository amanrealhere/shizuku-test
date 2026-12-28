package p599yz;

import java.math.BigInteger;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: yz.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12905d extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8768l f47691a;

    /* JADX INFO: renamed from: b */
    public C8768l f47692b;

    /* JADX INFO: renamed from: c */
    public C8768l f47693c;

    /* JADX INFO: renamed from: q */
    public static C12905d m22397q(Object obj) {
        if (obj instanceof C12905d) {
            return (C12905d) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12905d c12905d = new C12905d();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c12905d.f47691a = C8768l.m17994B(enumerationMo18043G.nextElement());
        c12905d.f47692b = C8768l.m17994B(enumerationMo18043G.nextElement());
        if (enumerationMo18043G.hasMoreElements()) {
            c12905d.f47693c = (C8768l) enumerationMo18043G.nextElement();
            return c12905d;
        }
        c12905d.f47693c = null;
        return c12905d;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f47691a);
        c8756h.m17969a(this.f47692b);
        if (m22398r() != null) {
            c8756h.m17969a(this.f47693c);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX INFO: renamed from: r */
    public final BigInteger m22398r() {
        C8768l c8768l = this.f47693c;
        if (c8768l == null) {
            return null;
        }
        return c8768l.m17998C();
    }
}
