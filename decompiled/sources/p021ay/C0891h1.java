package p021ay;

import androidx.fragment.app.C0436e0;
import ec.C4223b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p083d4.C3903p0;
import p203hy.C5523h;
import p203hy.C5524i;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p522w9.AbstractC11229oe;
import p534wx.InterfaceC11562j;
import p545x9.AbstractC11698d8;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ay.h1 */
/* JADX INFO: loaded from: classes2.dex */
public class C0891h1 implements Job, InterfaceC0912o1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3940a = AtomicReferenceFieldUpdater.newUpdater(C0891h1.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3941b = AtomicReferenceFieldUpdater.newUpdater(C0891h1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C0891h1(boolean z9) {
        this._state$volatile = z9 ? AbstractC0878d0.f3915j : AbstractC0878d0.f3914i;
    }

    /* JADX INFO: renamed from: g0 */
    public static C0916q m2397g0(C5524i c5524i) {
        while (c5524i.mo2445h()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5524i.f25381b;
            C5524i c5524iM13063d = c5524i.m13063d();
            if (c5524iM13063d == null) {
                Object obj = atomicReferenceFieldUpdater.get(c5524i);
                while (true) {
                    c5524i = (C5524i) obj;
                    if (!c5524i.mo2445h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c5524i);
                }
            } else {
                c5524i = c5524iM13063d;
            }
        }
        while (true) {
            c5524i = c5524i.m13065g();
            if (!c5524i.mo2445h()) {
                if (c5524i instanceof C0916q) {
                    return (C0916q) c5524i;
                }
                if (c5524i instanceof C0900k1) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static String m2398n0(Object obj) {
        if (!(obj instanceof C0885f1)) {
            if (obj instanceof InterfaceC0938x0) {
                return ((InterfaceC0938x0) obj).mo2338a() ? "Active" : "New";
            }
            return obj instanceof C0928u ? "Cancelled" : "Completed";
        }
        C0885f1 c0885f1 = (C0885f1) obj;
        if (c0885f1.m2390e()) {
            return "Cancelling";
        }
        return C0885f1.f3927b.get(c0885f1) != 0 ? "Completing" : "Active";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r0
      0x003e: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v11 java.lang.Object) binds: [B:3:0x0008, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004f, B:29:0x0061, B:34:0x0069, B:36:0x0072, B:37:0x0076), top: B:78:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[Catch: all -> 0x0067, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004f, B:29:0x0061, B:34:0x0069, B:36:0x0072, B:37:0x0076), top: B:78:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072 A[Catch: all -> 0x0067, TryCatch #0 {, blocks: (B:24:0x004f, B:29:0x0061, B:34:0x0069, B:36:0x0072, B:37:0x0076), top: B:78:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0042, please report this as an issue */
    /* JADX INFO: renamed from: A */
    public final boolean m2399A(Object obj) {
        Throwable thM2404I;
        Object obj2;
        boolean z9;
        Throwable thM2389d;
        C4223b c4223b;
        InterfaceC0938x0 interfaceC0938x0;
        C0900k1 c0900k1M2410S;
        Object objM2429o0;
        Object objM2429o1 = AbstractC0878d0.f3909d;
        if (mo2334R()) {
            do {
                Object obj3 = f3940a.get(this);
                if (obj3 instanceof InterfaceC0938x0) {
                    if (obj3 instanceof C0885f1) {
                        if (C0885f1.f3927b.get((C0885f1) obj3) != 0) {
                        }
                    }
                    objM2429o1 = m2429o0(obj3, new C0928u(m2404I(obj), false));
                }
                objM2429o1 = AbstractC0878d0.f3909d;
                break;
            } while (objM2429o1 == AbstractC0878d0.f3911f);
            if (objM2429o1 != AbstractC0878d0.f3910e) {
                if (objM2429o1 == AbstractC0878d0.f3909d) {
                    thM2404I = null;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3940a;
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof C0885f1) {
                            synchronized (obj2) {
                                if (C0885f1.f3929d.get((C0885f1) obj2) == AbstractC0878d0.f3913h) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    c4223b = AbstractC0878d0.f3912g;
                                } else {
                                    boolean zM2390e = ((C0885f1) obj2).m2390e();
                                    if (thM2404I == null) {
                                        thM2404I = m2404I(obj);
                                    }
                                    ((C0885f1) obj2).m2388c(thM2404I);
                                    thM2389d = zM2390e ? null : ((C0885f1) obj2).m2389d();
                                    if (thM2389d != null) {
                                        m2423h0(((C0885f1) obj2).f3930a, thM2389d);
                                    }
                                    c4223b = AbstractC0878d0.f3909d;
                                }
                            }
                        } else if (obj2 instanceof InterfaceC0938x0) {
                            if (thM2404I == null) {
                                thM2404I = m2404I(obj);
                            }
                            interfaceC0938x0 = (InterfaceC0938x0) obj2;
                            if (interfaceC0938x0.mo2338a()) {
                                c0900k1M2410S = m2410S(interfaceC0938x0);
                                if (c0900k1M2410S == null && atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0938x0, new C0885f1(c0900k1M2410S, thM2404I))) {
                                    m2423h0(c0900k1M2410S, thM2404I);
                                    c4223b = AbstractC0878d0.f3909d;
                                }
                            } else {
                                objM2429o0 = m2429o0(obj2, new C0928u(thM2404I, false));
                                if (objM2429o0 != AbstractC0878d0.f3909d) {
                                    throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                                }
                                if (objM2429o0 != AbstractC0878d0.f3911f) {
                                    objM2429o1 = objM2429o0;
                                    break;
                                }
                            }
                        } else {
                            c4223b = AbstractC0878d0.f3912g;
                        }
                        objM2429o1 = c4223b;
                        break;
                    }
                }
                if (objM2429o1 != AbstractC0878d0.f3909d && objM2429o1 != AbstractC0878d0.f3910e) {
                    if (objM2429o1 == AbstractC0878d0.f3912g) {
                        return false;
                    }
                    mo2392m(objM2429o1);
                    return true;
                }
            }
        } else {
            if (objM2429o1 == AbstractC0878d0.f3909d) {
                thM2404I = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3940a;
                    obj2 = atomicReferenceFieldUpdater2.get(this);
                    if (obj2 instanceof C0885f1) {
                        synchronized (obj2) {
                            if (C0885f1.f3929d.get((C0885f1) obj2) == AbstractC0878d0.f3913h) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                c4223b = AbstractC0878d0.f3912g;
                            } else {
                                boolean zM2390e2 = ((C0885f1) obj2).m2390e();
                                if (thM2404I == null) {
                                    thM2404I = m2404I(obj);
                                }
                                ((C0885f1) obj2).m2388c(thM2404I);
                                if (zM2390e2) {
                                }
                                if (thM2389d != null) {
                                    m2423h0(((C0885f1) obj2).f3930a, thM2389d);
                                }
                                c4223b = AbstractC0878d0.f3909d;
                            }
                        }
                    } else if (obj2 instanceof InterfaceC0938x0) {
                        if (thM2404I == null) {
                            thM2404I = m2404I(obj);
                        }
                        interfaceC0938x0 = (InterfaceC0938x0) obj2;
                        if (interfaceC0938x0.mo2338a()) {
                            c0900k1M2410S = m2410S(interfaceC0938x0);
                            if (c0900k1M2410S == null) {
                                continue;
                            } else {
                                m2423h0(c0900k1M2410S, thM2404I);
                                c4223b = AbstractC0878d0.f3909d;
                            }
                        } else {
                            objM2429o0 = m2429o0(obj2, new C0928u(thM2404I, false));
                            if (objM2429o0 != AbstractC0878d0.f3909d) {
                                throw new IllegalStateException(("Cannot happen in " + obj2).toString());
                            }
                            if (objM2429o0 != AbstractC0878d0.f3911f) {
                                objM2429o1 = objM2429o0;
                                break;
                            }
                        }
                    } else {
                        c4223b = AbstractC0878d0.f3912g;
                    }
                    objM2429o1 = c4223b;
                    break;
                }
            }
            if (objM2429o1 != AbstractC0878d0.f3909d) {
                if (objM2429o1 == AbstractC0878d0.f3912g) {
                    return false;
                }
                mo2392m(objM2429o1);
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    public void mo2400B(CancellationException cancellationException) {
        m2399A(cancellationException);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m2401C(Throwable th2) {
        if (mo2417c0()) {
            return true;
        }
        boolean z9 = th2 instanceof CancellationException;
        InterfaceC0913p interfaceC0913p = (InterfaceC0913p) f3941b.get(this);
        if (interfaceC0913p == null || interfaceC0913p == C0906m1.f3959a) {
            return z9;
        }
        return interfaceC0913p.mo2464e(th2) || z9;
    }

    /* JADX INFO: renamed from: E */
    public String mo2326E() {
        return "Job was cancelled";
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21365b(this, interfaceC8702f);
    }

    /* JADX INFO: renamed from: G */
    public boolean mo2402G(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return m2399A(th2) && mo2333Q();
    }

    /* JADX INFO: renamed from: H */
    public final void m2403H(InterfaceC0938x0 interfaceC0938x0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3941b;
        InterfaceC0913p interfaceC0913p = (InterfaceC0913p) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0913p != null) {
            interfaceC0913p.dispose();
            atomicReferenceFieldUpdater.set(this, C0906m1.f3959a);
        }
        C0436e0 c0436e0 = null;
        C0928u c0928u = obj instanceof C0928u ? (C0928u) obj : null;
        Throwable th2 = c0928u != null ? c0928u.f3985a : null;
        if (interfaceC0938x0 instanceof AbstractC0876c1) {
            try {
                ((AbstractC0876c1) interfaceC0938x0).mo2337k(th2);
                return;
            } catch (Throwable th3) {
                mo2327Y(new C0436e0(1, "Exception in completion handler " + interfaceC0938x0 + " for " + this, th3));
                return;
            }
        }
        C0900k1 c0900k1Mo2339b = interfaceC0938x0.mo2339b();
        if (c0900k1Mo2339b != null) {
            c0900k1Mo2339b.m13062c(new C5523h(1), 1);
            Object obj2 = C5524i.f25380a.get(c0900k1Mo2339b);
            AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (C5524i c5524iM13065g = (C5524i) obj2; !c5524iM13065g.equals(c0900k1Mo2339b); c5524iM13065g = c5524iM13065g.m13065g()) {
                if (c5524iM13065g instanceof AbstractC0876c1) {
                    try {
                        ((AbstractC0876c1) c5524iM13065g).mo2337k(th2);
                    } catch (Throwable th4) {
                        if (c0436e0 != null) {
                            AbstractC11229oe.m20518a(c0436e0, th4);
                        } else {
                            c0436e0 = new C0436e0(1, "Exception in completion handler " + c5524iM13065g + " for " + this, th4);
                        }
                    }
                }
            }
            if (c0436e0 != null) {
                mo2327Y(c0436e0);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final Throwable m2404I(Object obj) {
        Throwable thM2389d;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C0891h1 c0891h1 = (C0891h1) ((InterfaceC0912o1) obj);
        Object obj2 = f3940a.get(c0891h1);
        if (obj2 instanceof C0885f1) {
            thM2389d = ((C0885f1) obj2).m2389d();
        } else if (obj2 instanceof C0928u) {
            thM2389d = ((C0928u) obj2).f3985a;
        } else {
            if (obj2 instanceof InterfaceC0938x0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thM2389d = null;
        }
        CancellationException cancellationException = thM2389d instanceof CancellationException ? (CancellationException) thM2389d : null;
        return cancellationException == null ? new C0869a1("Parent job is ".concat(m2398n0(obj2)), thM2389d, c0891h1) : cancellationException;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: J */
    public final InterfaceC0905m0 mo2405J(Function1 function1) {
        return m2416b0(true, new C0908n0(1, function1));
    }

    /* JADX INFO: renamed from: K */
    public final Object m2406K(C0885f1 c0885f1, Object obj) {
        boolean zM2390e;
        Throwable thM2409O;
        C0928u c0928u = obj instanceof C0928u ? (C0928u) obj : null;
        Throwable th2 = c0928u != null ? c0928u.f3985a : null;
        synchronized (c0885f1) {
            zM2390e = c0885f1.m2390e();
            ArrayList<Throwable> arrayListM2391f = c0885f1.m2391f(th2);
            thM2409O = m2409O(c0885f1, arrayListM2391f);
            if (thM2409O != null && arrayListM2391f.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM2391f.size()));
                for (Throwable th3 : arrayListM2391f) {
                    if (th3 != thM2409O && th3 != thM2409O && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                        AbstractC11229oe.m20518a(thM2409O, th3);
                    }
                }
            }
        }
        if (thM2409O != null && thM2409O != th2) {
            obj = new C0928u(thM2409O, false);
        }
        if (thM2409O != null && (m2401C(thM2409O) || mo2412V(thM2409O))) {
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0928u.f3984b.compareAndSet((C0928u) obj, 0, 1);
        }
        if (!zM2390e) {
            mo2424i0(thM2409O);
        }
        mo2328j0(obj);
        f3940a.compareAndSet(this, c0885f1, obj instanceof InterfaceC0938x0 ? new C0941y0((InterfaceC0938x0) obj) : obj);
        m2403H(c0885f1, obj);
        return obj;
    }

    /* JADX INFO: renamed from: M */
    public boolean m2407M(Object obj) {
        return m2418d0(obj);
    }

    /* JADX INFO: renamed from: N */
    public final Object m2408N() throws Throwable {
        Object obj = f3940a.get(this);
        if (obj instanceof InterfaceC0938x0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C0928u) {
            throw ((C0928u) obj).f3985a;
        }
        return AbstractC0878d0.m2353K(obj);
    }

    /* JADX INFO: renamed from: O */
    public final Throwable m2409O(C0885f1 c0885f1, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (c0885f1.m2390e()) {
                return new C0869a1(mo2326E(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) arrayList.get(0);
        if (th3 instanceof C0930u1) {
            for (Object obj2 : arrayList) {
                Throwable th4 = (Throwable) obj2;
                if (th4 != th3 && (th4 instanceof C0930u1)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    /* JADX INFO: renamed from: Q */
    public boolean mo2333Q() {
        return true;
    }

    /* JADX INFO: renamed from: R */
    public boolean mo2334R() {
        return this instanceof C0919r;
    }

    /* JADX INFO: renamed from: S */
    public final C0900k1 m2410S(InterfaceC0938x0 interfaceC0938x0) {
        C0900k1 c0900k1Mo2339b = interfaceC0938x0.mo2339b();
        if (c0900k1Mo2339b != null) {
            return c0900k1Mo2339b;
        }
        if (interfaceC0938x0 instanceof C0911o0) {
            return new C0900k1();
        }
        if (interfaceC0938x0 instanceof AbstractC0876c1) {
            m2427l0((AbstractC0876c1) interfaceC0938x0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC0938x0).toString());
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: T */
    public final boolean mo2411T() {
        return !(f3940a.get(this) instanceof InterfaceC0938x0);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21364a(this, interfaceC8702f);
    }

    /* JADX INFO: renamed from: V */
    public boolean mo2412V(Throwable th2) {
        return false;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: X */
    public final InterfaceC0913p mo2413X(C0891h1 c0891h1) {
        C0916q c0916q = new C0916q(c0891h1);
        c0916q.f3904d = this;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3940a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0911o0) {
                C0911o0 c0911o0 = (C0911o0) obj;
                boolean z9 = c0911o0.f3965a;
                if (!z9) {
                    C0900k1 c0900k1 = new C0900k1();
                    Object c0935w0 = c0900k1;
                    if (!z9) {
                        c0935w0 = new C0935w0(c0900k1);
                    }
                    atomicReferenceFieldUpdater.compareAndSet(this, c0911o0, c0935w0);
                } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0916q)) {
                    break;
                }
            } else {
                boolean z11 = obj instanceof InterfaceC0938x0;
                C0906m1 c0906m1 = C0906m1.f3959a;
                Throwable thM2389d = null;
                if (!z11) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C0928u c0928u = obj2 instanceof C0928u ? (C0928u) obj2 : null;
                    c0916q.mo2337k(c0928u != null ? c0928u.f3985a : null);
                    return c0906m1;
                }
                C0900k1 c0900k1Mo2339b = ((InterfaceC0938x0) obj).mo2339b();
                if (c0900k1Mo2339b != null) {
                    if (c0900k1Mo2339b.m13062c(c0916q, 7)) {
                        break;
                    }
                    boolean zM13062c = c0900k1Mo2339b.m13062c(c0916q, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof C0885f1) {
                        thM2389d = ((C0885f1) obj3).m2389d();
                    } else {
                        C0928u c0928u2 = obj3 instanceof C0928u ? (C0928u) obj3 : null;
                        if (c0928u2 != null) {
                            thM2389d = c0928u2.f3985a;
                        }
                    }
                    c0916q.mo2337k(thM2389d);
                    if (zM13062c) {
                        break;
                    }
                    return c0906m1;
                }
                m2427l0((AbstractC0876c1) obj);
            }
        }
        return c0916q;
    }

    /* JADX INFO: renamed from: Y */
    public void mo2327Y(C0436e0 c0436e0) {
        throw c0436e0;
    }

    /* JADX INFO: renamed from: Z */
    public final void m2414Z(Job job) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3941b;
        C0906m1 c0906m1 = C0906m1.f3959a;
        if (job == null) {
            atomicReferenceFieldUpdater.set(this, c0906m1);
            return;
        }
        job.start();
        InterfaceC0913p interfaceC0913pMo2413X = job.mo2413X(this);
        atomicReferenceFieldUpdater.set(this, interfaceC0913pMo2413X);
        if (mo2411T()) {
            interfaceC0913pMo2413X.dispose();
            atomicReferenceFieldUpdater.set(this, c0906m1);
        }
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: a */
    public boolean mo2415a() {
        Object obj = f3940a.get(this);
        return (obj instanceof InterfaceC0938x0) && ((InterfaceC0938x0) obj).mo2338a();
    }

    /* JADX INFO: renamed from: b0 */
    public final InterfaceC0905m0 m2416b0(boolean z9, AbstractC0876c1 abstractC0876c1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z11;
        boolean zM13062c;
        abstractC0876c1.f3904d = this;
        while (true) {
            atomicReferenceFieldUpdater = f3940a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z12 = obj instanceof C0911o0;
            C0906m1 c0906m1 = C0906m1.f3959a;
            z11 = true;
            if (!z12) {
                if (!(obj instanceof InterfaceC0938x0)) {
                    z11 = false;
                    break;
                }
                InterfaceC0938x0 interfaceC0938x0 = (InterfaceC0938x0) obj;
                C0900k1 c0900k1Mo2339b = interfaceC0938x0.mo2339b();
                if (c0900k1Mo2339b == null) {
                    m2427l0((AbstractC0876c1) obj);
                } else {
                    if (abstractC0876c1.mo2336j()) {
                        C0885f1 c0885f1 = interfaceC0938x0 instanceof C0885f1 ? (C0885f1) interfaceC0938x0 : null;
                        Throwable thM2389d = c0885f1 != null ? c0885f1.m2389d() : null;
                        if (thM2389d == null) {
                            zM13062c = c0900k1Mo2339b.m13062c(abstractC0876c1, 5);
                        } else if (z9) {
                            abstractC0876c1.mo2337k(thM2389d);
                            return c0906m1;
                        }
                    } else {
                        zM13062c = c0900k1Mo2339b.m13062c(abstractC0876c1, 1);
                    }
                    if (zM13062c) {
                        break;
                    }
                }
            } else {
                C0911o0 c0911o0 = (C0911o0) obj;
                boolean z13 = c0911o0.f3965a;
                if (!z13) {
                    C0900k1 c0900k1 = new C0900k1();
                    Object c0935w0 = c0900k1;
                    if (!z13) {
                        c0935w0 = new C0935w0(c0900k1);
                    }
                    atomicReferenceFieldUpdater.compareAndSet(this, c0911o0, c0935w0);
                } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC0876c1)) {
                    break;
                }
            }
            return c0906m1;
        }
        if (z11) {
            return abstractC0876c1;
        }
        if (z9) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0928u c0928u = obj2 instanceof C0928u ? (C0928u) obj2 : null;
            abstractC0876c1.mo2337k(c0928u != null ? c0928u.f3985a : null);
        }
        return c0906m1;
    }

    /* JADX INFO: renamed from: c0 */
    public boolean mo2417c0() {
        return this instanceof C0886g;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m2418d0(Object obj) {
        Object objM2429o0;
        do {
            objM2429o0 = m2429o0(f3940a.get(this), obj);
            if (objM2429o0 == AbstractC0878d0.f3909d) {
                return false;
            }
            if (objM2429o0 == AbstractC0878d0.f3910e) {
                return true;
            }
        } while (objM2429o0 == AbstractC0878d0.f3911f);
        mo2392m(objM2429o0);
        return true;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: e */
    public void mo2419e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C0869a1(mo2326E(), null, this);
        }
        mo2400B(cancellationException);
    }

    /* JADX INFO: renamed from: e0 */
    public final Object m2420e0(Object obj) {
        Object objM2429o0;
        do {
            objM2429o0 = m2429o0(f3940a.get(this), obj);
            if (objM2429o0 == AbstractC0878d0.f3909d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0928u c0928u = obj instanceof C0928u ? (C0928u) obj : null;
                throw new IllegalStateException(str, c0928u != null ? c0928u.f3985a : null);
            }
        } while (objM2429o0 == AbstractC0878d0.f3911f);
        return objM2429o0;
    }

    /* JADX INFO: renamed from: f0 */
    public String mo2421f0() {
        return getClass().getSimpleName();
    }

    @Override // kotlinx.coroutines.Job
    public final InterfaceC11562j getChildren() {
        return new C3903p0(new C0888g1(this, null));
    }

    @Override // p405qu.InterfaceC8701e
    public final InterfaceC8702f getKey() {
        return C0940y.f3999b;
    }

    /* JADX INFO: renamed from: h */
    public Object m2422h() {
        return m2408N();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m2423h0(C0900k1 c0900k1, Throwable th2) {
        mo2424i0(th2);
        c0900k1.m13062c(new C5523h(4), 4);
        Object obj = C5524i.f25380a.get(c0900k1);
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C0436e0 c0436e0 = null;
        for (C5524i c5524iM13065g = (C5524i) obj; !c5524iM13065g.equals(c0900k1); c5524iM13065g = c5524iM13065g.m13065g()) {
            if ((c5524iM13065g instanceof AbstractC0876c1) && ((AbstractC0876c1) c5524iM13065g).mo2336j()) {
                try {
                    ((AbstractC0876c1) c5524iM13065g).mo2337k(th2);
                } catch (Throwable th3) {
                    if (c0436e0 != null) {
                        AbstractC11229oe.m20518a(c0436e0, th3);
                    } else {
                        c0436e0 = new C0436e0(1, "Exception in completion handler " + c5524iM13065g + " for " + this, th3);
                    }
                }
            }
        }
        if (c0436e0 != null) {
            mo2327Y(c0436e0);
        }
        m2401C(th2);
    }

    /* JADX INFO: renamed from: i0 */
    public void mo2424i0(Throwable th2) {
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        Object obj = f3940a.get(this);
        if (obj instanceof C0928u) {
            return true;
        }
        return (obj instanceof C0885f1) && ((C0885f1) obj).m2390e();
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }

    /* JADX INFO: renamed from: j0 */
    public void mo2328j0(Object obj) {
    }

    /* JADX INFO: renamed from: k0 */
    public void mo2425k0() {
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: l */
    public final Object mo2426l(Continuation continuation) {
        Object obj;
        Unit unit;
        do {
            obj = f3940a.get(this);
            boolean z9 = obj instanceof InterfaceC0938x0;
            unit = Unit.f28134a;
            if (!z9) {
                AbstractC0878d0.m2374p(continuation.getContext());
                return unit;
            }
        } while (m2428m0(obj) < 0);
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        c0904m.m2462t(new C0892i(2, AbstractC0878d0.m2382x(this, true, new C0910o(c0904m, 1))));
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (objM2458o != enumC9174a) {
            objM2458o = unit;
        }
        return objM2458o == enumC9174a ? objM2458o : unit;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m2427l0(AbstractC0876c1 abstractC0876c1) {
        C0900k1 c0900k1 = new C0900k1();
        abstractC0876c1.getClass();
        C5524i.f25381b.set(c0900k1, abstractC0876c1);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5524i.f25380a;
        atomicReferenceFieldUpdater.set(c0900k1, abstractC0876c1);
        while (atomicReferenceFieldUpdater.get(abstractC0876c1) == abstractC0876c1) {
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0876c1, abstractC0876c1, c0900k1)) {
                c0900k1.m13064f(abstractC0876c1);
                break;
            }
        }
        f3940a.compareAndSet(this, abstractC0876c1, abstractC0876c1.m13065g());
    }

    /* JADX INFO: renamed from: m */
    public void mo2392m(Object obj) {
    }

    /* JADX INFO: renamed from: m0 */
    public final int m2428m0(Object obj) {
        boolean z9 = obj instanceof C0911o0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3940a;
        if (z9) {
            if (((C0911o0) obj).f3965a) {
                return 0;
            }
            if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, AbstractC0878d0.f3915j)) {
                return -1;
            }
            mo2425k0();
            return 1;
        }
        if (!(obj instanceof C0935w0)) {
            return 0;
        }
        if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ((C0935w0) obj).f3991a)) {
            return -1;
        }
        mo2425k0();
        return 1;
    }

    /* JADX INFO: renamed from: n */
    public void mo2396n(Object obj) {
        mo2392m(obj);
    }

    /* JADX INFO: renamed from: o0 */
    public final Object m2429o0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC0938x0)) {
            return AbstractC0878d0.f3909d;
        }
        if (((obj instanceof C0911o0) || (obj instanceof AbstractC0876c1)) && !(obj instanceof C0916q) && !(obj2 instanceof C0928u)) {
            InterfaceC0938x0 interfaceC0938x0 = (InterfaceC0938x0) obj;
            if (!f3940a.compareAndSet(this, interfaceC0938x0, obj2 instanceof InterfaceC0938x0 ? new C0941y0((InterfaceC0938x0) obj2) : obj2)) {
                return AbstractC0878d0.f3911f;
            }
            mo2424i0(null);
            mo2328j0(obj2);
            m2403H(interfaceC0938x0, obj2);
            return obj2;
        }
        InterfaceC0938x0 interfaceC0938x1 = (InterfaceC0938x0) obj;
        C0900k1 c0900k1M2410S = m2410S(interfaceC0938x1);
        if (c0900k1M2410S == null) {
            return AbstractC0878d0.f3911f;
        }
        C0885f1 c0885f1 = interfaceC0938x1 instanceof C0885f1 ? (C0885f1) interfaceC0938x1 : null;
        if (c0885f1 == null) {
            c0885f1 = new C0885f1(c0900k1M2410S, null);
        }
        synchronized (c0885f1) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0885f1.f3927b;
            if (atomicIntegerFieldUpdater.get(c0885f1) != 0) {
                return AbstractC0878d0.f3909d;
            }
            atomicIntegerFieldUpdater.set(c0885f1, 1);
            if (c0885f1 != interfaceC0938x1 && !f3940a.compareAndSet(this, interfaceC0938x1, c0885f1)) {
                return AbstractC0878d0.f3911f;
            }
            boolean zM2390e = c0885f1.m2390e();
            C0928u c0928u = obj2 instanceof C0928u ? (C0928u) obj2 : null;
            if (c0928u != null) {
                c0885f1.m2388c(c0928u.f3985a);
            }
            Throwable thM2389d = zM2390e ? null : c0885f1.m2389d();
            if (thM2389d != null) {
                m2423h0(c0900k1M2410S, thM2389d);
            }
            C0916q c0916qM2397g0 = m2397g0(c0900k1M2410S);
            if (c0916qM2397g0 != null && m2430p0(c0885f1, c0916qM2397g0, obj2)) {
                return AbstractC0878d0.f3910e;
            }
            c0900k1M2410S.m13062c(new C5523h(2), 2);
            C0916q c0916qM2397g1 = m2397g0(c0900k1M2410S);
            return (c0916qM2397g1 == null || !m2430p0(c0885f1, c0916qM2397g1, obj2)) ? m2406K(c0885f1, obj2) : AbstractC0878d0.f3910e;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m2430p0(C0885f1 c0885f1, C0916q c0916q, Object obj) {
        while (AbstractC0878d0.m2382x(c0916q.f3968e, false, new C0882e1(this, c0885f1, c0916q, obj)) == C0906m1.f3959a) {
            c0916q = m2397g0(c0916q);
            if (c0916q == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r */
    public final InterfaceC0905m0 mo2431r(boolean z9, boolean z11, Function1 function1) {
        return m2416b0(z11, z9 ? new C0944z0(function1) : new C0908n0(1, function1));
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        int iM2428m0;
        do {
            iM2428m0 = m2428m0(f3940a.get(this));
            if (iM2428m0 == 0) {
                return false;
            }
        } while (iM2428m0 != 1);
        return true;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: t */
    public final CancellationException mo2432t() {
        CancellationException cancellationException;
        Object obj = f3940a.get(this);
        if (!(obj instanceof C0885f1)) {
            if (obj instanceof InterfaceC0938x0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C0928u)) {
                return new C0869a1(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th2 = ((C0928u) obj).f3985a;
            cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            return cancellationException == null ? new C0869a1(mo2326E(), th2, this) : cancellationException;
        }
        Throwable thM2389d = ((C0885f1) obj).m2389d();
        if (thM2389d == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thM2389d instanceof CancellationException ? (CancellationException) thM2389d : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = mo2326E();
        }
        return new C0869a1(strConcat, thM2389d, this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mo2421f0() + '{' + m2398n0(f3940a.get(this)) + '}');
        sb2.append('@');
        sb2.append(AbstractC0878d0.m2378t(this));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final Object m2433u(Continuation continuation) throws Throwable {
        Object obj;
        do {
            obj = f3940a.get(this);
            if (!(obj instanceof InterfaceC0938x0)) {
                if (obj instanceof C0928u) {
                    throw ((C0928u) obj).f3985a;
                }
                return AbstractC0878d0.m2353K(obj);
            }
        } while (m2428m0(obj) < 0);
        C0879d1 c0879d1 = new C0879d1(this, AbstractC11698d8.m20977b(continuation));
        c0879d1.m2459p();
        int i11 = 2;
        c0879d1.m2462t(new C0892i(i11, AbstractC0878d0.m2382x(this, true, new C0908n0(i11, c0879d1))));
        Object objM2458o = c0879d1.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }
}
