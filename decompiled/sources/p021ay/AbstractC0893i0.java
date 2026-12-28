package p021ay;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p203hy.AbstractC5516a;
import p203hy.C5521f;
import p252jy.AbstractRunnableC6241j;
import p522w9.AbstractC11267qe;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ay.i0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0893i0 extends AbstractRunnableC6241j {

    /* JADX INFO: renamed from: c */
    public int f3944c;

    public AbstractC0893i0(int i11) {
        super(0L, false);
        this.f3944c = i11;
    }

    /* JADX INFO: renamed from: c */
    public void mo2434c(CancellationException cancellationException) {
    }

    /* JADX INFO: renamed from: d */
    public abstract Continuation mo2435d();

    /* JADX INFO: renamed from: e */
    public Throwable mo2436e(Object obj) {
        C0928u c0928u = obj instanceof C0928u ? (C0928u) obj : null;
        if (c0928u != null) {
            return c0928u.f3985a;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public Object mo2437f(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public final void m2438g(Throwable th2) {
        AbstractC0878d0.m2381w(new C0875c0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2), mo2435d().getContext());
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo2439h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuationMo2435d = mo2435d();
            AbstractC6405j.m14276d(continuationMo2435d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C5521f c5521f = (C5521f) continuationMo2435d;
            AbstractC9529c abstractC9529c = c5521f.f25370e;
            Object obj = c5521f.f25372s;
            CoroutineContext context = abstractC9529c.getContext();
            Object objM13054l = AbstractC5516a.m13054l(context, obj);
            Job job = null;
            C0939x1 c0939x1M2354L = objM13054l != AbstractC5516a.f25358d ? AbstractC0878d0.m2354L(abstractC9529c, context, objM13054l) : null;
            try {
                CoroutineContext context2 = abstractC9529c.getContext();
                Object objMo2439h = mo2439h();
                Throwable thMo2436e = mo2436e(objMo2439h);
                if (thMo2436e == null) {
                    int i11 = this.f3944c;
                    boolean z9 = true;
                    if (i11 != 1 && i11 != 2) {
                        z9 = false;
                    }
                    if (z9) {
                        job = (Job) context2.mo2090U(C0940y.f3999b);
                    }
                }
                if (job != null && !job.mo2415a()) {
                    CancellationException cancellationExceptionMo2432t = job.mo2432t();
                    mo2434c(cancellationExceptionMo2432t);
                    abstractC9529c.resumeWith(AbstractC11267qe.m20541a(cancellationExceptionMo2432t));
                } else if (thMo2436e != null) {
                    abstractC9529c.resumeWith(AbstractC11267qe.m20541a(thMo2436e));
                } else {
                    abstractC9529c.resumeWith(mo2437f(objMo2439h));
                }
            } finally {
                if (c0939x1M2354L == null || c0939x1M2354L.m2480t0()) {
                    AbstractC5516a.m13049g(context, objM13054l);
                }
            }
        } catch (Throwable th2) {
            m2438g(th2);
        }
    }
}
