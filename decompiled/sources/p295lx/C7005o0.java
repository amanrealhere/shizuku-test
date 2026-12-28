package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import p250jw.C6199a;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: lx.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7005o0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9224s0 f30096a;

    /* JADX INFO: renamed from: b */
    public final C6199a f30097b;

    public C7005o0(InterfaceC9224s0 typeParameter, C6199a typeAttr) {
        AbstractC6405j.m14278f(typeParameter, "typeParameter");
        AbstractC6405j.m14278f(typeAttr, "typeAttr");
        this.f30096a = typeParameter;
        this.f30097b = typeAttr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7005o0)) {
            return false;
        }
        C7005o0 c7005o0 = (C7005o0) obj;
        return AbstractC6405j.m14274b(c7005o0.f30096a, this.f30096a) && AbstractC6405j.m14274b(c7005o0.f30097b, this.f30097b);
    }

    public final int hashCode() {
        int iHashCode = this.f30096a.hashCode();
        return this.f30097b.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.f30096a + ", typeAttr=" + this.f30097b + ')';
    }
}
