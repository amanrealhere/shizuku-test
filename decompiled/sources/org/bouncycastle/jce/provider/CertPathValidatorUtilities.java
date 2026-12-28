package org.bouncycastle.jce.provider;

import b50.AbstractC1068h;
import com.samsung.android.ocr.AbstractC2834b;
import d00.C3688d;
import d20.InterfaceC3822b;
import f00.C4469b;
import f00.C4477f;
import f00.C4478f0;
import f00.C4491m;
import f00.C4493n;
import f00.C4498q;
import f00.C4500s;
import f00.C4501t;
import f00.C4503v;
import f20.C4533a;
import f20.C4534b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p334o2.C7783n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8759i;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8806y;
import q00.AbstractC8471a;
import y10.C12239l;
import y10.C12240m;
import y10.C12241n;
import y10.C12242o;
import y10.InterfaceC12235h;

/* JADX INFO: loaded from: classes2.dex */
class CertPathValidatorUtilities {

    /* JADX INFO: renamed from: a */
    public static final String f33744a;

    /* JADX INFO: renamed from: b */
    public static final String f33745b;

    /* JADX INFO: renamed from: c */
    public static final String f33746c;

    /* JADX INFO: renamed from: d */
    public static final String f33747d;

    static {
        C4498q.f22101V1.m18019E();
        C4498q.f22117s.m18019E();
        C4498q.f22108h2.m18019E();
        C4498q.f22106e.m18019E();
        C4498q.f22103Y.m18019E();
        C4498q.f22105d.m18019E();
        C4498q.f22113m2.m18019E();
        f33744a = C4498q.f22100Q.m18019E();
        f33745b = C4498q.f22099M.m18019E();
        C4498q.f22110j2.m18019E();
        C4498q.f22112l2.m18019E();
        f33746c = C4498q.f22104Z.m18019E();
        C4498q.f22109i2.m18019E();
        C4498q.f22097H.m18019E();
        f33747d = C4498q.f22098L.m18019E();
    }

