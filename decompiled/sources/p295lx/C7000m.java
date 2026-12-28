package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import p360ox.InterfaceC8063e;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: lx.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C7000m extends AbstractC7002n implements InterfaceC6996k, InterfaceC8063e {

    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 f30092b;

    /* JADX INFO: renamed from: c */
    public final boolean f30093c;

    public C7000m(AbstractC6977b0 abstractC6977b0, boolean z9) {
        this.f30092b = abstractC6977b0;
        this.f30093c = z9;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        return z9 ? this.f30092b.mo14021u0(z9) : this;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return new C7000m(this.f30092b.mo14016A0(newAttributes), this.f30093c);
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: F0 */
    public final AbstractC6977b0 mo15119F0() {
        return this.f30092b;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: H0 */
    public final AbstractC7002n mo15121H0(AbstractC6977b0 abstractC6977b0) {
        return new C7000m(abstractC6977b0, this.f30093c);
    }

    @Override // p295lx.InterfaceC6996k
    /* JADX INFO: renamed from: I */
    public final boolean mo15202I() {
        AbstractC6977b0 abstractC6977b0 = this.f30092b;
        abstractC6977b0.mo15168i0();
        return abstractC6977b0.mo15168i0().mo13435f() instanceof InterfaceC9224s0;
    }

    @Override // p295lx.AbstractC7002n, p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        return false;
    }

    @Override // p295lx.InterfaceC6996k
    /* JADX INFO: renamed from: m */
    public final AbstractC6978b1 mo15203m(AbstractC7022x replacement) {
        AbstractC6405j.m14278f(replacement, "replacement");
        AbstractC6978b1 abstractC6978b1Mo15131s0 = replacement.mo15131s0();
        C7000m c7000mM15181p = C6984e.m15181p(abstractC6978b1Mo15131s0, this.f30093c);
        if (c7000mM15181p != null) {
            return c7000mM15181p;
        }
        AbstractC6977b0 abstractC6977b0M15153o = AbstractC6979c.m15153o(abstractC6978b1Mo15131s0);
        return abstractC6977b0M15153o != null ? abstractC6977b0M15153o : abstractC6978b1Mo15131s0.mo14021u0(false);
    }

    @Override // p295lx.AbstractC6977b0
    public final String toString() {
        return this.f30092b + " & Any";
    }
}
