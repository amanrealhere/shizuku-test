package p599yz;

import f00.C4469b;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: yz.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C12912k extends AbstractC8774n implements InterfaceC12916o {

    /* JADX INFO: renamed from: a */
    public C12909h f47705a;

    /* JADX INFO: renamed from: b */
    public C12908g f47706b;

    public C12912k(C12909h c12909h, C12908g c12908g) {
        this.f47705a = c12909h;
        this.f47706b = c12908g;
    }

    /* JADX INFO: renamed from: q */
    public static C12912k m22401q(Object obj) {
        C12909h c12909h;
        if (obj instanceof C12912k) {
            return (C12912k) obj;
        }
        C12908g c12908g = null;
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12912k c12912k = new C12912k();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(((InterfaceC8753g) enumerationMo18043G.nextElement()).mo2505f());
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D2.mo18042F(0);
        C8783q c8783q = InterfaceC12916o.f47770j1;
        if (interfaceC8753gMo18042F.equals(c8783q)) {
            c12909h = new C12909h(c8783q, C12913l.m22402q(abstractC8801wM18046D2.mo18042F(1)));
        } else {
            AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(abstractC8801wM18046D2);
            c12909h = new C12909h();
            c12909h.f47698a = C4469b.m11870q(abstractC8801wM18046D3);
        }
        c12912k.f47705a = c12909h;
        Object objNextElement = enumerationMo18043G.nextElement();
        if (objNextElement instanceof C12908g) {
            c12908g = (C12908g) objNextElement;
        } else if (objNextElement != null) {
            AbstractC8801w abstractC8801wM18046D4 = AbstractC8801w.m18046D(objNextElement);
            c12908g = new C12908g();
            c12908g.f47697a = C4469b.m11870q(abstractC8801wM18046D4);
        }
        c12912k.f47706b = c12908g;
        return c12912k;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f47705a, this.f47706b);
    }
}
