package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: com.google.common.util.concurrent.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1740o implements ListenableFuture {

    /* JADX INFO: renamed from: b */
    public static final C1740o f7367b = new C1740o(null);

    /* JADX INFO: renamed from: c */
    public static final LazyLogger f7368c = new LazyLogger(C1740o.class);

    /* JADX INFO: renamed from: a */
    public final Object f7369a;

    public C1740o(Object obj) {
        this.f7369a = obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        AbstractC12580pf.m22112i(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            f7368c.m3809a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7369a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f7369a + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f7369a;
    }
}
