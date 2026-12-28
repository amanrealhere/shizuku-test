package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import p004a3.C0076d;
import p457t9.CallableC9775p;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: com.google.common.util.concurrent.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1742q extends FutureTask implements ListenableFuture {

    /* JADX INFO: renamed from: a */
    public final C1737l f7371a;

    public C1742q(CallableC9775p callableC9775p) {
        super(callableC9775p);
        this.f7371a = new C1737l();
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        C1737l c1737l = this.f7371a;
        c1737l.getClass();
        AbstractC12580pf.m22112i(executor, "Executor was null.");
        synchronized (c1737l.f7364a) {
            try {
                if (c1737l.f7366c) {
                    C1737l.m3811a(runnable, executor);
                } else {
                    c1737l.f7365b = new C0076d(runnable, executor, c1737l.f7365b, 6);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        C1737l c1737l = this.f7371a;
        synchronized (c1737l.f7364a) {
            try {
                if (c1737l.f7366c) {
                    return;
                }
                c1737l.f7366c = true;
                C0076d c0076d = c1737l.f7365b;
                C0076d c0076d2 = null;
                c1737l.f7365b = null;
                while (c0076d != null) {
                    C0076d c0076d3 = (C0076d) c0076d.f180d;
                    c0076d.f180d = c0076d2;
                    c0076d2 = c0076d;
                    c0076d = c0076d3;
                }
                while (c0076d2 != null) {
                    C1737l.m3811a((Runnable) c0076d2.f178b, (Executor) c0076d2.f179c);
                    c0076d2 = (C0076d) c0076d2.f180d;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j11);
        return nanos <= 2147483647999999999L ? super.get(j11, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
