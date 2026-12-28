package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import p135f1.C4508a;
import p135f1.C4510c;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: g0.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4978q0 {

    /* JADX INFO: renamed from: a */
    public static final C4982s0 f23536a = new C4982s0(AbstractC4961i.f23486a, C4508a.f22145M);

    /* JADX INFO: renamed from: a */
    public static final C4982s0 m12409a(InterfaceC4952e interfaceC4952e, C9663o c9663o, int i11) {
        C4510c c4510c = C4508a.f22146Q;
        if (AbstractC6405j.m14274b(interfaceC4952e, AbstractC4961i.f23486a) && c4510c.equals(C4508a.f22145M)) {
            c9663o.m18843Q(-849081669);
            c9663o.m18871p(false);
            return f23536a;
        }
        c9663o.m18843Q(-849030798);
        boolean z9 = (((i11 & 14) ^ 6) > 4 && c9663o.m18861f(interfaceC4952e)) || (i11 & 6) == 4;
        Object objM18834G = c9663o.m18834G();
        if (z9 || objM18834G == C9654l.f39858a) {
            objM18834G = new C4982s0(interfaceC4952e, c4510c);
            c9663o.m18852Z(objM18834G);
        }
        C4982s0 c4982s0 = (C4982s0) objM18834G;
        c9663o.m18871p(false);
        return c4982s0;
    }
}
