package p566xx;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: xx.v */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12172v extends AbstractC12171u {
    /* JADX INFO: renamed from: g */
    public static boolean m21686g(String str, String suffix, boolean z9) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(suffix, "suffix");
        return !z9 ? str.endsWith(suffix) : m21689j(str.length() - suffix.length(), 0, suffix.length(), str, suffix, true);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21687h(String str, String str2, boolean z9) {
        if (str == null) {
            return str2 == null;
        }
        return !z9 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: i */
    public static final void m21688i(String str) {
        throw new NumberFormatException(AbstractC0073a.m155g('\'', "Invalid number format: '", str));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m21689j(int i11, int i12, int i13, String str, String other, boolean z9) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(other, "other");
        return !z9 ? str.regionMatches(i11, other, i12, i13) : str.regionMatches(z9, i11, other, i12, i13);
    }

    /* JADX INFO: renamed from: k */
    public static String m21690k(int i11, String str) {
        if (i11 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i11 + '.').toString());
        }
        if (i11 == 0) {
            return "";
        }
        int i12 = 1;
        if (i11 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                cArr[i13] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i11);
        if (1 <= i11) {
            while (true) {
                sb2.append((CharSequence) str);
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
        }
        String string = sb2.toString();
        AbstractC6405j.m14275c(string);
        return string;
    }

    /* JADX INFO: renamed from: l */
    public static String m21691l(String str, String oldValue, String newValue, boolean z9) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(oldValue, "oldValue");
        AbstractC6405j.m14278f(newValue, "newValue");
        int i11 = 0;
        int iM21677x = AbstractC12165o.m21677x(str, oldValue, 0, z9);
        if (iM21677x < 0) {
            return str;
        }
        int length = oldValue.length();
        int i12 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i11, iM21677x);
            sb2.append(newValue);
            i11 = iM21677x + length;
            if (iM21677x >= str.length()) {
                break;
            }
            iM21677x = AbstractC12165o.m21677x(str, oldValue, iM21677x + i12, z9);
        } while (iM21677x > 0);
        sb2.append((CharSequence) str, i11, str.length());
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: m */
    public static String m21692m(String str, char c11, char c12) {
        AbstractC6405j.m14278f(str, "<this>");
        String strReplace = str.replace(c11, c12);
        AbstractC6405j.m14277e(strReplace, "replace(...)");
        return strReplace;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m21693n(int i11, String str, String str2, boolean z9) {
        AbstractC6405j.m14278f(str, "<this>");
        return !z9 ? str.startsWith(str2, i11) : m21689j(i11, 0, str2.length(), str, str2, z9);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m21694o(String str, String prefix, boolean z9) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(prefix, "prefix");
        return !z9 ? str.startsWith(prefix) : m21689j(0, 0, prefix.length(), str, prefix, z9);
    }

    /* JADX INFO: renamed from: p */
    public static Integer m21695p(String str) {
        boolean z9;
        int i11;
        int i12;
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC12524md.m22040a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char cCharAt = str.charAt(0);
        int i14 = -2147483647;
        if (AbstractC6405j.m14279g(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z9 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i14 = Integer.MIN_VALUE;
                z9 = true;
            }
        } else {
            z9 = false;
            i11 = 0;
        }
        int i15 = -59652323;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i13 < i15 && (i15 != -59652323 || i13 < (i15 = i14 / 10))) || (i12 = i13 * 10) < i14 + iDigit) {
                return null;
            }
            i13 = i12 - iDigit;
            i11++;
        }
        return z9 ? Integer.valueOf(i13) : Integer.valueOf(-i13);
    }

    /* JADX INFO: renamed from: q */
    public static Long m21696q(String str) {
        boolean z9;
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC12524md.m22040a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        long j11 = -9223372036854775807L;
        if (AbstractC6405j.m14279g(cCharAt, 48) < 0) {
            z9 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z9 = false;
                i11 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j11 = Long.MIN_VALUE;
                i11 = 1;
            }
        } else {
            z9 = false;
        }
        long j12 = 0;
        long j13 = -256204778801521550L;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j12 < j13) {
                if (j13 != -256204778801521550L) {
                    return null;
                }
                j13 = j11 / ((long) 10);
                if (j12 < j13) {
                    return null;
                }
            }
            long j14 = j12 * ((long) 10);
            long j15 = iDigit;
            if (j14 < j11 + j15) {
                return null;
            }
            j12 = j14 - j15;
            i11++;
        }
        return z9 ? Long.valueOf(j12) : Long.valueOf(-j12);
    }
}
