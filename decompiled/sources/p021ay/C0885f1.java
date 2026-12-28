package p021ay;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: ay.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0885f1 implements InterfaceC0938x0 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3927b = AtomicIntegerFieldUpdater.newUpdater(C0885f1.class, "_isCompleting$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3928c = AtomicReferenceFieldUpdater.newUpdater(C0885f1.class, Object.class, "_rootCause$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3929d = AtomicReferenceFieldUpdater.newUpdater(C0885f1.class, Object.class, "_exceptionsHolder$volatile");
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* JADX INFO: renamed from: a */
    public final C0900k1 f3930a;

    public C0885f1(C0900k1 c0900k1, Throwable th2) {
        this.f3930a = c0900k1;
        this._rootCause$volatile = th2;
    }

    @Override // p021ay.InterfaceC0938x0
    /* JADX INFO: renamed from: a */
    public final boolean mo2338a() {
        return m2389d() == null;
    }

    @Override // p021ay.InterfaceC0938x0
    /* JADX INFO: renamed from: b */
    public final C0900k1 mo2339b() {
        return this.f3930a;
    }

    /* JADX INFO: renamed from: c */
    public final void m2388c(Throwable th2) {
        Throwable thM2389d = m2389d();
        if (thM2389d == null) {
            f3928c.set(this, th2);
            return;
        }
        if (th2 == thM2389d) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3929d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th2);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th2);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th2 == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th2);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    /* JADX INFO: renamed from: d */
    public final Throwable m2389d() {
        return (Throwable) f3928c.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2390e() {
        return m2389d() != null;
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m2391f(Throwable th2) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3929d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable thM2389d = m2389d();
        if (thM2389d != null) {
            arrayList.add(0, thM2389d);
        }
        if (th2 != null && !th2.equals(thM2389d)) {
            arrayList.add(th2);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC0878d0.f3913h);
        return arrayList;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Finishing[cancelling=");
        sb2.append(m2390e());
        sb2.append(", completing=");
        sb2.append(f3927b.get(this) != 0);
        sb2.append(", rootCause=");
        sb2.append(m2389d());
        sb2.append(", exceptions=");
        sb2.append(f3929d.get(this));
        sb2.append(", list=");
        sb2.append(this.f3930a);
        sb2.append(']');
        return sb2.toString();
    }
}
