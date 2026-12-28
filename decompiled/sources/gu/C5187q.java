package gu;

import au.EnumC0782b;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p522w9.AbstractC10980bb;
import p530wt.AbstractC11519e;
import p530wt.AbstractC11520f;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5187q extends AbstractC11520f {

    /* JADX INFO: renamed from: b */
    public static final ThreadFactoryC5182l f24228b;

    /* JADX INFO: renamed from: c */
    public static final ScheduledExecutorService f24229c;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f24230a;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f24229c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f24228b = new ThreadFactoryC5182l("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public C5187q() {
        AtomicReference atomicReference = new AtomicReference();
        this.f24230a = atomicReference;
        boolean z9 = AbstractC5185o.f24221a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, f24228b);
        if (AbstractC5185o.f24221a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            AbstractC5185o.f24224d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        atomicReference.lazySet(scheduledExecutorServiceNewScheduledThreadPool);
    }

    @Override // p530wt.AbstractC11520f
    /* JADX INFO: renamed from: a */
    public final AbstractC11519e mo12633a() {
        return new C5186p((ScheduledExecutorService) this.f24230a.get());
    }

    @Override // p530wt.AbstractC11520f
    /* JADX INFO: renamed from: c */
    public final InterfaceC12092a mo12634c(Runnable runnable, long j11, TimeUnit timeUnit) {
        CallableC5183m callableC5183m = new CallableC5183m(runnable);
        AtomicReference atomicReference = this.f24230a;
        try {
            callableC5183m.m12636a(j11 <= 0 ? ((ScheduledExecutorService) atomicReference.get()).submit(callableC5183m) : ((ScheduledExecutorService) atomicReference.get()).schedule(callableC5183m, j11, timeUnit));
            return callableC5183m;
        } catch (RejectedExecutionException e2) {
            AbstractC10980bb.m20340b(e2);
            return EnumC0782b.INSTANCE;
        }
    }
}
