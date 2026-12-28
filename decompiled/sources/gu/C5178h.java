package gu;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p530wt.AbstractC11519e;
import p530wt.AbstractC11520f;

/* JADX INFO: renamed from: gu.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5178h extends AbstractC11520f {

    /* JADX INFO: renamed from: b */
    public static final ThreadFactoryC5182l f24196b;

    /* JADX INFO: renamed from: c */
    public static final ThreadFactoryC5182l f24197c;

    /* JADX INFO: renamed from: f */
    public static final C5177g f24200f;

    /* JADX INFO: renamed from: g */
    public static final boolean f24201g;

    /* JADX INFO: renamed from: h */
    public static final RunnableC5175e f24202h;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f24203a;

    /* JADX INFO: renamed from: e */
    public static final TimeUnit f24199e = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: d */
    public static final long f24198d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    static {
        C5177g c5177g = new C5177g(new ThreadFactoryC5182l("RxCachedThreadSchedulerShutdown"));
        f24200f = c5177g;
        c5177g.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        ThreadFactoryC5182l threadFactoryC5182l = new ThreadFactoryC5182l("RxCachedThreadScheduler", iMax, false);
        f24196b = threadFactoryC5182l;
        f24197c = new ThreadFactoryC5182l("RxCachedWorkerPoolEvictor", iMax, false);
        f24201g = Boolean.getBoolean("rx2.io-scheduled-release");
        RunnableC5175e runnableC5175e = new RunnableC5175e(0L, null, threadFactoryC5182l);
        f24202h = runnableC5175e;
        runnableC5175e.f24187c.dispose();
        ScheduledFuture scheduledFuture = runnableC5175e.f24189e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = runnableC5175e.f24188d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public C5178h() {
        RunnableC5175e runnableC5175e = f24202h;
        AtomicReference atomicReference = new AtomicReference(runnableC5175e);
        this.f24203a = atomicReference;
        RunnableC5175e runnableC5175e2 = new RunnableC5175e(f24198d, f24199e, f24196b);
        if (atomicReference.compareAndSet(runnableC5175e, runnableC5175e2)) {
            return;
        }
        runnableC5175e2.f24187c.dispose();
        ScheduledFuture scheduledFuture = runnableC5175e2.f24189e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = runnableC5175e2.f24188d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // p530wt.AbstractC11520f
    /* JADX INFO: renamed from: a */
    public final AbstractC11519e mo12633a() {
        return new RunnableC5176f((RunnableC5175e) this.f24203a.get());
    }
}
