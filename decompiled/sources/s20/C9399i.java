package s20;

import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: s20.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9399i extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8768l f38725a;

    /* JADX INFO: renamed from: b */
    public final int f38726b;

    /* JADX INFO: renamed from: c */
    public final C4469b f38727c;

    public C9399i(int i11, C4469b c4469b) {
        this.f38725a = C8768l.f36674e;
        this.f38726b = i11;
        this.f38727c = c4469b;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h();
        c8756h.m17969a(this.f38725a);
        c8756h.m17969a(C8768l.m17997K(this.f38726b));
        c8756h.m17969a(this.f38727c);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9399i(AbstractC8801w abstractC8801w) {
        this.f38725a = C8768l.m17994B(abstractC8801w.mo18042F(0));
        this.f38726b = C8768l.m17994B(abstractC8801w.mo18042F(1)).m18002H();
        this.f38727c = C4469b.m11870q(abstractC8801w.mo18042F(2));
    }
}
