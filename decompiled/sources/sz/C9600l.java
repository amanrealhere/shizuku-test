package sz;

import b50.AbstractC1064d;
import f00.C4469b;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p599yz.C12909h;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: sz.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C9600l extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C4469b f39664a;

    /* JADX INFO: renamed from: b */
    public final C12909h f39665b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8786r f39666c;

    public C9600l(C4469b c4469b, C12909h c12909h, byte[] bArr) {
        this.f39664a = c4469b;
        this.f39665b = c12909h;
        this.f39666c = new C8805x0(AbstractC1064d.m2647h(bArr));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(this.f39664a);
        c8756h.m17969a(this.f39665b);
        c8756h.m17969a(this.f39666c);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public C9600l(AbstractC8801w abstractC8801w) {
        C12909h c12909h;
        if (abstractC8801w.size() >= 3) {
            this.f39664a = C4469b.m11870q(abstractC8801w.mo18042F(0));
            InterfaceC8753g interfaceC8753gMo18042F = abstractC8801w.mo18042F(1);
            if (interfaceC8753gMo18042F instanceof C12909h) {
                c12909h = (C12909h) interfaceC8753gMo18042F;
            } else if (interfaceC8753gMo18042F != null) {
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
                C12909h c12909h2 = new C12909h();
                c12909h2.f47698a = C4469b.m11870q(abstractC8801wM18046D);
                c12909h = c12909h2;
            } else {
                c12909h = null;
            }
            this.f39665b = c12909h;
            this.f39666c = AbstractC8786r.m18027B(abstractC8801w.mo18042F(2));
            return;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17552m(abstractC8801w, new StringBuilder("Bad sequence size: ")));
    }
}
