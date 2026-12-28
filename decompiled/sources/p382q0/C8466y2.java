package p382q0;

import p004a3.AbstractC0073a;
import p299m1.C7064p;

/* JADX INFO: renamed from: q0.y2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8466y2 {

    /* JADX INFO: renamed from: a */
    public final long f35917a;

    /* JADX INFO: renamed from: b */
    public final long f35918b;

    /* JADX INFO: renamed from: c */
    public final long f35919c;

    /* JADX INFO: renamed from: d */
    public final long f35920d;

    /* JADX INFO: renamed from: e */
    public final long f35921e;

    public C8466y2(long j11, long j12, long j13, long j14, long j15) {
        this.f35917a = j11;
        this.f35918b = j12;
        this.f35919c = j13;
        this.f35920d = j14;
        this.f35921e = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8466y2)) {
            return false;
        }
        C8466y2 c8466y2 = (C8466y2) obj;
        return C7064p.m15307c(this.f35917a, c8466y2.f35917a) && C7064p.m15307c(this.f35918b, c8466y2.f35918b) && C7064p.m15307c(this.f35919c, c8466y2.f35919c) && C7064p.m15307c(this.f35920d, c8466y2.f35920d) && C7064p.m15307c(this.f35921e, c8466y2.f35921e);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f35921e) + AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(Long.hashCode(this.f35917a) * 31, this.f35918b, 31), this.f35919c, 31), this.f35920d, 31);
    }
}
