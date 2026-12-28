package p599yz;

import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8746d1;
import p410qz.C8754g0;
import p410qz.C8756h;
import p410qz.C8768l;
import p545x9.AbstractC11757i7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: yz.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C12926y extends AbstractC8774n implements InterfaceC12916o {

    /* JADX INFO: renamed from: a */
    public C8768l f47827a;

    /* JADX INFO: renamed from: b */
    public AbstractC8804x f47828b;

    /* JADX INFO: renamed from: c */
    public C12904c f47829c;

    /* JADX INFO: renamed from: d */
    public AbstractC8804x f47830d;

    /* JADX INFO: renamed from: e */
    public AbstractC8804x f47831e;

    /* JADX INFO: renamed from: f */
    public AbstractC8804x f47832f;

    /* JADX INFO: renamed from: q */
    public static C12926y m22418q(AbstractC8801w abstractC8801w) {
        if (abstractC8801w == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8801w);
        C12926y c12926y = new C12926y();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        c12926y.f47827a = (C8768l) enumerationMo18043G.nextElement();
        c12926y.f47828b = (AbstractC8804x) enumerationMo18043G.nextElement();
        c12926y.f47829c = C12904c.m22396q(enumerationMo18043G.nextElement());
        while (enumerationMo18043G.hasMoreElements()) {
            AbstractC8792t abstractC8792t = (AbstractC8792t) enumerationMo18043G.nextElement();
            if (abstractC8792t instanceof AbstractC8808z) {
                AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8792t;
                int i11 = abstractC8808z.f36750c;
                C8735a c8735a = AbstractC8804x.f36744c;
                if (i11 == 0) {
                    AbstractC11757i7.m21070a(abstractC8808z);
                    AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C);
                    c12926y.f47830d = (AbstractC8804x) abstractC8792tM18058C;
                } else {
                    if (i11 != 1) {
                        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "unknown tag value "));
                    }
                    AbstractC11757i7.m21070a(abstractC8808z);
                    AbstractC8792t abstractC8792tM18058C2 = abstractC8808z.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C2);
                    c12926y.f47831e = (AbstractC8804x) abstractC8792tM18058C2;
                }
            } else {
                c12926y.f47832f = (AbstractC8804x) abstractC8792t;
            }
        }
        return c12926y;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(6);
        c8756h.m17969a(this.f47827a);
        c8756h.m17969a(this.f47828b);
        c8756h.m17969a(this.f47829c);
        AbstractC8804x abstractC8804x = this.f47830d;
        if (abstractC8804x != null) {
            c8756h.m17969a(new C8746d1(false, 0, abstractC8804x));
        }
        AbstractC8804x abstractC8804x2 = this.f47831e;
        if (abstractC8804x2 != null) {
            c8756h.m17969a(new C8746d1(false, 1, abstractC8804x2));
        }
        c8756h.m17969a(this.f47832f);
        return new C8754g0(c8756h);
    }
}
