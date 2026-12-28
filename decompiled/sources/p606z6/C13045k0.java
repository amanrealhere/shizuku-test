package p606z6;

/* JADX INFO: renamed from: z6.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13045k0 {

    /* JADX INFO: renamed from: a */
    public final long f48190a;

    /* JADX INFO: renamed from: b */
    public final long f48191b;

    public C13045k0(long j11, long j12) {
        this.f48190a = j11;
        this.f48191b = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C13045k0.class.equals(obj.getClass())) {
            C13045k0 c13045k0 = (C13045k0) obj;
            if (c13045k0.f48190a == this.f48190a && c13045k0.f48191b == this.f48191b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48191b) + (Long.hashCode(this.f48190a) * 31);
    }

    public final String toString() {
        return "PeriodicityInfo{repeatIntervalMillis=" + this.f48190a + ", flexIntervalMillis=" + this.f48191b + '}';
    }
}
