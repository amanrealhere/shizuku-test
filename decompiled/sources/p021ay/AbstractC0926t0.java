package p021ay;

import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.RunnableC6423b;
import mu.C7328k;
import p203hy.AbstractC5516a;

/* JADX INFO: renamed from: ay.t0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0926t0 extends AbstractC6422a {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f3979f = 0;

    /* JADX INFO: renamed from: c */
    public long f3980c;

    /* JADX INFO: renamed from: d */
    public boolean f3981d;

    /* JADX INFO: renamed from: e */
    public C7328k f3982e;

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: h0 */
    public final AbstractC6422a mo2470h0(int i11) {
        AbstractC5516a.m13043a(1);
        return this;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m2471i0(boolean z9) {
        long j11 = this.f3980c - (z9 ? 4294967296L : 1L);
        this.f3980c = j11;
        if (j11 <= 0 && this.f3981d) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m2472j0(AbstractC0893i0 abstractC0893i0) {
        C7328k c7328k = this.f3982e;
        if (c7328k == null) {
            c7328k = new C7328k();
            this.f3982e = c7328k;
        }
        c7328k.addLast(abstractC0893i0);
    }

    /* JADX INFO: renamed from: k0 */
    public abstract Thread mo2395k0();

    /* JADX INFO: renamed from: l0 */
    public final void m2473l0(boolean z9) {
        this.f3980c = (z9 ? 4294967296L : 1L) + this.f3980c;
        if (z9) {
            return;
        }
        this.f3981d = true;
    }

    /* JADX INFO: renamed from: m0 */
    public abstract long mo2474m0();

    /* JADX INFO: renamed from: n0 */
    public final boolean m2475n0() {
        C7328k c7328k = this.f3982e;
        if (c7328k == null) {
            return false;
        }
        AbstractC0893i0 abstractC0893i0 = (AbstractC0893i0) (c7328k.isEmpty() ? null : c7328k.removeFirst());
        if (abstractC0893i0 == null) {
            return false;
        }
        abstractC0893i0.run();
        return true;
    }

    /* JADX INFO: renamed from: o0 */
    public void mo2476o0(long j11, AbstractRunnableC0920r0 abstractRunnableC0920r0) {
        RunnableC6423b.f28161M.m14313t0(j11, abstractRunnableC0920r0);
    }

    public abstract void shutdown();
}
