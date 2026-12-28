package p402qq;

/* JADX INFO: renamed from: qq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8605a {

    /* JADX INFO: renamed from: a */
    public final int f36288a;

    /* JADX INFO: renamed from: b */
    public final long f36289b;

    public C8605a(int i11, long j11) {
        this.f36288a = i11;
        this.f36289b = j11;
        if (i11 < 0 || i11 >= 64) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (j11 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8605a)) {
            return false;
        }
        C8605a c8605a = (C8605a) obj;
        return this.f36288a == c8605a.f36288a && this.f36289b == c8605a.f36289b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f36289b) + (Integer.hashCode(this.f36288a) * 31);
    }

    public final String toString() {
        return "NodeId(level=" + this.f36288a + ", index=" + this.f36289b + ")";
    }
}
