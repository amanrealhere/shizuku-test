package p522w9;

import aq.C0725b;
import kotlin.jvm.functions.Function0;
import p003a2.C0020d0;
import p003a2.C0069z0;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p041c1.AbstractC1327l;
import p041c1.AbstractC1329n;
import p041c1.InterfaceC1325j;
import p206i0.C5559h0;
import p206i0.C5561i0;
import p206i0.C5563j0;
import p206i0.C5565k0;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p474u9.AbstractC10289w;

/* JADX INFO: renamed from: w9.g2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11066g2 {
    /* JADX INFO: renamed from: a */
    public static final void m20387a(C0972b c0972b, C9663o c9663o, int i11) {
        C9663o c9663o2;
        c9663o.m18844R(674185128);
        if ((i11 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
            c9663o2 = c9663o;
        } else {
            C9620a2 c9620a2 = AbstractC1327l.f5462a;
            InterfaceC1325j interfaceC1325j = (InterfaceC1325j) c9663o.m18866k(c9620a2);
            Object[] objArr = {interfaceC1325j};
            C5559h0 c5559h0 = new C5559h0(interfaceC1325j, 1);
            C0725b c0725b = AbstractC1329n.f5463a;
            C0725b c0725b2 = new C0725b(C5561i0.f25467b, c5559h0);
            boolean zM18863h = c9663o.m18863h(interfaceC1325j);
            Object objM18834G = c9663o.m18834G();
            if (zM18863h || objM18834G == C9654l.f39858a) {
                objM18834G = new C0069z0(14, interfaceC1325j);
                c9663o.m18852Z(objM18834G);
            }
            Function0 function0 = (Function0) objM18834G;
            c9663o2 = c9663o;
            C5563j0 c5563j0 = (C5563j0) AbstractC10289w.m19553b(objArr, c0725b2, function0, c9663o2, 0, 4);
            C9629d.m18760a(c9620a2.mo18739a(c5563j0), AbstractC0977g.m2520b(1863926504, new C0020d0(7, c5563j0, c0972b), c9663o2), c9663o2, 56);
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C5565k0(c0972b, i11, 0);
        }
    }
}
