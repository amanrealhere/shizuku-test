package p382q0;

import p004a3.AbstractC0073a;
import p299m1.C7064p;

/* JADX INFO: renamed from: q0.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8365a0 {

    /* JADX INFO: renamed from: a */
    public final long f35417a;

    /* JADX INFO: renamed from: b */
    public final long f35418b;

    /* JADX INFO: renamed from: c */
    public final long f35419c;

    /* JADX INFO: renamed from: d */
    public final long f35420d;

    public C8365a0(long j11, long j12, long j13, long j14) {
        this.f35417a = j11;
        this.f35418b = j12;
        this.f35419c = j13;
        this.f35420d = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8365a0)) {
            return false;
        }
        C8365a0 c8365a0 = (C8365a0) obj;
        return C7064p.m15307c(this.f35417a, c8365a0.f35417a) && C7064p.m15307c(this.f35418b, c8365a0.f35418b) && C7064p.m15307c(this.f35419c, c8365a0.f35419c) && C7064p.m15307c(this.f35420d, c8365a0.f35420d);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f35420d) + AbstractC0073a.m153e(AbstractC0073a.m153e(Long.hashCode(this.f35417a) * 31, this.f35418b, 31), this.f35419c, 31);
    }
}
