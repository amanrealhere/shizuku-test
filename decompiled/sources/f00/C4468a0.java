package f00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8783q;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4468a0 extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8783q f21994a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8774n f21995b;

    public C4468a0(AbstractC8801w abstractC8801w) {
        if (abstractC8801w.size() != 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801w, new StringBuilder("Bad sequence size: ")));
        }
        this.f21994a = C8783q.m18012F(abstractC8801w.mo18042F(0));
        this.f21995b = AbstractC8808z.m18056F(abstractC8801w.mo18042F(1)).m18059E();
    }

    /* JADX INFO: renamed from: q */
    public static C4468a0 m11869q(Object obj) {
        if (obj instanceof C4468a0) {
            return (C4468a0) obj;
        }
        if (obj != null) {
            return new C4468a0(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8737a1 c8737a1 = new C8737a1(this.f21994a, new C8746d1(true, 0, this.f21995b));
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
