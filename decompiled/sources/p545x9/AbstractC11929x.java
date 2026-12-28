package p545x9;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import mu.C7339v;
import p355os.C7985i;
import p355os.C7986j;
import p355os.C7993q;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: x9.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11929x {
    /* JADX INFO: renamed from: a */
    public static final List m21315a(String str) {
        int i11;
        Pair pair;
        Pair pair2;
        C7339v c7339v = C7339v.f30921a;
        if (str == null) {
            return c7339v;
        }
        Lazy lazyM20528a = AbstractC11248pe.m20528a(EnumC6861j.NONE, C7993q.f33898c);
        for (int i12 = 0; i12 <= AbstractC12165o.m21676w(str); i12 = i11) {
            Lazy lazyM20528a2 = AbstractC11248pe.m20528a(EnumC6861j.NONE, C7993q.f33899d);
            Integer numValueOf = null;
            i11 = i12;
            while (true) {
                if (i11 > AbstractC12165o.m21676w(str)) {
                    ((ArrayList) lazyM20528a.getValue()).add(new C7985i(m21317c(i12, numValueOf != null ? numValueOf.intValue() : i11, str), lazyM20528a2.mo429b() ? (List) lazyM20528a2.getValue() : c7339v));
                    break;
                }
                char cCharAt = str.charAt(i11);
                if (cCharAt == ',') {
                    ((ArrayList) lazyM20528a.getValue()).add(new C7985i(m21317c(i12, numValueOf != null ? numValueOf.intValue() : i11, str), lazyM20528a2.mo429b() ? (List) lazyM20528a2.getValue() : c7339v));
                    i11++;
                    break;
                }
                char c11 = ';';
                if (cCharAt == ';') {
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    int i13 = i11 + 1;
                    int i14 = i13;
                    while (true) {
                        if (i14 <= AbstractC12165o.m21676w(str)) {
                            char cCharAt2 = str.charAt(i14);
                            if (cCharAt2 == '=') {
                                int i15 = i14 + 1;
                                if (str.length() == i15) {
                                    pair2 = new Pair(Integer.valueOf(i15), "");
                                } else {
                                    char c12 = '\"';
                                    if (str.charAt(i15) != '\"') {
                                        int i16 = i15;
                                        while (true) {
                                            if (i16 > AbstractC12165o.m21676w(str)) {
                                                pair = new Pair(Integer.valueOf(i16), m21317c(i15, i16, str));
                                                break;
                                            }
                                            char cCharAt3 = str.charAt(i16);
                                            if (cCharAt3 == ';' || cCharAt3 == ',') {
                                                pair = new Pair(Integer.valueOf(i16), m21317c(i15, i16, str));
                                                break;
                                            }
                                            i16++;
                                        }
                                    } else {
                                        int i17 = i14 + 2;
                                        StringBuilder sb2 = new StringBuilder();
                                        while (true) {
                                            if (i17 > AbstractC12165o.m21676w(str)) {
                                                Integer numValueOf2 = Integer.valueOf(i17);
                                                String string = sb2.toString();
                                                AbstractC6405j.m14277e(string, "builder.toString()");
                                                pair = new Pair(numValueOf2, "\"".concat(string));
                                                break;
                                            }
                                            char cCharAt4 = str.charAt(i17);
                                            if (cCharAt4 == c12) {
                                                int i18 = i17 + 1;
                                                int i19 = i18;
                                                while (i19 < str.length() && str.charAt(i19) == ' ') {
                                                    i19++;
                                                }
                                                if (i19 == str.length() || str.charAt(i19) == ';') {
                                                    Integer numValueOf3 = Integer.valueOf(i18);
                                                    String string2 = sb2.toString();
                                                    AbstractC6405j.m14277e(string2, "builder.toString()");
                                                    pair = new Pair(numValueOf3, string2);
                                                    break;
                                                }
                                            }
                                            if (cCharAt4 != '\\' || i17 >= AbstractC12165o.m21676w(str) - 2) {
                                                sb2.append(cCharAt4);
                                                i17++;
                                            } else {
                                                sb2.append(str.charAt(i17 + 1));
                                                i17 += 2;
                                            }
                                            c12 = '\"';
                                        }
                                    }
                                    pair2 = pair;
                                }
                                int iIntValue = ((Number) pair2.f28131a).intValue();
                                m21316b(lazyM20528a2, str, i13, i14, (String) pair2.f28132b);
                                i11 = iIntValue;
                                break;
                            }
                            char c13 = c11;
                            if (cCharAt2 == c13 || cCharAt2 == ',') {
                                m21316b(lazyM20528a2, str, i13, i14, "");
                            } else {
                                i14++;
                                c11 = c13;
                            }
                        } else {
                            m21316b(lazyM20528a2, str, i13, i14, "");
                        }
                        i11 = i14;
                        break;
                    }
                }
                i11++;
            }
        }
        return lazyM20528a.mo429b() ? (List) lazyM20528a.getValue() : c7339v;
    }

    /* JADX INFO: renamed from: b */
    public static final void m21316b(Lazy lazy, String str, int i11, int i12, String str2) {
        String strM21317c = m21317c(i11, i12, str);
        if (strM21317c.length() == 0) {
            return;
        }
        ((ArrayList) lazy.getValue()).add(new C7986j(strM21317c, str2));
    }

    /* JADX INFO: renamed from: c */
    public static final String m21317c(int i11, int i12, String str) {
        String strSubstring = str.substring(i11, i12);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return AbstractC12165o.m21669X(strSubstring).toString();
    }
}
