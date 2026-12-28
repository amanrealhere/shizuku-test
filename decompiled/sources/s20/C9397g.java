package s20;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;

/* JADX INFO: renamed from: s20.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9397g extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public int f38719a;

    /* JADX INFO: renamed from: b */
    public byte[] f38720b;

    /* JADX INFO: renamed from: c */
    public byte[] f38721c;

    /* JADX INFO: renamed from: d */
    public C9398h f38722d;

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h();
        c8756h.m17969a(C8768l.m17997K(this.f38719a));
        c8756h.m17969a(new C8805x0(this.f38720b));
        c8756h.m17969a(new C8805x0(this.f38721c));
        C9398h c9398h = this.f38722d;
        if (c9398h != null) {
            byte[] bArrM2647h = AbstractC1064d.m2647h(c9398h.f38723a);
            byte[] bArrM2647h2 = AbstractC1064d.m2647h(c9398h.f38724b);
            C9398h c9398h2 = new C9398h();
            c9398h2.f38723a = bArrM2647h;
            c9398h2.f38724b = bArrM2647h2;
            c8756h.m17969a(c9398h2);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
