package p568xz;

import f00.C4499r;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: xz.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C12186l extends AbstractC8774n {

    /* JADX INFO: renamed from: d */
    public static final C8768l f46153d = C8768l.f36674e;

    /* JADX INFO: renamed from: a */
    public final C8768l f46154a = f46153d;

    /* JADX INFO: renamed from: b */
    public final C8737a1 f46155b;

    /* JADX INFO: renamed from: c */
    public final C4499r f46156c;

    public C12186l(C8737a1 c8737a1, C4499r c4499r) {
        this.f46155b = c8737a1;
        this.f46156c = c4499r;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(4);
        C8768l c8768l = f46153d;
        C8768l c8768l2 = this.f46154a;
        if (!c8768l2.m18033x(c8768l)) {
            c8756h.m17969a(new C8746d1(true, 0, c8768l2));
        }
        c8756h.m17969a(this.f46155b);
        C4499r c4499r = this.f46156c;
        if (c4499r != null) {
            c8756h.m17969a(new C8746d1(true, 2, c4499r));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
