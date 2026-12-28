package b00;

import java.math.BigInteger;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: b00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0967b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public BigInteger f4047a;

    /* JADX INFO: renamed from: b */
    public C0966a f4048b;

    /* JADX INFO: renamed from: c */
    public C8768l f4049c;

    /* JADX INFO: renamed from: d */
    public AbstractC8786r f4050d;

    /* JADX INFO: renamed from: e */
    public C8768l f4051e;

    /* JADX INFO: renamed from: f */
    public AbstractC8786r f4052f;

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(6);
        BigInteger bigInteger = this.f4047a;
        if (bigInteger.compareTo(BigInteger.valueOf(0L)) != 0) {
            c8756h.m17969a(new C8746d1(true, 0, new C8768l(bigInteger)));
        }
        c8756h.m17969a(this.f4048b);
        c8756h.m17969a(this.f4049c);
        c8756h.m17969a(this.f4050d);
        c8756h.m17969a(this.f4051e);
        c8756h.m17969a(this.f4052f);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
