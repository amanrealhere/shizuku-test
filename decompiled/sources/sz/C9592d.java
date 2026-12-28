package sz;

import b50.AbstractC1064d;
import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8805x0;

/* JADX INFO: renamed from: sz.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9592d extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C4469b f39637a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8786r f39638b;

    public C9592d(C4469b c4469b, byte[] bArr) {
        this.f39637a = c4469b;
        this.f39638b = new C8805x0(AbstractC1064d.m2647h(bArr));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f39637a, this.f39638b);
    }

    public C9592d(AbstractC8801w abstractC8801w) {
        this.f39637a = C4469b.m11870q(abstractC8801w.mo18042F(0));
        this.f39638b = AbstractC8786r.m18027B(abstractC8801w.mo18042F(1));
    }
}
