package org.bouncycastle.jce.provider;

import d00.C3688d;
import d20.C3821a;
import f00.C4488k0;
import f00.C4498q;
import f20.C4534b;
import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p192hc.C5395b;
import y10.C12240m;
import y10.C12241n;
import y10.C12242o;
import z10.InterfaceC12963b;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXCertPathValidatorSpi extends CertPathValidatorSpi {

    /* JADX INFO: renamed from: a */
    public final C3821a f33762a;

    /* JADX INFO: renamed from: b */
    public final boolean f33763b;

    public PKIXCertPathValidatorSpi() {
        this(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m16963a(X509Certificate x509Certificate) throws AnnotatedException {
        RuntimeException runtimeException = null;
        if (x509Certificate instanceof InterfaceC12963b) {
            try {
                if (((InterfaceC12963b) x509Certificate).mo16787f() != null) {
                    return;
                }
            } catch (RuntimeException e2) {
                runtimeException = e2;
            }
            throw new AnnotatedException(runtimeException, "unable to process TBSCertificate");
        }
        try {
            C4488k0.m11904q(x509Certificate.getTBSCertificate());
        } catch (IllegalArgumentException e11) {
            throw new AnnotatedException(null, e11.getMessage());
        } catch (CertificateEncodingException e12) {
            throw new AnnotatedException(e12, "unable to process TBSCertificate");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.security.cert.CertPathValidatorSpi
    public final CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        C12242o c12242o;
        C3688d c3688dM16973e;
        PublicKey cAPublicKey;
        HashSet hashSet;
        int iM16990i;
        PKIXPolicyNode pKIXPolicyNodeM16986e;
        int iM16989h;
        HashSet hashSet2;
        C3688d c3688dM16972d;
        PKIXCertPathValidatorSpi pKIXCertPathValidatorSpi = this;
        CertPath certPath2 = certPath;
        if (certPathParameters instanceof PKIXParameters) {
            c12242o = new C12242o(new C5395b((PKIXParameters) certPathParameters));
        } else if (certPathParameters instanceof C12241n) {
            c12242o = ((C12241n) certPathParameters).f46430a;
        } else {
            if (!(certPathParameters instanceof C12242o)) {
                throw new InvalidAlgorithmParameterException("Parameters must be a " + PKIXParameters.class.getName() + " instance.");
            }
            c12242o = (C12242o) certPathParameters;
        }
        Set set = c12242o.f46435M;
        PKIXParameters pKIXParameters = c12242o.f46436a;
        if (set == null) {
            throw new InvalidAlgorithmParameterException("trustAnchors is null, this is not allowed for certification path validation.");
        }
        List<? extends Certificate> certificates = certPath2.getCertificates();
        int size = certificates.size();
        if (certificates.isEmpty()) {
            throw new CertPathValidatorException("Certification path is empty.", null, certPath2, -1);
        }
        Date dateM16951n = CertPathValidatorUtilities.m16951n(c12242o, new Date());
        Set<String> initialPolicies = pKIXParameters.getInitialPolicies();
        try {
            TrustAnchor trustAnchorM16941d = CertPathValidatorUtilities.m16941d((X509Certificate) certificates.get(certificates.size() - 1), c12242o.f46435M, pKIXParameters.getSigProvider());
            if (trustAnchorM16941d != null) {
                if (trustAnchorM16941d.getTrustedCert() != null) {
                    m16963a(trustAnchorM16941d.getTrustedCert());
                }
                C5395b c5395b = new C5395b(c12242o);
                c5395b.f25022j = Collections.singleton(trustAnchorM16941d);
                C12242o c12242o2 = new C12242o(c5395b);
                int i11 = size + 1;
                ArrayList[] arrayListArr = new ArrayList[i11];
                boolean z9 = false;
                for (int i12 = 0; i12 < i11; i12++) {
                    arrayListArr[i12] = new ArrayList();
                }
                HashSet hashSet3 = new HashSet();
                hashSet3.add("2.5.29.32.0");
                PKIXPolicyNode pKIXPolicyNode = new PKIXPolicyNode(new ArrayList(), 0, hashSet3, null, new HashSet(), "2.5.29.32.0", false);
                arrayListArr[0].add(pKIXPolicyNode);
                PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
                HashSet hashSet4 = new HashSet();
                PKIXParameters pKIXParameters2 = c12242o2.f46436a;
                int i13 = pKIXParameters2.isExplicitPolicyRequired() ? 0 : i11;
                int i14 = pKIXParameters2.isAnyPolicyInhibited() ? 0 : i11;
                if (pKIXParameters2.isPolicyMappingInhibited()) {
                    i11 = 0;
                }
                X509Certificate trustedCert = trustAnchorM16941d.getTrustedCert();
                try {
                    if (trustedCert != null) {
                        c3688dM16973e = PrincipalUtils.m16972d(trustedCert);
                        cAPublicKey = trustedCert.getPublicKey();
                    } else {
                        c3688dM16973e = PrincipalUtils.m16973e(trustAnchorM16941d.getCA());
                        cAPublicKey = trustAnchorM16941d.getCAPublicKey();
                    }
                    try {
                        CertPathValidatorUtilities.m16945h(cAPublicKey);
                        int i15 = 1;
                        C12240m c12240m = c12242o2.f46437b;
                        if (c12240m != null) {
                            if (!c12240m.f46429a.match((X509Certificate) certificates.get(0))) {
                                throw new C4534b("Target certificate in certification path does not match targetConstraints.", null, certPath2, 0);
                            }
                            z9 = false;
                        }
                        List<PKIXCertPathChecker> certPathCheckers = pKIXParameters2.getCertPathCheckers();
                        Iterator<PKIXCertPathChecker> it = certPathCheckers.iterator();
                        while (it.hasNext()) {
                            it.next().init(z9);
                        }
                        boolean z11 = c12242o2.f46434L;
                        C3821a c3821a = pKIXCertPathValidatorSpi.f33762a;
                        ProvCrlRevocationChecker provCrlRevocationChecker = z11 ? new ProvCrlRevocationChecker(c3821a) : null;
                        PKIXNameConstraintValidator pKIXNameConstraintValidator2 = pKIXNameConstraintValidator;
                        X509Certificate x509Certificate = trustedCert;
                        int size2 = certificates.size() - 1;
                        X509Certificate x509Certificate2 = null;
                        int iM16994m = size;
                        int i16 = i14;
                        int i17 = i13;
                        PKIXPolicyNode pKIXPolicyNode2 = pKIXPolicyNode;
                        C3688d c3688d = c3688dM16973e;
                        while (size2 >= 0) {
                            TrustAnchor trustAnchor = trustAnchorM16941d;
                            int i18 = size - size2;
                            List<? extends Certificate> list = certificates;
                            X509Certificate x509Certificate3 = (X509Certificate) certificates.get(size2);
                            boolean z12 = size2 == list.size() + (-1) ? i15 : 0;
                            try {
                                m16963a(x509Certificate3);
                                ArrayList[] arrayListArr2 = arrayListArr;
                                C3821a c3821a2 = c3821a;
                                PublicKey publicKey = cAPublicKey;
                                int i19 = i11;
                                List<PKIXCertPathChecker> list2 = certPathCheckers;
                                PKIXNameConstraintValidator pKIXNameConstraintValidator3 = pKIXNameConstraintValidator2;
                                certPath2 = certPath;
                                RFC3280CertPathUtilities.m17001t(certPath2, c12242o2, dateM16951n, provCrlRevocationChecker, size2, publicKey, z12, c3688d, x509Certificate);
                                ProvCrlRevocationChecker provCrlRevocationChecker2 = provCrlRevocationChecker;
                                C3688d c3688d2 = c3688d;
                                X509Certificate x509Certificate4 = x509Certificate;
                                C12242o c12242o3 = c12242o2;
                                Date date = dateM16951n;
                                RFC3280CertPathUtilities.m17002u(certPath2, size2, pKIXNameConstraintValidator3, pKIXCertPathValidatorSpi.f33763b);
                                int i21 = size2;
                                HashSet hashSet5 = hashSet4;
                                int iM16991j = i16;
                                PKIXPolicyNode pKIXPolicyNodeM17004w = RFC3280CertPathUtilities.m17004w(certPath2, i21, RFC3280CertPathUtilities.m17003v(certPath2, i21, hashSet5, pKIXPolicyNode2, arrayListArr2, iM16991j, pKIXCertPathValidatorSpi.f33763b));
                                if (i17 <= 0 && pKIXPolicyNodeM17004w == null) {
                                    throw new C4534b("No valid policy tree found when one expected.", null, certPath2, i21);
                                }
                                if (i18 != size) {
                                    try {
                                        if (x509Certificate3 != null) {
                                            hashSet4 = hashSet5;
                                            int i22 = i15;
                                            if (x509Certificate3.getVersion() == i22) {
                                                if (i18 != i22 || !x509Certificate3.equals(trustAnchor.getTrustedCert())) {
                                                    throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", null, certPath2, i21);
                                                }
                                            }
                                            i16 = iM16991j;
                                            c3821a = c3821a2;
                                            arrayListArr = arrayListArr2;
                                            i11 = iM16990i;
                                            dateM16951n = date;
                                            x509Certificate2 = x509Certificate3;
                                            provCrlRevocationChecker = provCrlRevocationChecker2;
                                            trustAnchorM16941d = trustAnchor;
                                            certificates = list;
                                            c3688d = c3688d2;
                                            i15 = 1;
                                            size2 = i21 - 1;
                                            c12242o2 = c12242o3;
                                            pKIXNameConstraintValidator2 = pKIXNameConstraintValidator3;
                                            x509Certificate = x509Certificate4;
                                            certPathCheckers = list2;
                                            pKIXCertPathValidatorSpi = this;
                                        } else {
                                            hashSet4 = hashSet5;
                                        }
                                        pKIXPolicyNode2 = pKIXPolicyNodeM16986e;
                                        c3821a2 = c3821a2;
                                        PublicKey publicKeyM16949l = CertPathValidatorUtilities.m16949l(certPath2.getCertificates(), i21, c3821a2);
                                        CertPathValidatorUtilities.m16945h(publicKeyM16949l);
                                        cAPublicKey = publicKeyM16949l;
                                        i17 = iM16989h;
                                        x509Certificate4 = x509Certificate3;
                                        list2 = list2;
                                        c3688d2 = c3688dM16972d;
                                        i16 = iM16991j;
                                        c3821a = c3821a2;
                                        arrayListArr = arrayListArr2;
                                        i11 = iM16990i;
                                        dateM16951n = date;
                                        x509Certificate2 = x509Certificate3;
                                        provCrlRevocationChecker = provCrlRevocationChecker2;
                                        trustAnchorM16941d = trustAnchor;
                                        certificates = list;
                                        c3688d = c3688d2;
                                        i15 = 1;
                                        size2 = i21 - 1;
                                        c12242o2 = c12242o3;
                                        pKIXNameConstraintValidator2 = pKIXNameConstraintValidator3;
                                        x509Certificate = x509Certificate4;
                                        certPathCheckers = list2;
                                        pKIXCertPathValidatorSpi = this;
                                    } catch (CertPathValidatorException e2) {
                                        throw new CertPathValidatorException("Next working key could not be retrieved.", e2, certPath2, i21);
                                    }
                                    RFC3280CertPathUtilities.m16987f(certPath2, i21);
                                    pKIXPolicyNodeM16986e = RFC3280CertPathUtilities.m16986e(certPath2, i21, arrayListArr2, pKIXPolicyNodeM17004w, i19);
                                    RFC3280CertPathUtilities.m16988g(certPath2, i21, pKIXNameConstraintValidator3);
                                    if (!CertPathValidatorUtilities.m16952o((X509Certificate) certPath2.getCertificates().get(i21)) && i17 != 0) {
                                        i17--;
                                    }
                                    int i23 = i17;
                                    int i24 = (CertPathValidatorUtilities.m16952o((X509Certificate) certPath2.getCertificates().get(i21)) || i19 == 0) ? i19 : i19 - 1;
                                    if (!CertPathValidatorUtilities.m16952o((X509Certificate) certPath2.getCertificates().get(i21)) && iM16991j != 0) {
                                        iM16991j--;
                                    }
                                    iM16989h = RFC3280CertPathUtilities.m16989h(certPath2, i21, i23);
                                    iM16990i = RFC3280CertPathUtilities.m16990i(certPath2, i21, i24);
                                    iM16991j = RFC3280CertPathUtilities.m16991j(certPath2, i21, iM16991j);
                                    RFC3280CertPathUtilities.m16992k(certPath2, i21);
                                    iM16994m = RFC3280CertPathUtilities.m16994m(certPath2, i21, RFC3280CertPathUtilities.m16993l(certPath2, i21, iM16994m));
                                    RFC3280CertPathUtilities.m16995n(certPath2, i21);
                                    Set<String> criticalExtensionOIDs = x509Certificate3.getCriticalExtensionOIDs();
                                    if (criticalExtensionOIDs != null) {
                                        hashSet2 = new HashSet(criticalExtensionOIDs);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33797l);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33787b);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33788c);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33789d);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33790e);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33791f);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33792g);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33793h);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33795j);
                                        hashSet2.remove(RFC3280CertPathUtilities.f33796k);
                                    } else {
                                        hashSet2 = new HashSet();
                                    }
                                    RFC3280CertPathUtilities.m16996o(i21, certPath2, hashSet2, list2);
                                    c3688dM16972d = PrincipalUtils.m16972d(x509Certificate3);
                                } else {
                                    hashSet4 = hashSet5;
                                }
                                pKIXPolicyNode2 = pKIXPolicyNodeM17004w;
                                iM16990i = i19;
                                cAPublicKey = publicKey;
                                i16 = iM16991j;
                                c3821a = c3821a2;
                                arrayListArr = arrayListArr2;
                                i11 = iM16990i;
                                dateM16951n = date;
                                x509Certificate2 = x509Certificate3;
                                provCrlRevocationChecker = provCrlRevocationChecker2;
                                trustAnchorM16941d = trustAnchor;
                                certificates = list;
                                c3688d = c3688d2;
                                i15 = 1;
                                size2 = i21 - 1;
                                c12242o2 = c12242o3;
                                pKIXNameConstraintValidator2 = pKIXNameConstraintValidator3;
                                x509Certificate = x509Certificate4;
                                certPathCheckers = list2;
                                pKIXCertPathValidatorSpi = this;
                            } catch (AnnotatedException e11) {
                                throw new CertPathValidatorException(e11.getMessage(), e11.f33719a, certPath, size2);
                            }
                        }
                        C12242o c12242o4 = c12242o2;
                        ArrayList[] arrayListArr3 = arrayListArr;
                        int i25 = size2;
                        List<PKIXCertPathChecker> list3 = certPathCheckers;
                        TrustAnchor trustAnchor2 = trustAnchorM16941d;
                        PKIXPolicyNode pKIXPolicyNode3 = pKIXPolicyNode2;
                        Class cls = RFC3280CertPathUtilities.f33786a;
                        if (!CertPathValidatorUtilities.m16952o(x509Certificate2) && i17 != 0) {
                            i17--;
                        }
                        int i26 = i25 + 1;
                        int iM17005x = RFC3280CertPathUtilities.m17005x(certPath2, i26, i17);
                        Set<String> criticalExtensionOIDs2 = x509Certificate2.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs2 != null) {
                            hashSet = new HashSet(criticalExtensionOIDs2);
                            hashSet.remove(RFC3280CertPathUtilities.f33797l);
                            hashSet.remove(RFC3280CertPathUtilities.f33787b);
                            hashSet.remove(RFC3280CertPathUtilities.f33788c);
                            hashSet.remove(RFC3280CertPathUtilities.f33789d);
                            hashSet.remove(RFC3280CertPathUtilities.f33790e);
                            hashSet.remove(RFC3280CertPathUtilities.f33791f);
                            hashSet.remove(RFC3280CertPathUtilities.f33792g);
                            hashSet.remove(RFC3280CertPathUtilities.f33793h);
                            hashSet.remove(RFC3280CertPathUtilities.f33795j);
                            hashSet.remove(RFC3280CertPathUtilities.f33796k);
                            hashSet.remove(RFC3280CertPathUtilities.f33794i);
                            hashSet.remove(C4498q.f22111k2.m18019E());
                        } else {
                            hashSet = new HashSet();
                        }
                        RFC3280CertPathUtilities.m17006y(i26, certPath2, hashSet, list3);
                        PKIXPolicyNode pKIXPolicyNodeM17007z = RFC3280CertPathUtilities.m17007z(certPath2, c12242o4, initialPolicies, i26, arrayListArr3, pKIXPolicyNode3, hashSet4);
                        if (iM17005x > 0 || pKIXPolicyNodeM17007z != null) {
                            return new PKIXCertPathValidatorResult(trustAnchor2, pKIXPolicyNodeM17007z, x509Certificate2.getPublicKey());
                        }
                        throw new CertPathValidatorException("Path processing failed on policy.", null, certPath2, i25);
                    } catch (CertPathValidatorException e12) {
                        throw new C4534b("Algorithm identifier of public key of trust anchor could not be read.", e12, certPath2, -1);
                    }
                } catch (RuntimeException e13) {
                    throw new C4534b("Subject of trust anchor could not be (re)encoded.", e13, certPath2, -1);
                }
            }
            try {
                throw new CertPathValidatorException("Trust anchor for certification path not found.", null, certPath2, -1);
            } catch (AnnotatedException e14) {
                e = e14;
            }
        } catch (AnnotatedException e15) {
            e = e15;
        }
        throw new CertPathValidatorException(e.getMessage(), e.f33719a, certPath2, certificates.size() - 1);
    }

    public PKIXCertPathValidatorSpi(boolean z9) {
        this.f33762a = new C3821a();
        this.f33763b = z9;
    }
}
