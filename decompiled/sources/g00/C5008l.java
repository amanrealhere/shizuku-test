package g00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: g00.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5008l extends AbstractC8774n implements InterfaceC5009m {

    /* JADX INFO: renamed from: a */
    public C8783q f23600a = InterfaceC5009m.f23644y;

    /* JADX INFO: renamed from: b */
    public AbstractC8792t f23601b;

    public C5008l(int i11, int i12, int i13, int i14) {
        InterfaceC8753g interfaceC8753gM17997K;
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(C8768l.m17997K(i11));
        if (i13 == 0) {
            if (i14 != 0) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            c8756h.m17969a(InterfaceC5009m.f23645z);
            interfaceC8753gM17997K = C8768l.m17997K(i12);
        } else {
            if (i13 <= i12 || i14 <= i13) {
                throw new IllegalArgumentException("inconsistent k values");
            }
            c8756h.m17969a(InterfaceC5009m.f23602A);
            C8756h c8756h2 = new C8756h(3);
            c8756h2.m17969a(C8768l.m17997K(i12));
            c8756h2.m17969a(C8768l.m17997K(i13));
            c8756h2.m17969a(C8768l.m17997K(i14));
            C8737a1 c8737a1 = new C8737a1(c8756h2);
            c8737a1.f36616c = -1;
            interfaceC8753gM17997K = c8737a1;
        }
        c8756h.m17969a(interfaceC8753gM17997K);
        C8737a1 c8737a2 = new C8737a1(c8756h);
        c8737a2.f36616c = -1;
        this.f23601b = c8737a2;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f23600a, this.f23601b);
    }
}
