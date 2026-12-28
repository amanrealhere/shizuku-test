package p382q0;

import p004a3.AbstractC0073a;
import p299m1.C7064p;

/* JADX INFO: renamed from: q0.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8452v0 {

    /* JADX INFO: renamed from: a */
    public final long f35858a;

    /* JADX INFO: renamed from: b */
    public final long f35859b;

    /* JADX INFO: renamed from: c */
    public final long f35860c;

    /* JADX INFO: renamed from: d */
    public final long f35861d;

    public C8452v0(long j11, long j12, long j13, long j14) {
        this.f35858a = j11;
        this.f35859b = j12;
        this.f35860c = j13;
        this.f35861d = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8452v0)) {
            return false;
        }
        C8452v0 c8452v0 = (C8452v0) obj;
        return C7064p.m15307c(this.f35858a, c8452v0.f35858a) && C7064p.m15307c(this.f35859b, c8452v0.f35859b) && C7064p.m15307c(this.f35860c, c8452v0.f35860c) && C7064p.m15307c(this.f35861d, c8452v0.f35861d);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f35861d) + AbstractC0073a.m153e(AbstractC0073a.m153e(Long.hashCode(this.f35858a) * 31, this.f35859b, 31), this.f35860c, 31);
    }
}
