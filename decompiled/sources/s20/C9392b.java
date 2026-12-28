package s20;

import b50.AbstractC1064d;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: s20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9392b extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public byte[] f38706a;

    public C9392b(byte[] bArr) {
        this.f38706a = bArr;
    }

    /* JADX INFO: renamed from: q */
    public static C9392b m18531q(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g instanceof C9392b) {
            return (C9392b) interfaceC8753g;
        }
        if (interfaceC8753g == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C9392b c9392b = new C9392b();
        c9392b.f38706a = AbstractC1064d.m2647h(AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(0)).f36714a);
        return c9392b;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h();
        c8756h.m17969a(new C8805x0(this.f38706a));
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
