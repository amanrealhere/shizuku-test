package p599yz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8783q;

/* JADX INFO: renamed from: yz.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12903b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f47686a;

    /* JADX INFO: renamed from: b */
    public AbstractC8774n f47687b;

    /* JADX INFO: renamed from: q */
    public static C12903b m22395q(AbstractC8774n abstractC8774n) {
        if (abstractC8774n instanceof C12903b) {
            return (C12903b) abstractC8774n;
        }
        if (abstractC8774n == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8774n);
        C12903b c12903b = new C12903b();
        c12903b.f47686a = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
        c12903b.f47687b = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(1)).m18059E();
        return c12903b;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8737a1 c8737a1 = new C8737a1(this.f47686a, new C8746d1(true, 0, this.f47687b));
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
