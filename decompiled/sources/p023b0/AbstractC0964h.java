package p023b0;

import p040c0.AbstractC1279h;
import p040c0.AbstractC1306u0;
import p040c0.C1304t0;
import p040c0.InterfaceC1266a0;
import p299m1.C7064p;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.InterfaceC9698z1;

/* JADX INFO: renamed from: b0.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0964h {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC9698z1 m2504a(long j11, InterfaceC1266a0 interfaceC1266a0, C9663o c9663o) {
        boolean zM18861f = c9663o.m18861f(C7064p.m15310f(j11));
        Object objM18834G = c9663o.m18834G();
        if (zM18861f || objM18834G == C9654l.f39858a) {
            C0960d c0960d = new C0960d(0, C7064p.m15310f(j11));
            C1304t0 c1304t0 = AbstractC1306u0.f5397a;
            C1304t0 c1304t1 = new C1304t0(C0959c.f4033b, c0960d);
            c9663o.m18852Z(c1304t1);
            objM18834G = c1304t1;
        }
        return AbstractC1279h.m3013a(new C7064p(j11), (C1304t0) objM18834G, interfaceC1266a0, "ColorAnimation", c9663o, 384);
    }
}
