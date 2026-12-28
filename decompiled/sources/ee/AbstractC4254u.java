package ee;

import ge.C5132b;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import p004a3.C0080h;
import p148fe.C4735b;

/* JADX INFO: renamed from: ee.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4254u {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4254u[] f21481a;

    /* JADX INFO: renamed from: b */
    public static final Pattern f21482b = Pattern.compile("\\d+");

    /* JADX INFO: renamed from: c */
    public static final Pattern f21483c = Pattern.compile("&");

    /* JADX INFO: renamed from: d */
    public static final Pattern f21484d = Pattern.compile("=");

    /* JADX INFO: renamed from: e */
    public static final String[] f21485e = new String[0];

    static {
        int i11 = 0;
        f21481a = new AbstractC4254u[]{new C4232c(2), new C4232c(i11), new C4243j(), new C4230b(i11), new C4229a0(), new C4232c(1), new C4230b(9), new C5132b(), new C4242i(), new C4230b(7), new C4230b(8), new C4230b(5), new C4230b(6), new C4248o(), new C4230b(10), new C4259z(), new C4735b(), new C4258y(), new C4230b(2), new C4230b(4), new C4230b(1), new C4233c0(), new C4230b(3)};
    }

    /* JADX INFO: renamed from: a */
    public static String m11728a(C0080h c0080h) {
        String str = (String) c0080h.f202b;
        return str.startsWith("\ufeff") ? str.substring(1) : str;
    }

    /* JADX INFO: renamed from: b */
    public static String[] m11729b(String str, String str2, char c11, boolean z9) {
        int length = str2.length();
        int i11 = 0;
        ArrayList arrayList = null;
        while (i11 < length) {
            int iIndexOf = str2.indexOf(str, i11);
            if (iIndexOf < 0) {
                break;
            }
            int length2 = str.length() + iIndexOf;
            boolean z11 = true;
            ArrayList arrayList2 = arrayList;
            int length3 = length2;
            while (z11) {
                int iIndexOf2 = str2.indexOf(c11, length3);
                if (iIndexOf2 < 0) {
                    length3 = str2.length();
                } else {
                    int i12 = 0;
                    for (int i13 = iIndexOf2 - 1; i13 >= 0 && str2.charAt(i13) == '\\'; i13--) {
                        i12++;
                    }
                    if (i12 % 2 != 0) {
                        length3 = iIndexOf2 + 1;
                    } else {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(3);
                        }
                        String strSubstring = str2.substring(length2, iIndexOf2);
                        int iIndexOf3 = strSubstring.indexOf(92);
                        if (iIndexOf3 >= 0) {
                            int length4 = strSubstring.length();
                            StringBuilder sb2 = new StringBuilder(length4 - 1);
                            sb2.append(strSubstring.toCharArray(), 0, iIndexOf3);
                            boolean z12 = false;
                            while (iIndexOf3 < length4) {
                                char cCharAt = strSubstring.charAt(iIndexOf3);
                                if (z12 || cCharAt != '\\') {
                                    sb2.append(cCharAt);
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                                iIndexOf3++;
                            }
                            strSubstring = sb2.toString();
                        }
                        if (z9) {
                            strSubstring = strSubstring.trim();
                        }
                        if (!strSubstring.isEmpty()) {
                            arrayList2.add(strSubstring);
                        }
                        length3 = iIndexOf2 + 1;
                    }
                }
                z11 = false;
            }
            i11 = length3;
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(f21485e);
    }

    /* JADX INFO: renamed from: c */
    public static String m11730c(String str, String str2, char c11, boolean z9) {
        String[] strArrM11729b = m11729b(str, str2, c11, z9);
        if (strArrM11729b == null) {
            return null;
        }
        return strArrM11729b[0];
    }

    /* JADX INFO: renamed from: d */
    public static String[] m11731d(String str) {
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    /* JADX INFO: renamed from: f */
    public static int m11732f(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'a' && c11 <= 'f') {
            return c11 - 'W';
        }
        if (c11 < 'A' || c11 > 'F') {
            return -1;
        }
        return c11 - '7';
    }

    /* JADX INFO: renamed from: g */
    public static HashMap m11733g(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0) {
            return null;
        }
        HashMap map = new HashMap(3);
        for (String str2 : f21483c.split(str.substring(iIndexOf + 1))) {
            String[] strArrSplit = f21484d.split(str2, 2);
            if (strArrSplit.length == 2) {
                try {
                    try {
                        map.put(strArrSplit[0], URLDecoder.decode(strArrSplit[1], "UTF-8"));
                    } catch (UnsupportedEncodingException e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public abstract AbstractC4251r mo11717e(C0080h c0080h);
}
