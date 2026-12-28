package com.google.common.util.concurrent;

import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.common.util.concurrent.t */
/* JADX INFO: loaded from: classes.dex */
public final class ScheduledFutureC1745t extends AbstractC3294c implements ScheduledFuture, ListenableFuture, Future {

    /* JADX INFO: renamed from: c */
    public final AbstractFuture f7373c;

    /* JADX INFO: renamed from: d */
    public final ScheduledFuture f7374d;

    public ScheduledFutureC1745t(AbstractFuture abstractFuture, ScheduledFuture scheduledFuture) {
        this.f7373c = abstractFuture;
        this.f7374d = scheduledFuture;
    }

    @Override // com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c
    /* JADX INFO: renamed from: a */
    public final Object mo3813a() {
        return this.f7373c;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f7373c.addListener(runnable, executor);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3814c(boolean z9) {
        return this.f7373c.cancel(z9);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        boolean zM3814c = m3814c(z9);
        if (zM3814c) {
            this.f7374d.cancel(z9);
        }
        return zM3814c;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f7374d.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7373c.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f7374d.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7373c.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7373c.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) {
        return this.f7373c.get(j11, timeUnit);
    }
}
