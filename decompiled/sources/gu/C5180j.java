package gu;

import au.C0783c;
import au.EnumC0782b;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p522w9.AbstractC10980bb;
import p530wt.AbstractC11519e;
import p530wt.RunnableC11518d;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5180j extends AbstractC11519e {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f24206a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f24207b;

    public C5180j(ThreadFactory threadFactory) {
        boolean z9 = AbstractC5185o.f24221a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (AbstractC5185o.f24221a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            AbstractC5185o.f24224d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f24206a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // p530wt.AbstractC11519e
    /* JADX INFO: renamed from: a */
    public final InterfaceC12092a mo12632a(RunnableC11518d runnableC11518d, long j11, TimeUnit timeUnit) {
        return this.f24207b ? EnumC0782b.INSTANCE : m12635b(runnableC11518d, j11, timeUnit, null);
    }

    /* JADX INFO: renamed from: b */
    public final RunnableC5184n m12635b(Runnable runnable, long j11, TimeUnit timeUnit, C0783c c0783c) {
        RunnableC5184n runnableC5184n = new RunnableC5184n(runnable, c0783c);
        if (c0783c != null && !c0783c.m2312a(runnableC5184n)) {
            return runnableC5184n;
        }
        ScheduledExecutorService scheduledExecutorService = this.f24206a;
        try {
            runnableC5184n.m12637a(j11 <= 0 ? scheduledExecutorService.submit((Callable) runnableC5184n) : scheduledExecutorService.schedule((Callable) runnableC5184n, j11, timeUnit));
            return runnableC5184n;
        } catch (RejectedExecutionException e2) {
            if (c0783c != null) {
                c0783c.m2314c(runnableC5184n);
            }
            AbstractC10980bb.m20340b(e2);
            return runnableC5184n;
        }
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        if (this.f24207b) {
            return;
        }
        this.f24207b = true;
        this.f24206a.shutdownNow();
    }
}
