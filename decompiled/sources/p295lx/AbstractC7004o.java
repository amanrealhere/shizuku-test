package p295lx;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lx.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7004o extends AbstractC7002n {

    /* JADX INFO: renamed from: b */
    public final AbstractC6977b0 f30095b;

    public AbstractC7004o(AbstractC6977b0 abstractC6977b0) {
        this.f30095b = abstractC6977b0;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        return z9 == mo15124k0() ? this : this.f30095b.mo14021u0(z9).mo14016A0(mo15167a0());
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return newAttributes != mo15167a0() ? new C6983d0(this, newAttributes) : this;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: F0 */
    public final AbstractC6977b0 mo15119F0() {
        return this.f30095b;
    }
}
