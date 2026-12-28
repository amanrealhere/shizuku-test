package p430rr;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.e5 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC9006e5 implements Executor, Runnable {

    /* JADX INFO: renamed from: d */
    public static final Logger f37388d = Logger.getLogger(ExecutorC9006e5.class.getName());

    /* JADX INFO: renamed from: e */
    public static final AbstractC9027h5 f37389e;

    /* JADX INFO: renamed from: a */
    public final Executor f37390a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f37391b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public volatile int f37392c = 0;

    static {
        AbstractC9027h5 c8999d5;
        try {
            c8999d5 = new C8992c5(AtomicIntegerFieldUpdater.newUpdater(ExecutorC9006e5.class, "c"));
        } catch (Throwable th2) {
            f37388d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th2);
            c8999d5 = new C8999d5();
        }
        f37389e = c8999d5;
    }

    public ExecutorC9006e5(Executor executor) {
        AbstractC12580pf.m22112i(executor, "'executor' must not be null.");
        this.f37390a = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m18307a(Runnable runnable) {
        AbstractC9027h5 abstractC9027h5 = f37389e;
        if (abstractC9027h5.mo18284p(this)) {
            try {
                this.f37390a.execute(this);
            } catch (Throwable th2) {
                if (runnable != null) {
                    this.f37391b.remove(runnable);
                }
                abstractC9027h5.mo18285q(this);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC12580pf.m22112i(runnable, "'r' must not be null.");
        this.f37391b.add(runnable);
        m18307a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC9027h5 abstractC9027h5 = f37389e;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f37391b;
        while (true) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e2) {
                    f37388d.log(Level.SEVERE, "Exception while executing runnable " + runnable, (Throwable) e2);
                }
            } catch (Throwable th2) {
                abstractC9027h5.mo18285q(this);
                throw th2;
            }
        }
        abstractC9027h5.mo18285q(this);
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        m18307a(null);
    }
}
