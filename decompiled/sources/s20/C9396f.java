package s20;

import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: s20.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9396f extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8768l f38717a;

    /* JADX INFO: renamed from: b */
    public final C4469b f38718b;

    public C9396f(C4469b c4469b) {
        this.f38717a = C8768l.f36674e;
        this.f38718b = c4469b;
    }

    /* JADX INFO: renamed from: q */
    public static final C9396f m18533q(Object obj) {
        if (obj instanceof C9396f) {
            return (C9396f) obj;
        }
        if (obj != null) {
            return new C9396f(AbstractC8801w.m18046D(obj));
        }
        return null;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h();
        c8756h.m17969a(this.f38717a);
        c8756h.m17969a(this.f38718b);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9396f(AbstractC8801w abstractC8801w) {
        this.f38717a = C8768l.m17994B(abstractC8801w.mo18042F(0));
        this.f38718b = C4469b.m11870q(abstractC8801w.mo18042F(1));
    }
}
