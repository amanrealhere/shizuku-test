package ge;

import ee.AbstractC4251r;
import ee.AbstractC4254u;
import java.util.HashMap;
import java.util.regex.Pattern;
import p004a3.C0080h;

/* JADX INFO: renamed from: ge.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5132b extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public static final String[] f24064f = {"https://m.dana.id/", "https://qr.dana.id/"};

    /* JADX INFO: renamed from: g */
    public static final Pattern f24065g = Pattern.compile("^[A-Za-z0-9]+$");

    /* JADX INFO: renamed from: h */
    public static boolean m12603h(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    /* JADX INFO: renamed from: i */
    public static String m12604i(int i11, String str, String str2, HashMap map) {
        if (str == null) {
            return null;
        }
        try {
            int length = str.length();
            int iIndexOf = str.indexOf(str2);
            if (iIndexOf >= 0) {
                int length2 = iIndexOf + str2.length();
                char cCharAt = str.charAt(length2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cCharAt);
                if (m12603h(sb2.toString())) {
                    int i12 = length2 + 1;
                    char cCharAt2 = str.charAt(i12);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(cCharAt2);
                    if (m12603h(sb3.toString())) {
                        char cCharAt3 = str.charAt(length2);
                        char cCharAt4 = str.charAt(i12);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(cCharAt3);
                        sb4.append(cCharAt4);
                        int i13 = Integer.parseInt(sb4.toString());
                        int i14 = length2 + 2;
                        if (i14 + i13 > length) {
                            if (str2.equals("63")) {
                                i13 = (length - 1) - i12;
                            }
                        }
                        map.put(Integer.valueOf(Integer.parseInt(str2)), String.copyValueOf(str.toCharArray(), i14, i13));
                        int i15 = (i14 + i13) - (i11 * 2);
                        if (i15 < 0) {
                            i15 = 0;
                        }
                        return str.substring(i15);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m12605j(HashMap map) {
        return (map.get(0) == null || map.get(52) == null || map.get(53) == null || map.get(58) == null || map.get(59) == null || map.get(60) == null || map.get(63) == null) ? false : true;
    }

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        int length;
        String str = (String) c0080h.f202b;
        if (str == null || str.length() == 0) {
            return null;
        }
        if (!str.isEmpty() && str.startsWith("upi://")) {
            return ((str.contains("Paytmqr") || str.contains("Paytmqr".toLowerCase()) || str.contains("Paytmqr".toUpperCase())) && str.contains("281005")) ? new C5131a(c0080h, EnumC5134d.UPI_PAYTM) : new C5131a(c0080h, EnumC5134d.UPI);
        }
        if (str.startsWith("0002") && str.contains("52") && str.contains("53") && str.contains("58") && str.contains("59") && str.contains("60") && str.contains("63")) {
            HashMap map = new HashMap();
            int length2 = str.length();
            int i11 = 0;
            while (i11 < length2) {
                try {
                    char cCharAt = str.charAt(i11);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cCharAt);
                    if (!m12603h(sb2.toString())) {
                        break;
                    }
                    int i12 = i11 + 1;
                    char cCharAt2 = str.charAt(i12);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(cCharAt2);
                    if (!m12603h(sb3.toString())) {
                        break;
                    }
                    char cCharAt3 = str.charAt(i11);
                    char cCharAt4 = str.charAt(i12);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(cCharAt3);
                    sb4.append(cCharAt4);
                    int i13 = Integer.parseInt(sb4.toString());
                    int i14 = i11 + 2;
                    char cCharAt5 = str.charAt(i14);
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(cCharAt5);
                    if (!m12603h(sb5.toString())) {
                        break;
                    }
                    int i15 = i11 + 3;
                    char cCharAt6 = str.charAt(i15);
                    int i16 = i11;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(cCharAt6);
                    if (!m12603h(sb6.toString())) {
                        break;
                    }
                    char cCharAt7 = str.charAt(i14);
                    char cCharAt8 = str.charAt(i15);
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(cCharAt7);
                    sb7.append(cCharAt8);
                    int i17 = Integer.parseInt(sb7.toString());
                    int i18 = i16 + 4;
                    if (i18 + i17 > length2) {
                        if (i13 != 63) {
                            break;
                        }
                        i17 = (length2 - 1) - i15;
                    }
                    String strCopyValueOf = String.copyValueOf(str.toCharArray(), i18, i17);
                    i11 = i17 + i18;
                    map.put(Integer.valueOf(i13), strCopyValueOf);
                } catch (Exception unused) {
                }
            }
            boolean zM12605j = m12605j(map);
            if (!zM12605j) {
                String strReplaceAll = str.replaceAll("[\\x0A\\x0D\\x20-\\x7E]", "");
                if (strReplaceAll.length() <= 0 || (length = strReplaceAll.length()) >= str.length()) {
                    length = 0;
                }
                map = new HashMap();
                m12604i(length, m12604i(length, m12604i(length, m12604i(length, m12604i(length, m12604i(length, m12604i(length, m12604i(length, m12604i(length, str, "00", map), "26", map), "27", map), "52", map), "53", map), "58", map), "59", map), "60", map), "63", map);
                zM12605j = m12605j(map);
            }
            if (zM12605j) {
                if (str.contains("A000000524") && (map.get(26) != null || map.get(27) != null)) {
                    return new C5131a(c0080h, EnumC5134d.EMVCo_BHARAT);
                }
                if (str.contains("5802ID")) {
                    return new C5131a(c0080h, EnumC5134d.EMVCo_IND);
                }
                return str.toLowerCase().contains("0014br.gov.bcb.pix") ? new C5131a(c0080h, EnumC5134d.EMVCo_PIX) : new C5131a(c0080h, EnumC5134d.EMVCo_OTHER);
            }
        }
        if (str.startsWith("281005") && f24065g.matcher(str).matches()) {
            return new C5131a(c0080h, EnumC5134d.PAYTM);
        }
        for (int i19 = 0; i19 < 2; i19++) {
            if (str.contains(f24064f[i19])) {
                return new C5131a(c0080h, EnumC5134d.DANA);
            }
        }
        return null;
    }
}
