package p517w1;

/* JADX INFO: renamed from: w1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C10908m {

    /* JADX INFO: renamed from: a */
    public final long f43469a;

    /* JADX INFO: renamed from: a */
    public static final boolean m20297a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static String m20298b(long j11) {
        return "PointerId(value=" + j11 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10908m) {
            return this.f43469a == ((C10908m) obj).f43469a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43469a);
    }

    public final String toString() {
        return m20298b(this.f43469a);
    }
}
