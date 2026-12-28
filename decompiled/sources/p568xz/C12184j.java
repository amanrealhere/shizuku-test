package p568xz;

import f00.C4481h;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8759i;
import p410qz.C8762j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xz.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C12184j extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8762j f46146a;

    /* JADX INFO: renamed from: b */
    public C4481h f46147b;

    /* JADX INFO: renamed from: q */
    public static C12184j m21704q(AbstractC8774n abstractC8774n) {
        if (abstractC8774n instanceof C12184j) {
            return (C12184j) abstractC8774n;
        }
        if (abstractC8774n == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8774n);
        C12184j c12184j = new C12184j();
        if (abstractC8801wM18046D.size() < 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        c12184j.f46146a = C8762j.m17978F(abstractC8801wM18046D.mo18042F(0));
        if (abstractC8801wM18046D.size() > 1) {
            c12184j.f46147b = C4481h.m11899q((C8759i) C8759i.f36655c.m2707Q0((AbstractC8808z) abstractC8801wM18046D.mo18042F(1), true));
        }
        return c12184j;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(this.f46146a);
        C4481h c4481h = this.f46147b;
        if (c4481h != null) {
            c8756h.m17969a(new C8746d1(true, 0, c4481h));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
