package p028b5;

/* JADX INFO: renamed from: b5.r */
/* JADX INFO: loaded from: classes.dex */
public class C1043r {

    /* JADX INFO: renamed from: h */
    public static final C1043r f4651h = new C1043r(new C1041q());

    /* JADX INFO: renamed from: i */
    public static final String f4652i = Integer.toString(0, 36);

    /* JADX INFO: renamed from: j */
    public static final String f4653j = Integer.toString(1, 36);

    /* JADX INFO: renamed from: k */
    public static final String f4654k = Integer.toString(2, 36);

    /* JADX INFO: renamed from: l */
    public static final String f4655l = Integer.toString(3, 36);

    /* JADX INFO: renamed from: m */
    public static final String f4656m = Integer.toString(4, 36);

    /* JADX INFO: renamed from: n */
    public static final String f4657n = Integer.toString(5, 36);

    /* JADX INFO: renamed from: o */
    public static final String f4658o = Integer.toString(6, 36);

    /* JADX INFO: renamed from: a */
    public final long f4659a;

    /* JADX INFO: renamed from: b */
    public final long f4660b;

    /* JADX INFO: renamed from: c */
    public final long f4661c;

    /* JADX INFO: renamed from: d */
    public final long f4662d;

    /* JADX INFO: renamed from: e */
    public final boolean f4663e;

    /* JADX INFO: renamed from: f */
    public final boolean f4664f;

    /* JADX INFO: renamed from: g */
    public final boolean f4665g;

    public C1043r(C1041q c1041q) {
        long j11 = c1041q.f4640a;
        this.f4659a = (j11 == -9223372036854775807L || j11 == Long.MIN_VALUE) ? j11 : j11 / 1000;
        long j12 = c1041q.f4641b;
        this.f4661c = (j12 == -9223372036854775807L || j12 == Long.MIN_VALUE) ? j12 : j12 / 1000;
        this.f4660b = j11;
        this.f4662d = j12;
        this.f4663e = c1041q.f4642c;
        this.f4664f = c1041q.f4643d;
        this.f4665g = c1041q.f4644e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1043r)) {
            return false;
        }
        C1043r c1043r = (C1043r) obj;
        return this.f4660b == c1043r.f4660b && this.f4662d == c1043r.f4662d && this.f4663e == c1043r.f4663e && this.f4664f == c1043r.f4664f && this.f4665g == c1043r.f4665g;
    }

    public final int hashCode() {
        long j11 = this.f4660b;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        long j12 = this.f4662d;
        return ((((((i11 + ((int) ((j12 >>> 32) ^ j12))) * 31) + (this.f4663e ? 1 : 0)) * 31) + (this.f4664f ? 1 : 0)) * 31) + (this.f4665g ? 1 : 0);
    }
}
