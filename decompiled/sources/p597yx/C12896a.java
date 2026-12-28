package p597yx;

import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12543ne;

/* JADX INFO: renamed from: yx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12896a implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final long f47660b;

    /* JADX INFO: renamed from: c */
    public static final long f47661c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f47662d = 0;

    /* JADX INFO: renamed from: a */
    public final long f47663a;

    static {
        int i11 = AbstractC12897b.f47664a;
        f47660b = AbstractC12543ne.m22067b(4611686018427387903L);
        f47661c = AbstractC12543ne.m22067b(-4611686018427387903L);
    }

    /* JADX INFO: renamed from: a */
    public static final long m22377a(long j11, long j12) {
        long j13 = 1000000;
        long j14 = j12 / j13;
        long j15 = j11 + j14;
        if (-4611686018426L > j15 || j15 >= 4611686018427L) {
            return AbstractC12543ne.m22067b(AbstractC11346v1.m20597d(j15, -4611686018427387903L, 4611686018427387903L));
        }
        return AbstractC12543ne.m22069d((j15 * j13) + (j12 - (j14 * j13)));
    }

    /* JADX INFO: renamed from: b */
    public static final void m22378b(StringBuilder sb2, int i11, int i12, int i13, String str, boolean z9) {
        sb2.append(i11);
        if (i12 != 0) {
            sb2.append('.');
            String strM21653H = AbstractC12165o.m21653H(String.valueOf(i12), i13, '0');
            int i14 = -1;
            int length = strM21653H.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i15 = length - 1;
                    if (strM21653H.charAt(length) != '0') {
                        i14 = length;
                        break;
                    } else if (i15 < 0) {
                        break;
                    } else {
                        length = i15;
                    }
                }
            }
            int i16 = i14 + 1;
            if (z9 || i16 >= 3) {
                sb2.append((CharSequence) strM21653H, 0, ((i14 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) strM21653H, 0, i16);
            }
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static final int m22379c(long j11) {
        if (m22380d(j11)) {
            return 0;
        }
        return (int) ((((int) j11) & 1) == 1 ? ((j11 >> 1) % ((long) 1000)) * ((long) 1000000) : (j11 >> 1) % ((long) 1000000000));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m22380d(long j11) {
        return j11 == f47660b || j11 == f47661c;
    }

    /* JADX INFO: renamed from: e */
    public static final long m22381e(long j11, long j12) {
        if (m22380d(j11)) {
            if (!m22380d(j12) || (j12 ^ j11) >= 0) {
                return j11;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m22380d(j12)) {
            return j12;
        }
        int i11 = ((int) j11) & 1;
        if (i11 != (((int) j12) & 1)) {
            return i11 == 1 ? m22377a(j11 >> 1, j12 >> 1) : m22377a(j12 >> 1, j11 >> 1);
        }
        long j13 = (j11 >> 1) + (j12 >> 1);
        if (i11 == 0) {
            return (-4611686018426999999L > j13 || j13 >= 4611686018427000000L) ? AbstractC12543ne.m22067b(j13 / ((long) 1000000)) : AbstractC12543ne.m22069d(j13);
        }
        return AbstractC12543ne.m22068c(j13);
    }

    /* JADX INFO: renamed from: f */
    public static final long m22382f(long j11, EnumC12898c unit) {
        AbstractC6405j.m14278f(unit, "unit");
        if (j11 == f47660b) {
            return Long.MAX_VALUE;
        }
        if (j11 == f47661c) {
            return Long.MIN_VALUE;
        }
        long j12 = j11 >> 1;
        EnumC12898c sourceUnit = (((int) j11) & 1) == 0 ? EnumC12898c.NANOSECONDS : EnumC12898c.MILLISECONDS;
        AbstractC6405j.m14278f(sourceUnit, "sourceUnit");
        return unit.m22383a().convert(j12, sourceUnit.m22383a());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j11 = ((C12896a) obj).f47663a;
        long j12 = this.f47663a;
        long j13 = j12 ^ j11;
        if (j13 >= 0 && (((int) j13) & 1) != 0) {
            int i11 = (((int) j12) & 1) - (((int) j11) & 1);
            return j12 < 0 ? -i11 : i11;
        }
        if (j12 < j11) {
            return -1;
        }
        return j12 == j11 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12896a) {
            return this.f47663a == ((C12896a) obj).f47663a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f47663a);
    }

    public final String toString() {
        long j11 = this.f47663a;
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == f47660b) {
            return "Infinity";
        }
        if (j11 == f47661c) {
            return "-Infinity";
        }
        int i11 = 0;
        boolean z9 = j11 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z9) {
            sb2.append('-');
        }
        if (j11 < 0) {
            j11 = ((long) (((int) j11) & 1)) + ((-(j11 >> 1)) << 1);
            int i12 = AbstractC12897b.f47664a;
        }
        long jM22382f = m22382f(j11, EnumC12898c.DAYS);
        int iM22382f = m22380d(j11) ? 0 : (int) (m22382f(j11, EnumC12898c.HOURS) % ((long) 24));
        int iM22382f2 = m22380d(j11) ? 0 : (int) (m22382f(j11, EnumC12898c.MINUTES) % ((long) 60));
        int iM22382f3 = m22380d(j11) ? 0 : (int) (m22382f(j11, EnumC12898c.SECONDS) % ((long) 60));
        int iM22379c = m22379c(j11);
        boolean z11 = jM22382f != 0;
        boolean z12 = iM22382f != 0;
        boolean z13 = iM22382f2 != 0;
        boolean z14 = (iM22382f3 == 0 && iM22379c == 0) ? false : true;
        if (z11) {
            sb2.append(jM22382f);
            sb2.append('d');
            i11 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i13 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM22382f);
            sb2.append('h');
            i11 = i13;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i14 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM22382f2);
            sb2.append('m');
            i11 = i14;
        }
        if (z14) {
            int i15 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            if (iM22382f3 != 0 || z11 || z12 || z13) {
                m22378b(sb2, iM22382f3, iM22379c, 9, "s", false);
            } else if (iM22379c >= 1000000) {
                m22378b(sb2, iM22379c / 1000000, iM22379c % 1000000, 6, "ms", false);
            } else if (iM22379c >= 1000) {
                m22378b(sb2, iM22379c / 1000, iM22379c % 1000, 3, "us", false);
            } else {
                sb2.append(iM22379c);
                sb2.append("ns");
            }
            i11 = i15;
        }
        if (z9 && i11 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }
}
