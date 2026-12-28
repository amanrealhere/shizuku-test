package sz;

import b50.AbstractC1071k;
import f00.C4469b;
import java.math.BigInteger;
import java.util.Date;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8749e1;
import p410qz.C8756h;
import p410qz.C8762j;
import p410qz.C8768l;
import p410qz.C8790s0;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: sz.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9597i extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final BigInteger f39651a;

    /* JADX INFO: renamed from: b */
    public final C4469b f39652b;

    /* JADX INFO: renamed from: c */
    public final C8762j f39653c;

    /* JADX INFO: renamed from: d */
    public final C8762j f39654d;

    /* JADX INFO: renamed from: e */
    public final C9595g f39655e;

    /* JADX INFO: renamed from: f */
    public final String f39656f;

    public C9597i(C4469b c4469b, Date date, Date date2, C9595g c9595g) {
        this.f39651a = BigInteger.valueOf(1L);
        this.f39652b = c4469b;
        this.f39653c = new C8790s0(date);
        this.f39654d = new C8790s0(date2);
        this.f39655e = c9595g;
        this.f39656f = null;
    }

    /* JADX INFO: renamed from: q */
    public static C9597i m18724q(Object obj) {
        if (obj instanceof C9597i) {
            return (C9597i) obj;
        }
        if (obj != null) {
            return new C9597i(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(6);
        c8756h.m17969a(new C8768l(this.f39651a));
        c8756h.m17969a(this.f39652b);
        c8756h.m17969a(this.f39653c);
        c8756h.m17969a(this.f39654d);
        c8756h.m17969a(this.f39655e);
        String str = this.f39656f;
        if (str != null) {
            c8756h.m17969a(new C8749e1(str));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9597i(AbstractC8801w abstractC8801w) {
        C9595g c9595g;
        this.f39651a = C8768l.m17994B(abstractC8801w.mo18042F(0)).m17999D();
        this.f39652b = C4469b.m11870q(abstractC8801w.mo18042F(1));
        this.f39653c = C8762j.m17978F(abstractC8801w.mo18042F(2));
        this.f39654d = C8762j.m17978F(abstractC8801w.mo18042F(3));
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(4);
        if (interfaceC8753gMo18042F instanceof C9595g) {
            c9595g = (C9595g) interfaceC8753gMo18042F;
        } else {
            c9595g = interfaceC8753gMo18042F != null ? new C9595g(AbstractC8801w.m18046D(interfaceC8753gMo18042F)) : null;
        }
        this.f39655e = c9595g;
        this.f39656f = abstractC8801w.size() == 6 ? AbstractC1071k.m2674b(C8749e1.m17965B(abstractC8801w.mo18042F(5)).f36639a) : null;
    }
}
