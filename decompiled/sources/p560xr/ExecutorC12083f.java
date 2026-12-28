package p560xr;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: xr.f */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC12083f extends ConcurrentLinkedQueue implements Executor {

    /* JADX INFO: renamed from: b */
    public static final Logger f45990b = Logger.getLogger(ExecutorC12083f.class.getName());

    /* JADX INFO: renamed from: c */
    public static final Object f45991c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f45992a;

    /* JADX INFO: renamed from: e */
    public final void m21518e() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Runnable runnable = (Runnable) poll();
        if (runnable == null) {
            this.f45992a = Thread.currentThread();
            while (true) {
                try {
                    Runnable runnable2 = (Runnable) poll();
                    if (runnable2 != null) {
                        this.f45992a = null;
                        runnable = runnable2;
                        break;
                    } else {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            throw new InterruptedException();
                        }
                    }
                } catch (Throwable th2) {
                    this.f45992a = null;
                    throw th2;
                }
            }
        }
        do {
            try {
                runnable.run();
            } catch (Throwable th3) {
                f45990b.log(Level.WARNING, "Runnable threw exception", th3);
            }
            runnable = (Runnable) poll();
        } while (runnable != null);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        add(runnable);
        Object obj = this.f45992a;
        if (obj != f45991c) {
            LockSupport.unpark((Thread) obj);
        } else if (remove(runnable) && AbstractC12084g.f45994b) {
            throw new RejectedExecutionException();
        }
    }

    public final void shutdown() {
        this.f45992a = f45991c;
        while (true) {
            Runnable runnable = (Runnable) poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th2) {
                f45990b.log(Level.WARNING, "Runnable threw exception", th2);
            }
        }
    }
}
