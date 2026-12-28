package f00;

import java.math.BigInteger;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: f00.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C4502u extends AbstractC8774n {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f22126d = 0;

    /* JADX INFO: renamed from: a */
    public C4500s f22127a;

    /* JADX INFO: renamed from: b */
    public C8768l f22128b;

    /* JADX INFO: renamed from: c */
    public C8768l f22129c;

    static {
        BigInteger.valueOf(0L);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f22127a);
        C8768l c8768l = this.f22128b;
        if (c8768l != null && !c8768l.m18000E(0)) {
            c8756h.m17969a(new C8746d1(false, 0, c8768l));
        }
        C8768l c8768l2 = this.f22129c;
        if (c8768l2 != null) {
            c8756h.m17969a(new C8746d1(false, 1, c8768l2));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
