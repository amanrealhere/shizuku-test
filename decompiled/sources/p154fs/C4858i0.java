package p154fs;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: fs.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4858i0 {

    /* JADX INFO: renamed from: a */
    public Long f23239a;

    /* JADX INFO: renamed from: b */
    public Long f23240b;

    /* JADX INFO: renamed from: c */
    public Long f23241c;

    public C4858i0() {
        this.f23239a = 0L;
        this.f23240b = 0L;
        this.f23241c = 0L;
        this.f23239a = null;
        this.f23240b = null;
        this.f23241c = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m12334a(Long l11) {
        if (l11 != null && l11.longValue() <= 0) {
            throw new IllegalArgumentException("Only positive timeout values are allowed, for infinite timeout use HttpTimeout.INFINITE_TIMEOUT_MS");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4858i0.class != obj.getClass()) {
            return false;
        }
        C4858i0 c4858i0 = (C4858i0) obj;
        return AbstractC6405j.m14274b(this.f23239a, c4858i0.f23239a) && AbstractC6405j.m14274b(this.f23240b, c4858i0.f23240b) && AbstractC6405j.m14274b(this.f23241c, c4858i0.f23241c);
    }

    public final int hashCode() {
        Long l11 = this.f23239a;
        int iHashCode = (l11 != null ? l11.hashCode() : 0) * 31;
        Long l12 = this.f23240b;
        int iHashCode2 = (iHashCode + (l12 != null ? l12.hashCode() : 0)) * 31;
        Long l13 = this.f23241c;
        return iHashCode2 + (l13 != null ? l13.hashCode() : 0);
    }
}
