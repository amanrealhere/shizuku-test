package p382q0;

import p004a3.AbstractC0073a;
import p299m1.C7064p;

/* JADX INFO: renamed from: q0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C8431q {

    /* JADX INFO: renamed from: a */
    public final long f35771a;

    /* JADX INFO: renamed from: b */
    public final long f35772b;

    /* JADX INFO: renamed from: c */
    public final long f35773c;

    /* JADX INFO: renamed from: d */
    public final long f35774d;

    public C8431q(long j11, long j12, long j13, long j14) {
        this.f35771a = j11;
        this.f35772b = j12;
        this.f35773c = j13;
        this.f35774d = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8431q)) {
            return false;
        }
        C8431q c8431q = (C8431q) obj;
        return C7064p.m15307c(this.f35771a, c8431q.f35771a) && C7064p.m15307c(this.f35772b, c8431q.f35772b) && C7064p.m15307c(this.f35773c, c8431q.f35773c) && C7064p.m15307c(this.f35774d, c8431q.f35774d);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f35774d) + AbstractC0073a.m153e(AbstractC0073a.m153e(Long.hashCode(this.f35771a) * 31, this.f35772b, 31), this.f35773c, 31);
    }
}
