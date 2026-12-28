package sz;

import f00.C4469b;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;

/* JADX INFO: renamed from: sz.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C9602n extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C4469b f39669a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8801w f39670b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8741c f39671c;

    public C9602n(AbstractC8801w abstractC8801w) {
        this.f39669a = C4469b.m11870q(abstractC8801w.mo18042F(0));
        int i11 = 1;
        if (abstractC8801w.mo18042F(1) instanceof AbstractC8808z) {
            this.f39670b = AbstractC8801w.m18046D(AbstractC8808z.m18056F(abstractC8801w.mo18042F(1)).m18057B(16));
            i11 = 2;
        } else {
            this.f39670b = null;
        }
        this.f39671c = AbstractC8741c.m17953D(abstractC8801w.mo18042F(i11));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f39669a);
        AbstractC8801w abstractC8801w = this.f39670b;
        if (abstractC8801w != null) {
            c8756h.m17969a(new C8746d1(true, 0, abstractC8801w));
        }
        c8756h.m17969a(this.f39671c);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
