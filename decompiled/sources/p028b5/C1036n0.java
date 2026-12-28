package p028b5;

import android.os.Bundle;
import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1036n0 {

    /* JADX INFO: renamed from: h */
    public static final String f4615h;

    /* JADX INFO: renamed from: i */
    public static final String f4616i;

    /* JADX INFO: renamed from: j */
    public static final String f4617j;

    /* JADX INFO: renamed from: k */
    public static final String f4618k;

    /* JADX INFO: renamed from: l */
    public static final String f4619l;

    /* JADX INFO: renamed from: m */
    public static final String f4620m;

    /* JADX INFO: renamed from: n */
    public static final String f4621n;

    /* JADX INFO: renamed from: a */
    public final int f4622a;

    /* JADX INFO: renamed from: b */
    public final C1010c0 f4623b;

    /* JADX INFO: renamed from: c */
    public final int f4624c;

    /* JADX INFO: renamed from: d */
    public final long f4625d;

    /* JADX INFO: renamed from: e */
    public final long f4626e;

    /* JADX INFO: renamed from: f */
    public final int f4627f;

    /* JADX INFO: renamed from: g */
    public final int f4628g;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4615h = Integer.toString(0, 36);
        f4616i = Integer.toString(1, 36);
        f4617j = Integer.toString(2, 36);
        f4618k = Integer.toString(3, 36);
        f4619l = Integer.toString(4, 36);
        f4620m = Integer.toString(5, 36);
        f4621n = Integer.toString(6, 36);
    }

    public C1036n0(int i11, C1010c0 c1010c0, int i12, long j11, long j12, int i13, int i14) {
        this.f4622a = i11;
        this.f4623b = c1010c0;
        this.f4624c = i12;
        this.f4625d = j11;
        this.f4626e = j12;
        this.f4627f = i13;
        this.f4628g = i14;
    }

    /* JADX INFO: renamed from: a */
    public static C1036n0 m2586a(Bundle bundle) {
        int i11 = bundle.getInt(f4615h, 0);
        Bundle bundle2 = bundle.getBundle(f4616i);
        return new C1036n0(i11, bundle2 == null ? null : C1010c0.m2577a(bundle2), bundle.getInt(f4617j, 0), bundle.getLong(f4618k, 0L), bundle.getLong(f4619l, 0L), bundle.getInt(f4620m, -1), bundle.getInt(f4621n, -1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1036n0.class != obj.getClass()) {
            return false;
        }
        C1036n0 c1036n0 = (C1036n0) obj;
        return this.f4622a == c1036n0.f4622a && this.f4624c == c1036n0.f4624c && this.f4625d == c1036n0.f4625d && this.f4626e == c1036n0.f4626e && this.f4627f == c1036n0.f4627f && this.f4628g == c1036n0.f4628g && Objects.equals(this.f4623b, c1036n0.f4623b);
    }

    public final int hashCode() {
        return Objects.hash(null, Integer.valueOf(this.f4622a), this.f4623b, null, Integer.valueOf(this.f4624c), Long.valueOf(this.f4625d), Long.valueOf(this.f4626e), Integer.valueOf(this.f4627f), Integer.valueOf(this.f4628g));
    }
}
