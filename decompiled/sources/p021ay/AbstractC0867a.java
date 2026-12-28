package p021ay;

import androidx.fragment.app.C0436e0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import p203hy.AbstractC5516a;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9527a;

/* JADX INFO: renamed from: ay.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0867a extends C0891h1 implements Continuation, CoroutineScope {

    /* JADX INFO: renamed from: c */
    public final CoroutineContext f3891c;

    public AbstractC0867a(CoroutineContext coroutineContext, boolean z9, boolean z11) {
        super(z11);
        if (z9) {
            m2414Z((Job) coroutineContext.mo2090U(C0940y.f3999b));
        }
        this.f3891c = coroutineContext.mo2091j(this);
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: E */
    public final String mo2326E() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: Y */
    public final void mo2327Y(C0436e0 c0436e0) {
        AbstractC0878d0.m2381w(c0436e0, this.f3891c);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f3891c;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f3891c;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: j0 */
    public final void mo2328j0(Object obj) {
        if (!(obj instanceof C0928u)) {
            mo2330r0(obj);
        } else {
            C0928u c0928u = (C0928u) obj;
            mo2329q0(c0928u.f3985a, C0928u.f3984b.get(c0928u) != 0);
        }
    }

    /* JADX INFO: renamed from: q0 */
    public void mo2329q0(Throwable th2, boolean z9) {
    }

    /* JADX INFO: renamed from: r0 */
    public void mo2330r0(Object obj) {
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM14262a = Result.m14262a(obj);
        if (thM14262a != null) {
            obj = new C0928u(thM14262a, false);
        }
        Object objM2420e0 = m2420e0(obj);
        if (objM2420e0 == AbstractC0878d0.f3910e) {
            return;
        }
        mo2396n(objM2420e0);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m2331s0(CoroutineStart coroutineStart, AbstractC0867a abstractC0867a, Function2 function2) {
        Object objInvoke;
        coroutineStart.getClass();
        int i11 = AbstractC0872b0.f3898a[coroutineStart.ordinal()];
        Unit unit = Unit.f28134a;
        if (i11 == 1) {
            try {
                AbstractC5516a.m13050h(unit, AbstractC11698d8.m20977b(AbstractC11698d8.m20976a(abstractC0867a, this, function2)));
                return;
            } catch (Throwable th2) {
                resumeWith(AbstractC11267qe.m20541a(th2));
                throw th2;
            }
        }
        if (i11 == 2) {
            AbstractC6405j.m14278f(function2, "<this>");
            AbstractC11698d8.m20977b(AbstractC11698d8.m20976a(abstractC0867a, this, function2)).resumeWith(unit);
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                throw new C0436e0(7);
            }
            return;
        }
        try {
            CoroutineContext coroutineContext = this.f3891c;
            Object objM13054l = AbstractC5516a.m13054l(coroutineContext, null);
            try {
                if (function2 instanceof AbstractC9527a) {
                    AbstractC6419x.m14300e(2, function2);
                    objInvoke = function2.invoke(abstractC0867a, this);
                } else {
                    objInvoke = AbstractC11698d8.m20978c(function2, abstractC0867a, this);
                }
                AbstractC5516a.m13049g(coroutineContext, objM13054l);
                if (objInvoke != EnumC9174a.COROUTINE_SUSPENDED) {
                    resumeWith(objInvoke);
                }
            } catch (Throwable th3) {
                AbstractC5516a.m13049g(coroutineContext, objM13054l);
                throw th3;
            }
        } catch (Throwable th4) {
            resumeWith(AbstractC11267qe.m20541a(th4));
        }
    }
}
