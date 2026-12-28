package p475ub;

import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ub.n */
/* JADX INFO: loaded from: classes.dex */
public final class C10353n {

    /* JADX INFO: renamed from: a */
    public int f41516a;

    /* JADX INFO: renamed from: b */
    public final double f41517b;

    /* JADX INFO: renamed from: c */
    public final double f41518c;

    /* JADX INFO: renamed from: d */
    public final long f41519d;

    public C10353n(C10352m c10352m) {
        int i11 = c10352m.f41513a;
        double d11 = c10352m.f41514b;
        this.f41517b = d11;
        double d12 = c10352m.f41515c;
        this.f41518c = d12;
        AbstractC12580pf.m22107d(i11 > 0);
        AbstractC12580pf.m22107d(0.0d <= d11 && d11 < 1.0d);
        AbstractC12580pf.m22107d(d12 >= 1.0d);
        AbstractC12580pf.m22107d(60000 >= i11);
        this.f41516a = i11;
        this.f41519d = System.nanoTime();
    }
}
