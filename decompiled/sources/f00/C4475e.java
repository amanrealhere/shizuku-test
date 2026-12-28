package f00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8747e;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: f00.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4475e extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8747e f22018a;

    /* JADX INFO: renamed from: b */
    public C8768l f22019b;

    /* JADX INFO: renamed from: q */
    public static C4475e m11891q(Object obj) {
        if (obj instanceof C4475e) {
            return (C4475e) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4475e c4475e = new C4475e();
        c4475e.f22018a = C8747e.f36633c;
        c4475e.f22019b = null;
        if (abstractC8801wM18046D.size() == 0) {
            c4475e.f22018a = null;
            c4475e.f22019b = null;
            return c4475e;
        }
        if (abstractC8801wM18046D.mo18042F(0) instanceof C8747e) {
            c4475e.f22018a = C8747e.m17962B(abstractC8801wM18046D.mo18042F(0));
        } else {
            c4475e.f22018a = null;
            c4475e.f22019b = C8768l.m17994B(abstractC8801wM18046D.mo18042F(0));
        }
        if (abstractC8801wM18046D.size() <= 1) {
            return c4475e;
        }
        if (c4475e.f22018a == null) {
            throw new IllegalArgumentException("wrong sequence in constructor");
        }
        c4475e.f22019b = C8768l.m17994B(abstractC8801wM18046D.mo18042F(1));
        return c4475e;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        C8747e c8747e = this.f22018a;
        if (c8747e != null) {
            c8756h.m17969a(c8747e);
        }
        C8768l c8768l = this.f22019b;
        if (c8768l != null) {
            c8756h.m17969a(c8768l);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11892r() {
        C8747e c8747e = this.f22018a;
        return c8747e != null && c8747e.m17963C();
    }

    public final String toString() {
        C8768l c8768l = this.f22019b;
        if (c8768l == null) {
            return "BasicConstraints: isCa(" + m11892r() + ")";
        }
        return "BasicConstraints: isCa(" + m11892r() + "), pathLenConstraint = " + c8768l.m17999D();
    }
}
