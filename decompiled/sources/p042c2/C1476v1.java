package p042c2;

import kotlin.jvm.internal.AbstractC6405j;
import p003a2.InterfaceC0037j0;

/* JADX INFO: renamed from: c2.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1476v1 implements InterfaceC1467s1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 f5955a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1475v0 f5956b;

    public C1476v1(InterfaceC0037j0 interfaceC0037j0, AbstractC1475v0 abstractC1475v0) {
        this.f5955a = interfaceC0037j0;
        this.f5956b = abstractC1475v0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1476v1)) {
            return false;
        }
        C1476v1 c1476v1 = (C1476v1) obj;
        return AbstractC6405j.m14274b(this.f5955a, c1476v1.f5955a) && AbstractC6405j.m14274b(this.f5956b, c1476v1.f5956b);
    }

    public final int hashCode() {
        return this.f5956b.hashCode() + (this.f5955a.hashCode() * 31);
    }

    @Override // p042c2.InterfaceC1467s1
    /* JADX INFO: renamed from: l */
    public final boolean mo3096l() {
        return this.f5956b.mo3232h0().mo87q();
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f5955a + ", placeable=" + this.f5956b + ')';
    }
}
