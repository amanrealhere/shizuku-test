package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import af.C0244b;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import java.lang.AutoCloseable;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 ,*\f\b\u0000\u0010\u0001*\u00060\u0002j\u0002`\u00032\u00020\u0004:\u0001,B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0004JM\u0010!\u001a\u0002H\"\"\u0004\b\u0001\u0010\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u00020%0$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u00020%0$2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0$¢\u0006\u0002\u0010(JC\u0010)\u001a\u0002H\"\"\u0004\b\u0001\u0010\"2\u0006\u0010*\u001a\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u00020%0$2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\"0$H\u0002¢\u0006\u0002\u0010+R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006-"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ReusableSession;", "T", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "idleTimeoutMs", "", "create", "Lkotlin/Function0;", "<init>", "(JLkotlin/jvm/functions/Function0;)V", "lock", "instance", "Ljava/lang/AutoCloseable;", "owners", "", "pending", "Ljava/util/concurrent/ScheduledFuture;", "generation", "executor", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "getExecutor", "()Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "executor$delegate", "Lkotlin/Lazy;", "cancelIdle", "", "closeCurrent", "reason", "", "retain", "owner", "release", "use", "R", "discard", "Lkotlin/Function1;", "", "retry", "block", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "runSecondAttempt", "target", "(Ljava/lang/AutoCloseable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ReusableSession<T extends AutoCloseable> {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "ReusableSession";
    private final Function0 create;

    /* JADX INFO: renamed from: executor$delegate, reason: from kotlin metadata */
    private final Lazy executor;
    private long generation;
    private final long idleTimeoutMs;
    private T instance;
    private final Object lock;
    private final Set<Object> owners;
    private ScheduledFuture<?> pending;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ReusableSession$Companion;", "", "<init>", "()V", "TAG", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ReusableSession(long j11, Function0 create) {
        AbstractC6405j.m14278f(create, "create");
        this.idleTimeoutMs = j11;
        this.create = create;
        this.lock = new Object();
        Set<Object> setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        AbstractC6405j.m14277e(setNewSetFromMap, "newSetFromMap(...)");
        this.owners = setNewSetFromMap;
        this.executor = AbstractC11248pe.m20529b(new C0244b(5));
    }

    private final void cancelIdle() {
        ScheduledFuture<?> scheduledFuture = this.pending;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.pending = null;
        this.generation++;
    }

    private final void closeCurrent(String reason) {
        Object objM20541a;
        T t5 = this.instance;
        if (t5 == null) {
            return;
        }
        this.instance = null;
        LibLogger.m5252i(TAG, "close: " + reason);
        try {
            AbstractC0073a.m174z(t5);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5251e(TAG, "close failed", thM14262a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledThreadPoolExecutor executor_delegate$lambda$3() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC2141a(0));
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setKeepAliveTime(1L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread executor_delegate$lambda$3$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, TAG);
        thread.setDaemon(true);
        return thread;
    }

    private final ScheduledThreadPoolExecutor getExecutor() {
        return (ScheduledThreadPoolExecutor) this.executor.getValue();
    }

    private final <R> R runSecondAttempt(T target, Function1 discard, Function1 block) throws InterruptedException {
        try {
            R r5 = (R) block.invoke(target);
            if (!((Boolean) discard.invoke(r5)).booleanValue()) {
                return r5;
            }
            closeCurrent("broken");
            return r5;
        } catch (InterruptedException e2) {
            closeCurrent("broken");
            Thread.currentThread().interrupt();
            throw e2;
        } catch (Throwable th2) {
            closeCurrent("broken");
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void use$lambda$14$lambda$13(ReusableSession reusableSession, long j11) {
        synchronized (reusableSession.lock) {
            if (reusableSession.generation == j11) {
                reusableSession.pending = null;
                reusableSession.closeCurrent("idle");
            }
        }
    }

    public final void release(Object owner) {
        AbstractC6405j.m14278f(owner, "owner");
        synchronized (this.lock) {
            if (this.owners.remove(owner) && this.owners.isEmpty()) {
                cancelIdle();
                closeCurrent("release");
            }
        }
    }

    public final void retain(Object owner) {
        AbstractC6405j.m14278f(owner, "owner");
        synchronized (this.lock) {
            this.owners.add(owner);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0098 A[Catch: all -> 0x0095, TryCatch #2 {all -> 0x0095, blocks: (B:4:0x0012, B:23:0x007a, B:25:0x007e, B:26:0x008e, B:29:0x0098, B:31:0x009c, B:40:0x00d4, B:42:0x00d8, B:50:0x00fa, B:52:0x00fe, B:53:0x0114, B:5:0x0015, B:10:0x001e, B:14:0x0038, B:16:0x0043, B:18:0x004f, B:20:0x0056, B:22:0x0062, B:34:0x00ae, B:35:0x00b3, B:37:0x00b5, B:39:0x00bc, B:46:0x00eb, B:48:0x00ed, B:49:0x00f9, B:15:0x003f), top: B:57:0x0012, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #2 {all -> 0x0095, blocks: (B:4:0x0012, B:23:0x007a, B:25:0x007e, B:26:0x008e, B:29:0x0098, B:31:0x009c, B:40:0x00d4, B:42:0x00d8, B:50:0x00fa, B:52:0x00fe, B:53:0x0114, B:5:0x0015, B:10:0x001e, B:14:0x0038, B:16:0x0043, B:18:0x004f, B:20:0x0056, B:22:0x0062, B:34:0x00ae, B:35:0x00b3, B:37:0x00b5, B:39:0x00bc, B:46:0x00eb, B:48:0x00ed, B:49:0x00f9, B:15:0x003f), top: B:57:0x0012, inners: #1 }] */
    public final <R> R use(Function1 discard, Function1 retry, Function1 block) {
        R r5;
        ScheduledThreadPoolExecutor executor;
        RunnableC2142b runnableC2142b;
        long j11;
        TimeUnit timeUnit;
        AbstractC6405j.m14278f(discard, "discard");
        AbstractC6405j.m14278f(retry, "retry");
        AbstractC6405j.m14278f(block, "block");
        synchronized (this.lock) {
            try {
                cancelIdle();
                try {
                    T t5 = this.instance;
                    boolean z9 = t5 != null;
                    if (t5 == null) {
                        LibLogger.m5252i(TAG, "create");
                        Object objInvoke = this.create.invoke();
                        this.instance = (T) objInvoke;
                        t5 = (T) objInvoke;
                    }
                    if (z9) {
                        LibLogger.m5252i(TAG, "reuse");
                    }
                    try {
                        try {
                            r5 = (R) block.invoke(t5);
                            if (((Boolean) discard.invoke(r5)).booleanValue()) {
                                closeCurrent("broken");
                                if (z9 && ((Boolean) retry.invoke(r5)).booleanValue()) {
                                    LibLogger.m5252i(TAG, "retry");
                                    Object objInvoke2 = this.create.invoke();
                                    this.instance = (T) objInvoke2;
                                    r5 = (R) runSecondAttempt((AutoCloseable) objInvoke2, discard, block);
                                    if (this.instance != null) {
                                        long j12 = this.generation;
                                        executor = getExecutor();
                                        runnableC2142b = new RunnableC2142b(this, j12, 0);
                                        j11 = this.idleTimeoutMs;
                                        timeUnit = TimeUnit.MILLISECONDS;
                                        this.pending = executor.schedule(runnableC2142b, j11, timeUnit);
                                    }
                                } else if (this.instance != null) {
                                    long j13 = this.generation;
                                    executor = getExecutor();
                                    runnableC2142b = new RunnableC2142b(this, j13, 0);
                                    j11 = this.idleTimeoutMs;
                                    timeUnit = TimeUnit.MILLISECONDS;
                                    this.pending = executor.schedule(runnableC2142b, j11, timeUnit);
                                }
                            } else if (this.instance != null) {
                                long j14 = this.generation;
                                executor = getExecutor();
                                runnableC2142b = new RunnableC2142b(this, j14, 0);
                                j11 = this.idleTimeoutMs;
                                timeUnit = TimeUnit.MILLISECONDS;
                                this.pending = executor.schedule(runnableC2142b, j11, timeUnit);
                            }
                        } catch (Throwable th2) {
                            closeCurrent("broken");
                            throw th2;
                        }
                    } catch (InterruptedException e2) {
                        closeCurrent("broken");
                        Thread.currentThread().interrupt();
                        throw e2;
                    } catch (ExecutionException e11) {
                        closeCurrent("broken");
                        if (!z9) {
                            throw e11;
                        }
                        LibLogger.m5252i(TAG, "retry");
                        Object objInvoke3 = this.create.invoke();
                        this.instance = (T) objInvoke3;
                        r5 = (R) runSecondAttempt((AutoCloseable) objInvoke3, discard, block);
                        if (this.instance != null) {
                            long j15 = this.generation;
                            executor = getExecutor();
                            runnableC2142b = new RunnableC2142b(this, j15, 0);
                            j11 = this.idleTimeoutMs;
                            timeUnit = TimeUnit.MILLISECONDS;
                        }
                    }
                } catch (Throwable th3) {
                    if (this.instance != null) {
                        this.pending = getExecutor().schedule(new RunnableC2142b(this, this.generation, 0), this.idleTimeoutMs, TimeUnit.MILLISECONDS);
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return r5;
    }
}
