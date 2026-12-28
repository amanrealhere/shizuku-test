package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import p021ay.AbstractC0927t1;
import p021ay.AbstractRunnableC0920r0;
import p021ay.C0906m1;
import p021ay.C0917q0;
import p021ay.InterfaceC0905m0;

/* JADX INFO: renamed from: kotlinx.coroutines.b */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC6423b extends AbstractC6424c implements Runnable {

    /* JADX INFO: renamed from: M */
    public static final RunnableC6423b f28161M;

    /* JADX INFO: renamed from: Q */
    public static final long f28162Q;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l11;
        RunnableC6423b runnableC6423b = new RunnableC6423b();
        f28161M = runnableC6423b;
        runnableC6423b.m2473l0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l11 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l11 = 1000L;
        }
        f28162Q = timeUnit.toNanos(l11.longValue());
    }

    @Override // p021ay.AbstractC0926t0
    /* JADX INFO: renamed from: k0 */
    public final Thread mo2395k0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f28161M.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p021ay.AbstractC0926t0
    /* JADX INFO: renamed from: o0 */
    public final void mo2476o0(long j11, AbstractRunnableC0920r0 abstractRunnableC0920r0) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.AbstractC6424c
    /* JADX INFO: renamed from: p0 */
    public final void mo14308p0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo14308p0(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0927t1.f3983a.set(this);
        try {
            synchronized (this) {
                int i11 = debugStatus;
                if (i11 == 2 || i11 == 3) {
                    _thread = null;
                    m14309u0();
                    if (m14312s0()) {
                        return;
                    }
                    mo2395k0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j11 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jMo2474m0 = mo2474m0();
                    if (jMo2474m0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j11 == Long.MAX_VALUE) {
                            j11 = f28162Q + jNanoTime;
                        }
                        long j12 = j11 - jNanoTime;
                        if (j12 <= 0) {
                            _thread = null;
                            m14309u0();
                            if (m14312s0()) {
                                return;
                            }
                            mo2395k0();
                            return;
                        }
                        if (jMo2474m0 > j12) {
                            jMo2474m0 = j12;
                        }
                    } else {
                        j11 = Long.MAX_VALUE;
                    }
                    if (jMo2474m0 > 0) {
                        int i12 = debugStatus;
                        if (i12 == 2 || i12 == 3) {
                            _thread = null;
                            m14309u0();
                            if (m14312s0()) {
                                return;
                            }
                            mo2395k0();
                            return;
                        }
                        LockSupport.parkNanos(this, jMo2474m0);
                    }
                }
            }
        } catch (Throwable th2) {
            _thread = null;
            m14309u0();
            if (!m14312s0()) {
                mo2395k0();
            }
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.AbstractC6424c, p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: s */
    public final InterfaceC0905m0 mo2394s(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        long j12 = 0;
        if (j11 > 0) {
            j12 = j11 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j11;
        }
        if (j12 >= 4611686018427387903L) {
            return C0906m1.f3959a;
        }
        long jNanoTime = System.nanoTime();
        C0917q0 c0917q0 = new C0917q0(runnable, j12 + jNanoTime);
        m14313t0(jNanoTime, c0917q0);
        return c0917q0;
    }

    @Override // kotlinx.coroutines.AbstractC6424c, p021ay.AbstractC0926t0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        return "DefaultExecutor";
    }

    /* JADX INFO: renamed from: u0 */
    public final synchronized void m14309u0() {
        int i11 = debugStatus;
        if (i11 == 2 || i11 == 3) {
            debugStatus = 3;
            AbstractC6424c.f28165s.set(this, null);
            AbstractC6424c.f28163H.set(this, null);
            notifyAll();
        }
    }
}
