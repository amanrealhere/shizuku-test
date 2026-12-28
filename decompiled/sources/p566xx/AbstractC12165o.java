package p566xx;

import aq.C0731e;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.C7331n;
import mu.C7339v;
import p200hv.C5477f;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p578y9.AbstractC12524md;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xx.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12165o extends AbstractC12172v {
    /* JADX INFO: renamed from: A */
    public static /* synthetic */ int m21646A(CharSequence charSequence, String str, int i11, boolean z9, int i12) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z9 = false;
        }
        return m21677x(charSequence, str, i11, z9);
    }

    /* JADX INFO: renamed from: B */
    public static final int m21647B(CharSequence charSequence, char[] cArr, int i11, boolean z9) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        if (!z9 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i11);
        }
        if (i11 < 0) {
            i11 = 0;
        }
        int iM21676w = m21676w(charSequence);
        if (i11 > iM21676w) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i11);
            for (char c11 : cArr) {
                if (AbstractC12524md.m22041b(c11, cCharAt, z9)) {
                    return i11;
                }
            }
            if (i11 == iM21676w) {
                return -1;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m21648C(CharSequence charSequence) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!AbstractC12524md.m22042c(charSequence.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    public static char m21649D(CharSequence charSequence) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(m21676w(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: E */
    public static int m21650E(int i11, int i12, String str, String string) {
        if ((i12 & 2) != 0) {
            i11 = m21676w(str);
        }
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(string, "string");
        return str.lastIndexOf(string, i11);
    }

    /* JADX INFO: renamed from: F */
    public static int m21651F(String str, char c11, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i11 = m21676w(str);
        }
        AbstractC6405j.m14278f(str, "<this>");
        return str.lastIndexOf(c11, i11);
    }

    /* JADX INFO: renamed from: G */
    public static List m21652G(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        C12159i c12159i = new C12159i(str);
        if (!c12159i.hasNext()) {
            return C7339v.f30921a;
        }
        Object next = c12159i.next();
        if (!c12159i.hasNext()) {
            return AbstractC7333p.m15779i(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (c12159i.hasNext()) {
            arrayList.add(c12159i.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: H */
    public static String m21653H(String str, int i11, char c11) {
        CharSequence charSequenceSubSequence;
        AbstractC6405j.m14278f(str, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Desired length ", " is less than zero."));
        }
        if (i11 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i11);
            int length = i11 - str.length();
            int i12 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append(c11);
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                }
            }
            sb2.append((CharSequence) str);
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: I */
    public static final boolean m21654I(CharSequence charSequence, int i11, CharSequence other, int i12, int i13, boolean z9) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        AbstractC6405j.m14278f(other, "other");
        if (i12 < 0 || i11 < 0 || i11 > charSequence.length() - i13 || i12 > other.length() - i13) {
            return false;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if (!AbstractC12524md.m22041b(charSequence.charAt(i11 + i14), other.charAt(i12 + i14), z9)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    public static String m21655J(String str, String str2) {
        AbstractC6405j.m14278f(str, "<this>");
        if (!AbstractC12172v.m21694o(str, str2, false)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: K */
    public static String m21656K(String str, String suffix) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(suffix, "suffix");
        if (!m21675v(str, suffix)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: L */
    public static StringBuilder m21657L(int i11, int i12, String str, String replacement) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(replacement, "replacement");
        if (i12 < i11) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14167k("End index (", ") is less than start index (", ").", i12, i11));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str, 0, i11);
        sb2.append((CharSequence) replacement);
        sb2.append((CharSequence) str, i12, str.length());
        return sb2;
    }

    /* JADX INFO: renamed from: M */
    public static final void m21658M(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Limit must be non-negative, but was ").toString());
        }
    }

    /* JADX INFO: renamed from: N */
    public static final List m21659N(int i11, CharSequence charSequence, String str) {
        m21658M(i11);
        int iM21677x = m21677x(charSequence, str, 0, false);
        if (iM21677x == -1 || i11 == 1) {
            return AbstractC7333p.m15779i(charSequence.toString());
        }
        boolean z9 = i11 > 0;
        int i12 = 10;
        if (z9 && i11 <= 10) {
            i12 = i11;
        }
        ArrayList arrayList = new ArrayList(i12);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iM21677x).toString());
            length = str.length() + iM21677x;
            if (z9 && arrayList.size() == i11 - 1) {
                break;
            }
            iM21677x = m21677x(charSequence, str, length, false);
        } while (iM21677x != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: O */
    public static List m21660O(CharSequence charSequence, char[] cArr) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        if (cArr.length == 1) {
            return m21659N(0, charSequence, String.valueOf(cArr[0]));
        }
        m21658M(0);
        C12153c<C5479h> c12153c = new C12153c(charSequence, 0, new C0731e(16, cArr));
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(new C7331n(3, c12153c), 10));
        for (C5479h range : c12153c) {
            AbstractC6405j.m14278f(range, "range");
            arrayList.add(charSequence.subSequence(range.f25222a, range.f25223b + 1).toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public static List m21661P(CharSequence charSequence, String[] strArr, int i11) {
        int i12 = (i11 & 4) != 0 ? 0 : 2;
        AbstractC6405j.m14278f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m21659N(i12, charSequence, str);
            }
        }
        m21658M(i12);
        C12153c<C5479h> c12153c = new C12153c(charSequence, i12, new C0731e(17, AbstractC7329l.m15686c(strArr)));
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(new C7331n(3, c12153c), 10));
        for (C5479h range : c12153c) {
            AbstractC6405j.m14278f(range, "range");
            arrayList.add(charSequence.subSequence(range.f25222a, range.f25223b + 1).toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m21662Q(String str, char c11) {
        AbstractC6405j.m14278f(str, "<this>");
        return str.length() > 0 && AbstractC12524md.m22041b(str.charAt(0), c11, false);
    }

    /* JADX INFO: renamed from: R */
    public static String m21663R(char c11, String str, String str2) {
        int iM21679z = m21679z(str, c11, 0, 6);
        if (iM21679z == -1) {
            return str2;
        }
        String strSubstring = str.substring(iM21679z + 1, str.length());
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: S */
    public static String m21664S(String str, String delimiter, String missingDelimiterValue) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(delimiter, "delimiter");
        AbstractC6405j.m14278f(missingDelimiterValue, "missingDelimiterValue");
        int iM21646A = m21646A(str, delimiter, 0, false, 6);
        if (iM21646A == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(delimiter.length() + iM21646A, str.length());
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: T */
    public static String m21665T(char c11, String str, String missingDelimiterValue) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(missingDelimiterValue, "missingDelimiterValue");
        int iM21651F = m21651F(str, c11, 0, 6);
        if (iM21651F == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM21651F + 1, str.length());
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: U */
    public static String m21666U(String str, String str2, String missingDelimiterValue) {
        AbstractC6405j.m14278f(str, "<this>");
        AbstractC6405j.m14278f(missingDelimiterValue, "missingDelimiterValue");
        int iM21646A = m21646A(str, str2, 0, false, 6);
        if (iM21646A == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM21646A);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: V */
    public static String m21667V(String missingDelimiterValue, char c11) {
        AbstractC6405j.m14278f(missingDelimiterValue, "<this>");
        AbstractC6405j.m14278f(missingDelimiterValue, "missingDelimiterValue");
        int iM21679z = m21679z(missingDelimiterValue, c11, 0, 6);
        if (iM21679z == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iM21679z);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: W */
    public static String m21668W(int i11, String str) {
        AbstractC6405j.m14278f(str, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i11 > length) {
            i11 = length;
        }
        String strSubstring = str.substring(0, i11);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: X */
    public static CharSequence m21669X(CharSequence charSequence) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z9 = false;
        while (i11 <= length) {
            boolean zM22042c = AbstractC12524md.m22042c(charSequence.charAt(!z9 ? i11 : length));
            if (z9) {
                if (!zM22042c) {
                    break;
                }
                length--;
            } else if (zM22042c) {
                i11++;
            } else {
                z9 = true;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    /* JADX INFO: renamed from: Y */
    public static String m21670Y(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        AbstractC6405j.m14278f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i11 = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    i12 = -1;
                    break;
                }
                if (cCharAt == cArr[i12]) {
                    break;
                }
                i12++;
            }
            if (!(i12 >= 0)) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i11 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i11;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: r */
    public static ArrayList m21671r(int i11, String str) {
        if (i11 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "size ", " must be greater than zero.").toString());
        }
        int length = str.length();
        int i12 = 0;
        ArrayList arrayList = new ArrayList((length / i11) + (length % i11 == 0 ? 0 : 1));
        while (i12 >= 0 && i12 < length) {
            int i13 = i12 + i11;
            CharSequence it = str.subSequence(i12, (i13 < 0 || i13 > length) ? length : i13);
            AbstractC6405j.m14278f(it, "it");
            arrayList.add(it.toString());
            i12 = i13;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m21672s(CharSequence charSequence, CharSequence other, boolean z9) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        AbstractC6405j.m14278f(other, "other");
        if (other instanceof String) {
            if (m21646A(charSequence, (String) other, 0, z9, 2) >= 0) {
                return true;
            }
        } else if (m21678y(charSequence, other, 0, charSequence.length(), z9, false) >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m21673t(CharSequence charSequence, char c11) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        return m21679z(charSequence, c11, 0, 2) >= 0;
    }

    /* JADX INFO: renamed from: u */
    public static String m21674u(int i11, String str) {
        AbstractC6405j.m14278f(str, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i11 > length) {
            i11 = length;
        }
        String strSubstring = str.substring(i11);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m21675v(CharSequence charSequence, CharSequence suffix) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        AbstractC6405j.m14278f(suffix, "suffix");
        return ((charSequence instanceof String) && (suffix instanceof String)) ? AbstractC12172v.m21686g((String) charSequence, (String) suffix, false) : m21654I(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), false);
    }

    /* JADX INFO: renamed from: w */
    public static int m21676w(CharSequence charSequence) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: x */
    public static final int m21677x(CharSequence charSequence, String string, int i11, boolean z9) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        AbstractC6405j.m14278f(string, "string");
        return (z9 || !(charSequence instanceof String)) ? m21678y(charSequence, string, i11, charSequence.length(), z9, false) : ((String) charSequence).indexOf(string, i11);
    }

    /* JADX INFO: renamed from: y */
    public static final int m21678y(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z9, boolean z11) {
        C5477f c5477f;
        if (z11) {
            int iM21676w = m21676w(charSequence);
            if (i11 > iM21676w) {
                i11 = iM21676w;
            }
            if (i12 < 0) {
                i12 = 0;
            }
            c5477f = new C5477f(i11, i12, -1);
        } else {
            if (i11 < 0) {
                i11 = 0;
            }
            int length = charSequence.length();
            if (i12 > length) {
                i12 = length;
            }
            c5477f = new C5479h(i11, i12, 1);
        }
        boolean z12 = charSequence instanceof String;
        int i13 = c5477f.f25224c;
        int i14 = c5477f.f25223b;
        int i15 = c5477f.f25222a;
        if (!z12 || !(charSequence2 instanceof String)) {
            boolean z13 = z9;
            if ((i13 > 0 && i15 <= i14) || (i13 < 0 && i14 <= i15)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z14 = z13;
                    z13 = z14;
                    if (m21654I(charSequence4, 0, charSequence3, i15, charSequence2.length(), z14)) {
                        return i15;
                    }
                    if (i15 != i14) {
                        i15 += i13;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i13 > 0 && i15 <= i14) || (i13 < 0 && i14 <= i15)) {
            int i16 = i15;
            while (true) {
                String str = (String) charSequence2;
                boolean z15 = z9;
                if (AbstractC12172v.m21689j(0, i16, str.length(), str, (String) charSequence, z15)) {
                    return i16;
                }
                if (i16 != i14) {
                    i16 += i13;
                    z9 = z15;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public static int m21679z(CharSequence charSequence, char c11, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        AbstractC6405j.m14278f(charSequence, "<this>");
        return !(charSequence instanceof String) ? m21647B(charSequence, new char[]{c11}, i11, false) : ((String) charSequence).indexOf(c11, i11);
    }
}
