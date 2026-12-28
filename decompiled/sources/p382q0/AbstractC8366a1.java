package p382q0;

import p040c0.C1302s0;
import p079d0.InterfaceC3656l0;
import p299m1.C7064p;
import p363p0.AbstractC8089o;
import p363p0.C8079e;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9687w;
import p450t0.InterfaceC9679t0;
import p494v2.C10644e;

/* JADX INFO: renamed from: q0.a1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8366a1 {

    /* JADX INFO: renamed from: a */
    public static final C9620a2 f35421a = new C9620a2(C8384e0.f35527M);

    /* JADX INFO: renamed from: b */
    public static final C9687w f35422b = new C9687w(C8384e0.f35526L);

    /* JADX INFO: renamed from: c */
    public static final C8371b1 f35423c;

    /* JADX INFO: renamed from: d */
    public static final C8371b1 f35424d;

    static {
        long j11 = C7064p.f30210g;
        f35423c = new C8371b1(true, Float.NaN, j11);
        f35424d = new C8371b1(false, Float.NaN, j11);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC3656l0 m17486a(float f11, C9663o c9663o, int i11, int i12) {
        InterfaceC3656l0 c8371b1;
        boolean z9 = true;
        boolean z11 = (i12 & 1) != 0;
        if ((i12 & 2) != 0) {
            f11 = Float.NaN;
        }
        long j11 = C7064p.f30210g;
        c9663o.m18843Q(-1280632857);
        if (((Boolean) c9663o.m18866k(f35421a)).booleanValue()) {
            C1302s0 c1302s0 = AbstractC8089o.f34201a;
            InterfaceC9679t0 interfaceC9679t0M18751I = C9629d.m18751I(new C7064p(j11), c9663o);
            boolean z12 = (((i11 & 14) ^ 6) > 4 && c9663o.m18862g(z11)) || (i11 & 6) == 4;
            if ((((i11 & 112) ^ 48) <= 32 || !c9663o.m18857c(f11)) && (i11 & 48) != 32) {
                z9 = false;
            }
            boolean z13 = z12 | z9;
            Object objM18834G = c9663o.m18834G();
            if (z13 || objM18834G == C9654l.f39858a) {
                objM18834G = new C8079e(z11, f11, interfaceC9679t0M18751I);
                c9663o.m18852Z(objM18834G);
            }
            c8371b1 = (C8079e) objM18834G;
        } else if (C10644e.m19969a(f11, Float.NaN) && C7064p.m15307c(j11, j11)) {
            c8371b1 = z11 ? f35423c : f35424d;
        } else {
            c8371b1 = new C8371b1(z11, f11, j11);
        }
        c9663o.m18871p(false);
        return c8371b1;
    }
}
