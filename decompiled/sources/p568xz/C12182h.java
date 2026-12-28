package p568xz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8783q;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xz.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12182h extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f46137a;

    /* JADX INFO: renamed from: b */
    public AbstractC8786r f46138b;

    /* JADX INFO: renamed from: q */
    public static C12182h m21702q(AbstractC8774n abstractC8774n) {
        if (abstractC8774n instanceof C12182h) {
            return (C12182h) abstractC8774n;
        }
        if (abstractC8774n == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8774n);
        C12182h c12182h = new C12182h();
        if (abstractC8801wM18046D.size() < 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        c12182h.f46137a = (C8783q) abstractC8801wM18046D.mo18042F(0);
        c12182h.f46138b = (AbstractC8786r) abstractC8801wM18046D.mo18042F(1);
        return c12182h;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f46137a, this.f46138b);
    }
}
