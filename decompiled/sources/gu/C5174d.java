package gu;

import au.EnumC0782b;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p522w9.AbstractC10980bb;
import p530wt.AbstractC11519e;
import p530wt.AbstractC11520f;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5174d extends AbstractC11520f {

    /* JADX INFO: renamed from: b */
    public static final C5172b f24180b;

    /* JADX INFO: renamed from: c */
    public static final ThreadFactoryC5182l f24181c;

    /* JADX INFO: renamed from: d */
    public static final int f24182d;

    /* JADX INFO: renamed from: e */
    public static final C5173c f24183e;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f24184a;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f24182d = iAvailableProcessors;
        C5173c c5173c = new C5173c(new ThreadFactoryC5182l("RxComputationShutdown"));
        f24183e = c5173c;
        c5173c.dispose();
        ThreadFactoryC5182l threadFactoryC5182l = new ThreadFactoryC5182l("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f24181c = threadFactoryC5182l;
        C5172b c5172b = new C5172b(0, threadFactoryC5182l);
        f24180b = c5172b;
        for (C5173c c5173c2 : c5172b.f24178b) {
            c5173c2.dispose();
        }
    }

    public C5174d() {
        C5172b c5172b = f24180b;
        AtomicReference atomicReference = new AtomicReference(c5172b);
        this.f24184a = atomicReference;
        C5172b c5172b2 = new C5172b(f24182d, f24181c);
        if (atomicReference.compareAndSet(c5172b, c5172b2)) {
            return;
        }
        for (C5173c c5173c : c5172b2.f24178b) {
            c5173c.dispose();
        }
    }

    @Override // p530wt.AbstractC11520f
    /* JADX INFO: renamed from: a */
    public final AbstractC11519e mo12633a() {
        C5173c c5173c;
        C5172b c5172b = (C5172b) this.f24184a.get();
        int i11 = c5172b.f24177a;
        if (i11 == 0) {
            c5173c = f24183e;
        } else {
            C5173c[] c5173cArr = c5172b.f24178b;
            long j11 = c5172b.f24179c;
            c5172b.f24179c = 1 + j11;
            c5173c = c5173cArr[(int) (j11 % ((long) i11))];
        }
        return new C5171a(c5173c);
    }

    @Override // p530wt.AbstractC11520f
    /* JADX INFO: renamed from: c */
    public final InterfaceC12092a mo12634c(Runnable runnable, long j11, TimeUnit timeUnit) {
        C5173c c5173c;
        C5172b c5172b = (C5172b) this.f24184a.get();
        int i11 = c5172b.f24177a;
        if (i11 == 0) {
            c5173c = f24183e;
        } else {
            C5173c[] c5173cArr = c5172b.f24178b;
            long j12 = c5172b.f24179c;
            c5172b.f24179c = 1 + j12;
            c5173c = c5173cArr[(int) (j12 % ((long) i11))];
        }
        ScheduledExecutorService scheduledExecutorService = c5173c.f24206a;
        CallableC5183m callableC5183m = new CallableC5183m(runnable);
        try {
            callableC5183m.m12636a(j11 <= 0 ? scheduledExecutorService.submit(callableC5183m) : scheduledExecutorService.schedule(callableC5183m, j11, timeUnit));
            return callableC5183m;
        } catch (RejectedExecutionException e2) {
            AbstractC10980bb.m20340b(e2);
            return EnumC0782b.INSTANCE;
        }
    }
}
