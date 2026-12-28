package org.bouncycastle.jcajce.provider.asymmetric.x509;

import b50.AbstractC1071k;
import d20.C3821a;
import e50.C4195a;
import e50.C4196b;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.cert.CertPath;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.security.auth.x500.X500Principal;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8740b1;
import p410qz.C8756h;
import p410qz.C8765k;
import p410qz.C8768l;
import p410qz.InterfaceC8753g;
import p599yz.C12904c;
import p599yz.C12926y;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXCertPath extends CertPath {

    /* JADX INFO: renamed from: b */
    public static final List f33334b;

    /* JADX INFO: renamed from: a */
    public final List f33335a;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        f33334b = Collections.unmodifiableList(arrayList);
    }

    public PKIXCertPath(InputStream inputStream, String str) throws CertificateException {
        super("X.509");
        Provider provider = (Provider) new C3821a().f21320b;
        try {
            if (str.equalsIgnoreCase("PkiPath")) {
                AbstractC8792t abstractC8792tM17990e = new C8765k(inputStream).m17990e();
                if (!(abstractC8792tM17990e instanceof AbstractC8801w)) {
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                }
                Enumeration enumerationMo18043G = ((AbstractC8801w) abstractC8792tM17990e).mo18043G();
                this.f33335a = new ArrayList();
                java.security.cert.CertificateFactory certificateFactory = java.security.cert.CertificateFactory.getInstance("X.509", provider);
                while (enumerationMo18043G.hasMoreElements()) {
                    this.f33335a.add(0, certificateFactory.generateCertificate(new ByteArrayInputStream(((InterfaceC8753g) enumerationMo18043G.nextElement()).mo2505f().m18007m("DER"))));
                }
            } else {
                if (!str.equalsIgnoreCase("PKCS7") && !str.equalsIgnoreCase("PEM")) {
                    throw new CertificateException("unsupported encoding: ".concat(str));
                }
                this.f33335a = new ArrayList(java.security.cert.CertificateFactory.getInstance("X.509", provider).generateCertificates(new BufferedInputStream(inputStream)));
            }
            this.f33335a = m16774a(this.f33335a);
        } catch (IOException e2) {
            throw new CertificateException("IOException throw while decoding CertPath:\n" + e2.toString());
        } catch (NoSuchProviderException e11) {
            throw new CertificateException("BouncyCastle provider not found while trying to get a CertificateFactory:\n" + e11.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m16774a(List list) {
        if (list.size() >= 2) {
            X500Principal issuerX500Principal = ((X509Certificate) list.get(0)).getIssuerX500Principal();
            for (int i11 = 1; i11 != list.size(); i11++) {
                if (!issuerX500Principal.equals(((X509Certificate) list.get(i11)).getSubjectX500Principal())) {
                    ArrayList arrayList = new ArrayList(list.size());
                    ArrayList arrayList2 = new ArrayList(list);
                    int i12 = 0;
                    while (i12 < list.size()) {
                        X509Certificate x509Certificate = (X509Certificate) list.get(i12);
                        X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
                        int i13 = 0;
                        while (true) {
                            if (i13 == arrayList2.size()) {
                                arrayList.add(x509Certificate);
                                list.remove(i12);
                                i12--;
                                break;
                            }
                            if (((X509Certificate) arrayList2.get(i13)).getIssuerX500Principal().equals(subjectX500Principal)) {
                                break;
                            }
                            i13++;
                        }
                        i12++;
                    }
                    if (arrayList.size() <= 1) {
                        for (int i14 = 0; i14 != arrayList.size(); i14++) {
                            X500Principal issuerX500Principal2 = ((X509Certificate) arrayList.get(i14)).getIssuerX500Principal();
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                X509Certificate x509Certificate2 = (X509Certificate) list.get(i15);
                                if (issuerX500Principal2.equals(x509Certificate2.getSubjectX500Principal())) {
                                    arrayList.add(x509Certificate2);
                                    list.remove(i15);
                                    break;
                                }
                            }
                        }
                        if (list.size() <= 0) {
                            return arrayList;
                        }
                    }
                    return arrayList2;
                }
                issuerX500Principal = ((X509Certificate) list.get(i11)).getIssuerX500Principal();
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8792t m16775b(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new C8765k(x509Certificate.getEncoded()).m17990e();
        } catch (Exception e2) {
            throw new CertificateEncodingException(AbstractC8471a.m17548i(e2, new StringBuilder("Exception while encoding certificate: ")));
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m16776c(AbstractC8774n abstractC8774n) throws CertificateEncodingException {
        try {
            return abstractC8774n.mo2505f().m18007m("DER");
        } catch (IOException e2) {
            throw new CertificateEncodingException("Exception thrown: " + e2);
        }
    }

    @Override // java.security.cert.CertPath
    public final List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.f33335a));
    }

    @Override // java.security.cert.CertPath
    public final byte[] getEncoded() {
        Iterator it = f33334b.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (next instanceof String) {
            return getEncoded((String) next);
        }
        return null;
    }

    @Override // java.security.cert.CertPath
    public final Iterator getEncodings() {
        return f33334b.iterator();
    }

    @Override // java.security.cert.CertPath
    public final byte[] getEncoded(String str) throws CertificateEncodingException {
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase("PkiPath");
        List list = this.f33335a;
        if (zEqualsIgnoreCase) {
            C8756h c8756h = new C8756h();
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                c8756h.m17969a(m16775b((X509Certificate) listIterator.previous()));
            }
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            return m16776c(c8737a1);
        }
        int i11 = 0;
        if (str.equalsIgnoreCase("PKCS7")) {
            C12904c c12904c = new C12904c(InterfaceC12916o.f47786z1, null);
            C8756h c8756h2 = new C8756h();
            while (i11 != list.size()) {
                c8756h2.m17969a(m16775b((X509Certificate) list.get(i11)));
                i11++;
            }
            C8768l c8768l = C8768l.f36675f;
            C8740b1 c8740b1 = new C8740b1();
            C8740b1 c8740b2 = new C8740b1(c8756h2, true);
            c8740b2.f36622d = -1;
            C8740b1 c8740b3 = new C8740b1();
            C12926y c12926y = new C12926y();
            c12926y.f47827a = c8768l;
            c12926y.f47828b = c8740b1;
            c12926y.f47829c = c12904c;
            c12926y.f47830d = c8740b2;
            c12926y.f47831e = null;
            c12926y.f47832f = c8740b3;
            return m16776c(new C12904c(InterfaceC12916o.f47716A1, c12926y));
        }
        if (!str.equalsIgnoreCase("PEM")) {
            throw new CertificateEncodingException("unsupported encoding: ".concat(str));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C4196b c4196b = new C4196b(new OutputStreamWriter(byteArrayOutputStream));
        c4196b.f21309a = new char[64];
        String str2 = AbstractC1071k.f4808a;
        while (i11 != list.size()) {
            try {
                byte[] encoded = ((X509Certificate) list.get(i11)).getEncoded();
                List list2 = C4195a.f21305d;
                C4195a c4195a = new C4195a();
                c4195a.f21306a = "CERTIFICATE";
                c4195a.f21307b = Collections.unmodifiableList(list2);
                c4195a.f21308c = encoded;
                c4196b.m11589a(c4195a);
                i11++;
            } catch (Exception unused) {
                throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
            }
        }
        c4196b.close();
        return byteArrayOutputStream.toByteArray();
    }

    public PKIXCertPath(List list) {
        super("X.509");
        new C3821a();
        this.f33335a = m16774a(new ArrayList(list));
    }
}
