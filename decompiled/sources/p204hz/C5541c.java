package p204hz;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p474u9.AbstractC10177l0;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12595qc;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: hz.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5541c implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final C5541c f25411a = new C5541c();

    /* JADX INFO: renamed from: a */
    public static List m13084a(X509Certificate x509Certificate, int i11) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && AbstractC6405j.m14274b(list.get(0), Integer.valueOf(i11)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return C7339v.f30921a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m13085b(String str) {
        int i11;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(length2, "endIndex < beginIndex: ", " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(length2, "endIndex > string.length: ", " > ");
            sbM19444j.append(str.length());
            throw new IllegalArgumentException(sbM19444j.toString().toString());
        }
        long j11 = 0;
        int i12 = 0;
        while (i12 < length2) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                j11++;
            } else {
                if (cCharAt < 2048) {
                    i11 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i11 = 3;
                } else {
                    int i13 = i12 + 1;
                    char cCharAt2 = i13 < length2 ? str.charAt(i13) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j11++;
                        i12 = i13;
                    } else {
                        j11 += (long) 4;
                        i12 += 2;
                    }
                }
                j11 += (long) i11;
            }
            i12++;
        }
        return length == ((int) j11);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX INFO: renamed from: c */
    public static boolean m13086c(String host, X509Certificate x509Certificate) {
        boolean zM14274b;
        int length;
        AbstractC6405j.m14278f(host, "host");
        byte[] bArr = AbstractC11571b.f44690a;
        if (AbstractC11571b.f44695f.m21642d(host)) {
            String strM22125b = AbstractC12595qc.m22125b(host);
            List listM13084a = m13084a(x509Certificate, 7);
            if (!listM13084a.isEmpty()) {
                Iterator it = listM13084a.iterator();
                while (it.hasNext()) {
                    if (AbstractC6405j.m14274b(strM22125b, AbstractC12595qc.m22125b((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (m13085b(host)) {
            Locale US = Locale.US;
            AbstractC6405j.m14277e(US, "US");
            host = host.toLowerCase(US);
            AbstractC6405j.m14277e(host, "this as java.lang.String).toLowerCase(locale)");
        }
        List<String> listM13084a2 = m13084a(x509Certificate, 2);
        if (!listM13084a2.isEmpty()) {
            for (String lowerCase : listM13084a2) {
                if (host.length() == 0 || AbstractC12172v.m21694o(host, ".", false) || AbstractC12172v.m21686g(host, "..", false) || lowerCase == null || lowerCase.length() == 0 || AbstractC12172v.m21694o(lowerCase, ".", false) || AbstractC12172v.m21686g(lowerCase, "..", false)) {
                    zM14274b = false;
                } else {
                    String strConcat = !AbstractC12172v.m21686g(host, ".", false) ? host.concat(".") : host;
                    if (!AbstractC12172v.m21686g(lowerCase, ".", false)) {
                        lowerCase = lowerCase.concat(".");
                    }
                    if (m13085b(lowerCase)) {
                        Locale US2 = Locale.US;
                        AbstractC6405j.m14277e(US2, "US");
                        lowerCase = lowerCase.toLowerCase(US2);
                        AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (!AbstractC12165o.m21672s(lowerCase, "*", false)) {
                        zM14274b = AbstractC6405j.m14274b(strConcat, lowerCase);
                    } else if (!AbstractC12172v.m21694o(lowerCase, "*.", false) || AbstractC12165o.m21679z(lowerCase, '*', 1, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                        zM14274b = false;
                    } else {
                        String strSubstring = lowerCase.substring(1);
                        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (AbstractC12172v.m21686g(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || AbstractC12165o.m21651F(strConcat, '.', length - 1, 4) == -1)) {
                            zM14274b = true;
                        } else {
                            zM14274b = false;
                        }
                    }
                }
                if (zM14274b) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String host, SSLSession session) {
        AbstractC6405j.m14278f(host, "host");
        AbstractC6405j.m14278f(session, "session");
        if (m13085b(host)) {
            try {
                Certificate certificate = session.getPeerCertificates()[0];
                AbstractC6405j.m14276d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return m13086c(host, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
