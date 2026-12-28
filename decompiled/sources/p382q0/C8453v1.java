package p382q0;

import p004a3.AbstractC0073a;
import p299m1.C7064p;

/* JADX INFO: renamed from: q0.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8453v1 {

    /* JADX INFO: renamed from: a */
    public final long f35862a;

    /* JADX INFO: renamed from: b */
    public final long f35863b;

    /* JADX INFO: renamed from: c */
    public final long f35864c;

    /* JADX INFO: renamed from: d */
    public final long f35865d;

    /* JADX INFO: renamed from: e */
    public final long f35866e;

    /* JADX INFO: renamed from: f */
    public final long f35867f;

    /* JADX INFO: renamed from: g */
    public final long f35868g;

    /* JADX INFO: renamed from: h */
    public final long f35869h;

    /* JADX INFO: renamed from: i */
    public final long f35870i;

    /* JADX INFO: renamed from: j */
    public final long f35871j;

    public C8453v1(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21) {
        this.f35862a = j11;
        this.f35863b = j12;
        this.f35864c = j13;
        this.f35865d = j14;
        this.f35866e = j15;
        this.f35867f = j16;
        this.f35868g = j17;
        this.f35869h = j18;
        this.f35870i = j19;
        this.f35871j = j21;
    }

    /* JADX INFO: renamed from: a */
    public final long m17526a(boolean z9, boolean z11) {
        if (z9) {
            return z11 ? this.f35863b : this.f35865d;
        }
        return z11 ? this.f35868g : this.f35870i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8453v1)) {
            return false;
        }
        C8453v1 c8453v1 = (C8453v1) obj;
        return C7064p.m15307c(this.f35862a, c8453v1.f35862a) && C7064p.m15307c(this.f35863b, c8453v1.f35863b) && C7064p.m15307c(this.f35864c, c8453v1.f35864c) && C7064p.m15307c(this.f35865d, c8453v1.f35865d) && C7064p.m15307c(this.f35866e, c8453v1.f35866e) && C7064p.m15307c(this.f35867f, c8453v1.f35867f) && C7064p.m15307c(this.f35868g, c8453v1.f35868g) && C7064p.m15307c(this.f35869h, c8453v1.f35869h) && C7064p.m15307c(this.f35870i, c8453v1.f35870i) && C7064p.m15307c(this.f35871j, c8453v1.f35871j);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f35871j) + AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(Long.hashCode(this.f35862a) * 31, this.f35863b, 31), this.f35864c, 31), this.f35865d, 31), this.f35866e, 31), this.f35867f, 31), this.f35868g, 31), this.f35869h, 31), this.f35870i, 31);
    }
}
