package us;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import p509vt.C10806c;

/* JADX INFO: renamed from: us.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C10413m {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* JADX INFO: renamed from: a */
    public final int f41671a;

    /* JADX INFO: renamed from: b */
    public final int f41672b;

    /* JADX INFO: renamed from: c */
    public final AtomicReferenceArray f41673c;

    /* JADX INFO: renamed from: f */
    public static final C10806c f41670f = new C10806c((byte) 0, 18);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f41668d = AtomicReferenceFieldUpdater.newUpdater(C10413m.class, Object.class, "_next");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f41669e = AtomicLongFieldUpdater.newUpdater(C10413m.class, "_state");

    public C10413m(int i11) {
        this.f41671a = i11;
        int i12 = i11 - 1;
        this.f41672b = i12;
        this.f41673c = new AtomicReferenceArray(i11);
        if (i12 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i11 & i12) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m19668a(Object element) {
        AbstractC6405j.m14278f(element, "element");
        while (true) {
            long j11 = this._state;
            if ((3458764513820540928L & j11) != 0) {
                return (2305843009213693952L & j11) != 0 ? 2 : 1;
            }
            int i11 = (int) (1073741823 & j11);
            int i12 = (int) ((1152921503533105152L & j11) >> 30);
            int i13 = this.f41672b;
            if (((i12 + 2) & i13) == (i11 & i13)) {
                return 1;
            }
            C10413m c10413m = this;
            if (f41669e.compareAndSet(c10413m, j11, ((-1152921503533105153L) & j11) | (((long) ((i12 + 1) & 1073741823)) << 30))) {
                c10413m.f41673c.set(c10413m.f41672b & i12, element);
                C10413m c10413mM19671d = c10413m;
                while ((c10413mM19671d._state & 1152921504606846976L) != 0) {
                    c10413mM19671d = c10413mM19671d.m19671d();
                    AtomicReferenceArray atomicReferenceArray = c10413mM19671d.f41673c;
                    int i14 = c10413mM19671d.f41672b & i12;
                    Object obj = atomicReferenceArray.get(i14);
                    if ((obj instanceof C10412l) && ((C10412l) obj).f41667a == i12) {
                        atomicReferenceArray.set(i14, element);
                    } else {
                        c10413mM19671d = null;
                    }
                    if (c10413mM19671d == null) {
                        return 0;
                    }
                }
                return 0;
            }
            this = c10413m;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m19669b() {
        while (true) {
            long j11 = this._state;
            if ((j11 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j11) != 0) {
                return false;
            }
            C10413m c10413m = this;
            if (f41669e.compareAndSet(c10413m, j11, j11 | 2305843009213693952L)) {
                return true;
            }
            this = c10413m;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19670c() {
        long j11 = this._state;
        return ((int) (1073741823 & j11)) == ((int) ((j11 & 1152921503533105152L) >> 30));
    }

    /* JADX INFO: renamed from: d */
    public final C10413m m19671d() {
        long j11;
        C10413m c10413m;
        while (true) {
            j11 = this._state;
            if ((j11 & 1152921504606846976L) != 0) {
                c10413m = this;
                break;
            }
            long j12 = j11 | 1152921504606846976L;
            c10413m = this;
            if (f41669e.compareAndSet(c10413m, j11, j12)) {
                j11 = j12;
                break;
            }
            this = c10413m;
        }
        while (true) {
            C10413m c10413m2 = (C10413m) c10413m._next;
            if (c10413m2 != null) {
                return c10413m2;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f41668d;
            C10413m c10413m3 = new C10413m(c10413m.f41671a * 2);
            int i11 = (int) (1073741823 & j11);
            int i12 = (int) ((1152921503533105152L & j11) >> 30);
            while (true) {
                int i13 = c10413m.f41672b;
                int i14 = i11 & i13;
                if (i14 != (i13 & i12)) {
                    AtomicReferenceArray atomicReferenceArray = c10413m3.f41673c;
                    int i15 = c10413m3.f41672b & i11;
                    Object c10412l = c10413m.f41673c.get(i14);
                    if (c10412l == null) {
                        c10412l = new C10412l(i11);
                    }
                    atomicReferenceArray.set(i15, c10412l);
                    i11++;
                }
            }
            c10413m3._state = (-1152921504606846977L) & j11;
            atomicReferenceFieldUpdater.compareAndSet(c10413m, null, c10413m3);
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m19672e() {
        Object obj;
        C10413m c10413mM19671d = this;
        long j11 = c10413mM19671d._state;
        if ((j11 & 1152921504606846976L) != 0) {
            return f41670f;
        }
        int i11 = (int) (j11 & 1073741823);
        int i12 = c10413mM19671d.f41672b;
        int i13 = ((int) ((1152921503533105152L & j11) >> 30)) & i12;
        int i14 = i12 & i11;
        if (i13 == i14 || (obj = c10413mM19671d.f41673c.get(i14)) == null || (obj instanceof C10412l)) {
            return null;
        }
        long j12 = (i11 + 1) & 1073741823;
        if (f41669e.compareAndSet(c10413mM19671d, j11, (j11 & (-1073741824)) | j12)) {
            c10413mM19671d.f41673c.set(c10413mM19671d.f41672b & i11, null);
            return obj;
        }
        while (true) {
            long j13 = c10413mM19671d._state;
            int i15 = (int) (j13 & 1073741823);
            if (i15 != i11) {
                throw new IllegalStateException("This queue can have only one consumer");
            }
            if ((j13 & 1152921504606846976L) != 0) {
                c10413mM19671d = c10413mM19671d.m19671d();
            } else {
                C10413m c10413m = c10413mM19671d;
                if (f41669e.compareAndSet(c10413m, j13, (j13 & (-1073741824)) | j12)) {
                    c10413m.f41673c.set(i15 & c10413m.f41672b, null);
                    c10413mM19671d = null;
                } else {
                    c10413mM19671d = c10413m;
                }
            }
            if (c10413mM19671d == null) {
                return obj;
            }
        }
    }
}
