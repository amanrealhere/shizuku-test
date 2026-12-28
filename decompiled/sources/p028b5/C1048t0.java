package p028b5;

import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1048t0 {

    /* JADX INFO: renamed from: g */
    public static final String f4679g;

    /* JADX INFO: renamed from: h */
    public static final String f4680h;

    /* JADX INFO: renamed from: i */
    public static final String f4681i;

    /* JADX INFO: renamed from: j */
    public static final String f4682j;

    /* JADX INFO: renamed from: k */
    public static final String f4683k;

    /* JADX INFO: renamed from: a */
    public Object f4684a;

    /* JADX INFO: renamed from: b */
    public int f4685b;

    /* JADX INFO: renamed from: c */
    public long f4686c;

    /* JADX INFO: renamed from: d */
    public long f4687d;

    /* JADX INFO: renamed from: e */
    public boolean f4688e;

    /* JADX INFO: renamed from: f */
    public C1006b f4689f = C1006b.f4190f;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4679g = Integer.toString(0, 36);
        f4680h = Integer.toString(1, 36);
        f4681i = Integer.toString(2, 36);
        f4682j = Integer.toString(3, 36);
        f4683k = Integer.toString(4, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1048t0.class.equals(obj.getClass())) {
            return false;
        }
        C1048t0 c1048t0 = (C1048t0) obj;
        Object obj2 = this.f4684a;
        Object obj3 = c1048t0.f4684a;
        int i11 = AbstractC3933g.f20530a;
        return Objects.equals(obj2, obj3) && this.f4685b == c1048t0.f4685b && this.f4686c == c1048t0.f4686c && this.f4687d == c1048t0.f4687d && this.f4688e == c1048t0.f4688e && Objects.equals(this.f4689f, c1048t0.f4689f);
    }

    public final int hashCode() {
        Object obj = this.f4684a;
        int iHashCode = (((217 + (obj == null ? 0 : obj.hashCode())) * 961) + this.f4685b) * 31;
        long j11 = this.f4686c;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f4687d;
        return this.f4689f.hashCode() + ((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f4688e ? 1 : 0)) * 31);
    }
}
