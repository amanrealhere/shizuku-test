package p474u9;

import androidx.lifecycle.C0548l0;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0873b1;
import p021ay.C0884f0;
import p021ay.C0940y;
import p076cs.AbstractC3534h;
import p076cs.C3527a;
import p076cs.C3535i;
import p076cs.C3537k;
import p076cs.C3538l;
import p076cs.InterfaceC3530d;
import p267ks.C6432e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: u9.n5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10204n5 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m19468a(InterfaceC3530d interfaceC3530d, C6432e c6432e, AbstractC9529c abstractC9529c) {
        C3527a c3527a;
        if (abstractC9529c instanceof C3527a) {
            c3527a = (C3527a) abstractC9529c;
            int i11 = c3527a.f19307H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3527a.f19307H = i11 - Integer.MIN_VALUE;
            } else {
                c3527a = new C3527a(abstractC9529c);
            }
        } else {
            c3527a = new C3527a(abstractC9529c);
        }
        Object objMo2091j = c3527a.f19310s;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3527a.f19307H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objMo2091j);
            Job job = c6432e.f28196e;
            c3527a.f19308e = interfaceC3530d;
            c3527a.f19309f = c6432e;
            c3527a.f19307H = 1;
            C0868a0 c0868a0 = AbstractC3534h.f19324a;
            C0873b1 c0873b1 = new C0873b1(job);
            objMo2091j = interfaceC3530d.mo1514d().mo2091j(c0873b1).mo2091j(AbstractC3534h.f19324a);
            Job job2 = (Job) c3527a.getContext().mo2090U(C0940y.f3999b);
            if (job2 != null) {
                c0873b1.mo2405J(new C3537k(job2.mo2431r(true, true, new C3538l(c0873b1, 0)), 0));
            }
            if (objMo2091j != obj) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objMo2091j);
            return objMo2091j;
        }
        c6432e = c3527a.f19309f;
        interfaceC3530d = c3527a.f19308e;
        AbstractC11267qe.m20542b(objMo2091j);
        CoroutineContext coroutineContext = (CoroutineContext) objMo2091j;
        C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(interfaceC3530d, coroutineContext.mo2091j(new C3535i(coroutineContext)), null, new C0548l0(interfaceC3530d, c6432e, null, 5), 2);
        c3527a.f19308e = null;
        c3527a.f19309f = null;
        c3527a.f19307H = 2;
        Object objM2433u = c0884f0M2365g.m2433u(c3527a);
        return objM2433u == obj ? obj : objM2433u;
    }
}
