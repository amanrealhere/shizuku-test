package com.google.common.util.concurrent;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import p173gc.AbstractC5129a;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12562of;
import p578y9.AbstractC12580pf;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFuture extends AbstractFutureState {
    /* JADX INFO: renamed from: d */
    public static void m3795d(AbstractFuture abstractFuture, boolean z9) {
        Listener listener = null;
        while (true) {
            abstractFuture.releaseWaiters();
            if (z9) {
                abstractFuture.interruptTask();
                z9 = false;
            }
            abstractFuture.afterDone();
            Listener listener2 = listener;
            Listener listenerGasListeners = abstractFuture.gasListeners(Listener.f7333d);
            Listener listener3 = listener2;
            while (listenerGasListeners != null) {
                Listener listener4 = listenerGasListeners.f7336c;
                listenerGasListeners.f7336c = listener3;
                listener3 = listenerGasListeners;
                listenerGasListeners = listener4;
            }
            while (listener3 != null) {
                listener = listener3.f7336c;
                Runnable runnable = listener3.f7334a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof RunnableC1727b) {
                    RunnableC1727b runnableC1727b = (RunnableC1727b) runnable2;
                    abstractFuture = runnableC1727b.f7347a;
                    if (abstractFuture.value() != runnableC1727b || !AbstractFutureState.casValue(abstractFuture, runnableC1727b, m3797f(runnableC1727b.f7348b))) {
                    }
                } else {
                    Executor executor = listener3.f7335b;
                    Objects.requireNonNull(executor);
                    m3796e(runnable2, executor);
                }
                listener3 = listener;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3796e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            AbstractFutureState.log.m3809a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static Object m3797f(ListenableFuture listenableFuture) {
        Object obj;
        Throwable thTryInternalFastPathGetFailure;
        if (listenableFuture instanceof InterfaceC1730e) {
            Object objValue = ((AbstractFuture) listenableFuture).value();
            if (objValue instanceof C1726a) {
                C1726a c1726a = (C1726a) objValue;
                Throwable th2 = c1726a.f7346b;
                if (c1726a.f7345a) {
                    objValue = th2 != null ? new C1726a(th2, false) : C1726a.f7344d;
                }
            }
            Objects.requireNonNull(objValue);
            return objValue;
        }
        if ((listenableFuture instanceof AbstractC5129a) && (thTryInternalFastPathGetFailure = ((AbstractC5129a) listenableFuture).tryInternalFastPathGetFailure()) != null) {
            return new C1729d(thTryInternalFastPathGetFailure);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        boolean z9 = true;
        if ((!AbstractFutureState.GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            C1726a c1726a2 = C1726a.f7344d;
            Objects.requireNonNull(c1726a2);
            return c1726a2;
        }
        boolean z11 = false;
        while (true) {
            try {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z11 = z9;
                } catch (Throwable th3) {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    throw th3;
                }
            } catch (Error | Exception e2) {
                return new C1729d(e2);
            } catch (CancellationException e11) {
                if (zIsCancelled) {
                    return new C1726a(e11, false);
                }
                return new C1729d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e11));
            } catch (ExecutionException e12) {
                if (!zIsCancelled) {
                    return new C1729d(e12.getCause());
                }
                return new C1726a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture, e12), false);
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? AbstractFutureState.NULL : obj;
        }
        return new C1726a(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <V> V getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof C1726a) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((C1726a) obj).f7346b);
            throw cancellationException;
        }
        if (obj instanceof C1729d) {
            throw new ExecutionException(((C1729d) obj).f7351a);
        }
        if (obj == AbstractFutureState.NULL) {
            return null;
        }
        return obj;
    }

    public static boolean notInstanceOfDelegatingToFuture(Object obj) {
        return !(obj instanceof RunnableC1727b);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable listener, Executor executor) {
        Listener listenerListeners;
        Listener listener2;
        AbstractC12580pf.m22112i(listener, "Runnable was null.");
        AbstractC12580pf.m22112i(executor, "Executor was null.");
        if (!isDone() && (listenerListeners = listeners()) != (listener2 = Listener.f7333d)) {
            Listener listener3 = new Listener(listener, executor);
            do {
                listener3.f7336c = listenerListeners;
                if (casListeners(listenerListeners, listener3)) {
                    return;
                } else {
                    listenerListeners = listeners();
                }
            } while (listenerListeners != listener2);
        }
        m3796e(listener, executor);
    }

    public void afterDone() {
    }

    /* JADX INFO: renamed from: b */
    public final void m3798b(StringBuilder sb2) {
        Object obj;
        boolean z9 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z9 = true;
                } catch (Throwable th2) {
                    if (z9) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (ExecutionException e2) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e2.getCause());
                sb2.append("]");
                return;
            } catch (Exception e11) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e11.getClass());
                sb2.append(" thrown from get()]");
                return;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        m3799c(sb2, obj);
        sb2.append("]");
    }

    /* JADX INFO: renamed from: c */
    public final void m3799c(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append(Log.TAG_SEPARATOR);
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        C1726a c1726a;
        Object objValue = value();
        if (!(objValue == null) && !(objValue instanceof RunnableC1727b)) {
            return false;
        }
        if (AbstractFutureState.GENERATE_CANCELLATION_CAUSES) {
            c1726a = new C1726a(new CancellationException("Future.cancel() was called."), z9);
        } else {
            c1726a = z9 ? C1726a.f7343c : C1726a.f7344d;
            Objects.requireNonNull(c1726a);
        }
        boolean z11 = false;
        while (true) {
            if (AbstractFutureState.casValue(this, objValue, c1726a)) {
                m3795d(this, z9);
                if (objValue instanceof RunnableC1727b) {
                    ListenableFuture listenableFuture = ((RunnableC1727b) objValue).f7348b;
                    if (listenableFuture instanceof InterfaceC1730e) {
                        this = (AbstractFuture) listenableFuture;
                        objValue = this.value();
                        if ((objValue == null) | (objValue instanceof RunnableC1727b)) {
                            z11 = true;
                        }
                    } else {
                        listenableFuture.cancel(z9);
                    }
                }
                return true;
            }
            objValue = this.value();
            if (notInstanceOfDelegatingToFuture(objValue)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        return blockingGet();
    }

    public final Object getFromAlreadyDoneTrustedFuture() throws ExecutionException {
        Object objValue = value();
        if (!(objValue == null) && !(objValue instanceof RunnableC1727b)) {
            return getDoneValue(objValue);
        }
        throw new IllegalStateException("Cannot get() on a pending future.");
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return value() instanceof C1726a;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object objValue = value();
        return notInstanceOfDelegatingToFuture(objValue) & (objValue != null);
    }

    public final void maybePropagateCancellationTo(Future<?> related) {
        if ((related != null) && isCancelled()) {
            related.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object value) {
        if (value == null) {
            value = AbstractFutureState.NULL;
        }
        if (!AbstractFutureState.casValue(this, null, value)) {
            return false;
        }
        m3795d(this, false);
        return true;
    }

    public boolean setException(Throwable throwable) {
        if (!AbstractFutureState.casValue(this, null, new C1729d(throwable))) {
            return false;
        }
        m3795d(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    public boolean setFuture(ListenableFuture future) {
        C1729d c1729d;
        future.getClass();
        Object objValue = value();
        if (objValue != null) {
            if (objValue instanceof C1726a) {
                future.cancel(((C1726a) objValue).f7345a);
            }
        } else if (!future.isDone()) {
            RunnableC1727b runnableC1727b = new RunnableC1727b(this, future);
            if (AbstractFutureState.casValue(this, null, runnableC1727b)) {
                try {
                    future.addListener(runnableC1727b, EnumC1736k.INSTANCE);
                    return true;
                } catch (Throwable th2) {
                    try {
                        c1729d = new C1729d(th2);
                    } catch (Error | Exception unused) {
                        c1729d = C1729d.f7350b;
                    }
                    AbstractFutureState.casValue(this, runnableC1727b, c1729d);
                    return true;
                }
            }
            objValue = value();
            if (objValue instanceof C1726a) {
                future.cancel(((C1726a) objValue).f7345a);
            }
        } else if (AbstractFutureState.casValue(this, null, m3797f(future))) {
            m3795d(this, false);
            return true;
        }
        return false;
    }

    public String toString() {
        String strPendingToString;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m3798b(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object objValue = value();
            if (objValue instanceof RunnableC1727b) {
                sb2.append(", setFuture=[");
                ListenableFuture listenableFuture = ((RunnableC1727b) objValue).f7348b;
                try {
                    if (listenableFuture == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(listenableFuture);
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th2.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strPendingToString = pendingToString();
                    if (AbstractC12562of.m22086a(strPendingToString)) {
                        strPendingToString = null;
                    }
                } catch (Throwable th3) {
                    if ((th3 instanceof Error) && !(th3 instanceof StackOverflowError)) {
                        throw th3;
                    }
                    strPendingToString = "Exception thrown from implementation: " + th3.getClass();
                }
                if (strPendingToString != null) {
                    AbstractC10177l0.m19458x(sb2, ", info=[", strPendingToString, "]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                m3798b(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // p173gc.AbstractC5129a
    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof InterfaceC1730e)) {
            return null;
        }
        Object objValue = value();
        if (objValue instanceof C1729d) {
            return ((C1729d) objValue).f7351a;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object objValue = value();
        return (objValue instanceof C1726a) && ((C1726a) objValue).f7345a;
    }

    @Override // java.util.concurrent.Future
    public Object get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        return blockingGet(timeout, unit);
    }

    public static final class Listener {

        /* JADX INFO: renamed from: d */
        public static final Listener f7333d = new Listener();

        /* JADX INFO: renamed from: a */
        public final Runnable f7334a;

        /* JADX INFO: renamed from: b */
        public final Executor f7335b;

        /* JADX INFO: renamed from: c */
        public Listener f7336c;

        public Listener(Runnable runnable, Executor executor) {
            this.f7334a = runnable;
            this.f7335b = executor;
        }

        public Listener() {
            this.f7334a = null;
            this.f7335b = null;
        }
    }
}
