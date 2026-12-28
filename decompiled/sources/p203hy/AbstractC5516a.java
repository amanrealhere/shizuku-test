package p203hy;

import com.google.protobuf.EnumC1814f0;
import ec.C4223b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0926t0;
import p021ay.AbstractC0927t1;
import p021ay.C0928u;
import p021ay.C0934w;
import p021ay.C0939x1;
import p021ay.C0940y;
import p021ay.InterfaceC0924s1;
import p021ay.InterfaceC0943z;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: hy.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5516a {

    /* JADX INFO: renamed from: a */
    public static final C4223b f25355a = new C4223b("CLOSED", 1);

    /* JADX INFO: renamed from: b */
    public static final C4223b f25356b = new C4223b("UNDEFINED", 1);

    /* JADX INFO: renamed from: c */
    public static final C4223b f25357c = new C4223b("REUSABLE_CLAIMED", 1);

    /* JADX INFO: renamed from: d */
    public static final C4223b f25358d = new C4223b("NO_THREAD_ELEMENTS", 1);

    /* JADX INFO: renamed from: e */
    public static final C0934w f25359e = new C0934w(4);

    /* JADX INFO: renamed from: f */
    public static final C0934w f25360f = new C0934w(5);

    /* JADX INFO: renamed from: g */
    public static final C0934w f25361g = new C0934w(6);

    /* JADX INFO: renamed from: a */
    public static final void m13043a(int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Expected positive parallelism level, but got ").toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m13044b(AbstractC5532q abstractC5532q, long j11, Function2 function2) {
        while (true) {
            if (abstractC5532q.f25396c >= j11 && !abstractC5532q.mo13057d()) {
                return abstractC5532q;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC5517b.f25362a;
            Object obj = atomicReferenceFieldUpdater.get(abstractC5532q);
            C4223b c4223b = f25355a;
            if (obj == c4223b) {
                return c4223b;
            }
            AbstractC5532q abstractC5532q2 = (AbstractC5532q) ((AbstractC5517b) obj);
            if (abstractC5532q2 == null) {
                abstractC5532q2 = (AbstractC5532q) function2.invoke(Long.valueOf(abstractC5532q.f25396c + 1), abstractC5532q);
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC5532q, null, abstractC5532q2)) {
                    if (abstractC5532q.mo13057d()) {
                        abstractC5532q.m13058e();
                    }
                }
            }
            abstractC5532q = abstractC5532q2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC5532q m13045c(Object obj) {
        if (obj != f25355a) {
            return (AbstractC5532q) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* JADX INFO: renamed from: d */
    public static final void m13046d(Throwable th2, CoroutineContext coroutineContext) {
        Throwable runtimeException;
        Iterator it = AbstractC5519d.f25366a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0943z) it.next()).getClass();
            } catch (Throwable th3) {
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    AbstractC11229oe.m20518a(runtimeException, th2);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            AbstractC11229oe.m20518a(th2, new C5520e(coroutineContext));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m13047e(Object obj) {
        return obj == f25355a;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m13048f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static final void m13049g(CoroutineContext coroutineContext, Object obj) {
        if (obj == f25358d) {
            return;
        }
        if (!(obj instanceof C5538w)) {
            Object objMo2089P = coroutineContext.mo2089P(null, f25360f);
            AbstractC6405j.m14276d(objMo2089P, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((C5535t) ((InterfaceC0924s1) objMo2089P)).m13079b(obj);
            return;
        }
        C5538w c5538w = (C5538w) obj;
        InterfaceC0924s1[] interfaceC0924s1Arr = c5538w.f25407c;
        int length = interfaceC0924s1Arr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i11 = length - 1;
            InterfaceC0924s1 interfaceC0924s1 = interfaceC0924s1Arr[length];
            AbstractC6405j.m14275c(interfaceC0924s1);
            ((C5535t) interfaceC0924s1).m13079b(c5538w.f25406b[length]);
            if (i11 < 0) {
                return;
            } else {
                length = i11;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m13050h(Object obj, Continuation continuation) {
        if (!(continuation instanceof C5521f)) {
            continuation.resumeWith(obj);
            return;
        }
        C5521f c5521f = (C5521f) continuation;
        AbstractC6422a abstractC6422a = c5521f.f25369d;
        AbstractC9529c abstractC9529c = c5521f.f25370e;
        Throwable thM14262a = Result.m14262a(obj);
        Object c0928u = thM14262a == null ? obj : new C0928u(thM14262a, false);
        if (abstractC6422a.mo10800g0(abstractC9529c.getContext())) {
            c5521f.f25371f = c0928u;
            c5521f.f3944c = 1;
            abstractC6422a.mo2478D(abstractC9529c.getContext(), c5521f);
            return;
        }
        AbstractC0926t0 abstractC0926t0M2477a = AbstractC0927t1.m2477a();
        if (abstractC0926t0M2477a.f3980c >= 4294967296L) {
            c5521f.f25371f = c0928u;
            c5521f.f3944c = 1;
            abstractC0926t0M2477a.m2472j0(c5521f);
            return;
        }
        abstractC0926t0M2477a.m2473l0(true);
        try {
            Job job = (Job) abstractC9529c.getContext().mo2090U(C0940y.f3999b);
            if (job == null || job.mo2415a()) {
                Object obj2 = c5521f.f25372s;
                CoroutineContext context = abstractC9529c.getContext();
                Object objM13054l = m13054l(context, obj2);
                C0939x1 c0939x1M2354L = objM13054l != f25358d ? AbstractC0878d0.m2354L(abstractC9529c, context, objM13054l) : null;
                try {
                    abstractC9529c.resumeWith(obj);
                    if (c0939x1M2354L == null || c0939x1M2354L.m2480t0()) {
                        m13049g(context, objM13054l);
                    }
                } catch (Throwable th2) {
                    if (c0939x1M2354L == null || c0939x1M2354L.m2480t0()) {
                        m13049g(context, objM13054l);
                    }
                    throw th2;
                }
            } else {
                c5521f.resumeWith(AbstractC11267qe.m20541a(job.mo2432t()));
            }
            while (abstractC0926t0M2477a.m2475n0()) {
            }
        } catch (Throwable th3) {
            try {
                c5521f.m2438g(th3);
            } finally {
                abstractC0926t0M2477a.m2471i0(true);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m13051i(String str, long j11, long j12, long j13) {
        String property;
        int i11 = AbstractC5534s.f25398a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j11;
        }
        Long lM21696q = AbstractC12172v.m21696q(property);
        if (lM21696q == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM21696q.longValue();
        if (j12 <= jLongValue && jLongValue <= j13) {
            return jLongValue;
        }
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("System property '", str, "' should be in range ", j12);
        sbM19445k.append("..");
        sbM19445k.append(j13);
        sbM19445k.append(", but is '");
        sbM19445k.append(jLongValue);
        sbM19445k.append('\'');
        throw new IllegalStateException(sbM19445k.toString().toString());
    }

    /* JADX INFO: renamed from: j */
    public static int m13052j(int i11, int i12, String str) {
        return (int) m13051i(str, i11, 1, (i12 & 8) != 0 ? EnumC1814f0.EDITION_MAX_VALUE : 2097150);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m13053k(CoroutineContext coroutineContext) {
        Object objMo2089P = coroutineContext.mo2089P(0, f25359e);
        AbstractC6405j.m14275c(objMo2089P);
        return objMo2089P;
    }

    /* JADX INFO: renamed from: l */
    public static final Object m13054l(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = m13053k(coroutineContext);
        }
        if (obj == 0) {
            return f25358d;
        }
        return obj instanceof Integer ? coroutineContext.mo2089P(new C5538w(((Number) obj).intValue(), coroutineContext), f25361g) : ((C5535t) ((InterfaceC0924s1) obj)).mo2468a0(coroutineContext);
    }
}
