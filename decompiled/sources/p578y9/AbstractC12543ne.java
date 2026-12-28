package p578y9;

import kotlin.jvm.internal.AbstractC6405j;
import p104dv.AbstractC4040a;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p597yx.AbstractC12897b;
import p597yx.C12896a;
import p597yx.EnumC12898c;

/* JADX INFO: renamed from: y9.ne */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12543ne {
    /* JADX INFO: renamed from: a */
    public static final long m22066a(String str) {
        EnumC12898c enumC12898c;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i11 = C12896a.f47662d;
        char cCharAt2 = str.charAt(0);
        int i12 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z9 = i12 > 0 && AbstractC12165o.m21662Q(str, '-');
        if (length <= i12) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i12) != 'P') {
            throw new IllegalArgumentException();
        }
        int i13 = i12 + 1;
        if (i13 == length) {
            throw new IllegalArgumentException();
        }
        EnumC12898c enumC12898c2 = null;
        long jM22381e = 0;
        boolean z11 = false;
        while (i13 < length) {
            if (str.charAt(i13) != 'T') {
                int i14 = i13;
                while (i14 < str.length() && (('0' <= (cCharAt = str.charAt(i14)) && cCharAt < ':') || AbstractC12165o.m21673t("+-.", cCharAt))) {
                    i14++;
                }
                String strSubstring = str.substring(i13, i14);
                AbstractC6405j.m14277e(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = strSubstring.length() + i13;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(strSubstring));
                }
                char cCharAt3 = str.charAt(length2);
                int i15 = length2 + 1;
                if (z11) {
                    if (cCharAt3 == 'H') {
                        enumC12898c = EnumC12898c.HOURS;
                    } else if (cCharAt3 == 'M') {
                        enumC12898c = EnumC12898c.MINUTES;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        enumC12898c = EnumC12898c.SECONDS;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    enumC12898c = EnumC12898c.DAYS;
                }
                if (enumC12898c2 != null && enumC12898c2.compareTo(enumC12898c) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int iM21679z = AbstractC12165o.m21679z(strSubstring, '.', 0, 6);
                if (enumC12898c != EnumC12898c.SECONDS || iM21679z <= 0) {
                    jM22381e = C12896a.m22381e(jM22381e, m22071f(m22070e(strSubstring), enumC12898c));
                } else {
                    String strSubstring2 = strSubstring.substring(0, iM21679z);
                    AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                    long jM22381e2 = C12896a.m22381e(jM22381e, m22071f(m22070e(strSubstring2), enumC12898c));
                    String strSubstring3 = strSubstring.substring(iM21679z);
                    AbstractC6405j.m14277e(strSubstring3, "substring(...)");
                    double d11 = Double.parseDouble(strSubstring3);
                    double dM22084a = AbstractC12561oe.m22084a(d11, enumC12898c, EnumC12898c.NANOSECONDS);
                    if (Double.isNaN(dM22084a)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long jM11466c = AbstractC4040a.m11466c(dM22084a);
                    jM22381e = C12896a.m22381e(jM22381e2, (-4611686018426999999L > jM11466c || jM11466c >= 4611686018427000000L) ? m22068c(AbstractC4040a.m11466c(AbstractC12561oe.m22084a(d11, enumC12898c, EnumC12898c.MILLISECONDS))) : m22069d(jM11466c));
                }
                enumC12898c2 = enumC12898c;
                i13 = i15;
            } else {
                if (z11 || (i13 = i13 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z11 = true;
            }
        }
        if (!z9) {
            return jM22381e;
        }
        long j11 = ((-(jM22381e >> 1)) << 1) + ((long) (((int) jM22381e) & 1));
        int i16 = AbstractC12897b.f47664a;
        return j11;
    }

    /* JADX INFO: renamed from: b */
    public static final long m22067b(long j11) {
        long j12 = (j11 << 1) + 1;
        int i11 = C12896a.f47662d;
        int i12 = AbstractC12897b.f47664a;
        return j12;
    }

    /* JADX INFO: renamed from: c */
    public static final long m22068c(long j11) {
        return (-4611686018426L > j11 || j11 >= 4611686018427L) ? m22067b(AbstractC11346v1.m20597d(j11, -4611686018427387903L, 4611686018427387903L)) : m22069d(j11 * ((long) 1000000));
    }

    /* JADX INFO: renamed from: d */
    public static final long m22069d(long j11) {
        long j12 = j11 << 1;
        int i11 = C12896a.f47662d;
        int i12 = AbstractC12897b.f47664a;
        return j12;
    }

    /* JADX INFO: renamed from: e */
    public static final long m22070e(String str) {
        char cCharAt;
        int length = str.length();
        int i11 = (length <= 0 || !AbstractC12165o.m21673t("+-", str.charAt(0))) ? 0 : 1;
        if (length - i11 > 16) {
            int i12 = i11;
            while (true) {
                if (i11 >= length) {
                    if (length - i12 <= 16) {
                        break;
                    }
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                char cCharAt2 = str.charAt(i11);
                if (cCharAt2 == '0') {
                    if (i12 == i11) {
                        i12++;
                    }
                } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                    break;
                }
                i11++;
            }
        }
        return (!AbstractC12172v.m21694o(str, "+", false) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(AbstractC12165o.m21674u(1, str));
    }

    /* JADX INFO: renamed from: f */
    public static final long m22071f(long j11, EnumC12898c unit) {
        AbstractC6405j.m14278f(unit, "unit");
        EnumC12898c enumC12898c = EnumC12898c.NANOSECONDS;
        long jM22085b = AbstractC12561oe.m22085b(4611686018426999999L, enumC12898c, unit);
        if ((-jM22085b) <= j11 && j11 <= jM22085b) {
            return m22069d(AbstractC12561oe.m22085b(j11, unit, enumC12898c));
        }
        EnumC12898c targetUnit = EnumC12898c.MILLISECONDS;
        AbstractC6405j.m14278f(targetUnit, "targetUnit");
        return m22067b(AbstractC11346v1.m20597d(targetUnit.m22383a().convert(j11, unit.m22383a()), -4611686018427387903L, 4611686018427387903L));
    }
}
