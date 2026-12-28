package p494v2;

/* JADX INFO: renamed from: v2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C10652m {

    /* JADX INFO: renamed from: a */
    public final long f42533a;

    /* JADX INFO: renamed from: a */
    public static final boolean m19983a(long j11, long j12) {
        return j11 == j12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10652m) {
            return this.f42533a == ((C10652m) obj).f42533a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42533a);
    }

    public final String toString() {
        long j11 = this.f42533a;
        if (m19983a(j11, 0L)) {
            return "Unspecified";
        }
        if (m19983a(j11, 4294967296L)) {
            return "Sp";
        }
        return m19983a(j11, 8589934592L) ? "Em" : "Invalid";
    }
}
