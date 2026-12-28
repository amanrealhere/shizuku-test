package gu;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p037bu.AbstractC1204b;
import p037bu.RunnableC1203a;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.m */
/* JADX INFO: loaded from: classes2.dex */
public final class CallableC5183m extends AtomicReference implements Callable, InterfaceC12092a {

    /* JADX INFO: renamed from: c */
    public static final FutureTask f24212c;

    /* JADX INFO: renamed from: d */
    public static final FutureTask f24213d;

    /* JADX INFO: renamed from: a */
    public final Runnable f24214a;

    /* JADX INFO: renamed from: b */
    public Thread f24215b;

    static {
        RunnableC1203a runnableC1203a = AbstractC1204b.f5106a;
        f24212c = new FutureTask(runnableC1203a, null);
        f24213d = new FutureTask(runnableC1203a, null);
    }

    public CallableC5183m(Runnable runnable) {
        this.f24214a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m12636a(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 == f24212c) {
                return;
            }
            if (future2 == f24213d) {
                future.cancel(this.f24215b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        FutureTask futureTask = f24212c;
        this.f24215b = Thread.currentThread();
        try {
            this.f24214a.run();
            return null;
        } finally {
            lazySet(futureTask);
            this.f24215b = null;
        }
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == f24212c || future == (futureTask = f24213d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f24215b != Thread.currentThread());
    }
}
