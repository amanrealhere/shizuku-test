package f00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: f00.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4469b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8783q f21996a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8753g f21997b;

    public C4469b(C8783q c8783q) {
        this.f21996a = c8783q;
    }

    /* JADX INFO: renamed from: q */
    public static C4469b m11870q(Object obj) {
        if (obj instanceof C4469b) {
            return (C4469b) obj;
        }
        if (obj != null) {
            return new C4469b(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(this.f21996a);
        InterfaceC8753g interfaceC8753g = this.f21997b;
        if (interfaceC8753g != null) {
            c8756h.m17969a(interfaceC8753g);
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C4469b(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f21996a = c8783q;
        this.f21997b = interfaceC8753g;
    }

    public C4469b(AbstractC8801w abstractC8801w) {
        if (abstractC8801w.size() < 1 || abstractC8801w.size() > 2) {
            throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801w, new StringBuilder("Bad sequence size: ")));
        }
        this.f21996a = C8783q.m18012F(abstractC8801w.mo18042F(0));
        this.f21997b = abstractC8801w.size() == 2 ? abstractC8801w.mo18042F(1) : null;
    }
}
