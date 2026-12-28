package f00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4480g0 extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8801w f22026a;

    /* JADX INFO: renamed from: b */
    public C4499r f22027b;

    /* JADX INFO: renamed from: r */
    public static C4480g0 m11897r(Object obj) {
        if (obj instanceof C4480g0) {
            return (C4480g0) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4480g0 c4480g0 = new C4480g0();
        if (abstractC8801wM18046D.size() < 2 || abstractC8801wM18046D.size() > 3) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801wM18046D, new StringBuilder("Bad sequence size: ")));
        }
        c4480g0.f22026a = abstractC8801wM18046D;
        return c4480g0;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22026a;
    }

    /* JADX INFO: renamed from: q */
    public final C4499r m11898q() {
        AbstractC8801w abstractC8801w = this.f22026a;
        if (this.f22027b == null && abstractC8801w.size() == 3) {
            this.f22027b = C4499r.m11919s(abstractC8801w.mo18042F(2));
        }
        return this.f22027b;
    }
}
