package s20;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: s20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9393c extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public int f38707a;

    /* JADX INFO: renamed from: b */
    public byte[] f38708b;

    /* JADX INFO: renamed from: c */
    public byte[] f38709c;

    /* JADX INFO: renamed from: d */
    public byte[] f38710d;

    /* JADX INFO: renamed from: e */
    public C9394d f38711e;

    /* JADX INFO: renamed from: q */
    public static C9393c m18532q(AbstractC8792t abstractC8792t) {
        C9394d c9394d = null;
        if (abstractC8792t == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792t);
        C9393c c9393c = new C9393c();
        int iM18002H = C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m18002H();
        c9393c.f38707a = iM18002H;
        if (iM18002H != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        c9393c.f38708b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
        c9393c.f38709c = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(2)).f36714a);
        c9393c.f38710d = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(3)).f36714a);
        if (abstractC8801wM18046D.size() == 5) {
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(4);
            if (interfaceC8753gMo18042F instanceof C9394d) {
                c9394d = (C9394d) interfaceC8753gMo18042F;
            } else if (interfaceC8753gMo18042F != null) {
                AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                c9394d = new C9394d();
                c9394d.f38712a = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D2.mo18042F(0)).f36714a);
            }
            c9393c.f38711e = c9394d;
        }
        return c9393c;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h();
        c8756h.m17969a(C8768l.m17997K(this.f38707a));
        c8756h.m17969a(new C8805x0(this.f38708b));
        c8756h.m17969a(new C8805x0(this.f38709c));
        c8756h.m17969a(new C8805x0(this.f38710d));
        C9394d c9394d = this.f38711e;
        if (c9394d != null) {
            c8756h.m17969a(new C9394d(c9394d.f38712a));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
