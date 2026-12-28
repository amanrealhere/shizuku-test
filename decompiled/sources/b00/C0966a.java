package b00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: b00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C0966a extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public int f4043a;

    /* JADX INFO: renamed from: b */
    public int f4044b;

    /* JADX INFO: renamed from: c */
    public int f4045c;

    /* JADX INFO: renamed from: d */
    public int f4046d;

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        int i11 = this.f4044b;
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(C8768l.m17997K(this.f4043a));
        int i12 = this.f4045c;
        if (i12 == 0) {
            c8756h.m17969a(C8768l.m17997K(i11));
        } else {
            C8756h c8756h2 = new C8756h(3);
            c8756h2.m17969a(C8768l.m17997K(i11));
            c8756h2.m17969a(C8768l.m17997K(i12));
            c8756h2.m17969a(C8768l.m17997K(this.f4046d));
            C8737a1 c8737a1 = new C8737a1(c8756h2);
            c8737a1.f36616c = -1;
            c8756h.m17969a(c8737a1);
        }
        C8737a1 c8737a2 = new C8737a1(c8756h);
        c8737a2.f36616c = -1;
        return c8737a2;
    }
}
