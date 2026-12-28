package p021ay;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.RunnableC6423b;
import p005a4.RunnableC0089a;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;

/* JADX INFO: renamed from: ay.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0929u0 extends ExecutorCoroutineDispatcher implements InterfaceC0887g0 {

    /* JADX INFO: renamed from: c */
    public final Executor f3986c;

    public C0929u0(Executor executor) {
        this.f3986c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            this.f3986c.execute(runnable);
        } catch (RejectedExecutionException e2) {
            AbstractC0878d0.m2367i(coroutineContext, AbstractC0878d0.m2359a("The task was rejected", e2));
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e.f27668c.mo2478D(coroutineContext, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f3986c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: d */
    public final void mo2393d(long j11, C0904m c0904m) {
        Executor executor = this.f3986c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            RunnableC0089a runnableC0089a = new RunnableC0089a(2, this, c0904m);
            CoroutineContext coroutineContext = c0904m.f3958e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnableC0089a, j11, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                AbstractC0878d0.m2367i(coroutineContext, AbstractC0878d0.m2359a("The task was rejected", e2));
            }
        }
        if (scheduledFutureSchedule != null) {
            c0904m.m2462t(new C0892i(0, scheduledFutureSchedule));
        } else {
            RunnableC6423b.f28161M.mo2393d(j11, c0904m);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0929u0) && ((C0929u0) obj).f3986c == this.f3986c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3986c);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    /* JADX INFO: renamed from: i0 */
    public final Executor mo2479i0() {
        return this.f3986c;
    }

    @Override // p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: s */
    public final InterfaceC0905m0 mo2394s(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        Executor executor = this.f3986c;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j11, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                AbstractC0878d0.m2367i(coroutineContext, AbstractC0878d0.m2359a("The task was rejected", e2));
            }
        }
        return scheduledFutureSchedule != null ? new C0902l0(scheduledFutureSchedule) : RunnableC6423b.f28161M.mo2394s(j11, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        return this.f3986c.toString();
    }
}
