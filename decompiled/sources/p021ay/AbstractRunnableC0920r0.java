package p021ay;

import ec.C4223b;
import kotlinx.coroutines.AbstractC6424c;
import p203hy.C5537v;

/* JADX INFO: renamed from: ay.r0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC0920r0 implements Runnable, Comparable, InterfaceC0905m0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a */
    public long f3971a;

    /* JADX INFO: renamed from: b */
    public int f3972b = -1;

    public AbstractRunnableC0920r0(long j11) {
        this.f3971a = j11;
    }

    /* JADX INFO: renamed from: a */
    public final int m2466a(long j11, C0923s0 c0923s0, AbstractC6424c abstractC6424c) {
        synchronized (this) {
            if (this._heap == AbstractC0878d0.f3907b) {
                return 2;
            }
            synchronized (c0923s0) {
                try {
                    AbstractRunnableC0920r0[] abstractRunnableC0920r0Arr = c0923s0.f25404a;
                    AbstractRunnableC0920r0 abstractRunnableC0920r0 = abstractRunnableC0920r0Arr != null ? abstractRunnableC0920r0Arr[0] : null;
                    if (AbstractC6424c.f28164L.get(abstractC6424c) != 0) {
                        return 1;
                    }
                    if (abstractRunnableC0920r0 == null) {
                        c0923s0.f3973c = j11;
                    } else {
                        long j12 = abstractRunnableC0920r0.f3971a;
                        if (j12 - j11 < 0) {
                            j11 = j12;
                        }
                        if (j11 - c0923s0.f3973c > 0) {
                            c0923s0.f3973c = j11;
                        }
                    }
                    long j13 = this.f3971a;
                    long j14 = c0923s0.f3973c;
                    if (j13 - j14 < 0) {
                        this.f3971a = j14;
                    }
                    c0923s0.m13080a(this);
                    return 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2467b(C0923s0 c0923s0) {
        if (this._heap == AbstractC0878d0.f3907b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = c0923s0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j11 = this.f3971a - ((AbstractRunnableC0920r0) obj).f3971a;
        if (j11 > 0) {
            return 1;
        }
        return j11 < 0 ? -1 : 0;
    }

    @Override // p021ay.InterfaceC0905m0
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C4223b c4223b = AbstractC0878d0.f3907b;
                if (obj == c4223b) {
                    return;
                }
                C0923s0 c0923s0 = obj instanceof C0923s0 ? (C0923s0) obj : null;
                if (c0923s0 != null) {
                    synchronized (c0923s0) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof C5537v ? (C5537v) obj2 : null) != null) {
                            c0923s0.m13081b(this.f3972b);
                        }
                    }
                }
                this._heap = c4223b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f3971a + ']';
    }
}
