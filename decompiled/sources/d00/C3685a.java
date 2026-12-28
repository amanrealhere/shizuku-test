package d00;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: d00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3685a extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f19780a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8753g f19781b;

    /* JADX INFO: renamed from: q */
    public static C3685a m10907q(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g instanceof C3685a) {
            return (C3685a) interfaceC8753g;
        }
        if (interfaceC8753g == null) {
            throw new IllegalArgumentException("null value in getInstance()");
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        C3685a c3685a = new C3685a();
        c3685a.f19780a = (C8783q) abstractC8801wM18046D.mo18042F(0);
        c3685a.f19781b = abstractC8801wM18046D.mo18042F(1);
        return c3685a;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f19780a, this.f19781b);
    }
}
