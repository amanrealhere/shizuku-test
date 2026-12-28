package p252jy;

import androidx.fragment.app.C0436e0;
import ec.C4223b;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p203hy.C5525j;
import p203hy.C5527l;
import p203hy.C5530o;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: jy.d */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC6235d implements Executor, Closeable {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicLongFieldUpdater f27657H = AtomicLongFieldUpdater.newUpdater(ExecutorC6235d.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ AtomicLongFieldUpdater f27658L = AtomicLongFieldUpdater.newUpdater(ExecutorC6235d.class, "controlState$volatile");

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f27659M = AtomicIntegerFieldUpdater.newUpdater(ExecutorC6235d.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: Q */
    public static final C4223b f27660Q = new C4223b("NOT_IN_STACK", 1);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a */
    public final int f27661a;

    /* JADX INFO: renamed from: b */
    public final int f27662b;

    /* JADX INFO: renamed from: c */
    public final long f27663c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d */
    public final String f27664d;

    /* JADX INFO: renamed from: e */
    public final C6238g f27665e;

    /* JADX INFO: renamed from: f */
    public final C6238g f27666f;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: s */
    public final C5530o f27667s;

    public ExecutorC6235d(long j11, String str, int i11, int i12) {
        this.f27661a = i11;
        this.f27662b = i12;
        this.f27663c = j11;
        this.f27664d = str;
        if (i11 < 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Core pool size ", " should be at least 1").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i12, i11, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i12 > 2097150) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i12, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j11 <= 0) {
            throw new IllegalArgumentException(AbstractC10177l0.m19438d(j11, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.f27665e = new C6238g();
        this.f27666f = new C6238g();
        this.f27667s = new C5530o((i11 + 1) * 2);
        this.controlState$volatile = ((long) i11) << 42;
        this._isTerminated$volatile = 0;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m14065e(ExecutorC6235d executorC6235d, Runnable runnable, int i11) {
        executorC6235d.m14067d(runnable, false, (i11 & 4) == 0);
    }

    /* JADX INFO: renamed from: a */
    public final int m14066a() {
        synchronized (this.f27667s) {
            try {
                if (f27659M.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f27658L;
                long j11 = atomicLongFieldUpdater.get(this);
                int i11 = (int) (j11 & 2097151);
                int i12 = i11 - ((int) ((j11 & 4398044413952L) >> 21));
                if (i12 < 0) {
                    i12 = 0;
                }
                if (i12 >= this.f27661a) {
                    return 0;
                }
                if (i11 >= this.f27662b) {
                    return 0;
                }
                int i13 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i13 <= 0 || this.f27667s.m13074b(i13) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C6233b c6233b = new C6233b(this, i13);
                this.f27667s.m13075c(i13, c6233b);
                if (i13 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i14 = i12 + 1;
                c6233b.start();
                return i14;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i11;
        AbstractRunnableC6241j abstractRunnableC6241jM14056a;
        if (f27659M.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            C6233b c6233b = threadCurrentThread instanceof C6233b ? (C6233b) threadCurrentThread : null;
            if (c6233b == null || !AbstractC6405j.m14274b(c6233b.f27649H, this)) {
                c6233b = null;
            }
            synchronized (this.f27667s) {
                i11 = (int) (f27658L.get(this) & 2097151);
            }
            if (1 <= i11) {
                int i12 = 1;
                while (true) {
                    Object objM13074b = this.f27667s.m13074b(i12);
                    AbstractC6405j.m14275c(objM13074b);
                    C6233b c6233b2 = (C6233b) objM13074b;
                    if (c6233b2 != c6233b) {
                        while (c6233b2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c6233b2);
                            c6233b2.join(10000L);
                        }
                        C6245n c6245n = c6233b2.f27650a;
                        C6238g c6238g = this.f27666f;
                        c6245n.getClass();
                        AbstractRunnableC6241j abstractRunnableC6241j = (AbstractRunnableC6241j) C6245n.f27683b.getAndSet(c6245n, null);
                        if (abstractRunnableC6241j != null) {
                            c6238g.m13066a(abstractRunnableC6241j);
                        }
                        while (true) {
                            AbstractRunnableC6241j abstractRunnableC6241jM14072b = c6245n.m14072b();
                            if (abstractRunnableC6241jM14072b == null) {
                                break;
                            } else {
                                c6238g.m13066a(abstractRunnableC6241jM14072b);
                            }
                        }
                    }
                    if (i12 == i11) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            C6238g c6238g2 = this.f27666f;
            c6238g2.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5525j.f25383a;
            while (true) {
                C5527l c5527l = (C5527l) atomicReferenceFieldUpdater.get(c6238g2);
                if (c5527l.m13070b()) {
                    break;
                } else {
                    atomicReferenceFieldUpdater.compareAndSet(c6238g2, c5527l, c5527l.m13071c());
                }
            }
            C6238g c6238g3 = this.f27665e;
            c6238g3.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C5525j.f25383a;
            while (true) {
                C5527l c5527l2 = (C5527l) atomicReferenceFieldUpdater2.get(c6238g3);
                if (c5527l2.m13070b()) {
                    break;
                } else {
                    atomicReferenceFieldUpdater2.compareAndSet(c6238g3, c5527l2, c5527l2.m13071c());
                }
            }
            while (true) {
                if (c6233b != null) {
                    abstractRunnableC6241jM14056a = c6233b.m14056a(true);
                    if (abstractRunnableC6241jM14056a == null) {
                        abstractRunnableC6241jM14056a = (AbstractRunnableC6241j) this.f27665e.m13068c();
                        if (abstractRunnableC6241jM14056a == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    abstractRunnableC6241jM14056a = (AbstractRunnableC6241j) this.f27665e.m13068c();
                    if (abstractRunnableC6241jM14056a == null && (abstractRunnableC6241jM14056a = (AbstractRunnableC6241j) this.f27666f.m13068c()) == null) {
                        break;
                    }
                }
                try {
                    abstractRunnableC6241jM14056a.run();
                } catch (Throwable th2) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                }
            }
            if (c6233b != null) {
                c6233b.m14063h(EnumC6234c.TERMINATED);
            }
            f27657H.set(this, 0L);
            f27658L.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14067d(Runnable runnable, boolean z9, boolean z11) {
        AbstractRunnableC6241j c6242k;
        EnumC6234c enumC6234c;
        AbstractC6243l.f27681f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC6241j) {
            c6242k = (AbstractRunnableC6241j) runnable;
            c6242k.f27673a = jNanoTime;
            c6242k.f27674b = z9;
        } else {
            c6242k = new C6242k(runnable, jNanoTime, z9);
        }
        boolean z12 = c6242k.f27674b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f27658L;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C6233b c6233b = threadCurrentThread instanceof C6233b ? (C6233b) threadCurrentThread : null;
        if (c6233b == null || !AbstractC6405j.m14274b(c6233b.f27649H, this)) {
            c6233b = null;
        }
        if (c6233b != null && (enumC6234c = c6233b.f27652c) != EnumC6234c.TERMINATED && (c6242k.f27674b || enumC6234c != EnumC6234c.BLOCKING)) {
            c6233b.f27656s = true;
            C6245n c6245n = c6233b.f27650a;
            if (z11) {
                c6242k = c6245n.m14071a(c6242k);
            } else {
                c6245n.getClass();
                AbstractRunnableC6241j abstractRunnableC6241j = (AbstractRunnableC6241j) C6245n.f27683b.getAndSet(c6245n, c6242k);
                c6242k = abstractRunnableC6241j == null ? null : c6245n.m14071a(abstractRunnableC6241j);
            }
        }
        if (c6242k != null) {
            if (!(c6242k.f27674b ? this.f27666f.m13066a(c6242k) : this.f27665e.m13066a(c6242k))) {
                throw new RejectedExecutionException(AbstractC0073a.m167s(new StringBuilder(), this.f27664d, " was terminated"));
            }
        }
        boolean z13 = z11 && c6233b != null;
        if (z12) {
            if (z13 || m14070l() || m14069j(jAddAndGet)) {
                return;
            }
            m14070l();
            return;
        }
        if (z13 || m14070l() || m14069j(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m14070l();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m14065e(this, runnable, 6);
    }

    /* JADX INFO: renamed from: h */
    public final void m14068h(C6233b c6233b, int i11, int i12) {
        while (true) {
            long j11 = f27657H.get(this);
            int i13 = (int) (2097151 & j11);
            long j12 = (2097152 + j11) & (-2097152);
            if (i13 == i11) {
                if (i12 == 0) {
                    Object objM14058c = c6233b.m14058c();
                    while (true) {
                        if (objM14058c == f27660Q) {
                            i13 = -1;
                            break;
                        }
                        if (objM14058c == null) {
                            i13 = 0;
                            break;
                        }
                        C6233b c6233b2 = (C6233b) objM14058c;
                        int iM14057b = c6233b2.m14057b();
                        if (iM14057b != 0) {
                            i13 = iM14057b;
                            break;
                        }
                        objM14058c = c6233b2.m14058c();
                    }
                } else {
                    i13 = i12;
                }
            }
            if (i13 >= 0) {
                ExecutorC6235d executorC6235d = this;
                if (f27657H.compareAndSet(executorC6235d, j11, ((long) i13) | j12)) {
                    return;
                } else {
                    this = executorC6235d;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m14069j(long j11) {
        int i11 = ((int) (2097151 & j11)) - ((int) ((j11 & 4398044413952L) >> 21));
        if (i11 < 0) {
            i11 = 0;
        }
        int i12 = this.f27661a;
        if (i11 < i12) {
            int iM14066a = m14066a();
            if (iM14066a == 1 && i12 > 1) {
                m14066a();
            }
            if (iM14066a > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m14070l() {
        ExecutorC6235d executorC6235d;
        C4223b c4223b;
        int iM14057b;
        while (true) {
            long j11 = f27657H.get(this);
            C6233b c6233b = (C6233b) this.f27667s.m13074b((int) (2097151 & j11));
            if (c6233b == null) {
                c6233b = null;
                executorC6235d = this;
            } else {
                long j12 = (2097152 + j11) & (-2097152);
                Object objM14058c = c6233b.m14058c();
                while (true) {
                    c4223b = f27660Q;
                    if (objM14058c == c4223b) {
                        iM14057b = -1;
                        break;
                    }
                    if (objM14058c == null) {
                        iM14057b = 0;
                        break;
                    }
                    C6233b c6233b2 = (C6233b) objM14058c;
                    iM14057b = c6233b2.m14057b();
                    if (iM14057b != 0) {
                        break;
                    }
                    objM14058c = c6233b2.m14058c();
                    j11 = j11;
                }
                if (iM14057b >= 0) {
                    ExecutorC6235d executorC6235d2 = this;
                    boolean zCompareAndSet = f27657H.compareAndSet(executorC6235d2, j11, ((long) iM14057b) | j12);
                    executorC6235d = executorC6235d2;
                    if (zCompareAndSet) {
                        c6233b.m14062g(c4223b);
                    }
                    this = executorC6235d;
                } else {
                    continue;
                }
            }
            if (c6233b == null) {
                return false;
            }
            if (C6233b.f27648L.compareAndSet(c6233b, -1, 0)) {
                LockSupport.unpark(c6233b);
                return true;
            }
            this = executorC6235d;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C5530o c5530o = this.f27667s;
        int iM13073a = c5530o.m13073a();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 1; i16 < iM13073a; i16++) {
            C6233b c6233b = (C6233b) c5530o.m13074b(i16);
            if (c6233b != null) {
                C6245n c6245n = c6233b.f27650a;
                c6245n.getClass();
                int i17 = C6245n.f27683b.get(c6245n) != null ? (C6245n.f27684c.get(c6245n) - C6245n.f27685d.get(c6245n)) + 1 : C6245n.f27684c.get(c6245n) - C6245n.f27685d.get(c6245n);
                int i18 = AbstractC6232a.f27647a[c6233b.f27652c.ordinal()];
                if (i18 == 1) {
                    i13++;
                } else if (i18 == 2) {
                    i12++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i17);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i18 == 3) {
                    i11++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i17);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i18 == 4) {
                    i14++;
                    if (i17 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i17);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i18 != 5) {
                        throw new C0436e0(7);
                    }
                    i15++;
                }
            }
        }
        long j11 = f27658L.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f27664d);
        sb5.append('@');
        sb5.append(AbstractC0878d0.m2378t(this));
        sb5.append("[Pool Size {core = ");
        int i19 = this.f27661a;
        sb5.append(i19);
        sb5.append(", max = ");
        AbstractC6317a.m14178v(sb5, this.f27662b, "}, Worker States {CPU = ", i11, ", blocking = ");
        AbstractC6317a.m14178v(sb5, i12, ", parked = ", i13, ", dormant = ");
        AbstractC6317a.m14178v(sb5, i14, ", terminated = ", i15, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f27665e.m13067b());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f27666f.m13067b());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j11));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j11) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i19 - ((int) ((j11 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
