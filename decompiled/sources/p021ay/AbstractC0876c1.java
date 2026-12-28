package p021ay;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p203hy.C5524i;
import p203hy.C5529n;

/* JADX INFO: renamed from: ay.c1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0876c1 extends C5524i implements InterfaceC0905m0, InterfaceC0938x0 {

    /* JADX INFO: renamed from: d */
    public C0891h1 f3904d;

    @Override // p021ay.InterfaceC0938x0
    /* JADX INFO: renamed from: a */
    public final boolean mo2338a() {
        return true;
    }

    @Override // p021ay.InterfaceC0938x0
    /* JADX INFO: renamed from: b */
    public final C0900k1 mo2339b() {
        return null;
    }

    @Override // p021ay.InterfaceC0905m0
    public final void dispose() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        Object obj2;
        C5524i c5524i;
        C5529n c5529n;
        C0891h1 c0891h1M2340i = m2340i();
        do {
            atomicReferenceFieldUpdater = C0891h1.f3940a;
            obj = atomicReferenceFieldUpdater.get(c0891h1M2340i);
            if (!(obj instanceof AbstractC0876c1)) {
                if (!(obj instanceof InterfaceC0938x0) || ((InterfaceC0938x0) obj).mo2339b() == null) {
                    return;
                }
                do {
                    atomicReferenceFieldUpdater2 = C5524i.f25380a;
                    obj2 = atomicReferenceFieldUpdater2.get(this);
                    if (obj2 instanceof C5529n) {
                        return;
                    }
                    if (obj2 == this) {
                        return;
                    }
                    AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                    c5524i = (C5524i) obj2;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C5524i.f25382c;
                    c5529n = (C5529n) atomicReferenceFieldUpdater3.get(c5524i);
                    if (c5529n == null) {
                        c5529n = new C5529n(c5524i);
                        atomicReferenceFieldUpdater3.set(c5524i, c5529n);
                    }
                } while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, c5529n));
                c5524i.m13063d();
                return;
            }
            if (obj != this) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(c0891h1M2340i, obj, AbstractC0878d0.f3915j));
    }

    public Job getParent() {
        return m2340i();
    }

    /* JADX INFO: renamed from: i */
    public final C0891h1 m2340i() {
        C0891h1 c0891h1 = this.f3904d;
        if (c0891h1 != null) {
            return c0891h1;
        }
        AbstractC6405j.m14283k("job");
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public abstract boolean mo2336j();

    /* JADX INFO: renamed from: k */
    public abstract void mo2337k(Throwable th2);

    @Override // p203hy.C5524i
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0878d0.m2378t(this) + "[job@" + AbstractC0878d0.m2378t(m2340i()) + ']';
    }
}
