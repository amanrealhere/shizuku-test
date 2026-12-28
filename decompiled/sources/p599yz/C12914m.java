package p599yz;

import f00.C4469b;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: yz.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C12914m extends AbstractC8774n implements InterfaceC12916o {

    /* JADX INFO: renamed from: a */
    public C4469b f47712a;

    /* JADX INFO: renamed from: b */
    public C4469b f47713b;

    /* JADX INFO: renamed from: q */
    public static C12914m m22406q(Object obj) {
        if (obj instanceof C12914m) {
            return (C12914m) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12914m c12914m = new C12914m();
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(((InterfaceC8753g) enumerationMo18043G.nextElement()).mo2505f());
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D2.mo18042F(0);
        C8783q c8783q = InterfaceC12916o.f47770j1;
        if (interfaceC8753gMo18042F.equals(c8783q)) {
            c12914m.f47712a = new C4469b(c8783q, C12913l.m22402q(abstractC8801wM18046D2.mo18042F(1)));
        } else {
            c12914m.f47712a = C4469b.m11870q(abstractC8801wM18046D2);
        }
        c12914m.f47713b = C4469b.m11870q(enumerationMo18043G.nextElement());
        return c12914m;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f47712a, this.f47713b);
    }
}
