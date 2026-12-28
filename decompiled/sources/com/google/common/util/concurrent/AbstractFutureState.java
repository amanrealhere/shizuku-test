package com.google.common.util.concurrent;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p173gc.AbstractC5129a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFutureState extends AbstractC5129a implements ListenableFuture {
    private static final AtomicHelper ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    volatile AbstractFuture.Listener listenersField;
    volatile Object valueField;
    volatile Waiter waitersField;
    static final Object NULL = new Object();
    static final LazyLogger log = new LazyLogger(AbstractFuture.class);

    public static abstract class AtomicHelper {
        /* JADX INFO: renamed from: a */
        public abstract String mo3801a();

        /* JADX INFO: renamed from: b */
        public abstract boolean mo3802b(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener, AbstractFuture.Listener listener2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo3803c(AbstractFutureState abstractFutureState, Object obj, Object obj2);

        /* JADX INFO: renamed from: d */
        public abstract boolean mo3804d(AbstractFutureState abstractFutureState, Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: e */
        public abstract AbstractFuture.Listener mo3805e(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener);

        /* JADX INFO: renamed from: f */
        public abstract Waiter mo3806f(AbstractFutureState abstractFutureState);

        /* JADX INFO: renamed from: g */
        public abstract void mo3807g(Waiter waiter, Waiter waiter2);

        /* JADX INFO: renamed from: h */
        public abstract void mo3808h(Waiter waiter, Thread thread);
    }

    public static final class Waiter {

        /* JADX INFO: renamed from: c */
        public static final Waiter f7337c = new Waiter();

        /* JADX INFO: renamed from: a */
        public volatile Thread f7338a;

        /* JADX INFO: renamed from: b */
        public volatile Waiter f7339b;

        public Waiter() {
            AbstractFutureState.access$000(this, Thread.currentThread());
        }
    }

    static {
        boolean z9;
        AtomicHelper c1733h;
        Throwable th2;
        AtomicHelper c1735j;
        try {
            z9 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z9 = false;
        }
        GENERATE_CANCELLATION_CAUSES = z9;
        String property = System.getProperty("java.runtime.name", "");
        Throwable e2 = null;
        if (property == null || property.contains("Android")) {
            try {
                c1735j = new C1735j();
            } catch (Error | Exception e11) {
                try {
                    c1733h = new C1732g();
                } catch (Error | Exception e12) {
                    e2 = e12;
                    c1733h = new C1733h();
                }
                AtomicHelper atomicHelper = c1733h;
                th2 = e11;
                c1735j = atomicHelper;
            }
        } else {
            try {
                c1735j = new C1732g();
            } catch (NoClassDefFoundError unused2) {
                c1735j = new C1733h();
            }
        }
        th2 = null;
        ATOMIC_HELPER = c1735j;
        if (e2 != null) {
            LazyLogger lazyLogger = log;
            Logger loggerM3809a = lazyLogger.m3809a();
            Level level = Level.SEVERE;
            loggerM3809a.log(level, "UnsafeAtomicHelper is broken!", th2);
            lazyLogger.m3809a().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", e2);
        }
    }

    public static void access$000(Waiter waiter, Thread thread) {
        ATOMIC_HELPER.mo3808h(waiter, thread);
    }

    public static void access$100(Waiter waiter, Waiter waiter2) {
        ATOMIC_HELPER.mo3807g(waiter, waiter2);
    }

    public static String atomicHelperTypeForTest() {
        return ATOMIC_HELPER.mo3801a();
    }

    public static boolean casValue(AbstractFutureState future, Object expect, Object update) {
        return ATOMIC_HELPER.mo3803c(future, expect, update);
    }

    /* JADX INFO: renamed from: a */
    public final void m3800a(Waiter waiter) {
        waiter.f7338a = null;
        while (true) {
            Waiter waiter2 = this.waitersField;
            if (waiter2 == Waiter.f7337c) {
                return;
            }
            Waiter waiter3 = null;
            while (waiter2 != null) {
                Waiter waiter4 = waiter2.f7339b;
                if (waiter2.f7338a != null) {
                    waiter3 = waiter2;
                } else if (waiter3 != null) {
                    waiter3.f7339b = waiter4;
                    if (waiter3.f7338a == null) {
                    }
                } else if (!ATOMIC_HELPER.mo3804d(this, waiter2, waiter4)) {
                }
                waiter2 = waiter4;
            }
            return;
        }
    }

    public final Object blockingGet(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        long j11;
        Waiter waiter = Waiter.f7337c;
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.valueField;
        if ((obj != null) && AbstractFuture.notInstanceOfDelegatingToFuture(obj)) {
            return AbstractFuture.getDoneValue(obj);
        }
        long j12 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            Waiter waiter2 = this.waitersField;
            if (waiter2 != waiter) {
                Waiter waiter3 = new Waiter();
                while (true) {
                    access$100(waiter3, waiter2);
                    if (ATOMIC_HELPER.mo3804d(this, waiter2, waiter3)) {
                        j11 = j12;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m3800a(waiter3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.valueField;
                            if ((obj2 != null) && AbstractFuture.notInstanceOfDelegatingToFuture(obj2)) {
                                return AbstractFuture.getDoneValue(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m3800a(waiter3);
                        break;
                    }
                    long j13 = j12;
                    waiter2 = this.waitersField;
                    if (waiter2 != waiter) {
                        j12 = j13;
                    }
                }
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return AbstractFuture.getDoneValue(obj3);
        }
        j11 = 0;
        while (nanos > j11) {
            Object obj4 = this.valueField;
            if ((obj4 != null) && AbstractFuture.notInstanceOfDelegatingToFuture(obj4)) {
                return AbstractFuture.getDoneValue(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = unit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbM169u = AbstractC0073a.m169u(timeout, "Waited ", " ");
        sbM169u.append(unit.toString().toLowerCase(locale));
        String string3 = sbM169u.toString();
        if (nanos + 1000 < j11) {
            String strM19441g = AbstractC10177l0.m19441g(string3, " (plus ");
            long j14 = -nanos;
            long jConvert = unit.convert(j14, TimeUnit.NANOSECONDS);
            long nanos2 = j14 - unit.toNanos(jConvert);
            boolean z9 = jConvert == j11 || nanos2 > 1000;
            if (jConvert > j11) {
                String strM19441g2 = strM19441g + jConvert + " " + lowerCase;
                if (z9) {
                    strM19441g2 = AbstractC10177l0.m19441g(strM19441g2, ",");
                }
                strM19441g = AbstractC10177l0.m19441g(strM19441g2, " ");
            }
            if (z9) {
                strM19441g = strM19441g + nanos2 + " nanoseconds ";
            }
            string3 = AbstractC10177l0.m19441g(strM19441g, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC10177l0.m19441g(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(AbstractC10177l0.m19442h(string3, " for ", string));
    }

    public final boolean casListeners(AbstractFuture.Listener expect, AbstractFuture.Listener update) {
        return ATOMIC_HELPER.mo3802b(this, expect, update);
    }

    public final AbstractFuture.Listener gasListeners(AbstractFuture.Listener update) {
        return ATOMIC_HELPER.mo3805e(this, update);
    }

    public final AbstractFuture.Listener listeners() {
        return this.listenersField;
    }

    public final void releaseWaiters() {
        for (Waiter waiterMo3806f = ATOMIC_HELPER.mo3806f(this); waiterMo3806f != null; waiterMo3806f = waiterMo3806f.f7339b) {
            Thread thread = waiterMo3806f.f7338a;
            if (thread != null) {
                waiterMo3806f.f7338a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final Object value() {
        return this.valueField;
    }

    public final Object blockingGet() throws ExecutionException, InterruptedException {
        Object obj;
        Waiter waiter = Waiter.f7337c;
        if (!Thread.interrupted()) {
            Object obj2 = this.valueField;
            if ((obj2 != null) & AbstractFuture.notInstanceOfDelegatingToFuture(obj2)) {
                return AbstractFuture.getDoneValue(obj2);
            }
            Waiter waiter2 = this.waitersField;
            if (waiter2 != waiter) {
                Waiter waiter3 = new Waiter();
                do {
                    access$100(waiter3, waiter2);
                    if (ATOMIC_HELPER.mo3804d(this, waiter2, waiter3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.valueField;
                            } else {
                                m3800a(waiter3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & AbstractFuture.notInstanceOfDelegatingToFuture(obj)));
                        return AbstractFuture.getDoneValue(obj);
                    }
                    waiter2 = this.waitersField;
                } while (waiter2 != waiter);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return AbstractFuture.getDoneValue(obj3);
        }
        throw new InterruptedException();
    }
}
