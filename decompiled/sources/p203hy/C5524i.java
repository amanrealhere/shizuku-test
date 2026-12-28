package p203hy;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p180h0.C5210j;

/* JADX INFO: renamed from: hy.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5524i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25380a = AtomicReferenceFieldUpdater.newUpdater(C5524i.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25381b = AtomicReferenceFieldUpdater.newUpdater(C5524i.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25382c = AtomicReferenceFieldUpdater.newUpdater(C5524i.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: c */
    public final boolean m13062c(C5524i c5524i, int i11) {
        C5524i c5524iM13063d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            c5524iM13063d = m13063d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f25381b;
            if (c5524iM13063d == null) {
                Object obj = atomicReferenceFieldUpdater2.get(this);
                while (true) {
                    c5524iM13063d = (C5524i) obj;
                    if (!c5524iM13063d.mo2445h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater2.get(c5524iM13063d);
                }
            }
            if (c5524iM13063d instanceof C5523h) {
                return (((C5523h) c5524iM13063d).f25379d & i11) == 0 && c5524iM13063d.m13062c(c5524i, i11);
            }
            atomicReferenceFieldUpdater2.set(c5524i, c5524iM13063d);
            atomicReferenceFieldUpdater = f25380a;
            atomicReferenceFieldUpdater.set(c5524i, this);
        } while (!atomicReferenceFieldUpdater.compareAndSet(c5524iM13063d, this, c5524i));
        c5524i.m13064f(this);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final C5524i m13063d() {
        C5524i c5524i;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f25381b;
            C5524i c5524i2 = (C5524i) atomicReferenceFieldUpdater2.get(this);
            c5524i = c5524i2;
            while (true) {
                C5524i c5524i3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f25380a;
                    obj = atomicReferenceFieldUpdater.get(c5524i);
                    if (obj == this) {
                        if (c5524i2 != c5524i && !atomicReferenceFieldUpdater2.compareAndSet(this, c5524i2, c5524i)) {
                            break;
                        }
                        break;
                    }
                    if (mo2445h()) {
                        return null;
                    }
                    if (!(obj instanceof C5529n)) {
                        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        c5524i3 = c5524i;
                        c5524i = (C5524i) obj;
                    } else {
                        if (c5524i3 != null) {
                            break;
                        }
                        c5524i = (C5524i) atomicReferenceFieldUpdater2.get(c5524i);
                    }
                }
                if (!atomicReferenceFieldUpdater.compareAndSet(c5524i3, c5524i, ((C5529n) obj).f25393a)) {
                    break;
                }
                c5524i = c5524i3;
            }
        }
        return c5524i;
    }

    /* JADX INFO: renamed from: f */
    public final void m13064f(C5524i c5524i) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C5524i c5524i2;
        do {
            atomicReferenceFieldUpdater = f25381b;
            c5524i2 = (C5524i) atomicReferenceFieldUpdater.get(c5524i);
            if (f25380a.get(this) != c5524i) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(c5524i, c5524i2, this));
        if (mo2445h()) {
            c5524i.m13063d();
        }
    }

    /* JADX INFO: renamed from: g */
    public final C5524i m13065g() {
        C5524i c5524i;
        Object obj = f25380a.get(this);
        C5529n c5529n = obj instanceof C5529n ? (C5529n) obj : null;
        if (c5529n != null && (c5524i = c5529n.f25393a) != null) {
            return c5524i;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C5524i) obj;
    }

    /* JADX INFO: renamed from: h */
    public boolean mo2445h() {
        return f25380a.get(this) instanceof C5529n;
    }

    public String toString() {
        return new C5210j(1, 1, AbstractC0878d0.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + AbstractC0878d0.m2378t(this);
    }
}
