package p430rr;

import java.util.Random;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9126w0 {

    /* JADX INFO: renamed from: a */
    public Random f37888a;

    /* JADX INFO: renamed from: b */
    public long f37889b;

    /* JADX INFO: renamed from: c */
    public double f37890c;

    /* JADX INFO: renamed from: d */
    public double f37891d;

    /* JADX INFO: renamed from: e */
    public long f37892e;

    /* JADX INFO: renamed from: a */
    public final long m18438a() {
        long j11 = this.f37892e;
        double d11 = j11;
        this.f37892e = Math.min((long) (this.f37890c * d11), this.f37889b);
        double d12 = this.f37891d;
        double d13 = (-d12) * d11;
        double d14 = d12 * d11;
        AbstractC12580pf.m22107d(d14 >= d13);
        return j11 + ((long) ((this.f37888a.nextDouble() * (d14 - d13)) + d13));
    }
}
