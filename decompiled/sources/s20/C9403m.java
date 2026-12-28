package s20;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;

/* JADX INFO: renamed from: s20.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C9403m extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final byte[] f38748a;

    /* JADX INFO: renamed from: b */
    public final byte[] f38749b;

    public C9403m(AbstractC8801w abstractC8801w) {
        if (!C8768l.m17994B(abstractC8801w.mo18042F(0)).m18000E(0)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f38748a = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801w.mo18042F(1)).f36714a);
        this.f38749b = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801w.mo18042F(2)).f36714a);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(C8768l.f36674e);
        c8756h.m17969a(new C8805x0(this.f38748a));
        c8756h.m17969a(new C8805x0(this.f38749b));
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9403m(byte[] bArr, byte[] bArr2) {
        this.f38748a = AbstractC1064d.m2647h(bArr);
        this.f38749b = AbstractC1064d.m2647h(bArr2);
    }
}
