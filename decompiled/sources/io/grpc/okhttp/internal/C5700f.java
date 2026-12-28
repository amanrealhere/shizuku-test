package io.grpc.okhttp.internal;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import p578y9.AbstractC12508lf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5700f implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final C5700f f25869a = new C5700f();

    /* JADX INFO: renamed from: b */
    public static final Pattern f25870b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX INFO: renamed from: a */
    public static List m13243a(X509Certificate x509Certificate, int i11) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i11 && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX INFO: renamed from: b */
    public static boolean m13244b(String str, X509Certificate x509Certificate) {
        boolean z9;
        boolean z11;
        String str2;
        char[] cArr;
        char c11;
        int i11;
        char c12;
        boolean z12 = false;
        boolean z13 = true;
        if (f25870b.matcher(str).matches()) {
            List listM13243a = m13243a(x509Certificate, 7);
            int size = listM13243a.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (str.equalsIgnoreCase((String) listM13243a.get(i12))) {
                    return true;
                }
            }
            return false;
        }
        String strM22025b = AbstractC12508lf.m22025b(str);
        char c13 = 2;
        List listM13243a2 = m13243a(x509Certificate, 2);
        int size2 = listM13243a2.size();
        int i13 = 0;
        boolean z14 = false;
        while (i13 < size2) {
            if (m13245c(strM22025b, (String) listM13243a2.get(i13))) {
                return true;
            }
            i13++;
            z14 = true;
        }
        if (!z14) {
            C5698d c5698d = new C5698d(x509Certificate.getSubjectX500Principal());
            c5698d.f25863c = 0;
            c5698d.f25864d = 0;
            c5698d.f25865e = 0;
            c5698d.f25866f = 0;
            String str3 = c5698d.f25861a;
            c5698d.f25867g = str3.toCharArray();
            String strM13242c = c5698d.m13242c();
            String str4 = null;
            if (strM13242c == null) {
                z9 = z12;
            } else {
                while (true) {
                    int i14 = c5698d.f25863c;
                    int i15 = c5698d.f25862b;
                    if (i14 == i15) {
                        break;
                    }
                    char c14 = c5698d.f25867g[i14];
                    char c15 = c13;
                    z9 = z12;
                    if (c14 == '\"') {
                        z11 = z13;
                        int i16 = i14 + 1;
                        c5698d.f25863c = i16;
                        c5698d.f25864d = i16;
                        c5698d.f25865e = i16;
                        while (true) {
                            int i17 = c5698d.f25863c;
                            if (i17 == i15) {
                                throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                            }
                            char[] cArr2 = c5698d.f25867g;
                            char c16 = cArr2[i17];
                            if (c16 == '\"') {
                                c5698d.f25863c = i17 + 1;
                                while (true) {
                                    int i18 = c5698d.f25863c;
                                    if (i18 >= i15 || c5698d.f25867g[i18] != ' ') {
                                        break;
                                    }
                                    c5698d.f25863c = i18 + 1;
                                }
                                char[] cArr3 = c5698d.f25867g;
                                int i19 = c5698d.f25864d;
                                str2 = new String(cArr3, i19, c5698d.f25865e - i19);
                                break;
                            }
                            if (c16 == '\\') {
                                cArr2[c5698d.f25865e] = c5698d.m13241b();
                            } else {
                                cArr2[c5698d.f25865e] = c16;
                            }
                            c5698d.f25863c++;
                            c5698d.f25865e++;
                        }
                    } else if (c14 == '#') {
                        z11 = z13;
                        if (i14 + 4 >= i15) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                        }
                        c5698d.f25864d = i14;
                        c5698d.f25863c = i14 + 1;
                        while (true) {
                            int i21 = c5698d.f25863c;
                            if (i21 == i15 || (c11 = (cArr = c5698d.f25867g)[i21]) == '+' || c11 == ',' || c11 == ';') {
                                c5698d.f25865e = i21;
                                break;
                            }
                            if (c11 == ' ') {
                                c5698d.f25865e = i21;
                                c5698d.f25863c = i21 + 1;
                                while (true) {
                                    int i22 = c5698d.f25863c;
                                    if (i22 >= i15 || c5698d.f25867g[i22] != ' ') {
                                        break;
                                    }
                                    c5698d.f25863c = i22 + 1;
                                }
                            } else {
                                if (c11 >= 'A' && c11 <= 'F') {
                                    cArr[i21] = (char) (c11 + ' ');
                                }
                                c5698d.f25863c = i21 + 1;
                            }
                        }
                        int i23 = c5698d.f25865e;
                        int i24 = c5698d.f25864d;
                        int i25 = i23 - i24;
                        if (i25 < 5 || (i25 & 1) == 0) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                        }
                        int i26 = i25 / 2;
                        byte[] bArr = new byte[i26];
                        int i27 = i24 + 1;
                        for (?? r12 = z9; r12 < i26; r12++) {
                            bArr[r12] = (byte) c5698d.m13240a(i27);
                            i27 += 2;
                        }
                        str2 = new String(c5698d.f25867g, c5698d.f25864d, i25);
                    } else if (c14 == '+' || c14 == ',' || c14 == ';') {
                        z11 = z13;
                        str2 = "";
                    } else {
                        c5698d.f25864d = i14;
                        c5698d.f25865e = i14;
                        while (true) {
                            int i28 = c5698d.f25863c;
                            if (i28 >= i15) {
                                char[] cArr4 = c5698d.f25867g;
                                int i29 = c5698d.f25864d;
                                str2 = new String(cArr4, i29, c5698d.f25865e - i29);
                                z11 = z13;
                            } else {
                                char[] cArr5 = c5698d.f25867g;
                                char c17 = cArr5[i28];
                                if (c17 != ' ') {
                                    if (c17 != ';') {
                                        if (c17 == '\\') {
                                            z11 = z13;
                                            int i31 = c5698d.f25865e;
                                            c5698d.f25865e = i31 + 1;
                                            cArr5[i31] = c5698d.m13241b();
                                            c5698d.f25863c++;
                                        } else if (c17 != '+' && c17 != ',') {
                                            int i32 = c5698d.f25865e;
                                            z11 = z13;
                                            c5698d.f25865e = i32 + 1;
                                            cArr5[i32] = c17;
                                            c5698d.f25863c = i28 + 1;
                                        }
                                        z13 = z11;
                                    }
                                    z11 = z13;
                                    int i33 = c5698d.f25864d;
                                    str2 = new String(cArr5, i33, c5698d.f25865e - i33);
                                } else {
                                    z11 = z13;
                                    int i34 = c5698d.f25865e;
                                    c5698d.f25866f = i34;
                                    c5698d.f25863c = i28 + 1;
                                    c5698d.f25865e = i34 + 1;
                                    cArr5[i34] = ' ';
                                    while (true) {
                                        i11 = c5698d.f25863c;
                                        if (i11 >= i15) {
                                            break;
                                        }
                                        char[] cArr6 = c5698d.f25867g;
                                        if (cArr6[i11] != ' ') {
                                            break;
                                        }
                                        int i35 = c5698d.f25865e;
                                        c5698d.f25865e = i35 + 1;
                                        cArr6[i35] = ' ';
                                        c5698d.f25863c = i11 + 1;
                                    }
                                    if (i11 == i15 || (c12 = c5698d.f25867g[i11]) == ',' || c12 == '+' || c12 == ';') {
                                        char[] cArr7 = c5698d.f25867g;
                                        int i36 = c5698d.f25864d;
                                        str2 = new String(cArr7, i36, c5698d.f25866f - i36);
                                    } else {
                                        z13 = z11;
                                    }
                                }
                            }
                        }
                    }
                    if ("cn".equalsIgnoreCase(strM13242c)) {
                        str4 = str2;
                    } else {
                        int i37 = c5698d.f25863c;
                        if (i37 < i15) {
                            char c18 = c5698d.f25867g[i37];
                            if (c18 != ',' && c18 != ';' && c18 != '+') {
                                throw new IllegalStateException("Malformed DN: ".concat(str3));
                            }
                            c5698d.f25863c = i37 + 1;
                            strM13242c = c5698d.m13242c();
                            if (strM13242c == null) {
                                throw new IllegalStateException("Malformed DN: ".concat(str3));
                            }
                            c13 = c15;
                            z12 = z9;
                            z13 = z11;
                        }
                    }
                }
                z9 = z12;
            }
            return str4 != null ? m13245c(strM22025b, str4) : z9;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m13245c(String str, String str2) {
        if (str == null || str.length() == 0 || str.startsWith(".") || str.endsWith("..") || str2 == null || str2.length() == 0 || str2.startsWith(".") || str2.endsWith("..")) {
            return false;
        }
        if (!str.endsWith(".")) {
            str = str.concat(".");
        }
        if (!str2.endsWith(".")) {
            str2 = str2.concat(".");
        }
        String strM22025b = AbstractC12508lf.m22025b(str2);
        if (!strM22025b.contains("*")) {
            return str.equals(strM22025b);
        }
        if (!strM22025b.startsWith("*.") || strM22025b.indexOf(42, 1) != -1 || str.length() < strM22025b.length() || "*.".equals(strM22025b)) {
            return false;
        }
        String strSubstring = strM22025b.substring(1);
        if (!str.endsWith(strSubstring)) {
            return false;
        }
        int length = str.length() - strSubstring.length();
        return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                int i13 = 0;
                while (i11 < length2) {
                    char cCharAt2 = str.charAt(i11);
                    if (cCharAt2 < 2048) {
                        i13 += (127 - cCharAt2) >>> 31;
                    } else {
                        i13 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i11) == cCharAt2) {
                                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Unpaired surrogate at index "));
                            }
                            i11++;
                        }
                    }
                    i11++;
                }
                i12 += i13;
                break;
            }
            i12 += (127 - cCharAt) >>> 31;
            i11++;
        }
        if (i12 >= length) {
            if (i12 == str.length()) {
                try {
                    return m13244b(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
                } catch (SSLException unused) {
                }
            }
            return false;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i12) + 4294967296L));
    }
}
