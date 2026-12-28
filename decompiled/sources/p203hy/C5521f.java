package p203hy;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.AbstractC6422a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0893i0;
import p021ay.AbstractC0926t0;
import p021ay.AbstractC0927t1;
import p021ay.C0928u;
import su.AbstractC9529c;

/* JADX INFO: renamed from: hy.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5521f extends AbstractC0893i0 implements CoroutineStackFrame, Continuation {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25368H = AtomicReferenceFieldUpdater.newUpdater(C5521f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d */
    public final AbstractC6422a f25369d;

    /* JADX INFO: renamed from: e */
    public final AbstractC9529c f25370e;

    /* JADX INFO: renamed from: f */
    public Object f25371f;

    /* JADX INFO: renamed from: s */
    public final Object f25372s;

    public C5521f(AbstractC6422a abstractC6422a, AbstractC9529c abstractC9529c) {
        super(-1);
        this.f25369d = abstractC6422a;
        this.f25370e = abstractC9529c;
        this.f25371f = AbstractC5516a.f25356b;
        this.f25372s = AbstractC5516a.m13053k(abstractC9529c.getContext());
    }

    @Override // p021ay.AbstractC0893i0
    /* JADX INFO: renamed from: d */
    public final Continuation mo2435d() {
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        return this.f25370e;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f25370e.getContext();
    }

    @Override // p021ay.AbstractC0893i0
    /* JADX INFO: renamed from: h */
    public final Object mo2439h() {
        Object obj = this.f25371f;
        this.f25371f = AbstractC5516a.f25356b;
        return obj;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM14262a = Result.m14262a(obj);
        Object c0928u = thM14262a == null ? obj : new C0928u(thM14262a, false);
        AbstractC9529c abstractC9529c = this.f25370e;
        CoroutineContext context = abstractC9529c.getContext();
        AbstractC6422a abstractC6422a = this.f25369d;
        if (abstractC6422a.mo10800g0(context)) {
            this.f25371f = c0928u;
            this.f3944c = 0;
            abstractC6422a.mo2478D(abstractC9529c.getContext(), this);
            return;
        }
        AbstractC0926t0 abstractC0926t0M2477a = AbstractC0927t1.m2477a();
        if (abstractC0926t0M2477a.f3980c >= 4294967296L) {
            this.f25371f = c0928u;
            this.f3944c = 0;
            abstractC0926t0M2477a.m2472j0(this);
            return;
        }
        abstractC0926t0M2477a.m2473l0(true);
        try {
            CoroutineContext context2 = abstractC9529c.getContext();
            Object objM13054l = AbstractC5516a.m13054l(context2, this.f25372s);
            try {
                abstractC9529c.resumeWith(obj);
                AbstractC5516a.m13049g(context2, objM13054l);
                while (abstractC0926t0M2477a.m2475n0()) {
                }
            } catch (Throwable th2) {
                AbstractC5516a.m13049g(context2, objM13054l);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                m2438g(th3);
            } finally {
                abstractC0926t0M2477a.m2471i0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f25369d + ArcCommonLog.TAG_COMMA + AbstractC0878d0.m2352J(this.f25370e) + ']';
    }
}
