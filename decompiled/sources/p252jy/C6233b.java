package p252jy;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;

/* JADX INFO: renamed from: jy.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6233b extends Thread {

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f27648L = AtomicIntegerFieldUpdater.newUpdater(C6233b.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ExecutorC6235d f27649H;

    /* JADX INFO: renamed from: a */
    public final C6245n f27650a;

    /* JADX INFO: renamed from: b */
    public final C6415t f27651b;

    /* JADX INFO: renamed from: c */
    public EnumC6234c f27652c;

    /* JADX INFO: renamed from: d */
    public long f27653d;

    /* JADX INFO: renamed from: e */
    public long f27654e;

    /* JADX INFO: renamed from: f */
    public int f27655f;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: s */
    public boolean f27656s;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C6233b(ExecutorC6235d executorC6235d, int i11) {
        this.f27649H = executorC6235d;
        setDaemon(true);
        setContextClassLoader(ExecutorC6235d.class.getClassLoader());
        this.f27650a = new C6245n();
        this.f27651b = new C6415t();
        this.f27652c = EnumC6234c.DORMANT;
        this.nextParkedWorker = ExecutorC6235d.f27660Q;
        int iNanoTime = (int) System.nanoTime();
        this.f27655f = iNanoTime == 0 ? 42 : iNanoTime;
        m14061f(i11);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC6241j m14056a(boolean z9) {
        AbstractRunnableC6241j abstractRunnableC6241jM14060e;
        AbstractRunnableC6241j abstractRunnableC6241jM14060e2;
        long j11;
        EnumC6234c enumC6234c = this.f27652c;
        EnumC6234c enumC6234c2 = EnumC6234c.CPU_ACQUIRED;
        ExecutorC6235d executorC6235d = this.f27649H;
        AbstractRunnableC6241j abstractRunnableC6241j = null;
        C6245n c6245n = this.f27650a;
        if (enumC6234c != enumC6234c2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC6235d.f27658L;
            do {
                j11 = atomicLongFieldUpdater.get(executorC6235d);
                if (((int) ((9223367638808264704L & j11) >> 42)) == 0) {
                    c6245n.getClass();
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6245n.f27683b;
                        AbstractRunnableC6241j abstractRunnableC6241j2 = (AbstractRunnableC6241j) atomicReferenceFieldUpdater.get(c6245n);
                        if (abstractRunnableC6241j2 == null || !abstractRunnableC6241j2.f27674b) {
                            int i11 = C6245n.f27685d.get(c6245n);
                            int i12 = C6245n.f27684c.get(c6245n);
                            while (i11 != i12 && C6245n.f27686e.get(c6245n) != 0) {
                                i12--;
                                AbstractRunnableC6241j abstractRunnableC6241jM14073c = c6245n.m14073c(i12, true);
                                if (abstractRunnableC6241jM14073c != null) {
                                    abstractRunnableC6241j = abstractRunnableC6241jM14073c;
                                    break;
                                }
                            }
                            break;
                        }
                        if (atomicReferenceFieldUpdater.compareAndSet(c6245n, abstractRunnableC6241j2, null)) {
                            abstractRunnableC6241j = abstractRunnableC6241j2;
                            break;
                        }
                    }
                    if (abstractRunnableC6241j != null) {
                        return abstractRunnableC6241j;
                    }
                    AbstractRunnableC6241j abstractRunnableC6241j3 = (AbstractRunnableC6241j) executorC6235d.f27666f.m13068c();
                    return abstractRunnableC6241j3 == null ? m14064i(1) : abstractRunnableC6241j3;
                }
            } while (!ExecutorC6235d.f27658L.compareAndSet(executorC6235d, j11, j11 - 4398046511104L));
            this.f27652c = EnumC6234c.CPU_ACQUIRED;
        }
        if (z9) {
            boolean z11 = m14059d(executorC6235d.f27661a * 2) == 0;
            if (z11 && (abstractRunnableC6241jM14060e2 = m14060e()) != null) {
                return abstractRunnableC6241jM14060e2;
            }
            c6245n.getClass();
            AbstractRunnableC6241j abstractRunnableC6241jM14072b = (AbstractRunnableC6241j) C6245n.f27683b.getAndSet(c6245n, null);
            if (abstractRunnableC6241jM14072b == null) {
                abstractRunnableC6241jM14072b = c6245n.m14072b();
            }
            if (abstractRunnableC6241jM14072b != null) {
                return abstractRunnableC6241jM14072b;
            }
            if (!z11 && (abstractRunnableC6241jM14060e = m14060e()) != null) {
                return abstractRunnableC6241jM14060e;
            }
        } else {
            AbstractRunnableC6241j abstractRunnableC6241jM14060e3 = m14060e();
            if (abstractRunnableC6241jM14060e3 != null) {
                return abstractRunnableC6241jM14060e3;
            }
        }
        return m14064i(3);
    }

    /* JADX INFO: renamed from: b */
    public final int m14057b() {
        return this.indexInArray;
    }

    /* JADX INFO: renamed from: c */
    public final Object m14058c() {
        return this.nextParkedWorker;
    }

    /* JADX INFO: renamed from: d */
    public final int m14059d(int i11) {
        int i12 = this.f27655f;
        int i13 = i12 ^ (i12 << 13);
        int i14 = i13 ^ (i13 >> 17);
        int i15 = i14 ^ (i14 << 5);
        this.f27655f = i15;
        int i16 = i11 - 1;
        return (i16 & i11) == 0 ? i16 & i15 : (Integer.MAX_VALUE & i15) % i11;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractRunnableC6241j m14060e() {
        int iM14059d = m14059d(2);
        ExecutorC6235d executorC6235d = this.f27649H;
        if (iM14059d == 0) {
            AbstractRunnableC6241j abstractRunnableC6241j = (AbstractRunnableC6241j) executorC6235d.f27665e.m13068c();
            return abstractRunnableC6241j != null ? abstractRunnableC6241j : (AbstractRunnableC6241j) executorC6235d.f27666f.m13068c();
        }
        AbstractRunnableC6241j abstractRunnableC6241j2 = (AbstractRunnableC6241j) executorC6235d.f27666f.m13068c();
        return abstractRunnableC6241j2 != null ? abstractRunnableC6241j2 : (AbstractRunnableC6241j) executorC6235d.f27665e.m13068c();
    }

    /* JADX INFO: renamed from: f */
    public final void m14061f(int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f27649H.f27664d);
        sb2.append("-worker-");
        sb2.append(i11 == 0 ? "TERMINATED" : String.valueOf(i11));
        setName(sb2.toString());
        this.indexInArray = i11;
    }

    /* JADX INFO: renamed from: g */
    public final void m14062g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14063h(EnumC6234c enumC6234c) {
        EnumC6234c enumC6234c2 = this.f27652c;
        boolean z9 = enumC6234c2 == EnumC6234c.CPU_ACQUIRED;
        if (z9) {
            ExecutorC6235d.f27658L.addAndGet(this.f27649H, 4398046511104L);
        }
        if (enumC6234c2 != enumC6234c) {
            this.f27652c = enumC6234c;
        }
        return z9;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractRunnableC6241j m14064i(int i11) {
        long j11;
        AbstractRunnableC6241j abstractRunnableC6241jM14073c;
        long j12;
        long j13;
        AbstractRunnableC6241j abstractRunnableC6241j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC6235d.f27658L;
        ExecutorC6235d executorC6235d = this.f27649H;
        int i12 = (int) (atomicLongFieldUpdater.get(executorC6235d) & 2097151);
        AbstractRunnableC6241j abstractRunnableC6241j2 = null;
        if (i12 < 2) {
            return null;
        }
        int iM14059d = m14059d(i12);
        int i13 = 0;
        long jMin = Long.MAX_VALUE;
        while (i13 < i12) {
            iM14059d++;
            if (iM14059d > i12) {
                iM14059d = 1;
            }
            C6233b c6233b = (C6233b) executorC6235d.f27667s.m13074b(iM14059d);
            if (c6233b != null && c6233b != this) {
                C6245n c6245n = c6233b.f27650a;
                if (i11 != 3) {
                    c6245n.getClass();
                    int i14 = C6245n.f27685d.get(c6245n);
                    int i15 = C6245n.f27684c.get(c6245n);
                    boolean z9 = i11 == 1;
                    while (true) {
                        if (i14 != i15) {
                            j11 = 0;
                            if (!z9 || C6245n.f27686e.get(c6245n) != 0) {
                                int i16 = i14 + 1;
                                abstractRunnableC6241jM14073c = c6245n.m14073c(i14, z9);
                                if (abstractRunnableC6241jM14073c != null) {
                                    break;
                                }
                                i14 = i16;
                            }
                        } else {
                            j11 = 0;
                        }
                        abstractRunnableC6241jM14073c = abstractRunnableC6241j2;
                        break;
                    }
                } else {
                    abstractRunnableC6241jM14073c = c6245n.m14072b();
                    j11 = 0;
                }
                C6415t c6415t = this.f27651b;
                if (abstractRunnableC6241jM14073c == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6245n.f27683b;
                        AbstractRunnableC6241j abstractRunnableC6241j3 = (AbstractRunnableC6241j) atomicReferenceFieldUpdater.get(c6245n);
                        if (abstractRunnableC6241j3 == null) {
                            j12 = -1;
                        } else {
                            j12 = -1;
                            if (((abstractRunnableC6241j3.f27674b ? 1 : 2) & i11) != 0) {
                                AbstractC6243l.f27681f.getClass();
                                C6245n c6245n2 = c6245n;
                                long jNanoTime = System.nanoTime() - abstractRunnableC6241j3.f27673a;
                                long j14 = AbstractC6243l.f27677b;
                                if (jNanoTime < j14) {
                                    j13 = j14 - jNanoTime;
                                    abstractRunnableC6241j = null;
                                    break;
                                }
                                abstractRunnableC6241j = null;
                                if (atomicReferenceFieldUpdater.compareAndSet(c6245n2, abstractRunnableC6241j3, null)) {
                                    c6415t.f28155a = abstractRunnableC6241j3;
                                    j13 = -1;
                                    break;
                                }
                                c6245n = c6245n2;
                                abstractRunnableC6241j2 = null;
                            }
                        }
                        j13 = -2;
                        abstractRunnableC6241j = abstractRunnableC6241j2;
                        break;
                    }
                } else {
                    c6415t.f28155a = abstractRunnableC6241jM14073c;
                    abstractRunnableC6241j = abstractRunnableC6241j2;
                    j13 = -1;
                    j12 = -1;
                }
                if (j13 == j12) {
                    AbstractRunnableC6241j abstractRunnableC6241j4 = (AbstractRunnableC6241j) c6415t.f28155a;
                    c6415t.f28155a = abstractRunnableC6241j;
                    return abstractRunnableC6241j4;
                }
                if (j13 > j11) {
                    jMin = Math.min(jMin, j13);
                }
            }
            i13++;
            abstractRunnableC6241j2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f27654e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j11;
        loop0: while (true) {
            boolean z9 = false;
            while (true) {
                if (ExecutorC6235d.f27659M.get(this.f27649H) == 0) {
                    EnumC6234c enumC6234c = this.f27652c;
                    EnumC6234c enumC6234c2 = EnumC6234c.TERMINATED;
                    if (enumC6234c == enumC6234c2) {
                        break loop0;
                    }
                    AbstractRunnableC6241j abstractRunnableC6241jM14056a = m14056a(this.f27656s);
                    if (abstractRunnableC6241jM14056a != null) {
                        this.f27654e = 0L;
                        ExecutorC6235d executorC6235d = this.f27649H;
                        this.f27653d = 0L;
                        if (this.f27652c == EnumC6234c.PARKING) {
                            this.f27652c = EnumC6234c.BLOCKING;
                        }
                        if (!abstractRunnableC6241jM14056a.f27674b) {
                            try {
                                abstractRunnableC6241jM14056a.run();
                                break;
                            } catch (Throwable th2) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                                break;
                            }
                        }
                        if (m14063h(EnumC6234c.BLOCKING) && !executorC6235d.m14070l() && !executorC6235d.m14069j(ExecutorC6235d.f27658L.get(executorC6235d))) {
                            executorC6235d.m14070l();
                        }
                        try {
                            abstractRunnableC6241jM14056a.run();
                        } catch (Throwable th3) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th3);
                        }
                        ExecutorC6235d.f27658L.addAndGet(executorC6235d, -2097152L);
                        if (this.f27652c == enumC6234c2) {
                            break;
                        }
                        this.f27652c = EnumC6234c.DORMANT;
                        break;
                    }
                    this.f27656s = false;
                    if (this.f27654e == 0) {
                        Object obj = this.nextParkedWorker;
                        C4223b c4223b = ExecutorC6235d.f27660Q;
                        if (obj != c4223b) {
                            f27648L.set(this, -1);
                            while (this.nextParkedWorker != ExecutorC6235d.f27660Q) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f27648L;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                ExecutorC6235d executorC6235d2 = this.f27649H;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC6235d.f27659M;
                                if (atomicIntegerFieldUpdater2.get(executorC6235d2) != 0) {
                                    break;
                                }
                                EnumC6234c enumC6234c3 = this.f27652c;
                                EnumC6234c enumC6234c4 = EnumC6234c.TERMINATED;
                                if (enumC6234c3 == enumC6234c4) {
                                    break;
                                }
                                m14063h(EnumC6234c.PARKING);
                                Thread.interrupted();
                                if (this.f27653d == 0) {
                                    j11 = 2097151;
                                    this.f27653d = System.nanoTime() + this.f27649H.f27663c;
                                } else {
                                    j11 = 2097151;
                                }
                                LockSupport.parkNanos(this.f27649H.f27663c);
                                if (System.nanoTime() - this.f27653d >= 0) {
                                    this.f27653d = 0L;
                                    ExecutorC6235d executorC6235d3 = this.f27649H;
                                    synchronized (executorC6235d3.f27667s) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(executorC6235d3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC6235d.f27658L;
                                                if (((int) (atomicLongFieldUpdater.get(executorC6235d3) & j11)) > executorC6235d3.f27661a) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i11 = this.indexInArray;
                                                        m14061f(0);
                                                        executorC6235d3.m14068h(this, i11, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(executorC6235d3) & j11);
                                                        if (andDecrement != i11) {
                                                            Object objM13074b = executorC6235d3.f27667s.m13074b(andDecrement);
                                                            AbstractC6405j.m14275c(objM13074b);
                                                            C6233b c6233b = (C6233b) objM13074b;
                                                            executorC6235d3.f27667s.m13075c(i11, c6233b);
                                                            c6233b.m14061f(i11);
                                                            executorC6235d3.m14068h(c6233b, andDecrement, i11);
                                                        }
                                                        executorC6235d3.f27667s.m13075c(andDecrement, null);
                                                        this.f27652c = enumC6234c4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                }
                            }
                        } else {
                            ExecutorC6235d executorC6235d4 = this.f27649H;
                            if (this.nextParkedWorker == c4223b) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC6235d.f27657H;
                                while (true) {
                                    long j12 = atomicLongFieldUpdater2.get(executorC6235d4);
                                    int i12 = this.indexInArray;
                                    this.nextParkedWorker = executorC6235d4.f27667s.m13074b((int) (j12 & 2097151));
                                    ExecutorC6235d executorC6235d5 = executorC6235d4;
                                    if (ExecutorC6235d.f27657H.compareAndSet(executorC6235d5, j12, ((j12 + 2097152) & (-2097152)) | ((long) i12))) {
                                        break;
                                    } else {
                                        executorC6235d4 = executorC6235d5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z9) {
                            m14063h(EnumC6234c.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f27654e);
                            this.f27654e = 0L;
                            break;
                        }
                        z9 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        m14063h(EnumC6234c.TERMINATED);
    }
}
