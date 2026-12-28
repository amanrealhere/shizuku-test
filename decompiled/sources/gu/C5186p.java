package gu;

import au.C0783c;
import au.EnumC0782b;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p522w9.AbstractC10980bb;
import p530wt.AbstractC11519e;
import p530wt.RunnableC11518d;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5186p extends AbstractC11519e {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f24225a;

    /* JADX INFO: renamed from: b */
    public final C0783c f24226b = new C0783c(1);

    /* JADX INFO: renamed from: c */
    public volatile boolean f24227c;

    public C5186p(ScheduledExecutorService scheduledExecutorService) {
        this.f24225a = scheduledExecutorService;
    }

    @Override // p530wt.AbstractC11519e
    /* JADX INFO: renamed from: a */
    public final InterfaceC12092a mo12632a(RunnableC11518d runnableC11518d, long j11, TimeUnit timeUnit) {
        if (this.f24227c) {
            return EnumC0782b.INSTANCE;
        }
        RunnableC5184n runnableC5184n = new RunnableC5184n(runnableC11518d, this.f24226b);
        this.f24226b.m2312a(runnableC5184n);
        try {
            runnableC5184n.m12637a(j11 <= 0 ? this.f24225a.submit((Callable) runnableC5184n) : this.f24225a.schedule((Callable) runnableC5184n, j11, timeUnit));
            return runnableC5184n;
        } catch (RejectedExecutionException e2) {
            dispose();
            AbstractC10980bb.m20340b(e2);
            return EnumC0782b.INSTANCE;
        }
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        if (this.f24227c) {
            return;
        }
        this.f24227c = true;
        this.f24226b.dispose();
    }
}
