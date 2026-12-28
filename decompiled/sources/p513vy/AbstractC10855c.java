package p513vy;

import com.samsung.android.sdk.scs.base.StatusCodes;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12602r1;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: vy.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10855c {
    /* JADX INFO: renamed from: a */
    public static void m20235a(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(AbstractC11571b.m20829i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i11), str).toString());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m20236b(String str, String str2) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AbstractC11571b.m20829i("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i11), str2));
                sb2.append(AbstractC11571b.m20837q(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb2.toString().toString());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C10858d0 m20237c(String str, C10884w c10884w) {
        AbstractC6405j.m14278f(str, "<this>");
        Charset charset = AbstractC12151a.f46090a;
        if (c10884w != null) {
            Pattern pattern = C10884w.f43341d;
            Charset charsetM20278a = c10884w.m20278a(null);
            if (charsetM20278a == null) {
                c10884w = m20242h(c10884w + "; charset=utf-8");
            } else {
                charset = charsetM20278a;
            }
        }
        byte[] bytes = str.getBytes(charset);
        AbstractC6405j.m14277e(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        AbstractC11571b.m20823c(bytes.length, 0, length);
        return new C10858d0(c10884w, length, bytes);
    }

    /* JADX INFO: renamed from: d */
    public static int m20238d(int i11, int i12, String str, boolean z9) {
        while (i11 < i12) {
            char cCharAt = str.charAt(i11);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z9)) {
                return i11;
            }
            i11++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public static C10879r m20239e(SSLSession sSLSession) throws IOException {
        List listM20832l;
        List listM20832l2 = C7339v.f30921a;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        C10867i c10867iM20233c = C10867i.f43261b.m20233c(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        EnumC10872k0.Companion.getClass();
        EnumC10872k0 enumC10872k0M20250a = C10870j0.m20250a(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listM20832l = peerCertificates != null ? AbstractC11571b.m20832l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listM20832l2;
        } catch (SSLPeerUnverifiedException unused) {
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listM20832l2 = AbstractC11571b.m20832l(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new C10879r(enumC10872k0M20250a, c10867iM20233c, listM20832l2, new C10878q(listM20832l));
    }

    /* JADX INFO: renamed from: f */
    public static C10884w m20240f(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        Matcher matcher = C10884w.f43341d.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(AbstractC0073a.m155g('\"', "No subtype found for: \"", str).toString());
        }
        String strGroup = matcher.group(1);
        AbstractC6405j.m14277e(strGroup, "typeSubtype.group(1)");
        Locale US = Locale.US;
        AbstractC6405j.m14277e(US, "US");
        String lowerCase = strGroup.toLowerCase(US);
        AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        String strGroup2 = matcher.group(2);
        AbstractC6405j.m14277e(strGroup2, "typeSubtype.group(2)");
        AbstractC6405j.m14277e(strGroup2.toLowerCase(US), "this as java.lang.String).toLowerCase(locale)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = C10884w.f43342e.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                String strSubstring = str.substring(iEnd);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring);
                sb2.append("\" for: \"");
                throw new IllegalArgumentException(AbstractC8471a.m17550k(sb2, str, '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (AbstractC12172v.m21694o(strGroup4, "'", false) && AbstractC12172v.m21686g(strGroup4, "'", false) && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                    AbstractC6405j.m14277e(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new C10884w(str, lowerCase, (String[]) arrayList.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: g */
    public static C10880s m20241g(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            String str = strArr2[i12];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i12] = AbstractC12165o.m21669X(str).toString();
        }
        int iM22135a = AbstractC12602r1.m22135a(0, strArr2.length - 1, 2);
        if (iM22135a >= 0) {
            while (true) {
                String str2 = strArr2[i11];
                String str3 = strArr2[i11 + 1];
                m20235a(str2);
                m20236b(str3, str2);
                if (i11 == iM22135a) {
                    break;
                }
                i11 += 2;
            }
        }
        return new C10880s(strArr2);
    }

    /* JADX INFO: renamed from: h */
    public static C10884w m20242h(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        try {
            return m20240f(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
    /* JADX INFO: renamed from: i */
    public static long m20243i(int i11, String str) {
        int iM20238d = m20238d(0, i11, str, false);
        Matcher matcher = C10873l.f43294m.matcher(str);
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int iM21646A = -1;
        int i15 = -1;
        int i16 = -1;
        while (iM20238d < i11) {
            int iM20238d2 = m20238d(iM20238d + 1, i11, str, true);
            matcher.region(iM20238d, iM20238d2);
            if (i13 == -1 && matcher.usePattern(C10873l.f43294m).matches()) {
                String strGroup = matcher.group(1);
                AbstractC6405j.m14277e(strGroup, "matcher.group(1)");
                i13 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                AbstractC6405j.m14277e(strGroup2, "matcher.group(2)");
                i15 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                AbstractC6405j.m14277e(strGroup3, "matcher.group(3)");
                i16 = Integer.parseInt(strGroup3);
            } else if (i14 == -1 && matcher.usePattern(C10873l.f43293l).matches()) {
                String strGroup4 = matcher.group(1);
                AbstractC6405j.m14277e(strGroup4, "matcher.group(1)");
                i14 = Integer.parseInt(strGroup4);
            } else if (iM21646A == -1) {
                Pattern pattern = C10873l.f43292k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    AbstractC6405j.m14277e(strGroup5, "matcher.group(1)");
                    Locale US = Locale.US;
                    AbstractC6405j.m14277e(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = pattern.pattern();
                    AbstractC6405j.m14277e(strPattern, "MONTH_PATTERN.pattern()");
                    iM21646A = AbstractC12165o.m21646A(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i12 != -1 && matcher.usePattern(C10873l.f43291j).matches()) {
                    String strGroup6 = matcher.group(1);
                    AbstractC6405j.m14277e(strGroup6, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup6);
                }
            } else if (i12 != -1) {
            }
            iM20238d = m20238d(iM20238d2 + 1, i11, str, false);
        }
        if (70 <= i12 && i12 < 100) {
            i12 += 1900;
        }
        if (i12 >= 0 && i12 < 70) {
            i12 += StatusCodes.ERROR;
        }
        if (i12 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iM21646A == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i14 || i14 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i13 < 0 || i13 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i15 < 0 || i15 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i16 < 0 || i16 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(AbstractC11571b.f44694e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i12);
        gregorianCalendar.set(2, iM21646A - 1);
        gregorianCalendar.set(5, i14);
        gregorianCalendar.set(11, i13);
        gregorianCalendar.set(12, i15);
        gregorianCalendar.set(13, i16);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }
}
