package p522w9;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p200hv.C5477f;
import p200hv.C5479h;
import p474u9.AbstractC10298w8;

/* JADX INFO: renamed from: w9.v1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11346v1 {
    /* JADX INFO: renamed from: a */
    public static double m20594a(double d11, double d12, double d13) {
        if (d12 <= d13) {
            if (d11 < d12) {
                return d12;
            }
            return d11 > d13 ? d13 : d11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d13 + " is less than minimum " + d12 + '.');
    }

    /* JADX INFO: renamed from: b */
    public static float m20595b(float f11, float f12, float f13) {
        if (f12 <= f13) {
            if (f11 < f12) {
                return f12;
            }
            return f11 > f13 ? f13 : f11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f13 + " is less than minimum " + f12 + '.');
    }

    /* JADX INFO: renamed from: c */
    public static int m20596c(int i11, int i12, int i13) {
        if (i12 <= i13) {
            if (i11 < i12) {
                return i12;
            }
            return i11 > i13 ? i13 : i11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i13 + " is less than minimum " + i12 + '.');
    }

    /* JADX INFO: renamed from: d */
    public static long m20597d(long j11, long j12, long j13) {
        if (j12 <= j13) {
            if (j11 < j12) {
                return j12;
            }
            return j11 > j13 ? j13 : j11;
        }
        StringBuilder sbM169u = AbstractC0073a.m169u(j13, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbM169u.append(j12);
        sbM169u.append('.');
        throw new IllegalArgumentException(sbM169u.toString());
    }

    /* JADX INFO: renamed from: e */
    public static int m20598e(C5479h c5479h) {
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        try {
            return AbstractC10298w8.m19557b(c5479h);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public static C5477f m20599f(C5479h c5479h, int i11) {
        AbstractC6405j.m14278f(c5479h, "<this>");
        boolean z9 = i11 > 0;
        Integer numValueOf = Integer.valueOf(i11);
        if (!z9) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i12 = c5479h.f25222a;
        int i13 = c5479h.f25223b;
        if (c5479h.f25224c <= 0) {
            i11 = -i11;
        }
        return new C5477f(i12, i13, i11);
    }

    /* JADX INFO: renamed from: g */
    public static C5479h m20600g(int i11, int i12) {
        if (i12 > Integer.MIN_VALUE) {
            return new C5479h(i11, i12 - 1, 1);
        }
        C5479h c5479h = C5479h.f25229d;
        return C5479h.f25229d;
    }
}
