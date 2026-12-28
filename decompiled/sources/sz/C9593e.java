package sz;

import f00.C4469b;
import f00.C4501t;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: sz.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9593e extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C4501t f39639a;

    /* JADX INFO: renamed from: b */
    public final C4469b f39640b;

    /* JADX INFO: renamed from: c */
    public final byte[] f39641c;

    public C9593e(AbstractC8801w abstractC8801w) {
        if (abstractC8801w.size() != 3) {
            throw new IllegalArgumentException("unknown sequence");
        }
        this.f39639a = C4501t.m11922q(abstractC8801w.mo18042F(0));
        this.f39640b = C4469b.m11870q(abstractC8801w.mo18042F(1));
        boolean z9 = abstractC8801w.mo18042F(2) instanceof AbstractC8741c;
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(2);
        if (z9) {
            this.f39641c = AbstractC8741c.m17953D(interfaceC8753gMo18042F).m17955E();
        } else {
            this.f39641c = AbstractC8786r.m18027B(interfaceC8753gMo18042F).f36714a;
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h();
        c8756h.m17969a(this.f39639a);
        c8756h.m17969a(this.f39640b);
        c8756h.m17969a(new C8805x0(this.f39641c));
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
