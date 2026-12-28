package p474u9;

import android.content.Context;
import androidx.compose.foundation.gestures.AbstractC0287a;
import p079d0.AbstractC3673u;
import p079d0.AbstractC3682y0;
import p079d0.C3643g;
import p079d0.C3678w0;
import p079d0.C3680x0;
import p079d0.InterfaceC3684z0;
import p081d2.AbstractC3740e1;
import p081d2.AbstractC3787q0;
import p108e0.C4129m;
import p108e0.EnumC4118i0;
import p108e0.InterfaceC4157x0;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p450t0.C9654l;
import p450t0.C9663o;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: u9.h6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10139h6 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4519l m19385a(InterfaceC4519l interfaceC4519l, InterfaceC4157x0 interfaceC4157x0, EnumC4118i0 enumC4118i0, boolean z9, C4129m c4129m, C4462i c4462i, C9663o c9663o) {
        InterfaceC3684z0 interfaceC3684z0;
        Context context = (Context) c9663o.m18866k(AbstractC3787q0.f20152b);
        C3680x0 c3680x0 = (C3680x0) c9663o.m18866k(AbstractC3682y0.f19779a);
        if (c3680x0 != null) {
            c9663o.m18843Q(1586021609);
            boolean zM18861f = c9663o.m18861f(context) | c9663o.m18861f(c3680x0);
            Object objM18834G = c9663o.m18834G();
            if (zM18861f || objM18834G == C9654l.f39858a) {
                objM18834G = new C3643g(context, c3680x0);
                c9663o.m18852Z(objM18834G);
            }
            interfaceC3684z0 = (C3643g) objM18834G;
            c9663o.m18871p(false);
        } else {
            c9663o.m18843Q(1586120933);
            c9663o.m18871p(false);
            interfaceC3684z0 = C3678w0.f19761c;
        }
        InterfaceC3684z0 interfaceC3684z1 = interfaceC3684z0;
        EnumC4118i0 enumC4118i1 = EnumC4118i0.Vertical;
        return AbstractC0287a.m741b(interfaceC4519l.mo11932d(enumC4118i0 == enumC4118i1 ? AbstractC3673u.f19742c : AbstractC3673u.f19741b).mo11932d(interfaceC3684z1.mo10871b()), interfaceC4157x0, enumC4118i0, interfaceC3684z1, z9, ((EnumC10649j) c9663o.m18866k(AbstractC3740e1.f20014l)) != EnumC10649j.Rtl || enumC4118i0 == enumC4118i1, c4129m, c4462i);
    }
}
