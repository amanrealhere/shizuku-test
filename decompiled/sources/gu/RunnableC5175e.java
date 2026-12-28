package gu;

import au.C0783c;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: gu.e */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC5175e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f24185a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f24186b;

    /* JADX INFO: renamed from: c */
    public final C0783c f24187c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f24188d;

    /* JADX INFO: renamed from: e */
    public final ScheduledFuture f24189e;

    /* JADX INFO: renamed from: f */
    public final ThreadFactory f24190f;

    public RunnableC5175e(long j11, TimeUnit timeUnit, ThreadFactory threadFactory) {
        RunnableC5175e runnableC5175e;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j11) : 0L;
        this.f24185a = nanos;
        this.f24186b = new ConcurrentLinkedQueue();
        this.f24187c = new C0783c(1);
        this.f24190f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, C5178h.f24197c);
            runnableC5175e = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(runnableC5175e, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            runnableC5175e = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        runnableC5175e.f24188d = scheduledExecutorServiceNewScheduledThreadPool;
        runnableC5175e.f24189e = scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue<C5177g> concurrentLinkedQueue = this.f24186b;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (C5177g c5177g : concurrentLinkedQueue) {
            if (c5177g.f24195c > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(c5177g)) {
                this.f24187c.m2314c(c5177g);
            }
        }
    }
}
