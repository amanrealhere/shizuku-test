package s20;

import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: s20.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9400j extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8768l f38728a;

    /* JADX INFO: renamed from: b */
    public final int f38729b;

    /* JADX INFO: renamed from: c */
    public final int f38730c;

    /* JADX INFO: renamed from: d */
    public final C4469b f38731d;

    public C9400j(int i11, int i12, C4469b c4469b) {
        this.f38728a = C8768l.f36674e;
        this.f38729b = i11;
        this.f38730c = i12;
        this.f38731d = c4469b;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(4);
        c8756h.m17969a(this.f38728a);
        c8756h.m17969a(C8768l.m17997K(this.f38729b));
        c8756h.m17969a(C8768l.m17997K(this.f38730c));
        c8756h.m17969a(this.f38731d);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9400j(AbstractC8801w abstractC8801w) {
        this.f38728a = C8768l.m17994B(abstractC8801w.mo18042F(0));
        this.f38729b = C8768l.m17994B(abstractC8801w.mo18042F(1)).m18002H();
        this.f38730c = C8768l.m17994B(abstractC8801w.mo18042F(2)).m18002H();
        this.f38731d = C4469b.m11870q(abstractC8801w.mo18042F(3));
    }
}
