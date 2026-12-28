package p513vy;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: vy.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10853b {

    /* JADX INFO: renamed from: a */
    public static final C10853b f43220a = new C10853b();

    /* JADX INFO: renamed from: b */
    public static final C10853b f43221b = new C10853b();

    /* JADX INFO: renamed from: c */
    public static final C10853b f43222c = new C10853b();

    /* JADX INFO: renamed from: a */
    public static final C10867i m20228a(C10853b c10853b, String str) {
        C10867i c10867i = new C10867i(str);
        C10867i.f43263d.put(str, c10867i);
        return c10867i;
    }

    /* JADX INFO: renamed from: b */
    public static String m20229b(String str, int i11, int i12, String str2, int i13) {
        int i14 = (i13 & 1) != 0 ? 0 : i11;
        int length = (i13 & 2) != 0 ? str.length() : i12;
        boolean z9 = (i13 & 8) == 0;
        boolean z11 = (i13 & 16) == 0;
        boolean z12 = (i13 & 32) == 0;
        boolean z13 = (i13 & 64) == 0;
        AbstractC6405j.m14278f(str, "<this>");
        int iCharCount = i14;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i15 = 128;
            int i16 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || AbstractC12165o.m21673t(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z9 || (z11 && !m20230d(iCharCount, length, str)))) || (iCodePointAt == 43 && z12)))) {
                C5906g c5906g = new C5906g();
                c5906g.m13536j0(i14, iCharCount, str);
                C5906g c5906g2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z9 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z12) {
                            c5906g.m13537k0(z9 ? "+" : "%2B");
                        } else if (iCodePointAt2 < i16 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i15 && !z13) || AbstractC12165o.m21673t(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z9 || (z11 && !m20230d(iCharCount, length, str)))))) {
                            if (c5906g2 == null) {
                                c5906g2 = new C5906g();
                            }
                            c5906g2.m13538l0(iCodePointAt2);
                            while (!c5906g2.mo13540n()) {
                                byte b9 = c5906g2.readByte();
                                c5906g.m13524a0(37);
                                char[] cArr = C10882u.f43330k;
                                c5906g.m13524a0(cArr[((b9 & 255) >> 4) & 15]);
                                c5906g.m13524a0(cArr[b9 & 15]);
                            }
                        } else {
                            c5906g.m13538l0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i15 = 128;
                    i16 = 32;
                }
                return c5906g.m13513M();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i14, length);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m20230d(int i11, int i12, String str) {
        int i13 = i11 + 2;
        return i13 < i12 && str.charAt(i11) == '%' && AbstractC11571b.m20838r(str.charAt(i11 + 1)) != -1 && AbstractC11571b.m20838r(str.charAt(i13)) != -1;
    }

    /* JADX INFO: renamed from: e */
    public static String m20231e(String str, int i11, int i12, int i13) {
        int i14;
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        boolean z9 = (i13 & 4) == 0;
        AbstractC6405j.m14278f(str, "<this>");
        int iCharCount = i11;
        while (iCharCount < i12) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z9)) {
                C5906g c5906g = new C5906g();
                c5906g.m13536j0(i11, iCharCount, str);
                while (iCharCount < i12) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i14 = iCharCount + 2) < i12) {
                        int iM20838r = AbstractC11571b.m20838r(str.charAt(iCharCount + 1));
                        int iM20838r2 = AbstractC11571b.m20838r(str.charAt(i14));
                        if (iM20838r == -1 || iM20838r2 == -1) {
                            c5906g.m13538l0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            c5906g.m13524a0((iM20838r << 4) + iM20838r2);
                            iCharCount = Character.charCount(iCodePointAt) + i14;
                        }
                    } else if (iCodePointAt == 43 && z9) {
                        c5906g.m13524a0(32);
                        iCharCount++;
                    } else {
                        c5906g.m13538l0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return c5906g.m13513M();
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i11, i12);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m20232f(String str) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 <= str.length()) {
            int iM21679z = AbstractC12165o.m21679z(str, '&', i11, 4);
            if (iM21679z == -1) {
                iM21679z = str.length();
            }
            int iM21679z2 = AbstractC12165o.m21679z(str, '=', i11, 4);
            if (iM21679z2 == -1 || iM21679z2 > iM21679z) {
                String strSubstring = str.substring(i11, iM21679z);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i11, iM21679z2);
                AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iM21679z2 + 1, iM21679z);
                AbstractC6405j.m14277e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring3);
            }
            i11 = iM21679z + 1;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public synchronized C10867i m20233c(String javaName) {
        C10867i c10867i;
        String strConcat;
        try {
            AbstractC6405j.m14278f(javaName, "javaName");
            LinkedHashMap linkedHashMap = C10867i.f43263d;
            c10867i = (C10867i) linkedHashMap.get(javaName);
            if (c10867i == null) {
                if (AbstractC12172v.m21694o(javaName, "TLS_", false)) {
                    String strSubstring = javaName.substring(4);
                    AbstractC6405j.m14277e(strSubstring, "this as java.lang.String).substring(startIndex)");
                    strConcat = "SSL_".concat(strSubstring);
                } else if (AbstractC12172v.m21694o(javaName, "SSL_", false)) {
                    String strSubstring2 = javaName.substring(4);
                    AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    strConcat = "TLS_".concat(strSubstring2);
                } else {
                    strConcat = javaName;
                }
                c10867i = (C10867i) linkedHashMap.get(strConcat);
                if (c10867i == null) {
                    c10867i = new C10867i(javaName);
                }
                linkedHashMap.put(javaName, c10867i);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c10867i;
    }
}
