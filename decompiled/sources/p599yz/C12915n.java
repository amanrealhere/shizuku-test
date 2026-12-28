package p599yz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8768l;

/* JADX INFO: renamed from: yz.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C12915n extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8768l f47714a;

    /* JADX INFO: renamed from: b */
    public AbstractC8786r f47715b;

    /* JADX INFO: renamed from: q */
    public static C12915n m22407q(Object obj) {
        if (obj instanceof C12915n) {
            return (C12915n) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C12915n c12915n = new C12915n();
        c12915n.f47715b = (AbstractC8786r) abstractC8801wM18046D.mo18042F(0);
        c12915n.f47714a = C8768l.m17994B(abstractC8801wM18046D.mo18042F(1));
        return c12915n;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f47715b, this.f47714a);
    }
}
