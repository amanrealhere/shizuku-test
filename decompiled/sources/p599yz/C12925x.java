package p599yz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8783q;

/* JADX INFO: renamed from: yz.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C12925x extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f47825a;

    /* JADX INFO: renamed from: b */
    public AbstractC8774n f47826b;

    /* JADX INFO: renamed from: q */
    public static C12925x m22417q(AbstractC8774n abstractC8774n) {
        if (abstractC8774n instanceof C12925x) {
            return (C12925x) abstractC8774n;
        }
        if (abstractC8774n == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8774n);
        C12925x c12925x = new C12925x();
        c12925x.f47825a = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
        c12925x.f47826b = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(1)).m18059E();
        return c12925x;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8737a1 c8737a1 = new C8737a1(this.f47825a, new C8746d1(true, 0, this.f47826b));
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
