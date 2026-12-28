package sz;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.math.BigInteger;
import java.util.Date;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8749e1;
import p410qz.C8756h;
import p410qz.C8762j;
import p410qz.C8768l;
import p410qz.C8790s0;
import p410qz.C8805x0;

/* JADX INFO: renamed from: sz.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9594f extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final BigInteger f39642a;

    /* JADX INFO: renamed from: b */
    public final String f39643b;

    /* JADX INFO: renamed from: c */
    public final C8762j f39644c;

    /* JADX INFO: renamed from: d */
    public final C8762j f39645d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8786r f39646e;

    /* JADX INFO: renamed from: f */
    public final String f39647f;

    public C9594f(BigInteger bigInteger, String str, Date date, Date date2, byte[] bArr) {
        this.f39642a = bigInteger;
        this.f39643b = str;
        this.f39644c = new C8790s0(date);
        this.f39645d = new C8790s0(date2);
        this.f39646e = new C8805x0(AbstractC1064d.m2647h(bArr));
        this.f39647f = null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(6);
        c8756h.m17969a(new C8768l(this.f39642a));
        c8756h.m17969a(new C8749e1(this.f39643b));
        c8756h.m17969a(this.f39644c);
        c8756h.m17969a(this.f39645d);
        c8756h.m17969a(this.f39646e);
        String str = this.f39647f;
        if (str != null) {
            c8756h.m17969a(new C8749e1(str));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX INFO: renamed from: q */
    public final byte[] m18723q() {
        return AbstractC1064d.m2647h(this.f39646e.f36714a);
    }

    public C9594f(AbstractC8801w abstractC8801w) {
        this.f39642a = C8768l.m17994B(abstractC8801w.mo18042F(0)).m17999D();
        this.f39643b = AbstractC1071k.m2674b(C8749e1.m17965B(abstractC8801w.mo18042F(1)).f36639a);
        this.f39644c = C8762j.m17978F(abstractC8801w.mo18042F(2));
        this.f39645d = C8762j.m17978F(abstractC8801w.mo18042F(3));
        this.f39646e = AbstractC8786r.m18027B(abstractC8801w.mo18042F(4));
        this.f39647f = abstractC8801w.size() == 6 ? AbstractC1071k.m2674b(C8749e1.m17965B(abstractC8801w.mo18042F(5)).f36639a) : null;
    }
}
