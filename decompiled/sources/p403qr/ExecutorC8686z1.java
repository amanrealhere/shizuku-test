package p403qr;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p005a4.RunnableC0104p;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: qr.z1 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC8686z1 implements Executor {

    /* JADX INFO: renamed from: a */
    public final Thread.UncaughtExceptionHandler f36491a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f36492b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f36493c = new AtomicReference();

    public ExecutorC8686z1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f36491a = uncaughtExceptionHandler;
    }

    /* JADX INFO: renamed from: a */
    public final void m17845a() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f36492b;
        do {
            Thread threadCurrentThread = Thread.currentThread();
            AtomicReference atomicReference = this.f36493c;
            if (!atomicReference.compareAndSet(null, threadCurrentThread)) {
                return;
            }
            while (true) {
                try {
                    Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th2) {
                        this.f36491a.uncaughtException(Thread.currentThread(), th2);
                    }
                } catch (Throwable th3) {
                    atomicReference.set(null);
                    throw th3;
                }
            }
            atomicReference.set(null);
        } while (!concurrentLinkedQueue.isEmpty());
    }

    /* JADX INFO: renamed from: b */
    public final void m17846b(Runnable runnable) {
        AbstractC12580pf.m22112i(runnable, "runnable is null");
        this.f36492b.add(runnable);
    }

    /* JADX INFO: renamed from: c */
    public final C8473c m17847c(Runnable runnable, long j11, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        RunnableC8683y1 runnableC8683y1 = new RunnableC8683y1(runnable);
        return new C8473c(runnableC8683y1, scheduledExecutorService.schedule(new RunnableC0104p(this, runnableC8683y1, runnable, 4, false), j11, timeUnit));
    }

    /* JADX INFO: renamed from: d */
    public final void m17848d() {
        AbstractC12580pf.m22117n("Not called from the SynchronizationContext", Thread.currentThread() == this.f36493c.get());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m17846b(runnable);
        m17845a();
    }
}
