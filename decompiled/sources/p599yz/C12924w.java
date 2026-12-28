package p599yz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8740b1;
import p410qz.C8756h;
import p410qz.C8773m1;
import p410qz.C8779o1;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: yz.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C12924w extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f47822a;

    /* JADX INFO: renamed from: b */
    public AbstractC8774n f47823b;

    /* JADX INFO: renamed from: c */
    public AbstractC8804x f47824c;

    public C12924w(C8783q c8783q, C8737a1 c8737a1, C8740b1 c8740b1) {
        this.f47822a = c8783q;
        this.f47823b = c8737a1;
        this.f47824c = c8740b1;
    }

    /* JADX INFO: renamed from: q */
    public static C12924w m22416q(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g instanceof C12924w) {
            return (C12924w) interfaceC8753g;
        }
        if (interfaceC8753g == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C12924w c12924w = new C12924w();
        if (abstractC8801wM18046D.size() < 2 || abstractC8801wM18046D.size() > 3) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        c12924w.f47822a = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
        c12924w.f47823b = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(1)).m18059E();
        if (abstractC8801wM18046D.size() == 3) {
            c12924w.f47824c = AbstractC8804x.m18051C(abstractC8801wM18046D.mo18042F(2));
        }
        return c12924w;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f47822a);
        c8756h.m17969a(new C8779o1(true, 0, this.f47823b));
        AbstractC8804x abstractC8804x = this.f47824c;
        if (abstractC8804x != null) {
            c8756h.m17969a(abstractC8804x);
        }
        C8773m1 c8773m1 = new C8773m1(c8756h);
        c8773m1.f36688c = -1;
        return c8773m1;
    }
}
