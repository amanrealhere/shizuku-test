package p021ay;

import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC6422a;
import p203hy.AbstractC5516a;
import p203hy.C5531p;
import p405qu.C8699c;

/* JADX INFO: renamed from: ay.x1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0939x1 extends C5531p {

    /* JADX INFO: renamed from: e */
    public final ThreadLocal f3997e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0939x1(Continuation continuation, CoroutineContext coroutineContext) {
        C0942y1 c0942y1 = C0942y1.f4001a;
        super(continuation, coroutineContext.mo2090U(c0942y1) == null ? coroutineContext.mo2091j(c0942y1) : coroutineContext);
        this.f3997e = new ThreadLocal();
        if (continuation.getContext().mo2090U(C8699c.f36529a) instanceof AbstractC6422a) {
            return;
        }
        Object objM13054l = AbstractC5516a.m13054l(coroutineContext, null);
        AbstractC5516a.m13049g(coroutineContext, objM13054l);
        m2481u0(coroutineContext, objM13054l);
    }

    @Override // p203hy.C5531p, p021ay.C0891h1
    /* JADX INFO: renamed from: n */
    public final void mo2396n(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f3997e.get();
            if (pair != null) {
                AbstractC5516a.m13049g((CoroutineContext) pair.f28131a, pair.f28132b);
            }
            this.f3997e.remove();
        }
        Object objM2347E = AbstractC0878d0.m2347E(obj);
        Continuation continuation = this.f25394d;
        CoroutineContext context = continuation.getContext();
        Object objM13054l = AbstractC5516a.m13054l(context, null);
        C0939x1 c0939x1M2354L = objM13054l != AbstractC5516a.f25358d ? AbstractC0878d0.m2354L(continuation, context, objM13054l) : null;
        try {
            this.f25394d.resumeWith(objM2347E);
        } finally {
            if (c0939x1M2354L == null || c0939x1M2354L.m2480t0()) {
                AbstractC5516a.m13049g(context, objM13054l);
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m2480t0() {
        boolean z9 = this.threadLocalIsSet && this.f3997e.get() == null;
        this.f3997e.remove();
        return !z9;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m2481u0(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.f3997e.set(new Pair(coroutineContext, obj));
    }
}
