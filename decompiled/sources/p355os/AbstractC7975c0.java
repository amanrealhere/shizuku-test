package p355os;

import ca.C1603a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p003a2.C0056t;
import p474u9.AbstractC10245r5;
import p545x9.AbstractC11654a0;
import p545x9.AbstractC11666b0;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12524md;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: os.c0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7975c0 {

    /* JADX INFO: renamed from: a */
    public static final List f33861a = AbstractC7333p.m15779i("");

    /* JADX INFO: renamed from: a */
    public static final int m17047a(int i11, int i12, String str) {
        boolean z9 = false;
        while (i11 < i12) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '[') {
                z9 = true;
            } else if (cCharAt == ']') {
                z9 = false;
            } else if (cCharAt == ':' && !z9) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static final void m17048b(C7973b0 c7973b0, String urlString) {
        AbstractC6405j.m14278f(c7973b0, "<this>");
        AbstractC6405j.m14278f(urlString, "urlString");
        if (AbstractC12165o.m21648C(urlString)) {
            return;
        }
        try {
            m17049c(c7973b0, urlString);
        } catch (Throwable th2) {
            throw new C1603a(4, "Fail to parse url: ".concat(urlString), th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:237:0x00e9 A[EDGE_INSN: B:237:0x00e9->B:79:0x00e9 BREAK  A[LOOP:3: B:63:0x00be->B:77:0x00e1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1 A[LOOP:3: B:63:0x00be->B:77:0x00e1, LOOP_END] */
    /* JADX INFO: renamed from: c */
    public static final void m17049c(C7973b0 c7973b0, String urlString) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        List listM21660O;
        int iIntValue;
        char lowerCase;
        AbstractC6405j.m14278f(c7973b0, "<this>");
        AbstractC6405j.m14278f(urlString, "urlString");
        int length = urlString.length();
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                i17 = -1;
                break;
            } else if (!AbstractC12524md.m22042c(urlString.charAt(i17))) {
                break;
            } else {
                i17++;
            }
        }
        int length2 = urlString.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i18 = length2 - 1;
            if (!AbstractC12524md.m22042c(urlString.charAt(length2))) {
                break;
            }
            if (i18 < 0) {
                length2 = -1;
                break;
            }
            length2 = i18;
        }
        int i19 = length2 + 1;
        char cCharAt = urlString.charAt(i17);
        char c11 = 'A';
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i11 = i17;
            i12 = i11;
        } else {
            i11 = i17;
            i12 = -1;
        }
        while (true) {
            if (i11 < i19) {
                char cCharAt2 = urlString.charAt(i11);
                if (cCharAt2 == ':') {
                    if (i12 != -1) {
                        throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "Illegal character in scheme at position "));
                    }
                    i13 = i11 - i17;
                    break;
                } else if (cCharAt2 != '/' && cCharAt2 != '?' && cCharAt2 != '#') {
                    if (i12 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                        i12 = i11;
                    }
                    i11++;
                }
            }
            i13 = -1;
            break;
        }
        if (i13 > 0) {
            String strSubstring = urlString.substring(i17, i17 + i13);
            AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            C7977d0 c7977d0 = C7977d0.f33863c;
            int length3 = strSubstring.length();
            int i21 = 0;
            while (true) {
                if (i21 >= length3) {
                    i14 = 1;
                    i21 = -1;
                    break;
                }
                char cCharAt3 = strSubstring.charAt(i21);
                if ('A' <= cCharAt3) {
                    i14 = 1;
                    if (cCharAt3 < '[') {
                        lowerCase = (char) (cCharAt3 + ' ');
                    }
                    if (lowerCase != cCharAt3) {
                        break;
                    } else {
                        i21++;
                    }
                } else {
                    i14 = 1;
                }
                lowerCase = (cCharAt3 < 0 || cCharAt3 >= 128) ? Character.toLowerCase(cCharAt3) : cCharAt3;
                if (lowerCase != cCharAt3) {
                    break;
                    break;
                }
                i21++;
            }
            if (i21 != -1) {
                StringBuilder sb2 = new StringBuilder(strSubstring.length());
                sb2.append((CharSequence) strSubstring, 0, i21);
                int iM21676w = AbstractC12165o.m21676w(strSubstring);
                if (i21 <= iM21676w) {
                    while (true) {
                        char cCharAt4 = strSubstring.charAt(i21);
                        if (c11 <= cCharAt4 && cCharAt4 < '[') {
                            cCharAt4 = (char) (cCharAt4 + ' ');
                        } else if (cCharAt4 < 0 || cCharAt4 >= 128) {
                            cCharAt4 = Character.toLowerCase(cCharAt4);
                        }
                        sb2.append(cCharAt4);
                        if (i21 == iM21676w) {
                            break;
                        }
                        i21++;
                        c11 = 'A';
                    }
                }
                strSubstring = sb2.toString();
                AbstractC6405j.m14277e(strSubstring, "StringBuilder(capacity).…builderAction).toString()");
            }
            C7977d0 c7977d1 = (C7977d0) C7977d0.f33864d.get(strSubstring);
            if (c7977d1 == null) {
                c7977d1 = new C7977d0(strSubstring, 0);
            }
            c7973b0.f33849a = c7977d1;
            i17 += i13 + 1;
        } else {
            i14 = 1;
        }
        int i22 = 0;
        while (true) {
            i15 = i17 + i22;
            if (i15 >= i19 || urlString.charAt(i15) != '/') {
                break;
            } else {
                i22++;
            }
        }
        if (c7973b0.f33849a.f33865a.equals("file")) {
            if (i22 != 2) {
                if (i22 != 3) {
                    throw new IllegalArgumentException("Invalid file url: ".concat(urlString));
                }
                c7973b0.f33850b = "";
                String strSubstring2 = urlString.substring(i15, i19);
                AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                AbstractC11666b0.m20956d(c7973b0, "/".concat(strSubstring2));
                return;
            }
            int iM21679z = AbstractC12165o.m21679z(urlString, '/', i15, 4);
            if (iM21679z == -1 || iM21679z == i19) {
                String strSubstring3 = urlString.substring(i15, i19);
                AbstractC6405j.m14277e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                c7973b0.f33850b = strSubstring3;
                return;
            } else {
                String strSubstring4 = urlString.substring(i15, iM21679z);
                AbstractC6405j.m14277e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                c7973b0.f33850b = strSubstring4;
                String strSubstring5 = urlString.substring(iM21679z, i19);
                AbstractC6405j.m14277e(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                AbstractC11666b0.m20956d(c7973b0, strSubstring5);
                return;
            }
        }
        if (c7973b0.f33849a.f33865a.equals("mailto")) {
            if (i22 != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int iM21646A = AbstractC12165o.m21646A(urlString, Log.TAG_SEPARATOR, i15, false, 4);
            if (iM21646A == -1) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("Invalid mailto url: ", urlString, ", it should contain '@'."));
            }
            String strSubstring6 = urlString.substring(i15, iM21646A);
            AbstractC6405j.m14277e(strSubstring6, "this as java.lang.String…ing(startIndex, endIndex)");
            String strM17041d = AbstractC7972b.m17041d(strSubstring6);
            c7973b0.f33853e = strM17041d != null ? AbstractC7972b.m17043f(strM17041d, false) : null;
            String strSubstring7 = urlString.substring(iM21646A + 1, i19);
            AbstractC6405j.m14277e(strSubstring7, "this as java.lang.String…ing(startIndex, endIndex)");
            c7973b0.f33850b = strSubstring7;
            return;
        }
        if (i22 >= 2) {
            while (true) {
                int iM21647B = AbstractC12165o.m21647B(urlString, AbstractC10245r5.m19515a("@/\\?#"), i15, false);
                Integer numValueOf = Integer.valueOf(iM21647B);
                if (iM21647B <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i19;
                if (iIntValue >= i19 || urlString.charAt(iIntValue) != '@') {
                    break;
                }
                int iM17047a = m17047a(i15, iIntValue, urlString);
                if (iM17047a != -1) {
                    String strSubstring8 = urlString.substring(i15, iM17047a);
                    AbstractC6405j.m14277e(strSubstring8, "this as java.lang.String…ing(startIndex, endIndex)");
                    c7973b0.f33853e = strSubstring8;
                    String strSubstring9 = urlString.substring(iM17047a + 1, iIntValue);
                    AbstractC6405j.m14277e(strSubstring9, "this as java.lang.String…ing(startIndex, endIndex)");
                    c7973b0.f33854f = strSubstring9;
                } else {
                    String strSubstring10 = urlString.substring(i15, iIntValue);
                    AbstractC6405j.m14277e(strSubstring10, "this as java.lang.String…ing(startIndex, endIndex)");
                    c7973b0.f33853e = strSubstring10;
                }
                i15 = iIntValue + 1;
            }
            int iM17047a2 = m17047a(i15, iIntValue, urlString);
            Integer numValueOf2 = Integer.valueOf(iM17047a2);
            if (iM17047a2 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iIntValue;
            String strSubstring11 = urlString.substring(i15, iIntValue2);
            AbstractC6405j.m14277e(strSubstring11, "this as java.lang.String…ing(startIndex, endIndex)");
            c7973b0.f33850b = strSubstring11;
            int i23 = iIntValue2 + 1;
            if (i23 < iIntValue) {
                String strSubstring12 = urlString.substring(i23, iIntValue);
                AbstractC6405j.m14277e(strSubstring12, "this as java.lang.String…ing(startIndex, endIndex)");
                c7973b0.f33851c = Integer.parseInt(strSubstring12);
            } else {
                c7973b0.f33851c = 0;
            }
            i15 = iIntValue;
        }
        List list = f33861a;
        C7339v c7339v = C7339v.f30921a;
        if (i15 >= i19) {
            if (urlString.charAt(length2) != '/') {
                list = c7339v;
            }
            AbstractC6405j.m14278f(list, "<set-?>");
            c7973b0.f33856h = list;
            return;
        }
        c7973b0.f33856h = i22 == 0 ? AbstractC7332o.m15716D(c7973b0.f33856h) : c7339v;
        int iM21647B2 = AbstractC12165o.m21647B(urlString, AbstractC10245r5.m19515a("?#"), i15, false);
        Integer numValueOf3 = Integer.valueOf(iM21647B2);
        if (iM21647B2 <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : i19;
        if (iIntValue3 > i15) {
            String strSubstring13 = urlString.substring(i15, iIntValue3);
            AbstractC6405j.m14277e(strSubstring13, "this as java.lang.String…ing(startIndex, endIndex)");
            List list2 = (c7973b0.f33856h.size() == i14 && ((CharSequence) AbstractC7332o.m15720H(c7973b0.f33856h)).length() == 0) ? c7339v : c7973b0.f33856h;
            if (strSubstring13.equals("/")) {
                listM21660O = list;
                i16 = 1;
            } else {
                i16 = 1;
                listM21660O = AbstractC12165o.m21660O(strSubstring13, new char[]{'/'});
            }
            if (i22 != i16) {
                list = c7339v;
            }
            c7973b0.f33856h = AbstractC7332o.m15744f0(list2, AbstractC7332o.m15744f0(list, listM21660O));
            i15 = iIntValue3;
        }
        if (i15 < i19 && urlString.charAt(i15) == '?') {
            int i24 = i15 + 1;
            if (i24 == i19) {
                c7973b0.f33852d = true;
                i15 = i19;
            } else {
                int iM21679z2 = AbstractC12165o.m21679z(urlString, '#', i24, 4);
                Integer numValueOf4 = iM21679z2 > 0 ? Integer.valueOf(iM21679z2) : null;
                int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : i19;
                String strSubstring14 = urlString.substring(i24, iIntValue4);
                AbstractC6405j.m14277e(strSubstring14, "this as java.lang.String…ing(startIndex, endIndex)");
                AbstractC11654a0.m20943b(strSubstring14).mo10782m(new C0056t(12, c7973b0));
                i15 = iIntValue4;
            }
        }
        if (i15 >= i19 || urlString.charAt(i15) != '#') {
            return;
        }
        String strSubstring15 = urlString.substring(i15 + 1, i19);
        AbstractC6405j.m14277e(strSubstring15, "this as java.lang.String…ing(startIndex, endIndex)");
        c7973b0.f33855g = strSubstring15;
    }
}