    /* JADX INFO: renamed from: a */
    public static void m16938a(LinkedHashSet linkedHashSet, C12240m c12240m, List list) throws AnnotatedException {
        for (Object obj : list) {
            if (obj instanceof InterfaceC12235h) {
                linkedHashSet.addAll(((CrlCache.LocalCRLStore) ((InterfaceC12235h) obj)).m16957e(c12240m));
            } else {
                try {
                    linkedHashSet.addAll(((CertStore) obj).getCertificates(new C12239l(c12240m)));
                } catch (CertStoreException e2) {
                    throw new AnnotatedException(e2, "Problem while picking certificates from certificate store.");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static LinkedHashSet m16939b(X509Certificate x509Certificate, List list, ArrayList arrayList) throws AnnotatedException {
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(PrincipalUtils.m16971c(x509Certificate).getEncoded());
            C12240m c12240m = new C12240m((CertSelector) x509CertSelector.clone());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                m16938a(linkedHashSet, c12240m, list);
                m16938a(linkedHashSet, c12240m, arrayList);
                return linkedHashSet;
            } catch (AnnotatedException e2) {
                throw new AnnotatedException(e2, "Issuer certificate cannot be searched.");
            }
        } catch (Exception e11) {
            throw new AnnotatedException(e11, "Subject criteria for certificate selector to find issuer certificate could not be set.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static Set m16940c(C12241n c12241n) throws CertPathBuilderException {
        C12242o c12242o = c12241n.f46430a;
        C12240m c12240m = c12242o.f46437b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            m16938a(linkedHashSet, c12240m, c12242o.f46440e);
            m16938a(linkedHashSet, c12240m, c12242o.f46436a.getCertStores());
            if (!linkedHashSet.isEmpty()) {
                return linkedHashSet;
            }
            CertSelector certSelector = c12240m.f46429a;
            X509Certificate certificate = certSelector instanceof X509CertSelector ? ((X509CertSelector) certSelector).getCertificate() : null;
            if (certificate != null) {
                return Collections.singleton(certificate);
            }
            throw new CertPathBuilderException("No certificate found matching targetConstraints.");
        } catch (AnnotatedException e2) {
            C4533a c4533a = new C4533a("Error finding target certificate.");
            c4533a.f22199a = e2;
            throw c4533a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c A[PHI: r5
      0x003c: PHI (r5v5 d00.d) = (r5v1 d00.d), (r5v1 d00.d), (r5v1 d00.d), (r5v2 d00.d), (r5v2 d00.d), (r5v1 d00.d) binds: [B:13:0x0042, B:15:0x0048, B:17:0x004e, B:37:0x003c, B:21:0x006a, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public static TrustAnchor m16941d(X509Certificate x509Certificate, Set set, String str) throws AnnotatedException {
        X509CertSelector x509CertSelector = new X509CertSelector();
        X500Principal issuerX500Principal = x509Certificate.getIssuerX500Principal();
        x509CertSelector.setSubject(issuerX500Principal);
        Iterator it = set.iterator();
        TrustAnchor trustAnchor = null;
        Exception exc = null;
        C3688d c3688dM10913q = null;
        PublicKey cAPublicKey = null;
        while (it.hasNext() && trustAnchor == null) {
            trustAnchor = (TrustAnchor) it.next();
            if (trustAnchor.getTrustedCert() != null) {
                if (x509CertSelector.match(trustAnchor.getTrustedCert())) {
                    cAPublicKey = trustAnchor.getTrustedCert().getPublicKey();
                } else {
                    trustAnchor = null;
                }
            } else if (trustAnchor.getCA() == null || trustAnchor.getCAName() == null || trustAnchor.getCAPublicKey() == null) {
                trustAnchor = null;
            } else {
                if (c3688dM10913q == null) {
                    c3688dM10913q = C3688d.m10913q(issuerX500Principal.getEncoded());
                }
                try {
                    if (c3688dM10913q.equals(C3688d.m10913q(trustAnchor.getCA().getEncoded()))) {
                        cAPublicKey = trustAnchor.getCAPublicKey();
                    } else {
                        trustAnchor = null;
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
            if (cAPublicKey != null) {
                if (str == null) {
                    try {
                        x509Certificate.verify(cAPublicKey);
                    } catch (Exception e2) {
                        exc = e2;
                        trustAnchor = null;
                        cAPublicKey = null;
                    }
                } else {
                    x509Certificate.verify(cAPublicKey, str);
                }
            }
        }
        if (trustAnchor != null || exc == null) {
            return trustAnchor;
        }
        throw new AnnotatedException(exc, "TrustAnchor found but certificate validation failed.");
    }

    /* JADX INFO: renamed from: e */
    public static PKIXPolicyNode m16942e(Iterator it, String str) {
        while (it.hasNext()) {
            PKIXPolicyNode pKIXPolicyNode = (PKIXPolicyNode) it.next();
            if (str.equals(pKIXPolicyNode.f33773f)) {
                return pKIXPolicyNode;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static List m16943f(byte[] bArr, Map map) {
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        C4500s[] c4500sArrM11923r = C4501t.m11922q(AbstractC8786r.m18027B(bArr).f36714a).m11923r();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 != c4500sArrM11923r.length; i11++) {
            if (map.get(c4500sArrM11923r[i11]) != null) {
                throw new ClassCastException();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List m16944g(C4477f c4477f, C12242o c12242o, Date date, InterfaceC3822b interfaceC3822b) throws AnnotatedException {
        URI uri;
        if (c4477f == null) {
            return Collections.EMPTY_LIST;
        }
        try {
            C4491m[] c4491mArrM11894q = c4477f.m11894q();
            ArrayList arrayList = new ArrayList();
            Map map = c12242o.f46433H;
            if (!map.isEmpty()) {
                for (C4491m c4491m : c4491mArrM11894q) {
                    C4493n c4493n = c4491m.f22065a;
                    if (c4493n != null && c4493n.f22071b == 0) {
                        for (C4500s c4500s : C4501t.m11922q(c4493n.f22070a).m11923r()) {
                            InterfaceC12235h interfaceC12235h = (InterfaceC12235h) map.get(c4500s);
                            if (interfaceC12235h != null) {
                                arrayList.add(interfaceC12235h);
                            }
                        }
                    }
                }
            }
            if (arrayList.isEmpty() && AbstractC1068h.m2669c("org.bouncycastle.x509.enableCRLDP")) {
                try {
                    CertificateFactory certificateFactoryMo11176v = interfaceC3822b.mo11176v("X.509");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (C4491m c4491m2 : c4491mArrM11894q) {
                        C4493n c4493n2 = c4491m2.f22065a;
                        if (c4493n2 != null && c4493n2.f22071b == 0) {
                            for (C4500s c4500s2 : C4501t.m11922q(c4493n2.f22070a).m11923r()) {
                                if (c4500s2.f22124b == 6) {
                                    try {
                                        uri = new URI(((InterfaceC8806y) c4500s2.f22123a).mo10909h());
                                        try {
                                            arrayList.add(CrlCache.m16955a(certificateFactoryMo11176v, date, uri));
                                            break;
                                        } catch (Exception e2) {
                                            e = e2;
                                            if (uri != null) {
                                                linkedHashMap.put(uri, e);
                                            }
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        uri = null;
                                    }
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !linkedHashMap.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder("CRL download failed for every distribution-point URI tried (");
                        sb2.append(linkedHashMap.size());
                        sb2.append(" attempted):");
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Throwable th2 = (Throwable) entry.getValue();
                            sb2.append("\n  ");
                            sb2.append(entry.getKey());
                            sb2.append(" -> ");
                            sb2.append(th2.getClass().getName());
                            if (th2.getMessage() != null) {
                                sb2.append(": ");
                                sb2.append(th2.getMessage());
                            }
                        }
                        throw new AnnotatedException(null, sb2.toString());
                    }
                } catch (Exception e12) {
                    throw new AnnotatedException(e12, AbstractC8471a.m17565z(e12, new StringBuilder("cannot create certificate factory: ")));
                }
            }
            return arrayList;
        } catch (Exception e13) {
            throw new AnnotatedException(e13, "Distribution points could not be read.");
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m16945h(PublicKey publicKey) throws C4534b {
        try {
            C4469b c4469b = C4478f0.m11895q(publicKey.getEncoded()).f22022a;
        } catch (Exception e2) {
            throw new C4534b(e2, "Subject public key cannot be decoded.");
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m16946i(C4491m c4491m, HashSet hashSet, X509CRLSelector x509CRLSelector) throws AnnotatedException {
        ArrayList arrayList = new ArrayList();
        C4501t c4501t = c4491m.f22067c;
        if (c4501t != null) {
            for (C4500s c4500s : c4501t.m11923r()) {
                if (c4500s.f22124b == 4) {
                    try {
                        arrayList.add(C3688d.m10913q(c4500s.f22123a.mo2505f().getEncoded()));
                    } catch (IOException e2) {
                        throw new AnnotatedException(e2, "CRL issuer information from distribution point cannot be decoded.");
                    }
                }
            }
        } else {
            if (c4491m.f22065a == null) {
                throw new AnnotatedException(null, "CRL issuer is omitted from distribution point but no distributionPoint field present.");
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                x509CRLSelector.addIssuerName(((C3688d) it2.next()).getEncoded());
            } catch (IOException e11) {
                throw new AnnotatedException(e11, "Cannot decode CRL issuer information.");
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m16947j(Date date, X509CRL x509crl, Object obj, CertStatus certStatus) throws AnnotatedException {
        X509CRLEntry revokedCertificate;
        try {
            int i11 = X509CRLObject.f33805a;
            try {
                byte[] extensionValue = x509crl.getExtensionValue(C4498q.f22100Q.m18019E());
                if (extensionValue != null && C4503v.m11925r(AbstractC8786r.m18027B(extensionValue).f36714a).f22134e) {
                    revokedCertificate = x509crl.getRevokedCertificate(((X509Certificate) obj).getSerialNumber());
                    if (revokedCertificate == null) {
                        return;
                    }
                    try {
                        X500Principal certificateIssuer = revokedCertificate.getCertificateIssuer();
                        if (!PrincipalUtils.m16969a(obj).equals(certificateIssuer == null ? PrincipalUtils.m16970b(x509crl) : PrincipalUtils.m16973e(certificateIssuer))) {
                            return;
                        }
                    } catch (RuntimeException e2) {
                        throw new AnnotatedException(e2, "CRL entry certificate issuer could not be parsed.");
                    }
                } else if (!PrincipalUtils.m16969a(obj).equals(PrincipalUtils.m16970b(x509crl)) || (revokedCertificate = x509crl.getRevokedCertificate(((X509Certificate) obj).getSerialNumber())) == null) {
                    return;
                }
                C8759i c8759iM17974C = null;
                if (revokedCertificate.hasExtensions()) {
                    if (revokedCertificate.hasUnsupportedCriticalExtension()) {
                        throw new AnnotatedException(null, "CRL entry has unsupported critical extensions.");
                    }
                    try {
                        c8759iM17974C = C8759i.m17974C(m16948k(revokedCertificate, f33747d));
                    } catch (Exception e11) {
                        throw new AnnotatedException(e11, "Reason code CRL entry extension could not be decoded.");
                    }
                }
                int iM17975D = c8759iM17974C == null ? 0 : c8759iM17974C.m17975D();
                if (date.getTime() >= revokedCertificate.getRevocationDate().getTime() || iM17975D == 0 || iM17975D == 1 || iM17975D == 2 || iM17975D == 10) {
                    certStatus.f33748a = iM17975D;
                    certStatus.f33749b = revokedCertificate.getRevocationDate();
                }
            } catch (Exception e12) {
                ExtCRLException extCRLException = new ExtCRLException("Exception reading IssuingDistributionPoint");
                extCRLException.f33754a = e12;
                throw extCRLException;
            }
        } catch (CRLException e13) {
            throw new AnnotatedException(e13, "Failed check for indirect CRL.");
        }
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC8792t m16948k(X509Extension x509Extension, String str) throws AnnotatedException {
        byte[] extensionValue = x509Extension.getExtensionValue(str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return AbstractC8792t.m18030y(AbstractC8786r.m18027B(extensionValue).f36714a);
        } catch (Exception e2) {
            throw new AnnotatedException(e2, AbstractC2834b.m8492i("exception processing extension ", str));
        }
    }

    /* JADX INFO: renamed from: l */
    public static PublicKey m16949l(List list, int i11, InterfaceC3822b interfaceC3822b) throws CertPathValidatorException {
        DSAPublicKey dSAPublicKey;
        PublicKey publicKey = ((Certificate) list.get(i11)).getPublicKey();
        if (!(publicKey instanceof DSAPublicKey)) {
            return publicKey;
        }
        DSAPublicKey dSAPublicKey2 = (DSAPublicKey) publicKey;
        if (dSAPublicKey2.getParams() != null) {
            return dSAPublicKey2;
        }
        do {
            i11++;
            if (i11 >= list.size()) {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
            PublicKey publicKey2 = ((X509Certificate) list.get(i11)).getPublicKey();
            if (!(publicKey2 instanceof DSAPublicKey)) {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
            dSAPublicKey = (DSAPublicKey) publicKey2;
        } while (dSAPublicKey.getParams() == null);
        DSAParams params = dSAPublicKey.getParams();
        try {
            return interfaceC3822b.mo11170A("DSA").generatePublic(new DSAPublicKeySpec(dSAPublicKey2.getY(), params.getP(), params.getQ(), params.getG()));
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: m */
    public static final HashSet m16950m(AbstractC8801w abstractC8801w) throws C4534b {
        HashSet hashSet = new HashSet();
        if (abstractC8801w != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C7783n c7783n = new C7783n(byteArrayOutputStream);
            Enumeration enumerationMo18043G = abstractC8801w.mo18043G();
            while (enumerationMo18043G.hasMoreElements()) {
                try {
                    InterfaceC8753g interfaceC8753g = (InterfaceC8753g) enumerationMo18043G.nextElement();
                    if (interfaceC8753g == null) {
                        throw new IOException("null object detected");
                    }
                    interfaceC8753g.mo2505f().mo17940r(c7783n, true);
                    hashSet.add(new PolicyQualifierInfo(byteArrayOutputStream.toByteArray()));
                    byteArrayOutputStream.reset();
                } catch (IOException e2) {
                    throw new C4534b(e2, "Policy qualifier info cannot be decoded.");
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: n */
    public static Date m16951n(C12242o c12242o, Date date) {
        Date date2 = c12242o.f46438c;
        Date date3 = date2 == null ? null : new Date(date2.getTime());
        return date3 == null ? date : date3;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m16952o(X509Certificate x509Certificate) {
        return x509Certificate.getSubjectDN().equals(x509Certificate.getIssuerDN());
    }

    /* JADX INFO: renamed from: p */
    public static PKIXPolicyNode m16953p(PKIXPolicyNode pKIXPolicyNode, List[] listArr, int i11) {
        if (pKIXPolicyNode == null) {
            return null;
        }
        while (true) {
            i11--;
            if (i11 < 0) {
                return pKIXPolicyNode;
            }
            List list = listArr[i11];
            int size = list.size();
            while (true) {
                size--;
                if (size >= 0) {
                    PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode) list.get(size);
                    if (pKIXPolicyNode2.f33768a.isEmpty()) {
                        list.remove(size);
                        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) pKIXPolicyNode2.f33771d;
                        if (pKIXPolicyNode3 == null) {
                            return null;
                        }
                        pKIXPolicyNode3.f33768a.remove(pKIXPolicyNode2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m16954q(List[] listArr, PKIXPolicyNode pKIXPolicyNode) {
        listArr[pKIXPolicyNode.f33769b].remove(pKIXPolicyNode);
        ArrayList arrayList = pKIXPolicyNode.f33768a;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m16954q(listArr, (PKIXPolicyNode) it.next());
        }
    }
}
