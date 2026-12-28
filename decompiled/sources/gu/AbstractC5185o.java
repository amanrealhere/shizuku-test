package gu;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p037bu.RunnableC1203a;

/* JADX INFO: renamed from: gu.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5185o {

    /* JADX INFO: renamed from: a */
    public static final boolean f24221a;

    /* JADX INFO: renamed from: b */
    public static final int f24222b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference f24223c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f24224d = new ConcurrentHashMap();

    static {
        boolean zEquals;
        int i11;
        try {
            String property = System.getProperty("rx2.purge-enabled");
            zEquals = property == null ? true : "true".equals(property);
        } catch (Throwable unused) {
        }
        f24221a = zEquals;
        if (zEquals) {
            try {
                String property2 = System.getProperty("rx2.purge-period-seconds");
                i11 = property2 == null ? 1 : Integer.parseInt(property2);
            } catch (Throwable unused2) {
            }
        }
        f24222b = i11;
        if (!f24221a) {
            return;
        }
        while (true) {
            AtomicReference atomicReference = f24223c;
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC5182l("RxSchedulerPurge"));
            if (atomicReference.compareAndSet(scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                RunnableC1203a runnableC1203a = new RunnableC1203a(2);
                long j11 = f24222b;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(runnableC1203a, j11, j11, TimeUnit.SECONDS);
                return;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }
}
