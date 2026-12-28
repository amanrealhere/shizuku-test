package p430rr;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: rr.c5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8992c5 extends AbstractC9027h5 {

    /* JADX INFO: renamed from: c */
    public final AtomicIntegerFieldUpdater f37357c;

    public C8992c5(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f37357c = atomicIntegerFieldUpdater;
    }

    @Override // p430rr.AbstractC9027h5
    /* JADX INFO: renamed from: p */
    public final boolean mo18284p(ExecutorC9006e5 executorC9006e5) {
        return this.f37357c.compareAndSet(executorC9006e5, 0, -1);
    }

    @Override // p430rr.AbstractC9027h5
    /* JADX INFO: renamed from: q */
    public final void mo18285q(ExecutorC9006e5 executorC9006e5) {
        this.f37357c.set(executorC9006e5, 0);
    }
}
