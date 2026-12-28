package com.google.common.util.concurrent;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import p037bu.RunnableC1203a;

/* JADX INFO: renamed from: com.google.common.util.concurrent.y */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1750y extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: c */
    public static final RunnableC1203a f7381c = new RunnableC1203a(1);

    /* JADX INFO: renamed from: d */
    public static final RunnableC1203a f7382d = new RunnableC1203a(1);

    /* JADX INFO: renamed from: a */
    public final Callable f7383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableFutureC1751z f7384b;

    public RunnableC1750y(RunnableFutureC1751z runnableFutureC1751z, Callable callable) {
        this.f7384b = runnableFutureC1751z;
        callable.getClass();
        this.f7383a = callable;
    }

    /* JADX INFO: renamed from: a */
    public final void m3815a(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC1741p runnableC1741p = null;
        boolean z9 = false;
        int i11 = 0;
        while (true) {
            boolean z11 = runnable instanceof RunnableC1741p;
            RunnableC1203a runnableC1203a = f7382d;
            if (!z11 && runnable != runnableC1203a) {
                break;
            }
            if (z11) {
                runnableC1741p = (RunnableC1741p) runnable;
            }
            i11++;
            if (i11 <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC1203a || compareAndSet(runnable, runnableC1203a)) {
                z9 = Thread.interrupted() || z9;
                LockSupport.park(runnableC1741p);
            }
            runnable = (Runnable) get();
        }
        if (z9) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objCall = null;
        if (compareAndSet(null, threadCurrentThread)) {
            RunnableFutureC1751z runnableFutureC1751z = this.f7384b;
            boolean zIsDone = runnableFutureC1751z.isDone();
            RunnableC1203a runnableC1203a = f7381c;
            if (!zIsDone) {
                try {
                    objCall = this.f7383a.call();
                } catch (Throwable th2) {
                    try {
                        if (th2 instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, runnableC1203a)) {
                            m3815a(threadCurrentThread);
                        }
                        if (zIsDone) {
                            return;
                        }
                        runnableFutureC1751z.setException(th2);
                        return;
                    } catch (Throwable th3) {
                        if (!compareAndSet(threadCurrentThread, runnableC1203a)) {
                            m3815a(threadCurrentThread);
                        }
                        if (!zIsDone) {
                            runnableFutureC1751z.set(null);
                        }
                        throw th3;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, runnableC1203a)) {
                m3815a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            runnableFutureC1751z.set(objCall);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f7381c) {
            str = "running=[DONE]";
        } else if (runnable instanceof RunnableC1741p) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, ArcCommonLog.TAG_COMMA);
        sbM8500q.append(this.f7383a.toString());
        return sbM8500q.toString();
    }
}
