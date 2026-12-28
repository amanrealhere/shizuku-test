package p252jy;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: jy.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6245n {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f27683b = AtomicReferenceFieldUpdater.newUpdater(C6245n.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f27684c = AtomicIntegerFieldUpdater.newUpdater(C6245n.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f27685d = AtomicIntegerFieldUpdater.newUpdater(C6245n.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f27686e = AtomicIntegerFieldUpdater.newUpdater(C6245n.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray f27687a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC6241j m14071a(AbstractRunnableC6241j abstractRunnableC6241j) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f27684c;
        if (atomicIntegerFieldUpdater.get(this) - f27685d.get(this) == 127) {
            return abstractRunnableC6241j;
        }
        if (abstractRunnableC6241j.f27674b) {
            f27686e.incrementAndGet(this);
        }
        int i11 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f27687a;
            if (atomicReferenceArray.get(i11) == null) {
                atomicReferenceArray.lazySet(i11, abstractRunnableC6241j);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC6241j m14072b() {
        AbstractRunnableC6241j abstractRunnableC6241j;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f27685d;
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 - f27684c.get(this) == 0) {
                return null;
            }
            int i12 = i11 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 + 1) && (abstractRunnableC6241j = (AbstractRunnableC6241j) this.f27687a.getAndSet(i12, null)) != null) {
                if (abstractRunnableC6241j.f27674b) {
                    f27686e.decrementAndGet(this);
                }
                return abstractRunnableC6241j;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractRunnableC6241j m14073c(int i11, boolean z9) {
        int i12 = i11 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f27687a;
        AbstractRunnableC6241j abstractRunnableC6241j = (AbstractRunnableC6241j) atomicReferenceArray.get(i12);
        if (abstractRunnableC6241j == null || abstractRunnableC6241j.f27674b != z9 || !atomicReferenceArray.compareAndSet(i12, abstractRunnableC6241j, null)) {
            return null;
        }
        if (z9) {
            f27686e.decrementAndGet(this);
        }
        return abstractRunnableC6241j;
    }
}
