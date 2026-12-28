package kotlinx.coroutines;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7328k;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0881e0;
import p021ay.AbstractC0926t0;
import p021ay.AbstractC0927t1;
import p021ay.AbstractRunnableC0920r0;
import p021ay.C0892i;
import p021ay.C0904m;
import p021ay.C0914p0;
import p021ay.C0923s0;
import p021ay.InterfaceC0887g0;
import p021ay.InterfaceC0905m0;
import p203hy.C5527l;
import p203hy.C5537v;

/* JADX INFO: renamed from: kotlinx.coroutines.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6424c extends AbstractC0926t0 implements InterfaceC0887g0 {
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28165s = AtomicReferenceFieldUpdater.newUpdater(AbstractC6424c.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28163H = AtomicReferenceFieldUpdater.newUpdater(AbstractC6424c.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f28164L = AtomicIntegerFieldUpdater.newUpdater(AbstractC6424c.class, "_isCompleted$volatile");

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        mo14308p0(runnable);
    }

    @Override // p021ay.InterfaceC0887g0
    /* JADX INFO: renamed from: d */
    public final void mo2393d(long j11, C0904m c0904m) {
        long j12 = 0;
        if (j11 > 0) {
            j12 = j11 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j11;
        }
        if (j12 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            C0914p0 c0914p0 = new C0914p0(this, j12 + jNanoTime, c0904m);
            m14313t0(jNanoTime, c0914p0);
            c0904m.m2462t(new C0892i(2, c0914p0));
        }
    }

    @Override // p021ay.AbstractC0926t0
    /* JADX INFO: renamed from: m0 */
    public final long mo2474m0() {
        Runnable runnable;
        AbstractRunnableC0920r0 abstractRunnableC0920r0;
        C4223b c4223b = AbstractC0878d0.f3908c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28165s;
        if (!m2475n0()) {
            m14310q0();
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof C5527l) {
                        C5527l c5527l = (C5527l) obj;
                        Object objM13072d = c5527l.m13072d();
                        if (objM13072d != C5527l.f25387g) {
                            runnable = (Runnable) objM13072d;
                            break;
                        }
                        atomicReferenceFieldUpdater.compareAndSet(this, obj, c5527l.m13071c());
                    } else if (obj != c4223b) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break;
                        }
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            C7328k c7328k = this.f3982e;
            if (((c7328k == null || c7328k.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof C5527l) {
                        long j11 = C5527l.f25386f.get((C5527l) obj2);
                        if (((int) (1073741823 & j11)) != ((int) ((j11 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == c4223b) {
                        return Long.MAX_VALUE;
                    }
                }
                C0923s0 c0923s0 = (C0923s0) f28163H.get(this);
                if (c0923s0 != null) {
                    synchronized (c0923s0) {
                        AbstractRunnableC0920r0[] abstractRunnableC0920r0Arr = c0923s0.f25404a;
                        abstractRunnableC0920r0 = abstractRunnableC0920r0Arr != null ? abstractRunnableC0920r0Arr[0] : null;
                    }
                    if (abstractRunnableC0920r0 != null) {
                        long jNanoTime = abstractRunnableC0920r0.f3971a - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: p0 */
    public void mo14308p0(Runnable runnable) {
        m14310q0();
        if (!m14311r0(runnable)) {
            RunnableC6423b.f28161M.mo14308p0(runnable);
            return;
        }
        Thread threadMo2395k0 = mo2395k0();
        if (Thread.currentThread() != threadMo2395k0) {
            LockSupport.unpark(threadMo2395k0);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m14310q0() {
        AbstractRunnableC0920r0 abstractRunnableC0920r0M13081b;
        C0923s0 c0923s0 = (C0923s0) f28163H.get(this);
        if (c0923s0 == null || C5537v.f25403b.get(c0923s0) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (c0923s0) {
                try {
                    AbstractRunnableC0920r0[] abstractRunnableC0920r0Arr = c0923s0.f25404a;
                    abstractRunnableC0920r0M13081b = null;
                    AbstractRunnableC0920r0 abstractRunnableC0920r0 = abstractRunnableC0920r0Arr != null ? abstractRunnableC0920r0Arr[0] : null;
                    if (abstractRunnableC0920r0 != null) {
                        abstractRunnableC0920r0M13081b = ((jNanoTime - abstractRunnableC0920r0.f3971a) > 0L ? 1 : ((jNanoTime - abstractRunnableC0920r0.f3971a) == 0L ? 0 : -1)) >= 0 ? m14311r0(abstractRunnableC0920r0) : false ? c0923s0.m13081b(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (abstractRunnableC0920r0M13081b != null);
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m14311r0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28165s;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f28164L.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C5527l) {
                C5527l c5527l = (C5527l) obj;
                int iM13069a = c5527l.m13069a(runnable);
                if (iM13069a == 0) {
                    return true;
                }
                if (iM13069a == 1) {
                    atomicReferenceFieldUpdater.compareAndSet(this, obj, c5527l.m13071c());
                } else if (iM13069a == 2) {
                    return false;
                }
            } else {
                if (obj == AbstractC0878d0.f3908c) {
                    return false;
                }
                C5527l c5527l2 = new C5527l(8, true);
                c5527l2.m13069a((Runnable) obj);
                c5527l2.m13069a(runnable);
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c5527l2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public InterfaceC0905m0 mo2394s(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        return AbstractC0881e0.f3919a.mo2394s(j11, runnable, coroutineContext);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX INFO: renamed from: s0 */
    public final boolean m14312s0() {
        Object obj;
        long j11;
        C7328k c7328k = this.f3982e;
        if (c7328k != null ? c7328k.isEmpty() : true) {
            C0923s0 c0923s0 = (C0923s0) f28163H.get(this);
            if (c0923s0 == null) {
                obj = f28165s.get(this);
                if (obj != null) {
                    if (obj instanceof C5527l) {
                        j11 = C5527l.f25386f.get((C5527l) obj);
                        if (((int) (1073741823 & j11)) == ((int) ((j11 & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == AbstractC0878d0.f3908c) {
                    }
                }
                return true;
            }
            if (C5537v.f25403b.get(c0923s0) == 0) {
                obj = f28165s.get(this);
                if (obj != null) {
                    if (obj instanceof C5527l) {
                        j11 = C5527l.f25386f.get((C5527l) obj);
                        if (((int) (1073741823 & j11)) == ((int) ((j11 & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == AbstractC0878d0.f3908c) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p021ay.AbstractC0926t0
    public void shutdown() {
        AbstractRunnableC0920r0 abstractRunnableC0920r0M13081b;
        AbstractC0927t1.f3983a.set(null);
        f28164L.set(this, 1);
        C4223b c4223b = AbstractC0878d0.f3908c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28165s;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, c4223b)) {
                    break;
                }
            } else if (obj instanceof C5527l) {
                ((C5527l) obj).m13070b();
                break;
            } else {
                if (obj == c4223b) {
                    break;
                }
                C5527l c5527l = new C5527l(8, true);
                c5527l.m13069a((Runnable) obj);
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c5527l)) {
                    break;
                }
            }
        }
        while (mo2474m0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            C0923s0 c0923s0 = (C0923s0) f28163H.get(this);
            if (c0923s0 == null) {
                return;
            }
            synchronized (c0923s0) {
                abstractRunnableC0920r0M13081b = C5537v.f25403b.get(c0923s0) > 0 ? c0923s0.m13081b(0) : null;
            }
            if (abstractRunnableC0920r0M13081b == null) {
                return;
            } else {
                mo2476o0(jNanoTime, abstractRunnableC0920r0M13081b);
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m14313t0(long j11, AbstractRunnableC0920r0 abstractRunnableC0920r0) {
        int iM2466a;
        Thread threadMo2395k0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28163H;
        AbstractRunnableC0920r0 abstractRunnableC0920r1 = null;
        if (f28164L.get(this) != 0) {
            iM2466a = 1;
        } else {
            C0923s0 c0923s0 = (C0923s0) atomicReferenceFieldUpdater.get(this);
            if (c0923s0 == null) {
                C0923s0 c0923s1 = new C0923s0();
                c0923s1.f3973c = j11;
                atomicReferenceFieldUpdater.compareAndSet(this, null, c0923s1);
                Object obj = atomicReferenceFieldUpdater.get(this);
                AbstractC6405j.m14275c(obj);
                c0923s0 = (C0923s0) obj;
            }
            iM2466a = abstractRunnableC0920r0.m2466a(j11, c0923s0, this);
        }
        if (iM2466a != 0) {
            if (iM2466a == 1) {
                mo2476o0(j11, abstractRunnableC0920r0);
                return;
            } else {
                if (iM2466a != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        C0923s0 c0923s2 = (C0923s0) atomicReferenceFieldUpdater.get(this);
        if (c0923s2 != null) {
            synchronized (c0923s2) {
                AbstractRunnableC0920r0[] abstractRunnableC0920r0Arr = c0923s2.f25404a;
                abstractRunnableC0920r1 = abstractRunnableC0920r0Arr != null ? abstractRunnableC0920r0Arr[0] : null;
            }
        }
        if (abstractRunnableC0920r1 != abstractRunnableC0920r0 || Thread.currentThread() == (threadMo2395k0 = mo2395k0())) {
            return;
        }
        LockSupport.unpark(threadMo2395k0);
    }
}
