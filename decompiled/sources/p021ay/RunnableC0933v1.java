package p021ay;

import p203hy.C5531p;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ay.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0933v1 extends C5531p implements Runnable {

    /* JADX INFO: renamed from: e */
    public final long f3989e;

    public RunnableC0933v1(long j11, AbstractC9529c abstractC9529c) {
        super(abstractC9529c, abstractC9529c.getContext());
        this.f3989e = j11;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: f0 */
    public final String mo2421f0() {
        return super.mo2421f0() + "(timeMillis=" + this.f3989e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0878d0.m2377s(this.f3891c);
        m2399A(new C0930u1("Timed out waiting for " + this.f3989e + " ms", this));
    }
}
