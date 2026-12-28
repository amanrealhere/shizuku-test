package gu;

import au.C0783c;
import au.EnumC0782b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p530wt.AbstractC11519e;
import p530wt.RunnableC11518d;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.f */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC5176f extends AbstractC11519e implements Runnable {

    /* JADX INFO: renamed from: b */
    public final RunnableC5175e f24192b;

    /* JADX INFO: renamed from: c */
    public final C5177g f24193c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f24194d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public final C0783c f24191a = new C0783c(1);

    public RunnableC5176f(RunnableC5175e runnableC5175e) {
        C5177g c5177g;
        C5177g c5177g2;
        this.f24192b = runnableC5175e;
        if (runnableC5175e.f24187c.f3772b) {
            c5177g2 = C5178h.f24200f;
        } else {
            do {
                if (runnableC5175e.f24186b.isEmpty()) {
                    c5177g = new C5177g(runnableC5175e.f24190f);
                    runnableC5175e.f24187c.m2312a(c5177g);
                    break;
                }
                c5177g = (C5177g) runnableC5175e.f24186b.poll();
            } while (c5177g == null);
            c5177g2 = c5177g;
        }
        this.f24193c = c5177g2;
    }

    @Override // p530wt.AbstractC11519e
    /* JADX INFO: renamed from: a */
    public final InterfaceC12092a mo12632a(RunnableC11518d runnableC11518d, long j11, TimeUnit timeUnit) {
        return this.f24191a.f3772b ? EnumC0782b.INSTANCE : this.f24193c.m12635b(runnableC11518d, j11, timeUnit, this.f24191a);
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        if (this.f24194d.compareAndSet(false, true)) {
            this.f24191a.dispose();
            if (C5178h.f24201g) {
                this.f24193c.m12635b(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            RunnableC5175e runnableC5175e = this.f24192b;
            runnableC5175e.getClass();
            long jNanoTime = System.nanoTime() + runnableC5175e.f24185a;
            C5177g c5177g = this.f24193c;
            c5177g.f24195c = jNanoTime;
            runnableC5175e.f24186b.offer(c5177g);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC5175e runnableC5175e = this.f24192b;
        runnableC5175e.getClass();
        long jNanoTime = System.nanoTime() + runnableC5175e.f24185a;
        C5177g c5177g = this.f24193c;
        c5177g.f24195c = jNanoTime;
        runnableC5175e.f24186b.offer(c5177g);
    }
}
