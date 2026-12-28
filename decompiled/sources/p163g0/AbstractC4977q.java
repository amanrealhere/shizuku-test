package p163g0;

import p135f1.C4508a;
import p135f1.C4509b;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: g0.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4977q {

    /* JADX INFO: renamed from: a */
    public static final C4981s f23535a;

    static {
        C4949d c4949d = AbstractC4961i.f23486a;
        f23535a = new C4981s(C4508a.f22148X);
    }

    /* JADX INFO: renamed from: a */
    public static final C4981s m12408a(C4509b c4509b, C9663o c9663o, int i11) {
        C4943b c4943b = AbstractC4961i.f23488c;
        if (c4943b.equals(c4943b) && c4509b.equals(C4508a.f22148X)) {
            c9663o.m18843Q(345962472);
            c9663o.m18871p(false);
            return f23535a;
        }
        c9663o.m18843Q(346016319);
        boolean zM18861f = ((((i11 & 112) ^ 48) > 32 && c9663o.m18861f(c4509b)) || (i11 & 48) == 32) | c9663o.m18861f(c4943b);
        Object objM18834G = c9663o.m18834G();
        if (zM18861f || objM18834G == C9654l.f39858a) {
            objM18834G = new C4981s(c4509b);
            c9663o.m18852Z(objM18834G);
        }
        C4981s c4981s = (C4981s) objM18834G;
        c9663o.m18871p(false);
        return c4981s;
    }
}
