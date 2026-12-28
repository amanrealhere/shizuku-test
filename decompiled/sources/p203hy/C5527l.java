package p203hy;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: hy.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5527l {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25385e = AtomicReferenceFieldUpdater.newUpdater(C5527l.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f25386f = AtomicLongFieldUpdater.newUpdater(C5527l.class, "_state$volatile");

    /* JADX INFO: renamed from: g */
    public static final C4223b f25387g = new C4223b("REMOVE_FROZEN", 1);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    public final int f25388a;

    /* JADX INFO: renamed from: b */
    public final boolean f25389b;

    /* JADX INFO: renamed from: c */
    public final int f25390c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f25391d;

    public C5527l(int i11, boolean z9) {
        this.f25388a = i11;
        this.f25389b = z9;
        int i12 = i11 - 1;
        this.f25390c = i12;
        this.f25391d = new AtomicReferenceArray(i11);
        if (i12 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i11 & i12) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m13069a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f25386f;
            long j11 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j11) != 0) {
                return (2305843009213693952L & j11) != 0 ? 2 : 1;
            }
            int i11 = (int) (1073741823 & j11);
            int i12 = (int) ((1152921503533105152L & j11) >> 30);
            int i13 = this.f25390c;
            if (((i12 + 2) & i13) == (i11 & i13)) {
                return 1;
            }
            boolean z9 = this.f25389b;
            AtomicReferenceArray atomicReferenceArray = this.f25391d;
            if (z9 || atomicReferenceArray.get(i12 & i13) == null) {
                C5527l c5527l = this;
                if (f25386f.compareAndSet(c5527l, j11, ((-1152921503533105153L) & j11) | (((long) ((i12 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i12 & i13, obj);
                    C5527l c5527lM13071c = c5527l;
                    while ((atomicLongFieldUpdater.get(c5527lM13071c) & 1152921504606846976L) != 0) {
                        c5527lM13071c = c5527lM13071c.m13071c();
                        AtomicReferenceArray atomicReferenceArray2 = c5527lM13071c.f25391d;
                        int i14 = c5527lM13071c.f25390c & i12;
                        Object obj2 = atomicReferenceArray2.get(i14);
                        if ((obj2 instanceof C5526k) && ((C5526k) obj2).f25384a == i12) {
                            atomicReferenceArray2.set(i14, obj);
                        } else {
                            c5527lM13071c = null;
                        }
                        if (c5527lM13071c == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = c5527l;
            } else {
                int i15 = this.f25388a;
                if (i15 < 1024 || ((i12 - i11) & 1073741823) > (i15 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13070b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f25386f;
            long j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j11) != 0) {
                return false;
            }
            C5527l c5527l = this;
            if (atomicLongFieldUpdater.compareAndSet(c5527l, j11, 2305843009213693952L | j11)) {
                return true;
            }
            this = c5527l;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C5527l m13071c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        C5527l c5527l;
        while (true) {
            atomicLongFieldUpdater = f25386f;
            j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & 1152921504606846976L) != 0) {
                c5527l = this;
                break;
            }
            long j12 = 1152921504606846976L | j11;
            c5527l = this;
            if (atomicLongFieldUpdater.compareAndSet(c5527l, j11, j12)) {
                j11 = j12;
                break;
            }
            this = c5527l;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f25385e;
            C5527l c5527l2 = (C5527l) atomicReferenceFieldUpdater.get(c5527l);
            if (c5527l2 != null) {
                return c5527l2;
            }
            C5527l c5527l3 = new C5527l(c5527l.f25388a * 2, c5527l.f25389b);
            int i11 = (int) (1073741823 & j11);
            int i12 = (int) ((1152921503533105152L & j11) >> 30);
            while (true) {
                int i13 = c5527l.f25390c;
                int i14 = i11 & i13;
                if (i14 != (i13 & i12)) {
                    Object c5526k = c5527l.f25391d.get(i14);
                    if (c5526k == null) {
                        c5526k = new C5526k(i11);
                    }
                    c5527l3.f25391d.set(c5527l3.f25390c & i11, c5526k);
                    i11++;
                }
            }
            atomicLongFieldUpdater.set(c5527l3, (-1152921504606846977L) & j11);
            atomicReferenceFieldUpdater.compareAndSet(c5527l, null, c5527l3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m13072d() {
        C5527l c5527lM13071c = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f25386f;
            long j11 = atomicLongFieldUpdater.get(c5527lM13071c);
            if ((j11 & 1152921504606846976L) != 0) {
                return f25387g;
            }
            int i11 = (int) (j11 & 1073741823);
            int i12 = c5527lM13071c.f25390c;
            int i13 = i11 & i12;
            if ((((int) ((1152921503533105152L & j11) >> 30)) & i12) != i13) {
                AtomicReferenceArray atomicReferenceArray = c5527lM13071c.f25391d;
                Object obj = atomicReferenceArray.get(i13);
                boolean z9 = c5527lM13071c.f25389b;
                if (obj == null) {
                    if (z9) {
                    }
                } else if (!(obj instanceof C5526k)) {
                    long j12 = (i11 + 1) & 1073741823;
                    if (f25386f.compareAndSet(c5527lM13071c, j11, (j11 & (-1073741824)) | j12)) {
                        atomicReferenceArray.set(i13, null);
                        return obj;
                    }
                    c5527lM13071c = this;
                    if (z9) {
                        while (true) {
                            long j13 = atomicLongFieldUpdater.get(c5527lM13071c);
                            int i14 = (int) (j13 & 1073741823);
                            if ((j13 & 1152921504606846976L) != 0) {
                                c5527lM13071c = c5527lM13071c.m13071c();
                            } else {
                                C5527l c5527l = c5527lM13071c;
                                if (f25386f.compareAndSet(c5527l, j13, (j13 & (-1073741824)) | j12)) {
                                    c5527l.f25391d.set(i14 & c5527l.f25390c, null);
                                    c5527lM13071c = null;
                                } else {
                                    c5527lM13071c = c5527l;
                                }
                            }
                            if (c5527lM13071c == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
