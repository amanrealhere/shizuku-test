package p312n1;

import p600z.AbstractC12943j;
import p600z.C12949p;

/* JADX INFO: renamed from: n1.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7446i {

    /* JADX INFO: renamed from: a */
    public static final C12949p f31170a;

    static {
        C7455r c7455r = C7442e.f31144c;
        int i11 = c7455r.f31140c;
        C7443f c7443f = new C7443f(c7455r, c7455r, 1);
        int i12 = c7455r.f31140c;
        C7450m c7450m = C7442e.f31161t;
        int i13 = (c7450m.f31140c << 6) | i12;
        C7445h c7445h = new C7445h(c7455r, c7450m, 0);
        int i14 = (i12 << 6) | c7450m.f31140c;
        C7445h c7445h2 = new C7445h(c7450m, c7455r, 0);
        C12949p c12949p = AbstractC12943j.f47865a;
        C12949p c12949p2 = new C12949p();
        c12949p2.m22456g(i11 | (i11 << 6), c7443f);
        c12949p2.m22456g(i13, c7445h);
        c12949p2.m22456g(i14, c7445h2);
        f31170a = c12949p2;
    }
}
