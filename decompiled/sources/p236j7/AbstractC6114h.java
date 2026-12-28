package p236j7;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11356vb;

/* JADX INFO: renamed from: j7.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6114h implements ListenableFuture {

    /* JADX INFO: renamed from: d */
    public static final boolean f27217d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f27218e = Logger.getLogger(AbstractC6114h.class.getName());

    /* JADX INFO: renamed from: f */
    public static final AbstractC11356vb f27219f;

    /* JADX INFO: renamed from: s */
    public static final Object f27220s;

    /* JADX INFO: renamed from: a */
    public volatile Object f27221a;

    /* JADX INFO: renamed from: b */
    public volatile C6110d f27222b;

    /* JADX INFO: renamed from: c */
    public volatile C6113g f27223c;

    static {
        AbstractC11356vb c6112f;
        try {
            c6112f = new C6111e(AtomicReferenceFieldUpdater.newUpdater(C6113g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C6113g.class, C6113g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6114h.class, C6113g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6114h.class, C6110d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC6114h.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c6112f = new C6112f();
        }
        f27219f = c6112f;
        if (th != null) {
            f27218e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f27220s = new Object();
    }

    /* JADX INFO: renamed from: b */
    public static void m13887b(AbstractC6114h abstractC6114h) {
        C6113g c6113g;
        C6110d c6110d;
        C6110d c6110d2;
        C6110d c6110d3;
        do {
            c6113g = abstractC6114h.f27223c;
        } while (!f27219f.mo13884c(abstractC6114h, c6113g, C6113g.f27214c));
        while (true) {
            c6110d = null;
            if (c6113g == null) {
                break;
            }
            Thread thread = c6113g.f27215a;
            if (thread != null) {
                c6113g.f27215a = null;
                LockSupport.unpark(thread);
            }
            c6113g = c6113g.f27216b;
        }
        do {
            c6110d2 = abstractC6114h.f27222b;
        } while (!f27219f.mo13882a(abstractC6114h, c6110d2, C6110d.f27205d));
        while (true) {
            c6110d3 = c6110d;
            c6110d = c6110d2;
            if (c6110d == null) {
                break;
            }
            c6110d2 = c6110d.f27208c;
            c6110d.f27208c = c6110d3;
        }
        while (c6110d3 != null) {
            C6110d c6110d4 = c6110d3.f27208c;
            m13888c(c6110d3.f27206a, c6110d3.f27207b);
            c6110d3 = c6110d4;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m13888c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f27218e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m13889d(Object obj) throws ExecutionException {
        if (obj instanceof C6107a) {
            Throwable th2 = ((C6107a) obj).f27202a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof C6109c) {
            throw new ExecutionException(((C6109c) obj).f27204a);
        }
        if (obj == f27220s) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public static Object m13890e(AbstractC6114h abstractC6114h) {
        Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = abstractC6114h.get();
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
    public final void m13891a(StringBuilder sb2) {
        try {
            Object objM13890e = m13890e(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objM13890e == this ? "this future" : String.valueOf(objM13890e));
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
        C6110d c6110d = this.f27222b;
        C6110d c6110d2 = C6110d.f27205d;
        if (c6110d != c6110d2) {
            C6110d c6110d3 = new C6110d(runnable, executor);
            do {
                c6110d3.f27208c = c6110d;
                if (f27219f.mo13882a(this, c6110d, c6110d3)) {
                    return;
                } else {
                    c6110d = this.f27222b;
                }
            } while (c6110d != c6110d2);
        }
        m13888c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        C6107a c6107a;
        Object obj = this.f27221a;
        if (obj != null) {
            return false;
        }
        if (f27217d) {
            c6107a = new C6107a(new CancellationException("Future.cancel() was called."), z9);
        } else {
            c6107a = z9 ? C6107a.f27200b : C6107a.f27201c;
        }
        if (!f27219f.mo13883b(this, obj, c6107a)) {
            return false;
        }
        m13887b(this);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m13892f(C6113g c6113g) {
        c6113g.f27215a = null;
        while (true) {
            C6113g c6113g2 = this.f27223c;
            if (c6113g2 == C6113g.f27214c) {
                return;
            }
            C6113g c6113g3 = null;
            while (c6113g2 != null) {
                C6113g c6113g4 = c6113g2.f27216b;
                if (c6113g2.f27215a != null) {
                    c6113g3 = c6113g2;
                } else if (c6113g3 != null) {
                    c6113g3.f27216b = c6113g4;
                    if (c6113g3.f27215a == null) {
                    }
                } else if (!f27219f.mo13884c(this, c6113g2, c6113g4)) {
                }
                c6113g2 = c6113g4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C6113g c6113g = C6113g.f27214c;
        long nanos = timeUnit.toNanos(j11);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f27221a;
        if (obj != null) {
            return m13889d(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C6113g c6113g2 = this.f27223c;
            if (c6113g2 != c6113g) {
                C6113g c6113g3 = new C6113g();
                while (true) {
                    AbstractC11356vb abstractC11356vb = f27219f;
                    abstractC11356vb.mo13885d(c6113g3, c6113g2);
                    if (abstractC11356vb.mo13884c(this, c6113g2, c6113g3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m13892f(c6113g3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f27221a;
                            if (obj2 != null) {
                                return m13889d(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m13892f(c6113g3);
                        break;
                    }
                    c6113g2 = this.f27223c;
                    if (c6113g2 == c6113g) {
                    }
                }
            }
            return m13889d(this.f27221a);
        }
        while (nanos > 0) {
            Object obj3 = this.f27221a;
            if (obj3 != null) {
                return m13889d(obj3);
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

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f27221a instanceof C6107a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f27221a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f27221a instanceof C6107a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m13891a(sb2);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                AbstractC10177l0.m19458x(sb2, "PENDING, info=[", str, "]");
            } else if (isDone()) {
                m13891a(sb2);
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
        C6113g c6113g = C6113g.f27214c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f27221a;
            if (obj2 != null) {
                return m13889d(obj2);
            }
            C6113g c6113g2 = this.f27223c;
            if (c6113g2 != c6113g) {
                C6113g c6113g3 = new C6113g();
                do {
                    AbstractC11356vb abstractC11356vb = f27219f;
                    abstractC11356vb.mo13885d(c6113g3, c6113g2);
                    if (abstractC11356vb.mo13884c(this, c6113g2, c6113g3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f27221a;
                            } else {
                                m13892f(c6113g3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m13889d(obj);
                    }
                    c6113g2 = this.f27223c;
                } while (c6113g2 != c6113g);
            }
            return m13889d(this.f27221a);
        }
        throw new InterruptedException();
    }
}
