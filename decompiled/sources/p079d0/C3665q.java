package p079d0;

import androidx.compose.foundation.AbstractC0282a;
import androidx.compose.foundation.AbstractC0285d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p134f0.C4462i;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.C4950d0;
import p163g0.C4985u;
import p163g0.InterfaceC4996z0;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: d0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C3665q extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19712b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19713c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3665q(int i11, Object obj) {
        super(3);
        this.f19712b = i11;
        this.f19713c = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C4462i c4462i;
        switch (this.f19712b) {
            case 0:
                C9663o c9663o = (C9663o) obj2;
                ((Number) obj3).intValue();
                c9663o.m18843Q(-756081143);
                InterfaceC3656l0 interfaceC3656l0 = (InterfaceC3656l0) c9663o.m18866k(AbstractC0285d.f1247a);
                if (interfaceC3656l0 instanceof InterfaceC3668r0) {
                    c9663o.m18843Q(617140216);
                    c9663o.m18871p(false);
                    c4462i = null;
                } else {
                    c9663o.m18843Q(617248189);
                    Object objM18834G = c9663o.m18834G();
                    if (objM18834G == C9654l.f39858a) {
                        objM18834G = new C4462i();
                        c9663o.m18852Z(objM18834G);
                    }
                    c4462i = (C4462i) objM18834G;
                    c9663o.m18871p(false);
                }
                InterfaceC4519l interfaceC4519lM736b = AbstractC0282a.m736b(C4516i.f22167a, c4462i, interfaceC3656l0, true, (Function0) this.f19713c);
                c9663o.m18871p(false);
                return interfaceC4519lM736b;
            case 1:
                C9663o c9663o2 = (C9663o) obj2;
                ((Number) obj3).intValue();
                c9663o2.m18843Q(-1608161351);
                Function1 function1 = (Function1) this.f19713c;
                boolean zM18861f = c9663o2.m18861f(function1);
                Object objM18834G2 = c9663o2.m18834G();
                if (zM18861f || objM18834G2 == C9654l.f39858a) {
                    objM18834G2 = new C4985u(function1);
                    c9663o2.m18852Z(objM18834G2);
                }
                C4985u c4985u = (C4985u) objM18834G2;
                c9663o2.m18871p(false);
                return c4985u;
            default:
                C9663o c9663o3 = (C9663o) obj2;
                ((Number) obj3).intValue();
                c9663o3.m18843Q(-1415685722);
                InterfaceC4996z0 interfaceC4996z0 = (InterfaceC4996z0) this.f19713c;
                boolean zM18861f2 = c9663o3.m18861f(interfaceC4996z0);
                Object objM18834G3 = c9663o3.m18834G();
                if (zM18861f2 || objM18834G3 == C9654l.f39858a) {
                    objM18834G3 = new C4950d0(interfaceC4996z0);
                    c9663o3.m18852Z(objM18834G3);
                }
                C4950d0 c4950d0 = (C4950d0) objM18834G3;
                c9663o3.m18871p(false);
                return c4950d0;
        }
    }
}
