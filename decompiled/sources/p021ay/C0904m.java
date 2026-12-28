package p021ay;

import androidx.fragment.app.C0436e0;
import ec.C4223b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.Job;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p203hy.AbstractC5516a;
import p203hy.AbstractC5532q;
import p203hy.C5521f;
import ru.EnumC9174a;

/* JADX INFO: renamed from: ay.m */
/* JADX INFO: loaded from: classes2.dex */
public class C0904m extends AbstractC0893i0 implements InterfaceC0898k, CoroutineStackFrame, InterfaceC0945z1 {
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    public final Continuation f3957d;

    /* JADX INFO: renamed from: e */
    public final CoroutineContext f3958e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3955f = AtomicIntegerFieldUpdater.newUpdater(C0904m.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3956s = AtomicReferenceFieldUpdater.newUpdater(C0904m.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3954H = AtomicReferenceFieldUpdater.newUpdater(C0904m.class, Object.class, "_parentHandle$volatile");

    public C0904m(int i11, Continuation continuation) {
        super(i11);
        this.f3957d = continuation;
        this.f3958e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0871b.f3897a;
    }

    /* JADX INFO: renamed from: D */
    public static Object m2446D(InterfaceC0909n1 interfaceC0909n1, Object obj, int i11, Function3 function3) {
        if (obj instanceof C0928u) {
            return obj;
        }
        if (i11 != 1 && i11 != 2) {
            return obj;
        }
        if (function3 != null || (interfaceC0909n1 instanceof InterfaceC0895j)) {
            return new C0925t(obj, interfaceC0909n1 instanceof InterfaceC0895j ? (InterfaceC0895j) interfaceC0909n1 : null, function3, (Throwable) null, 16);
        }
        return obj;
    }

    /* JADX INFO: renamed from: x */
    public static void m2447x(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: renamed from: A */
    public final void m2448A() {
        C4223b c4223b;
        Continuation continuation = this.f3957d;
        Throwable th2 = null;
        C5521f c5521f = continuation instanceof C5521f ? (C5521f) continuation : null;
        if (c5521f != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5521f.f25368H;
            do {
                Object obj = atomicReferenceFieldUpdater.get(c5521f);
                c4223b = AbstractC5516a.f25357c;
                if (obj != c4223b) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    if (!atomicReferenceFieldUpdater.compareAndSet(c5521f, obj, null)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    th2 = (Throwable) obj;
                    break;
                }
            } while (!atomicReferenceFieldUpdater.compareAndSet(c5521f, c4223b, this));
            if (th2 == null) {
                return;
            }
            m2456l();
            mo2443w(th2);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m2449B(Object obj, int i11, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        do {
            atomicReferenceFieldUpdater = f3956s;
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC0909n1)) {
                if (obj2 instanceof C0907n) {
                    C0907n c0907n = (C0907n) obj2;
                    if (C0907n.f3960c.compareAndSet(c0907n, 0, 1)) {
                        if (function3 != null) {
                            m2454j(function3, c0907n.f3985a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m2446D((InterfaceC0909n1) obj2, obj, i11, function3)));
        if (!m2463u()) {
            m2456l();
        }
        m2457m(i11);
    }

    /* JADX INFO: renamed from: C */
    public final void m2450C(AbstractC6422a abstractC6422a) {
        Continuation continuation = this.f3957d;
        C5521f c5521f = continuation instanceof C5521f ? (C5521f) continuation : null;
        m2449B(Unit.f28134a, (c5521f != null ? c5521f.f25369d : null) == abstractC6422a ? 4 : this.f3944c, null);
    }

    /* JADX INFO: renamed from: E */
    public final C4223b m2451E(Object obj, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        C4223b c4223b = AbstractC0878d0.f3906a;
        do {
            atomicReferenceFieldUpdater = f3956s;
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC0909n1)) {
                return null;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m2446D((InterfaceC0909n1) obj2, obj, this.f3944c, function3)));
        if (!m2463u()) {
            m2456l();
        }
        return c4223b;
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: a */
    public final boolean mo2440a() {
        return f3956s.get(this) instanceof InterfaceC0909n1;
    }

    @Override // p021ay.InterfaceC0945z1
    /* JADX INFO: renamed from: b */
    public final void mo2452b(AbstractC5532q abstractC5532q, int i11) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i12;
        do {
            atomicIntegerFieldUpdater = f3955f;
            i12 = atomicIntegerFieldUpdater.get(this);
            if ((i12 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i12, ((i12 >> 29) << 29) + i11));
        m2462t(abstractC5532q);
    }

    @Override // p021ay.AbstractC0893i0
    /* JADX INFO: renamed from: c */
    public final void mo2434c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3956s;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC0909n1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C0928u) {
                return;
            }
            if (obj instanceof C0925t) {
                C0925t c0925t = (C0925t) obj;
                if (c0925t.f3978e != null) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, C0925t.m2469a(c0925t, null, cancellationException, 15))) {
                    InterfaceC0895j interfaceC0895j = c0925t.f3975b;
                    if (interfaceC0895j != null) {
                        m2453i(interfaceC0895j, cancellationException);
                    }
                    Function3 function3 = c0925t.f3976c;
                    if (function3 != null) {
                        m2454j(function3, cancellationException, c0925t.f3974a);
                        return;
                    }
                    return;
                }
                cancellationException2 = cancellationException;
            } else {
                cancellationException2 = cancellationException;
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, new C0925t(obj, (InterfaceC0895j) null, (Function3) null, cancellationException2, 14))) {
                    return;
                }
            }
            cancellationException = cancellationException2;
        }
    }

    @Override // p021ay.AbstractC0893i0
    /* JADX INFO: renamed from: d */
    public final Continuation mo2435d() {
        return this.f3957d;
    }

    @Override // p021ay.AbstractC0893i0
    /* JADX INFO: renamed from: e */
    public final Throwable mo2436e(Object obj) {
        Throwable thMo2436e = super.mo2436e(obj);
        if (thMo2436e != null) {
            return thMo2436e;
        }
        return null;
    }

    @Override // p021ay.AbstractC0893i0
    /* JADX INFO: renamed from: f */
    public final Object mo2437f(Object obj) {
        return obj instanceof C0925t ? ((C0925t) obj).f3974a : obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f3957d;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f3958e;
    }

    @Override // p021ay.AbstractC0893i0
    /* JADX INFO: renamed from: h */
    public final Object mo2439h() {
        return f3956s.get(this);
    }

    /* JADX INFO: renamed from: i */
    public final void m2453i(InterfaceC0895j interfaceC0895j, Throwable th2) {
        try {
            interfaceC0895j.mo2341a(th2);
        } catch (Throwable th3) {
            AbstractC0878d0.m2381w(new C0436e0(1, "Exception in invokeOnCancellation handler for " + this, th3), this.f3958e);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2454j(Function3 function3, Throwable th2, Object obj) {
        CoroutineContext coroutineContext = this.f3958e;
        try {
            function3.invoke(th2, obj, coroutineContext);
        } catch (Throwable th3) {
            AbstractC0878d0.m2381w(new C0436e0(1, "Exception in resume onCancellation handler for " + this, th3), coroutineContext);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2455k(AbstractC5532q abstractC5532q, Throwable th2) {
        CoroutineContext coroutineContext = this.f3958e;
        int i11 = f3955f.get(this) & 536870911;
        if (i11 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC5532q.mo11512h(i11, coroutineContext);
        } catch (Throwable th3) {
            AbstractC0878d0.m2381w(new C0436e0(1, "Exception in invokeOnCancellation handler for " + this, th3), coroutineContext);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2456l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3954H;
        InterfaceC0905m0 interfaceC0905m0 = (InterfaceC0905m0) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0905m0 == null) {
            return;
        }
        interfaceC0905m0.dispose();
        atomicReferenceFieldUpdater.set(this, C0906m1.f3959a);
    }

    /* JADX INFO: renamed from: m */
    public final void m2457m(int i11) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i12;
        do {
            atomicIntegerFieldUpdater = f3955f;
            i12 = atomicIntegerFieldUpdater.get(this);
            int i13 = i12 >> 29;
            if (i13 != 0) {
                if (i13 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z9 = i11 == 4;
                Continuation continuation = this.f3957d;
                if (!z9 && (continuation instanceof C5521f)) {
                    boolean z11 = i11 == 1 || i11 == 2;
                    int i14 = this.f3944c;
                    if (z11 == (i14 == 1 || i14 == 2)) {
                        C5521f c5521f = (C5521f) continuation;
                        AbstractC6422a abstractC6422a = c5521f.f25369d;
                        CoroutineContext context = c5521f.f25370e.getContext();
                        if (abstractC6422a.mo10800g0(context)) {
                            abstractC6422a.mo2478D(context, this);
                            return;
                        }
                        AbstractC0926t0 abstractC0926t0M2477a = AbstractC0927t1.m2477a();
                        if (abstractC0926t0M2477a.f3980c >= 4294967296L) {
                            abstractC0926t0M2477a.m2472j0(this);
                            return;
                        }
                        abstractC0926t0M2477a.m2473l0(true);
                        try {
                            AbstractC0878d0.m2348F(this, continuation, true);
                            do {
                            } while (abstractC0926t0M2477a.m2475n0());
                        } catch (Throwable th2) {
                            try {
                                m2438g(th2);
                            } finally {
                                abstractC0926t0M2477a.m2471i0(true);
                            }
                        }
                        return;
                    }
                }
                AbstractC0878d0.m2348F(this, continuation, z9);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i12, 1073741824 + (536870911 & i12)));
    }

    /* JADX INFO: renamed from: n */
    public Throwable mo2385n(C0891h1 c0891h1) {
        return c0891h1.mo2432t();
    }

    /* JADX INFO: renamed from: o */
    public final Object m2458o() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        Job job;
        boolean zM2463u = m2463u();
        do {
            atomicIntegerFieldUpdater = f3955f;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zM2463u) {
                    m2448A();
                }
                Object obj = f3956s.get(this);
                if (obj instanceof C0928u) {
                    throw ((C0928u) obj).f3985a;
                }
                int i13 = this.f3944c;
                if ((i13 != 1 && i13 != 2) || (job = (Job) this.f3958e.mo2090U(C0940y.f3999b)) == null || job.mo2415a()) {
                    return mo2437f(obj);
                }
                CancellationException cancellationExceptionMo2432t = job.mo2432t();
                mo2434c(cancellationExceptionMo2432t);
                throw cancellationExceptionMo2432t;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING + (536870911 & i11)));
        if (((InterfaceC0905m0) f3954H.get(this)) == null) {
            m2460r();
        }
        if (zM2463u) {
            m2448A();
        }
        return EnumC9174a.COROUTINE_SUSPENDED;
    }

    /* JADX INFO: renamed from: p */
    public final void m2459p() {
        InterfaceC0905m0 interfaceC0905m0M2460r = m2460r();
        if (interfaceC0905m0M2460r == null || (f3956s.get(this) instanceof InterfaceC0909n1)) {
            return;
        }
        interfaceC0905m0M2460r.dispose();
        f3954H.set(this, C0906m1.f3959a);
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: q */
    public final C4223b mo2441q(Object obj, Function3 function3) {
        return m2451E(obj, function3);
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC0905m0 m2460r() {
        Job job = (Job) this.f3958e.mo2090U(C0940y.f3999b);
        if (job == null) {
            return null;
        }
        InterfaceC0905m0 interfaceC0905m0M2382x = AbstractC0878d0.m2382x(job, true, new C0910o(this, 0));
        f3954H.compareAndSet(this, null, interfaceC0905m0M2382x);
        return interfaceC0905m0M2382x;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM14262a = Result.m14262a(obj);
        if (thM14262a != null) {
            obj = new C0928u(thM14262a, false);
        }
        m2449B(obj, this.f3944c, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m2461s(Function1 function1) {
        m2462t(new C0892i(1, function1));
    }

    /* JADX INFO: renamed from: t */
    public final void m2462t(InterfaceC0909n1 interfaceC0909n1) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3956s;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0871b) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC0909n1)) {
                    return;
                }
            } else {
                if ((obj instanceof InterfaceC0895j) || (obj instanceof AbstractC5532q)) {
                    m2447x(interfaceC0909n1, obj);
                    throw null;
                }
                if (obj instanceof C0928u) {
                    C0928u c0928u = (C0928u) obj;
                    if (!C0928u.f3984b.compareAndSet(c0928u, 0, 1)) {
                        m2447x(interfaceC0909n1, obj);
                        throw null;
                    }
                    if (obj instanceof C0907n) {
                        Throwable th2 = c0928u.f3985a;
                        if (interfaceC0909n1 instanceof InterfaceC0895j) {
                            m2453i((InterfaceC0895j) interfaceC0909n1, th2);
                            return;
                        } else {
                            AbstractC6405j.m14276d(interfaceC0909n1, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m2455k((AbstractC5532q) interfaceC0909n1, th2);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof C0925t) {
                    C0925t c0925t = (C0925t) obj;
                    if (c0925t.f3975b != null) {
                        m2447x(interfaceC0909n1, obj);
                        throw null;
                    }
                    if (interfaceC0909n1 instanceof AbstractC5532q) {
                        return;
                    }
                    AbstractC6405j.m14276d(interfaceC0909n1, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC0895j interfaceC0895j = (InterfaceC0895j) interfaceC0909n1;
                    Throwable th3 = c0925t.f3978e;
                    if (th3 != null) {
                        m2453i(interfaceC0895j, th3);
                        return;
                    } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, C0925t.m2469a(c0925t, interfaceC0895j, null, 29))) {
                        return;
                    }
                } else {
                    if (interfaceC0909n1 instanceof AbstractC5532q) {
                        return;
                    }
                    AbstractC6405j.m14276d(interfaceC0909n1, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, new C0925t(obj, (InterfaceC0895j) interfaceC0909n1, (Function3) null, (Throwable) null, 28))) {
                        return;
                    }
                }
            }
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mo2386y());
        sb2.append('(');
        sb2.append(AbstractC0878d0.m2352J(this.f3957d));
        sb2.append("){");
        Object obj = f3956s.get(this);
        if (obj instanceof InterfaceC0909n1) {
            str = "Active";
        } else {
            str = obj instanceof C0907n ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(AbstractC0878d0.m2378t(this));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m2463u() {
        if (this.f3944c != 2) {
            return false;
        }
        Continuation continuation = this.f3957d;
        AbstractC6405j.m14276d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return C5521f.f25368H.get((C5521f) continuation) != null;
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: v */
    public final void mo2442v(Object obj, Function3 function3) {
        m2449B(obj, this.f3944c, function3);
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: w */
    public final boolean mo2443w(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = f3956s;
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC0909n1)) {
                return false;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, new C0907n(this, th2, (obj instanceof InterfaceC0895j) || (obj instanceof AbstractC5532q))));
        InterfaceC0909n1 interfaceC0909n1 = (InterfaceC0909n1) obj;
        if (interfaceC0909n1 instanceof InterfaceC0895j) {
            m2453i((InterfaceC0895j) obj, th2);
        } else if (interfaceC0909n1 instanceof AbstractC5532q) {
            m2455k((AbstractC5532q) obj, th2);
        }
        if (!m2463u()) {
            m2456l();
        }
        m2457m(this.f3944c);
        return true;
    }

    /* JADX INFO: renamed from: y */
    public String mo2386y() {
        return "CancellableContinuation";
    }

    @Override // p021ay.InterfaceC0898k
    /* JADX INFO: renamed from: z */
    public final void mo2444z(Object obj) {
        m2457m(this.f3944c);
    }
}
