package p599yz;

import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8799v0;
import p545x9.AbstractC11757i7;
import w10.InterfaceC10920b;

/* JADX INFO: renamed from: yz.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C12923v extends AbstractC8774n {

    /* JADX INFO: renamed from: H */
    public static final C8768l f47814H;

    /* JADX INFO: renamed from: e */
    public static final C4469b f47815e;

    /* JADX INFO: renamed from: f */
    public static final C4469b f47816f;

    /* JADX INFO: renamed from: s */
    public static final C8768l f47817s;

    /* JADX INFO: renamed from: a */
    public C4469b f47818a;

    /* JADX INFO: renamed from: b */
    public C4469b f47819b;

    /* JADX INFO: renamed from: c */
    public C8768l f47820c;

    /* JADX INFO: renamed from: d */
    public C8768l f47821d;

    static {
        C4469b c4469b = new C4469b(InterfaceC10920b.f43526f, C8799v0.f36735b);
        f47815e = c4469b;
        f47816f = new C4469b(InterfaceC12916o.f47741T0, c4469b);
        f47817s = C8768l.m17997K(20);
        f47814H = C8768l.f36675f;
    }

    public C12923v(C4469b c4469b, C4469b c4469b2, C8768l c8768l, C8768l c8768l2) {
        this.f47818a = c4469b;
        this.f47819b = c4469b2;
        this.f47820c = c8768l;
        this.f47821d = c8768l2;
    }

    /* JADX INFO: renamed from: q */
    public static C12923v m22415q(Object obj) {
        if (obj instanceof C12923v) {
            return (C12923v) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12923v c12923v = new C12923v();
        c12923v.f47818a = f47815e;
        c12923v.f47819b = f47816f;
        c12923v.f47820c = f47817s;
        c12923v.f47821d = f47814H;
        for (int i11 = 0; i11 != abstractC8801wM18046D.size(); i11++) {
            AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8801wM18046D.mo18042F(i11);
            int i12 = abstractC8808z.f36750c;
            C8735a c8735a = AbstractC8801w.f36739b;
            if (i12 == 0) {
                c12923v.f47818a = new C4469b((AbstractC8801w) c8735a.m2707Q0(abstractC8808z, true));
            } else if (i12 == 1) {
                c12923v.f47819b = new C4469b((AbstractC8801w) c8735a.m2707Q0(abstractC8808z, true));
            } else if (i12 == 2) {
                C8735a c8735a2 = C8768l.f36672c;
                AbstractC11757i7.m21070a(abstractC8808z);
                AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(true, c8735a2);
                c8735a2.m2700J0(abstractC8792tM18058C);
                c12923v.f47820c = (C8768l) abstractC8792tM18058C;
            } else {
                if (i12 != 3) {
                    throw new IllegalArgumentException("unknown tag");
                }
                C8735a c8735a3 = C8768l.f36672c;
                AbstractC11757i7.m21070a(abstractC8808z);
                AbstractC8792t abstractC8792tM18058C2 = abstractC8808z.m18058C(true, c8735a3);
                c8735a3.m2700J0(abstractC8792tM18058C2);
                c12923v.f47821d = (C8768l) abstractC8792tM18058C2;
            }
        }
        return c12923v;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8768l c8768l = this.f47821d;
        C8768l c8768l2 = this.f47820c;
        C4469b c4469b = this.f47819b;
        C8756h c8756h = new C8756h(4);
        C4469b c4469b2 = this.f47818a;
        if (!c4469b2.equals(f47815e)) {
            c8756h.m17969a(new C8746d1(true, 0, c4469b2));
        }
        if (!c4469b.equals(f47816f)) {
            c8756h.m17969a(new C8746d1(true, 1, c4469b));
        }
        if (!c8768l2.m18033x(f47817s)) {
            c8756h.m17969a(new C8746d1(true, 2, c8768l2));
        }
        if (!c8768l.m18033x(f47814H)) {
            c8756h.m17969a(new C8746d1(true, 3, c8768l));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
