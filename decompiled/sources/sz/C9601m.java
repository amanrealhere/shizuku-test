package sz;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.C8805x0;

/* JADX INFO: renamed from: sz.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C9601m extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8783q f39667a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8786r f39668b;

    public C9601m(C8783q c8783q, byte[] bArr) {
        this.f39667a = c8783q;
        this.f39668b = new C8805x0(AbstractC1064d.m2647h(bArr));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f39667a, this.f39668b);
    }

    public C9601m(AbstractC8801w abstractC8801w) {
        this.f39667a = C8783q.m18012F(abstractC8801w.mo18042F(0));
        this.f39668b = AbstractC8786r.m18027B(abstractC8801w.mo18042F(1));
    }
}
