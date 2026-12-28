package p599yz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8754g0;
import p410qz.C8768l;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: yz.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12906e extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8801w f47694a;

    /* JADX INFO: renamed from: q */
    public static C12906e m22399q(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g instanceof C12906e) {
            return (C12906e) interfaceC8753g;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C12906e c12906e = new C12906e();
        if (!((C8768l) abstractC8801wM18046D.mo18042F(0)).m18000E(0)) {
            throw new IllegalArgumentException("sequence not version 0");
        }
        c12906e.f47694a = AbstractC8801w.m18046D(abstractC8801wM18046D.mo18042F(1));
        return c12906e;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8754g0(C8768l.f36674e, this.f47694a);
    }
}
