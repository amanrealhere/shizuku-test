package my;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.sync.Mutex;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: renamed from: my.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7414b extends C7419g implements Mutex {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f31042H = AtomicReferenceFieldUpdater.newUpdater(C7414b.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C7414b() {
        super(1);
        this.owner$volatile = AbstractC7415c.f31043a;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: a */
    public final Object mo14314a(Continuation continuation) {
        boolean zM15945f = m15945f();
        Unit unit = Unit.f28134a;
        if (!zM15945f) {
            C0904m c0904mM2380v = AbstractC0878d0.m2380v(AbstractC11698d8.m20977b(continuation));
            try {
                C7413a c7413a = new C7413a(this, c0904mM2380v);
                while (true) {
                    int andDecrement = C7419g.f31050s.getAndDecrement(this);
                    if (andDecrement <= this.f31051a) {
                        if (andDecrement > 0) {
                            c7413a.mo2442v(unit, this.f31052b);
                            break;
                        }
                        if (m15947c(c7413a)) {
                            break;
                        }
                    }
                }
                Object objM2458o = c0904mM2380v.m2458o();
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (objM2458o != enumC9174a) {
                    objM2458o = unit;
                }
                if (objM2458o == enumC9174a) {
                    return objM2458o;
                }
            } catch (Throwable th2) {
                c0904mM2380v.m2448A();
                throw th2;
            }
        }
        return unit;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: d */
    public final void mo14315d(Object obj) {
        while (Math.max(C7419g.f31050s.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31042H;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C4223b c4223b = AbstractC7415c.f31043a;
            if (obj2 != c4223b) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c4223b)) {
                    m15948e();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m15945f() {
        int i11;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C7419g.f31050s;
            int i12 = atomicIntegerFieldUpdater.get(this);
            int i13 = this.f31051a;
            if (i12 > i13) {
                do {
                    i11 = atomicIntegerFieldUpdater.get(this);
                    if (i11 <= i13) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, i13));
            } else {
                if (i12 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i12, i12 - 1)) {
                    f31042H.set(this, null);
                    return true;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Mutex@");
        sb2.append(AbstractC0878d0.m2378t(this));
        sb2.append("[isLocked=");
        sb2.append(Math.max(C7419g.f31050s.get(this), 0) == 0);
        sb2.append(",owner=");
        sb2.append(f31042H.get(this));
        sb2.append(']');
        return sb2.toString();
    }
}
