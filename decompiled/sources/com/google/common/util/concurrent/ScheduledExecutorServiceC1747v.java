package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.common.util.concurrent.v */
/* JADX INFO: loaded from: classes.dex */
public final class ScheduledExecutorServiceC1747v extends C1744s implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f7376b;

    public ScheduledExecutorServiceC1747v(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f7376b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j11, TimeUnit timeUnit) {
        RunnableFutureC1751z runnableFutureC1751z = new RunnableFutureC1751z(callable);
        return new ScheduledFutureC1745t(runnableFutureC1751z, this.f7376b.schedule(runnableFutureC1751z, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        RunnableC1746u runnableC1746u = new RunnableC1746u(runnable);
        return new ScheduledFutureC1745t(runnableC1746u, this.f7376b.scheduleAtFixedRate(runnableC1746u, j11, j12, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        RunnableC1746u runnableC1746u = new RunnableC1746u(runnable);
        return new ScheduledFutureC1745t(runnableC1746u, this.f7376b.scheduleWithFixedDelay(runnableC1746u, j11, j12, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j11, TimeUnit timeUnit) {
        RunnableFutureC1751z runnableFutureC1751z = new RunnableFutureC1751z(Executors.callable(runnable, null));
        return new ScheduledFutureC1745t(runnableFutureC1751z, this.f7376b.schedule(runnableFutureC1751z, j11, timeUnit));
    }
}
