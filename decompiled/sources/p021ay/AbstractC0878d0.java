package p021ay;

import androidx.room.C0656l;
import ec.C4223b;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import mu.C7328k;
import mu.C7339v;
import p203hy.AbstractC5516a;
import p203hy.C5518c;
import p203hy.C5521f;
import p203hy.C5531p;
import p252jy.C6237f;
import p405qu.C8699c;
import p405qu.C8703g;
import p405qu.InterfaceC8700d;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p522w9.AbstractC11075gb;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p534wx.InterfaceC11562j;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9527a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ay.d0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0878d0 {

    /* JADX INFO: renamed from: a */
    public static final C4223b f3906a;

    /* JADX INFO: renamed from: b */
    public static final C4223b f3907b;

    /* JADX INFO: renamed from: c */
    public static final C4223b f3908c;

    /* JADX INFO: renamed from: d */
    public static final C4223b f3909d;

    /* JADX INFO: renamed from: e */
    public static final C4223b f3910e;

    /* JADX INFO: renamed from: f */
    public static final C4223b f3911f;

    /* JADX INFO: renamed from: g */
    public static final C4223b f3912g;

    /* JADX INFO: renamed from: h */
    public static final C4223b f3913h;

    /* JADX INFO: renamed from: i */
    public static final C0911o0 f3914i = new C0911o0(false);

    /* JADX INFO: renamed from: j */
    public static final C0911o0 f3915j = new C0911o0(true);

    static {
        int i11 = 1;
        f3906a = new C4223b("RESUME_TOKEN", i11);
        f3907b = new C4223b("REMOVED_TASK", i11);
        f3908c = new C4223b("CLOSED_EMPTY", i11);
        f3909d = new C4223b("COMPLETING_ALREADY", i11);
        f3910e = new C4223b("COMPLETING_WAITING_CHILDREN", i11);
        f3911f = new C4223b("COMPLETING_RETRY", i11);
        f3912g = new C4223b("TOO_LATE_TO_CANCEL", i11);
        f3913h = new C4223b("SEALED", i11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A */
    public static final Object m2343A(Collection collection, AbstractC9529c abstractC9529c) {
        C0883f c0883f;
        Iterator it;
        if (abstractC9529c instanceof C0883f) {
            c0883f = (C0883f) abstractC9529c;
            int i11 = c0883f.f3926s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0883f.f3926s = i11 - Integer.MIN_VALUE;
            } else {
                c0883f = new C0883f(abstractC9529c);
            }
        } else {
            c0883f = new C0883f(abstractC9529c);
        }
        Object obj = c0883f.f3925f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0883f.f3926s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            it = collection.iterator();
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = c0883f.f3924e;
            AbstractC11267qe.m20542b(obj);
        }
        while (it.hasNext()) {
            Job job = (Job) it.next();
            c0883f.f3924e = it;
            c0883f.f3926s = 1;
            if (job.mo2426l(c0883f) == enumC9174a) {
                return enumC9174a;
            }
        }
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: B */
    public static final C0915p1 m2344B(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextM2346D = m2346D(coroutineScope, coroutineContext);
        coroutineStart.getClass();
        C0915p1 c0897j1 = coroutineStart == CoroutineStart.LAZY ? new C0897j1(coroutineContextM2346D, function2) : new C0915p1(coroutineContextM2346D, true, true);
        c0897j1.m2331s0(coroutineStart, c0897j1, function2);
        return c0897j1;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ C0915p1 m2345C(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i11) {
        if ((i11 & 1) != 0) {
            coroutineContext = C8703g.f36530a;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return m2344B(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: D */
    public static final CoroutineContext m2346D(CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextM2375q = m2375q(coroutineScope.mo1514d(), coroutineContext, true);
        C6237f c6237f = AbstractC0899k0.f3948a;
        return (coroutineContextM2375q == c6237f || coroutineContextM2375q.mo2090U(C8699c.f36529a) != null) ? coroutineContextM2375q : coroutineContextM2375q.mo2091j(c6237f);
    }

    /* JADX INFO: renamed from: E */
    public static final Object m2347E(Object obj) {
        return obj instanceof C0928u ? AbstractC11267qe.m20541a(((C0928u) obj).f3985a) : obj;
    }

    /* JADX INFO: renamed from: F */
    public static final void m2348F(C0904m c0904m, Continuation continuation, boolean z9) {
        Object obj = C0904m.f3956s.get(c0904m);
        Throwable thMo2436e = c0904m.mo2436e(obj);
        Object objM20541a = thMo2436e != null ? AbstractC11267qe.m20541a(thMo2436e) : c0904m.mo2437f(obj);
        if (!z9) {
            continuation.resumeWith(objM20541a);
            return;
        }
        AbstractC6405j.m14276d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C5521f c5521f = (C5521f) continuation;
        AbstractC9529c abstractC9529c = c5521f.f25370e;
        Object obj2 = c5521f.f25372s;
        CoroutineContext context = abstractC9529c.getContext();
        Object objM13054l = AbstractC5516a.m13054l(context, obj2);
        C0939x1 c0939x1M2354L = objM13054l != AbstractC5516a.f25358d ? m2354L(abstractC9529c, context, objM13054l) : null;
        try {
            abstractC9529c.resumeWith(objM20541a);
        } finally {
            if (c0939x1M2354L == null || c0939x1M2354L.m2480t0()) {
                AbstractC5516a.m13049g(context, objM13054l);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public static final Object m2349G(CoroutineContext coroutineContext, Function2 function2) throws Throwable {
        AbstractC0926t0 abstractC0926t0M2477a;
        CoroutineContext coroutineContextM2375q;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC8702f interfaceC8702f = C8699c.f36529a;
        InterfaceC8700d interfaceC8700d = (InterfaceC8700d) coroutineContext.mo2090U(interfaceC8702f);
        C8703g c8703g = C8703g.f36530a;
        if (interfaceC8700d == null) {
            abstractC0926t0M2477a = AbstractC0927t1.m2477a();
            coroutineContextM2375q = m2375q(c8703g, coroutineContext.mo2091j(abstractC0926t0M2477a), true);
            C6237f c6237f = AbstractC0899k0.f3948a;
            if (coroutineContextM2375q != c6237f && coroutineContextM2375q.mo2090U(interfaceC8702f) == null) {
                coroutineContextM2375q = coroutineContextM2375q.mo2091j(c6237f);
            }
        } else {
            if (interfaceC8700d instanceof AbstractC0926t0) {
            }
            abstractC0926t0M2477a = (AbstractC0926t0) AbstractC0927t1.f3983a.get();
            coroutineContextM2375q = m2375q(c8703g, coroutineContext, true);
            C6237f c6237f2 = AbstractC0899k0.f3948a;
            if (coroutineContextM2375q != c6237f2 && coroutineContextM2375q.mo2090U(interfaceC8702f) == null) {
                coroutineContextM2375q = coroutineContextM2375q.mo2091j(c6237f2);
            }
        }
        C0886g c0886g = new C0886g(coroutineContextM2375q, threadCurrentThread, abstractC0926t0M2477a);
        c0886g.m2331s0(CoroutineStart.DEFAULT, c0886g, function2);
        AbstractC0926t0 abstractC0926t0 = c0886g.f3932e;
        if (abstractC0926t0 != null) {
            int i11 = AbstractC0926t0.f3979f;
            abstractC0926t0.m2473l0(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jMo2474m0 = abstractC0926t0 != null ? abstractC0926t0.mo2474m0() : Long.MAX_VALUE;
                if (c0886g.mo2411T()) {
                    if (abstractC0926t0 != null) {
                        int i12 = AbstractC0926t0.f3979f;
                        abstractC0926t0.m2471i0(false);
                    }
                    Object objM2353K = m2353K(C0891h1.f3940a.get(c0886g));
                    C0928u c0928u = objM2353K instanceof C0928u ? (C0928u) objM2353K : null;
                    if (c0928u == null) {
                        return objM2353K;
                    }
                    throw c0928u.f3985a;
                }
                LockSupport.parkNanos(c0886g, jMo2474m0);
            } catch (Throwable th2) {
                if (abstractC0926t0 != null) {
                    int i13 = AbstractC0926t0.f3979f;
                    abstractC0926t0.m2471i0(false);
                }
                throw th2;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0886g.m2399A(interruptedException);
        throw interruptedException;
    }

    /* JADX INFO: renamed from: I */
    public static final Object m2351I(RunnableC0933v1 runnableC0933v1, Function2 function2) throws Throwable {
        Object c0928u;
        Object objM2420e0;
        m2382x(runnableC0933v1, true, new C0908n0(0, m2377s(runnableC0933v1.f25394d.getContext()).mo2394s(runnableC0933v1.f3989e, runnableC0933v1, runnableC0933v1.f3891c)));
        try {
            if (function2 instanceof AbstractC9527a) {
                AbstractC6419x.m14300e(2, function2);
                c0928u = function2.invoke(runnableC0933v1, runnableC0933v1);
            } else {
                c0928u = AbstractC11698d8.m20978c(function2, runnableC0933v1, runnableC0933v1);
            }
        } catch (Throwable th2) {
            c0928u = new C0928u(th2, false);
        }
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (c0928u == enumC9174a || (objM2420e0 = runnableC0933v1.m2420e0(c0928u)) == f3910e) {
            return enumC9174a;
        }
        if (objM2420e0 instanceof C0928u) {
            Throwable th3 = ((C0928u) objM2420e0).f3985a;
            if (!(th3 instanceof C0930u1) || ((C0930u1) th3).f3987a != runnableC0933v1) {
                throw th3;
            }
            if (c0928u instanceof C0928u) {
                throw ((C0928u) c0928u).f3985a;
            }
        } else {
            c0928u = m2353K(objM2420e0);
        }
        return c0928u;
    }

    /* JADX INFO: renamed from: J */
    public static final String m2352J(Continuation continuation) {
        Object objM20541a;
        if (continuation instanceof C5521f) {
            return ((C5521f) continuation).toString();
        }
        try {
            objM20541a = continuation + '@' + m2378t(continuation);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (Result.m14262a(objM20541a) != null) {
            objM20541a = continuation.getClass().getName() + '@' + m2378t(continuation);
        }
        return (String) objM20541a;
    }

    /* JADX INFO: renamed from: K */
    public static final Object m2353K(Object obj) {
        InterfaceC0938x0 interfaceC0938x0;
        C0941y0 c0941y0 = obj instanceof C0941y0 ? (C0941y0) obj : null;
        return (c0941y0 == null || (interfaceC0938x0 = c0941y0.f4000a) == null) ? obj : interfaceC0938x0;
    }

    /* JADX INFO: renamed from: L */
    public static final C0939x1 m2354L(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        C0939x1 c0939x1 = null;
        if ((continuation instanceof CoroutineStackFrame) && coroutineContext.mo2090U(C0942y1.f4001a) != null) {
            CoroutineStackFrame callerFrame = (CoroutineStackFrame) continuation;
            while (!(callerFrame instanceof C0890h0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof C0939x1) {
                    c0939x1 = (C0939x1) callerFrame;
                    break;
                }
            }
            if (c0939x1 != null) {
                c0939x1.m2481u0(coroutineContext, obj);
            }
        }
        return c0939x1;
    }

    /* JADX INFO: renamed from: M */
    public static final Object m2355M(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) throws Throwable {
        Object objM2353K;
        CoroutineContext context = continuation.getContext();
        CoroutineContext coroutineContextMo2091j = !((Boolean) coroutineContext.mo2089P(Boolean.FALSE, new C0934w(0))).booleanValue() ? context.mo2091j(coroutineContext) : m2375q(context, coroutineContext, false);
        m2374p(coroutineContextMo2091j);
        if (coroutineContextMo2091j == context) {
            C5531p c5531p = new C5531p(continuation, coroutineContextMo2091j);
            objM2353K = AbstractC11075gb.m20388a(c5531p, c5531p, function2);
        } else {
            C8699c c8699c = C8699c.f36529a;
            if (AbstractC6405j.m14274b(coroutineContextMo2091j.mo2090U(c8699c), context.mo2090U(c8699c))) {
                C0939x1 c0939x1 = new C0939x1(continuation, coroutineContextMo2091j);
                CoroutineContext coroutineContext2 = c0939x1.f3891c;
                Object objM13054l = AbstractC5516a.m13054l(coroutineContext2, null);
                try {
                    Object objM20388a = AbstractC11075gb.m20388a(c0939x1, c0939x1, function2);
                    AbstractC5516a.m13049g(coroutineContext2, objM13054l);
                    objM2353K = objM20388a;
                } catch (Throwable th2) {
                    AbstractC5516a.m13049g(coroutineContext2, objM13054l);
                    throw th2;
                }
            } else {
                C0890h0 c0890h0 = new C0890h0(continuation, coroutineContextMo2091j);
                try {
                    AbstractC5516a.m13050h(Unit.f28134a, AbstractC11698d8.m20977b(AbstractC11698d8.m20976a(c0890h0, c0890h0, function2)));
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0890h0.f3939e;
                    do {
                        int i11 = atomicIntegerFieldUpdater.get(c0890h0);
                        if (i11 != 0) {
                            if (i11 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objM2353K = m2353K(C0891h1.f3940a.get(c0890h0));
                            if (objM2353K instanceof C0928u) {
                                throw ((C0928u) objM2353K).f3985a;
                            }
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(c0890h0, 0, 1));
                    objM2353K = EnumC9174a.COROUTINE_SUSPENDED;
                } catch (Throwable th3) {
                    c0890h0.resumeWith(AbstractC11267qe.m20541a(th3));
                    throw th3;
                }
            }
        }
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2353K;
    }

    /* JADX INFO: renamed from: N */
    public static final Object m2356N(long j11, Function2 function2, AbstractC9529c abstractC9529c) throws Throwable {
        if (j11 <= 0) {
            throw new C0930u1("Timed out immediately", null);
        }
        Object objM2351I = m2351I(new RunnableC0933v1(j11, abstractC9529c), function2);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2351I;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: O */
    public static final Object m2357O(long j11, Function2 function2, AbstractC9529c abstractC9529c) throws Throwable {
        C0936w1 c0936w1;
        C6415t c6415t;
        if (abstractC9529c instanceof C0936w1) {
            c0936w1 = (C0936w1) abstractC9529c;
            int i11 = c0936w1.f3994s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0936w1.f3994s = i11 - Integer.MIN_VALUE;
            } else {
                c0936w1 = new C0936w1(abstractC9529c);
            }
        } else {
            c0936w1 = new C0936w1(abstractC9529c);
        }
        Object obj = c0936w1.f3993f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0936w1.f3994s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (j11 <= 0) {
                return null;
            }
            C6415t c6415t2 = new C6415t();
            try {
                c0936w1.f3992e = c6415t2;
                c0936w1.f3994s = 1;
                RunnableC0933v1 runnableC0933v1 = new RunnableC0933v1(j11, c0936w1);
                c6415t2.f28155a = runnableC0933v1;
                Object objM2351I = m2351I(runnableC0933v1, function2);
                return objM2351I == enumC9174a ? enumC9174a : objM2351I;
            } catch (C0930u1 e2) {
                e = e2;
                c6415t = c6415t2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6415t = c0936w1.f3992e;
            try {
                AbstractC11267qe.m20542b(obj);
                return obj;
            } catch (C0930u1 e11) {
                e = e11;
            }
        }
        if (e.f3987a == c6415t.f28155a) {
            return null;
        }
        throw e;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: P */
    public static final Object m2358P(AbstractC9529c abstractC9529c) {
        Object obj;
        CoroutineContext context = abstractC9529c.getContext();
        m2374p(context);
        Continuation continuationM20977b = AbstractC11698d8.m20977b(abstractC9529c);
        C5521f c5521f = continuationM20977b instanceof C5521f ? (C5521f) continuationM20977b : null;
        Unit unit = Unit.f28134a;
        if (c5521f == null) {
            obj = unit;
        } else {
            AbstractC6422a abstractC6422a = c5521f.f25369d;
            if (abstractC6422a.mo10800g0(context)) {
                c5521f.f25371f = unit;
                c5521f.f3944c = 1;
                abstractC6422a.mo13059f0(context, c5521f);
            } else {
                C0870a2 c0870a2 = new C0870a2(C0870a2.f3895c);
                CoroutineContext coroutineContextMo2091j = context.mo2091j(c0870a2);
                c5521f.f25371f = unit;
                c5521f.f3944c = 1;
                abstractC6422a.mo13059f0(coroutineContextMo2091j, c5521f);
                if (c0870a2.f3896b) {
                    AbstractC0926t0 abstractC0926t0M2477a = AbstractC0927t1.m2477a();
                    C7328k c7328k = abstractC0926t0M2477a.f3982e;
                    if (c7328k != null ? c7328k.isEmpty() : true) {
                        obj = unit;
                    } else {
                        if (abstractC0926t0M2477a.f3980c >= 4294967296L) {
                            c5521f.f25371f = unit;
                            c5521f.f3944c = 1;
                            abstractC0926t0M2477a.m2472j0(c5521f);
                            obj = EnumC9174a.COROUTINE_SUSPENDED;
                        } else {
                            abstractC0926t0M2477a.m2473l0(true);
                            try {
                                c5521f.run();
                                do {
                                } while (abstractC0926t0M2477a.m2475n0());
                            } catch (Throwable th2) {
                                try {
                                    c5521f.m2438g(th2);
                                } catch (Throwable th3) {
                                    abstractC0926t0M2477a.m2471i0(true);
                                    throw th3;
                                }
                            }
                            abstractC0926t0M2477a.m2471i0(true);
                            obj = unit;
                        }
                    }
                }
            }
            obj = EnumC9174a.COROUTINE_SUSPENDED;
        }
        return obj == EnumC9174a.COROUTINE_SUSPENDED ? obj : unit;
    }

    /* JADX INFO: renamed from: a */
    public static final CancellationException m2359a(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* JADX INFO: renamed from: b */
    public static C0919r m2360b() {
        C0919r c0919r = new C0919r(true);
        c0919r.m2414Z(null);
        return c0919r;
    }

    /* JADX INFO: renamed from: c */
    public static final C5518c m2361c(CoroutineContext coroutineContext) {
        if (coroutineContext.mo2090U(C0940y.f3999b) == null) {
            coroutineContext = coroutineContext.mo2091j(m2362d());
        }
        return new C5518c(coroutineContext);
    }

    /* JADX INFO: renamed from: d */
    public static C0873b1 m2362d() {
        return new C0873b1(null);
    }

    /* JADX INFO: renamed from: e */
    public static C0921r1 m2363e() {
        return new C0921r1(null);
    }

    /* JADX INFO: renamed from: f */
    public static final C0884f0 m2364f(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextM2346D = m2346D(coroutineScope, coroutineContext);
        coroutineStart.getClass();
        C0884f0 c0894i1 = coroutineStart == CoroutineStart.LAZY ? new C0894i1(coroutineContextM2346D, function2) : new C0884f0(coroutineContextM2346D, true, true);
        c0894i1.m2331s0(coroutineStart, c0894i1, function2);
        return c0894i1;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ C0884f0 m2365g(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i11) {
        if ((i11 & 1) != 0) {
            coroutineContext = C8703g.f36530a;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return m2364f(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m2366h(Collection collection, AbstractC9529c abstractC9529c) {
        if (collection.isEmpty()) {
            return C7339v.f30921a;
        }
        Deferred[] deferredArr = (Deferred[]) collection.toArray(new Deferred[0]);
        C0880e c0880e = new C0880e(deferredArr);
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9529c));
        c0904m.m2459p();
        int length = deferredArr.length;
        C0874c[] c0874cArr = new C0874c[length];
        for (int i11 = 0; i11 < length; i11++) {
            Deferred deferred = deferredArr[i11];
            deferred.start();
            C0874c c0874c = new C0874c(c0880e, c0904m);
            c0874c.f3902f = m2382x(deferred, true, c0874c);
            c0874cArr[i11] = c0874c;
        }
        C0877d c0877d = new C0877d(c0874cArr);
        for (int i12 = 0; i12 < length; i12++) {
            C0874c c0874c2 = c0874cArr[i12];
            c0874c2.getClass();
            C0874c.f3900H.set(c0874c2, c0877d);
        }
        if (C0904m.f3956s.get(c0904m) instanceof InterfaceC0909n1) {
            c0904m.m2462t(c0877d);
        } else {
            c0877d.m2342b();
        }
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    /* JADX INFO: renamed from: i */
    public static final void m2367i(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Job job = (Job) coroutineContext.mo2090U(C0940y.f3999b);
        if (job != null) {
            job.mo2419e(cancellationException);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m2368j(CoroutineScope coroutineScope, CancellationException cancellationException) {
        Job job = (Job) coroutineScope.mo1514d().mo2090U(C0940y.f3999b);
        if (job != null) {
            job.mo2419e(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + coroutineScope).toString());
        }
    }

    /* JADX INFO: renamed from: l */
    public static final Object m2370l(Job job, AbstractC9529c abstractC9529c) {
        job.mo2419e(null);
        Object objMo2426l = job.mo2426l(abstractC9529c);
        return objMo2426l == EnumC9174a.COROUTINE_SUSPENDED ? objMo2426l : Unit.f28134a;
    }

    /* JADX INFO: renamed from: m */
    public static void m2371m(CoroutineContext coroutineContext) {
        InterfaceC11562j children;
        Job job = (Job) coroutineContext.mo2090U(C0940y.f3999b);
        if (job == null || (children = job.getChildren()) == null) {
            return;
        }
        Iterator it = children.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).mo2419e(null);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final Object m2372n(Function2 function2, Continuation continuation) {
        C5531p c5531p = new C5531p(continuation, continuation.getContext());
        Object objM20388a = AbstractC11075gb.m20388a(c5531p, c5531p, function2);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM20388a;
    }

    /* JADX INFO: renamed from: o */
    public static final Object m2373o(long j11, Continuation continuation) {
        if (j11 > 0) {
            C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
            c0904m.m2459p();
            if (j11 < Long.MAX_VALUE) {
                m2377s(c0904m.f3958e).mo2393d(j11, c0904m);
            }
            Object objM2458o = c0904m.m2458o();
            if (objM2458o == EnumC9174a.COROUTINE_SUSPENDED) {
                return objM2458o;
            }
        }
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: p */
    public static final void m2374p(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.mo2090U(C0940y.f3999b);
        if (job != null && !job.mo2415a()) {
            throw job.mo2432t();
        }
    }

    /* JADX INFO: renamed from: q */
    public static final CoroutineContext m2375q(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z9) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) coroutineContext.mo2089P(bool, new C0934w(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.mo2089P(bool, new C0934w(0))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.mo2091j(coroutineContext2);
        }
        C0934w c0934w = new C0934w(1);
        C8703g c8703g = C8703g.f36530a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.mo2089P(c8703g, c0934w);
        Object objMo2089P = coroutineContext2;
        if (zBooleanValue2) {
            objMo2089P = coroutineContext2.mo2089P(c8703g, new C0934w(2));
        }
        return coroutineContext3.mo2091j((CoroutineContext) objMo2089P);
    }

    /* JADX INFO: renamed from: r */
    public static final AbstractC6422a m2376r(Executor executor) {
        AbstractC6422a abstractC6422a;
        ExecutorC0896j0 executorC0896j0 = executor instanceof ExecutorC0896j0 ? (ExecutorC0896j0) executor : null;
        return (executorC0896j0 == null || (abstractC6422a = executorC0896j0.f3946a) == null) ? new C0929u0(executor) : abstractC6422a;
    }

    /* JADX INFO: renamed from: s */
    public static final InterfaceC0887g0 m2377s(CoroutineContext coroutineContext) {
        InterfaceC8701e interfaceC8701eMo2090U = coroutineContext.mo2090U(C8699c.f36529a);
        InterfaceC0887g0 interfaceC0887g0 = interfaceC8701eMo2090U instanceof InterfaceC0887g0 ? (InterfaceC0887g0) interfaceC8701eMo2090U : null;
        return interfaceC0887g0 == null ? AbstractC0881e0.f3919a : interfaceC0887g0;
    }

    /* JADX INFO: renamed from: t */
    public static final String m2378t(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: u */
    public static final Job m2379u(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.mo2090U(C0940y.f3999b);
        if (job != null) {
            return job;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    /* JADX INFO: renamed from: v */
    public static final C0904m m2380v(Continuation continuation) {
        C0904m c0904m;
        C0904m c0904m2;
        if (!(continuation instanceof C5521f)) {
            return new C0904m(1, continuation);
        }
        C5521f c5521f = (C5521f) continuation;
        C4223b c4223b = AbstractC5516a.f25357c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5521f.f25368H;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c5521f);
            c0904m = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c5521f, c4223b);
                c0904m2 = null;
                break;
            }
            if (obj instanceof C0904m) {
                if (atomicReferenceFieldUpdater.compareAndSet(c5521f, obj, c4223b)) {
                    c0904m2 = (C0904m) obj;
                    break;
                }
            } else if (obj != c4223b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0904m2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0904m.f3956s;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0904m2);
            if (!(obj2 instanceof C0925t) || ((C0925t) obj2).f3977d == null) {
                C0904m.f3955f.set(c0904m2, 536870911);
                atomicReferenceFieldUpdater2.set(c0904m2, C0871b.f3897a);
                c0904m = c0904m2;
            } else {
                c0904m2.m2456l();
            }
            if (c0904m != null) {
                return c0904m;
            }
        }
        return new C0904m(2, continuation);
    }

    /* JADX INFO: renamed from: w */
    public static final void m2381w(Throwable th2, CoroutineContext coroutineContext) {
        try {
            if (((InterfaceC0943z) coroutineContext.mo2090U(C0940y.f3998a)) != null) {
                return;
            }
            AbstractC5516a.m13046d(th2, coroutineContext);
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                AbstractC11229oe.m20518a(runtimeException, th2);
                th2 = runtimeException;
            }
            AbstractC5516a.m13046d(th2, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final InterfaceC0905m0 m2382x(Job job, boolean z9, AbstractC0876c1 abstractC0876c1) {
        if (job instanceof C0891h1) {
            return ((C0891h1) job).m2416b0(z9, abstractC0876c1);
        }
        return job.mo2431r(abstractC0876c1.mo2336j(), z9, new C0656l(1, abstractC0876c1, AbstractC0876c1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 2));
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m2383y(CoroutineContext coroutineContext) {
        Job job = (Job) coroutineContext.mo2090U(C0940y.f3999b);
        if (job != null) {
            return job.mo2415a();
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m2384z(CoroutineScope coroutineScope) {
        Job job = (Job) coroutineScope.mo1514d().mo2090U(C0940y.f3999b);
        if (job != null) {
            return job.mo2415a();
        }
        return true;
    }
}
