package p430rr;

/* JADX INFO: renamed from: rr.d5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8999d5 extends AbstractC9027h5 {
    @Override // p430rr.AbstractC9027h5
    /* JADX INFO: renamed from: p */
    public final boolean mo18284p(ExecutorC9006e5 executorC9006e5) {
        synchronized (executorC9006e5) {
            try {
                if (executorC9006e5.f37392c != 0) {
                    return false;
                }
                executorC9006e5.f37392c = -1;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.AbstractC9027h5
    /* JADX INFO: renamed from: q */
    public final void mo18285q(ExecutorC9006e5 executorC9006e5) {
        synchronized (executorC9006e5) {
            executorC9006e5.f37392c = 0;
        }
    }
}
