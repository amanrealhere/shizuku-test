package mw;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7002n;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6993i0;
import p295lx.InterfaceC6996k;

/* JADX INFO: renamed from: mw.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7379g extends AbstractC7002n implements InterfaceC6996k {

    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 f30984b;

    public C7379g(AbstractC6977b0 delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f30984b = delegate;
    }

    @Override // p295lx.AbstractC6977b0, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: A0 */
    public final AbstractC6978b1 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return new C7379g(this.f30984b.mo14016A0(newAttributes));
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        return z9 ? this.f30984b.mo14021u0(true) : this;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return new C7379g(this.f30984b.mo14016A0(newAttributes));
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: F0 */
    public final AbstractC6977b0 mo15119F0() {
        return this.f30984b;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: H0 */
    public final AbstractC7002n mo15121H0(AbstractC6977b0 abstractC6977b0) {
        return new C7379g(abstractC6977b0);
    }

    @Override // p295lx.InterfaceC6996k
    /* JADX INFO: renamed from: I */
    public final boolean mo15202I() {
        return true;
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
        if (!AbstractC7027z0.m15231f(abstractC6978b1Mo15131s0) && !AbstractC7027z0.m15230e(abstractC6978b1Mo15131s0)) {
            return abstractC6978b1Mo15131s0;
        }
        if (abstractC6978b1Mo15131s0 instanceof AbstractC6977b0) {
            AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) abstractC6978b1Mo15131s0;
            AbstractC6977b0 abstractC6977b0Mo14021u0 = abstractC6977b0.mo14021u0(false);
            return !AbstractC7027z0.m15231f(abstractC6977b0) ? abstractC6977b0Mo14021u0 : new C7379g(abstractC6977b0Mo14021u0);
        }
        if (!(abstractC6978b1Mo15131s0 instanceof AbstractC7010r)) {
            throw new C0436e0(7);
        }
        AbstractC7010r abstractC7010r = (AbstractC7010r) abstractC6978b1Mo15131s0;
        AbstractC6977b0 abstractC6977b1 = abstractC7010r.f30101b;
        AbstractC6977b0 abstractC6977b0Mo14021u1 = abstractC6977b1.mo14021u0(false);
        if (AbstractC7027z0.m15231f(abstractC6977b1)) {
            abstractC6977b0Mo14021u1 = new C7379g(abstractC6977b0Mo14021u1);
        }
        AbstractC6977b0 abstractC6977b2 = abstractC7010r.f30102c;
        AbstractC6977b0 abstractC6977b0Mo14021u2 = abstractC6977b2.mo14021u0(false);
        if (AbstractC7027z0.m15231f(abstractC6977b2)) {
            abstractC6977b0Mo14021u2 = new C7379g(abstractC6977b0Mo14021u2);
        }
        return AbstractC6979c.m15138H(AbstractC6979c.m15144f(abstractC6977b0Mo14021u1, abstractC6977b0Mo14021u2), AbstractC6979c.m15145g(abstractC6978b1Mo15131s0));
    }
}
