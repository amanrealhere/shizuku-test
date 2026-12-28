package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
import p037bu.RunnableC1203a;

/* JADX INFO: renamed from: com.google.common.util.concurrent.z */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableFutureC1751z extends AbstractFuture implements RunnableFuture, InterfaceC1730e {

    /* JADX INFO: renamed from: a */
    public volatile RunnableC1750y f7385a;

    public RunnableFutureC1751z(Callable callable) {
        this.f7385a = new RunnableC1750y(this, callable);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        RunnableC1750y runnableC1750y;
        super.afterDone();
        if (wasInterrupted() && (runnableC1750y = this.f7385a) != null) {
            RunnableC1203a runnableC1203a = RunnableC1750y.f7382d;
            RunnableC1203a runnableC1203a2 = RunnableC1750y.f7381c;
            Runnable runnable = (Runnable) runnableC1750y.get();
            if (runnable instanceof Thread) {
                RunnableC1741p runnableC1741p = new RunnableC1741p(runnableC1750y);
                RunnableC1741p.m3812a(runnableC1741p, Thread.currentThread());
                if (runnableC1750y.compareAndSet(runnable, runnableC1741p)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (((Runnable) runnableC1750y.getAndSet(runnableC1203a2)) == runnableC1203a) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th2) {
                        if (((Runnable) runnableC1750y.getAndSet(runnableC1203a2)) == runnableC1203a) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th2;
                    }
                }
            }
        }
        this.f7385a = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        RunnableC1750y runnableC1750y = this.f7385a;
        if (runnableC1750y == null) {
            return super.pendingToString();
        }
        return "task=[" + runnableC1750y + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        RunnableC1750y runnableC1750y = this.f7385a;
        if (runnableC1750y != null) {
            runnableC1750y.run();
        }
        this.f7385a = null;
    }
}
