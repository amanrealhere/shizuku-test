package sz;

import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8746d1;
import p410qz.InterfaceC8750f;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: sz.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9598j extends AbstractC8774n implements InterfaceC8750f {

    /* JADX INFO: renamed from: a */
    public final int f39657a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8774n f39658b;

    public C9598j(InterfaceC8753g interfaceC8753g) {
        AbstractC8774n c9600l = null;
        if ((interfaceC8753g instanceof AbstractC8801w) || (interfaceC8753g instanceof C9600l)) {
            this.f39657a = 0;
            if (interfaceC8753g instanceof C9600l) {
                c9600l = (C9600l) interfaceC8753g;
            } else if (interfaceC8753g != null) {
                c9600l = new C9600l(AbstractC8801w.m18046D(interfaceC8753g));
            }
            this.f39658b = c9600l;
            return;
        }
        if (!(interfaceC8753g instanceof AbstractC8808z)) {
            throw new IllegalArgumentException("Unknown check object in integrity check.");
        }
        this.f39657a = 1;
        AbstractC8774n abstractC8774nM18059E = ((AbstractC8808z) interfaceC8753g).m18059E();
        if (abstractC8774nM18059E instanceof C9602n) {
            c9600l = (C9602n) abstractC8774nM18059E;
        } else if (abstractC8774nM18059E != null) {
            c9600l = new C9602n(AbstractC8801w.m18046D(abstractC8774nM18059E));
        }
        this.f39658b = c9600l;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        AbstractC8774n abstractC8774n = this.f39658b;
        return abstractC8774n instanceof C9602n ? new C8746d1(true, 0, abstractC8774n) : abstractC8774n.mo2505f();
    }
}
