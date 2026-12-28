package p602z2;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12705we;

/* JADX INFO: renamed from: z2.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12971g implements ListenableFuture {

    /* JADX INFO: renamed from: d */
    public static final boolean f47966d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f47967e = Logger.getLogger(AbstractC12971g.class.getName());

    /* JADX INFO: renamed from: f */
    public static final AbstractC12705we f47968f;

    /* JADX INFO: renamed from: s */
    public static final Object f47969s;

    /* JADX INFO: renamed from: a */
    public volatile Object f47970a;

    /* JADX INFO: renamed from: b */
    public volatile C12967c f47971b;

    /* JADX INFO: renamed from: c */
    public volatile C12970f f47972c;

    static {
        AbstractC12705we c12969e;
        try {
            c12969e = new C12968d(AtomicReferenceFieldUpdater.newUpdater(C12970f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C12970f.class, C12970f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC12971g.class, C12970f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC12971g.class, C12967c.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC12971g.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c12969e = new C12969e();
        }
        f47968f = c12969e;
        if (th != null) {
            f47967e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f47969s = new Object();
    }

    /* JADX INFO: renamed from: b */
    public static void m22506b(AbstractC12971g abstractC12971g) {
        C12970f c12970f;
        C12967c c12967c;
        C12967c c12967c2;
        C12967c c12967c3;
        do {
            c12970f = abstractC12971g.f47972c;
        } while (!f47968f.mo22217c(abstractC12971g, c12970f, C12970f.f47963c));
        while (true) {
            c12967c = null;
            if (c12970f == null) {
                break;
            }
            Thread thread = c12970f.f47964a;
            if (thread != null) {
                c12970f.f47964a = null;
                LockSupport.unpark(thread);
            }
            c12970f = c12970f.f47965b;
        }
        do {
            c12967c2 = abstractC12971g.f47971b;
        } while (!f47968f.mo22215a(abstractC12971g, c12967c2, C12967c.f47954d));
        while (true) {
            c12967c3 = c12967c;
            c12967c = c12967c2;
            if (c12967c == null) {
                break;
            }
            c12967c2 = c12967c.f47957c;
            c12967c.f47957c = c12967c3;
        }
        while (c12967c3 != null) {
            C12967c c12967c4 = c12967c3.f47957c;
            m22507c(c12967c3.f47955a, c12967c3.f47956b);
            c12967c3 = c12967c4;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m22507c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f47967e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m22508d(Object obj) throws ExecutionException {
        if (obj instanceof C12965a) {
            Throwable th2 = ((C12965a) obj).f47952a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof C12966b) {
            throw new ExecutionException(((C12966b) obj).f47953a);
        }
        if (obj == f47969s) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public static Object m22509e(Future future) {
        Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th2) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m22510a(StringBuilder sb2) {
        try {
            Object objM22509e = m22509e(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objM22509e == this ? "this future" : String.valueOf(objM22509e));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e2.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        executor.getClass();
        C12967c c12967c = this.f47971b;
        C12967c c12967c2 = C12967c.f47954d;
        if (c12967c != c12967c2) {
            C12967c c12967c3 = new C12967c(runnable, executor);
            do {
                c12967c3.f47957c = c12967c;
                if (f47968f.mo22215a(this, c12967c, c12967c3)) {
                    return;
                } else {
                    c12967c = this.f47971b;
                }
            } while (c12967c != c12967c2);
        }
        m22507c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        C12965a c12965a;
        Object obj = this.f47970a;
        if (obj != null) {
            return false;
        }
        if (f47966d) {
            c12965a = new C12965a(new CancellationException("Future.cancel() was called."), z9);
        } else {
            c12965a = z9 ? C12965a.f47950b : C12965a.f47951c;
        }
        if (!f47968f.mo22216b(this, obj, c12965a)) {
            return false;
        }
        m22506b(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public String mo22511f() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: g */
    public final void m22512g(C12970f c12970f) {
        c12970f.f47964a = null;
        while (true) {
            C12970f c12970f2 = this.f47972c;
            if (c12970f2 == C12970f.f47963c) {
                return;
            }
            C12970f c12970f3 = null;
            while (c12970f2 != null) {
                C12970f c12970f4 = c12970f2.f47965b;
                if (c12970f2.f47964a != null) {
                    c12970f3 = c12970f2;
                } else if (c12970f3 != null) {
                    c12970f3.f47965b = c12970f4;
                    if (c12970f3.f47964a == null) {
                    }
                } else if (!f47968f.mo22217c(this, c12970f2, c12970f4)) {
                }
                c12970f2 = c12970f4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C12970f c12970f = C12970f.f47963c;
        long nanos = timeUnit.toNanos(j11);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f47970a;
        if (obj != null) {
            return m22508d(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C12970f c12970f2 = this.f47972c;
            if (c12970f2 != c12970f) {
                C12970f c12970f3 = new C12970f();
                while (true) {
                    AbstractC12705we abstractC12705we = f47968f;
                    abstractC12705we.mo22218d(c12970f3, c12970f2);
                    if (abstractC12705we.mo22217c(this, c12970f2, c12970f3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m22512g(c12970f3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f47970a;
                            if (obj2 != null) {
                                return m22508d(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m22512g(c12970f3);
                        break;
                    }
                    c12970f2 = this.f47972c;
                    if (c12970f2 == c12970f) {
                    }
                }
            }
            return m22508d(this.f47970a);
        }
        while (nanos > 0) {
            Object obj3 = this.f47970a;
            if (obj3 != null) {
                return m22508d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbM169u = AbstractC0073a.m169u(j11, "Waited ", " ");
        sbM169u.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbM169u.toString();
        if (nanos + 1000 < 0) {
            String strM19441g = AbstractC10177l0.m19441g(string3, " (plus ");
            long j12 = -nanos;
            long jConvert = timeUnit.convert(j12, TimeUnit.NANOSECONDS);
            long nanos2 = j12 - timeUnit.toNanos(jConvert);
            boolean z9 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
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

    /* JADX INFO: renamed from: h */
    public boolean m22513h(Throwable th2) {
        if (!f47968f.mo22216b(this, null, new C12966b(th2))) {
            return false;
        }
        m22506b(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f47970a instanceof C12965a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f47970a != null;
    }

    public final String toString() {
        String strMo22511f;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f47970a instanceof C12965a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m22510a(sb2);
        } else {
            try {
                strMo22511f = mo22511f();
            } catch (RuntimeException e2) {
                strMo22511f = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strMo22511f != null && !strMo22511f.isEmpty()) {
                AbstractC10177l0.m19458x(sb2, "PENDING, info=[", strMo22511f, "]");
            } else if (isDone()) {
                m22510a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C12970f c12970f = C12970f.f47963c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f47970a;
            if (obj2 != null) {
                return m22508d(obj2);
            }
            C12970f c12970f2 = this.f47972c;
            if (c12970f2 != c12970f) {
                C12970f c12970f3 = new C12970f();
                do {
                    AbstractC12705we abstractC12705we = f47968f;
                    abstractC12705we.mo22218d(c12970f3, c12970f2);
                    if (abstractC12705we.mo22217c(this, c12970f2, c12970f3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f47970a;
                            } else {
                                m22512g(c12970f3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m22508d(obj);
                    }
                    c12970f2 = this.f47972c;
                } while (c12970f2 != c12970f);
            }
            return m22508d(this.f47970a);
        }
        throw new InterruptedException();
    }
}
