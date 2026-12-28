package sz;

import b50.AbstractC1064d;
import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8805x0;

/* JADX INFO: renamed from: sz.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9590b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C4469b f39633a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8786r f39634b;

    public C9590b(C4469b c4469b, byte[] bArr) {
        this.f39633a = c4469b;
        this.f39634b = new C8805x0(AbstractC1064d.m2647h(bArr));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f39633a, this.f39634b);
    }

    public C9590b(AbstractC8801w abstractC8801w) {
        this.f39633a = C4469b.m11870q(abstractC8801w.mo18042F(0));
        this.f39634b = AbstractC8786r.m18027B(abstractC8801w.mo18042F(1));
    }
}
