package p530wt;

import java.util.concurrent.TimeUnit;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: wt.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11520f {
    static {
        Boolean.getBoolean("rx2.scheduler.use-nanotime");
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC11519e mo12633a();

    /* JADX INFO: renamed from: b */
    public InterfaceC12092a m20732b(Runnable runnable) {
        return mo12634c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC12092a mo12634c(Runnable runnable, long j11, TimeUnit timeUnit) {
        AbstractC11519e abstractC11519eMo12633a = mo12633a();
        RunnableC11518d runnableC11518d = new RunnableC11518d(runnable, abstractC11519eMo12633a);
        abstractC11519eMo12633a.mo12632a(runnableC11518d, j11, timeUnit);
        return runnableC11518d;
    }
}
