package org.bouncycastle.jce.provider;

import d00.C3688d;
import d20.C3821a;
import f00.C4488k0;
import f00.C4498q;
import f20.C4534b;
import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathChecker;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.PKIXRevocationChecker;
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
import y10.InterfaceC12238k;
import z10.InterfaceC12963b;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXCertPathValidatorSpi_8 extends CertPathValidatorSpi {

    /* JADX INFO: renamed from: a */
    public final C3821a f33764a;

    /* JADX INFO: renamed from: b */
    public final boolean f33765b;

    public PKIXCertPathValidatorSpi_8() {
        this(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m16964a(X509Certificate x509Certificate) throws AnnotatedException {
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

    @Override // java.security.cert.CertPathValidatorSpi
    public final CertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.f33764a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.security.cert.CertPathValidatorSpi
    public final CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        C12242o c12242o;
        C3688d c3688dM16973e;
        PublicKey cAPublicKey;
        HashSet hashSet;
        C3688d c3688dM16972d;
        ArrayList arrayList;
        C3821a c3821a;
        PKIXPolicyNode pKIXPolicyNodeM16986e;
        int iM16989h;
        int iM16991j;
        HashSet hashSet2;
        PKIXCertPathValidatorSpi_8 pKIXCertPathValidatorSpi_8 = this;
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
        int i11 = 1;
        try {
            TrustAnchor trustAnchorM16941d = CertPathValidatorUtilities.m16941d((X509Certificate) certificates.get(certificates.size() - 1), c12242o.f46435M, pKIXParameters.getSigProvider());
            if (trustAnchorM16941d != null) {
                if (trustAnchorM16941d.getTrustedCert() != null) {
                    m16964a(trustAnchorM16941d.getTrustedCert());
                }
                C5395b c5395b = new C5395b(c12242o);
                c5395b.f25022j = Collections.singleton(trustAnchorM16941d);
                C12242o c12242o2 = new C12242o(c5395b);
                ArrayList arrayList2 = new ArrayList();
                PKIXParameters pKIXParameters2 = c12242o2.f46436a;
                Iterator<PKIXCertPathChecker> it = pKIXParameters2.getCertPathCheckers().iterator();
                InterfaceC12238k provRevocationChecker = null;
                while (true) {
                    int i12 = i11;
                    if (!it.hasNext()) {
                        boolean z9 = c12242o2.f46434L;
                        C3821a c3821a2 = pKIXCertPathValidatorSpi_8.f33764a;
                        if (z9 && provRevocationChecker == null) {
                            provRevocationChecker = new ProvRevocationChecker(c3821a2);
                        }
                        int iM16990i = size + 1;
                        ArrayList[] arrayListArr = new ArrayList[iM16990i];
                        for (int i13 = 0; i13 < iM16990i; i13++) {
                            arrayListArr[i13] = new ArrayList();
                        }
                        HashSet hashSet3 = new HashSet();
                        hashSet3.add("2.5.29.32.0");
                        PKIXPolicyNode pKIXPolicyNode = new PKIXPolicyNode(new ArrayList(), 0, hashSet3, null, new HashSet(), "2.5.29.32.0", false);
                        arrayListArr[0].add(pKIXPolicyNode);
                        PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
                        HashSet hashSet4 = new HashSet();
                        int i14 = pKIXParameters2.isExplicitPolicyRequired() ? 0 : iM16990i;
                        int i15 = pKIXParameters2.isAnyPolicyInhibited() ? 0 : iM16990i;
                        if (pKIXParameters2.isPolicyMappingInhibited()) {
                            iM16990i = 0;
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
                                Date date = dateM16951n;
                                C12240m c12240m = c12242o2.f46437b;
                                ArrayList[] arrayListArr2 = arrayListArr;
                                if (c12240m != null) {
                                    if (!c12240m.f46429a.match((X509Certificate) certificates.get(0))) {
                                        throw new C4534b("Target certificate in certification path does not match targetConstraints.", null, certPath2, 0);
                                    }
                                }
                                int size2 = certificates.size() - 1;
                                ArrayList arrayList3 = arrayList2;
                                InterfaceC12238k interfaceC12238k = provRevocationChecker;
                                C3688d c3688d = c3688dM16973e;
                                int i16 = i15;
                                int i17 = i14;
                                PKIXPolicyNode pKIXPolicyNode2 = pKIXPolicyNode;
                                int iM16994m = size;
                                X509Certificate x509Certificate = null;
                                while (size2 >= 0) {
                                    Set<String> set2 = initialPolicies;
                                    int i18 = size - size2;
                                    List<? extends Certificate> list = certificates;
                                    X509Certificate x509Certificate2 = (X509Certificate) certificates.get(size2);
                                    boolean z11 = size2 == list.size() + (-1) ? i12 : 0;
                                    try {
                                        m16964a(x509Certificate2);
                                        ArrayList arrayList4 = arrayList3;
                                        C3821a c3821a3 = c3821a2;
                                        TrustAnchor trustAnchor = trustAnchorM16941d;
                                        Date date2 = date;
                                        int i19 = iM16990i;
                                        X509Certificate x509Certificate3 = trustedCert;
                                        PublicKey publicKey = cAPublicKey;
                                        certPath2 = certPath;
                                        RFC3280CertPathUtilities.m17001t(certPath2, c12242o2, date2, interfaceC12238k, size2, publicKey, z11, c3688d, x509Certificate3);
                                        date = date2;
                                        cAPublicKey = publicKey;
                                        C3688d c3688d2 = c3688d;
                                        C12242o c12242o3 = c12242o2;
                                        InterfaceC12238k interfaceC12238k2 = interfaceC12238k;
                                        int i21 = size2;
                                        RFC3280CertPathUtilities.m17002u(certPath2, i21, pKIXNameConstraintValidator, pKIXCertPathValidatorSpi_8.f33765b);
                                        HashSet hashSet5 = hashSet4;
                                        int i22 = i16;
                                        ArrayList[] arrayListArr3 = arrayListArr2;
                                        PKIXPolicyNode pKIXPolicyNodeM17004w = RFC3280CertPathUtilities.m17004w(certPath2, i21, RFC3280CertPathUtilities.m17003v(certPath2, i21, hashSet5, pKIXPolicyNode2, arrayListArr3, i22, pKIXCertPathValidatorSpi_8.f33765b));
                                        if (i17 <= 0 && pKIXPolicyNodeM17004w == null) {
                                            throw new C4534b("No valid policy tree found when one expected.", null, certPath2, i21);
                                        }
                                        if (i18 != size) {
                                            try {
                                                if (x509Certificate2 != null) {
                                                    hashSet4 = hashSet5;
                                                    int i23 = i12;
                                                    if (x509Certificate2.getVersion() == i23) {
                                                        if (i18 != i23 || !x509Certificate2.equals(trustAnchor.getTrustedCert())) {
                                                            throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", null, certPath2, i21);
                                                        }
                                                    }
                                                    int i24 = i21 - 1;
                                                    arrayListArr2 = arrayListArr3;
                                                    c12242o2 = c12242o3;
                                                    interfaceC12238k = interfaceC12238k2;
                                                    x509Certificate = x509Certificate2;
                                                    c3688d = c3688dM16972d;
                                                    certificates = list;
                                                    trustAnchorM16941d = trustAnchor;
                                                    i12 = 1;
                                                    size2 = i24;
                                                    c3821a2 = c3821a;
                                                    arrayList3 = arrayList;
                                                    initialPolicies = set2;
                                                    pKIXCertPathValidatorSpi_8 = this;
                                                } else {
                                                    hashSet4 = hashSet5;
                                                }
                                                c3821a = c3821a3;
                                                PublicKey publicKeyM16949l = CertPathValidatorUtilities.m16949l(certPath2.getCertificates(), i21, c3821a);
                                                CertPathValidatorUtilities.m16945h(publicKeyM16949l);
                                                cAPublicKey = publicKeyM16949l;
                                                i17 = iM16989h;
                                                i16 = iM16991j;
                                                trustedCert = x509Certificate2;
                                                pKIXPolicyNode2 = pKIXPolicyNodeM16986e;
                                                int i25 = i21 - 1;
                                                arrayListArr2 = arrayListArr3;
                                                c12242o2 = c12242o3;
                                                interfaceC12238k = interfaceC12238k2;
                                                x509Certificate = x509Certificate2;
                                                c3688d = c3688dM16972d;
                                                certificates = list;
                                                trustAnchorM16941d = trustAnchor;
                                                i12 = 1;
                                                size2 = i25;
                                                c3821a2 = c3821a;
                                                arrayList3 = arrayList;
                                                initialPolicies = set2;
                                                pKIXCertPathValidatorSpi_8 = this;
                                            } catch (CertPathValidatorException e2) {
                                                throw new CertPathValidatorException("Next working key could not be retrieved.", e2, certPath2, i21);
                                            }
                                            RFC3280CertPathUtilities.m16987f(certPath2, i21);
                                            pKIXPolicyNodeM16986e = RFC3280CertPathUtilities.m16986e(certPath2, i21, arrayListArr3, pKIXPolicyNodeM17004w, i19);
                                            RFC3280CertPathUtilities.m16988g(certPath2, i21, pKIXNameConstraintValidator);
                                            if (!CertPathValidatorUtilities.m16952o((X509Certificate) certPath2.getCertificates().get(i21)) && i17 != 0) {
                                                i17--;
                                            }
                                            int i26 = i17;
                                            int i27 = (CertPathValidatorUtilities.m16952o((X509Certificate) certPath2.getCertificates().get(i21)) || i19 == 0) ? i19 : i19 - 1;
                                            if (!CertPathValidatorUtilities.m16952o((X509Certificate) certPath2.getCertificates().get(i21)) && i22 != 0) {
                                                i22--;
                                            }
                                            iM16989h = RFC3280CertPathUtilities.m16989h(certPath2, i21, i26);
                                            iM16990i = RFC3280CertPathUtilities.m16990i(certPath2, i21, i27);
                                            iM16991j = RFC3280CertPathUtilities.m16991j(certPath2, i21, i22);
                                            RFC3280CertPathUtilities.m16992k(certPath2, i21);
                                            iM16994m = RFC3280CertPathUtilities.m16994m(certPath2, i21, RFC3280CertPathUtilities.m16993l(certPath2, i21, iM16994m));
                                            RFC3280CertPathUtilities.m16995n(certPath2, i21);
                                            Set<String> criticalExtensionOIDs = x509Certificate2.getCriticalExtensionOIDs();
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
                                            arrayList = arrayList4;
                                            RFC3280CertPathUtilities.m16996o(i21, certPath2, hashSet2, arrayList);
                                            c3688dM16972d = PrincipalUtils.m16972d(x509Certificate2);
                                        } else {
                                            hashSet4 = hashSet5;
                                        }
                                        arrayList = arrayList4;
                                        c3821a = c3821a3;
                                        pKIXPolicyNode2 = pKIXPolicyNodeM17004w;
                                        i16 = i22;
                                        iM16990i = i19;
                                        c3688dM16972d = c3688d2;
                                        trustedCert = x509Certificate3;
                                        int i28 = i21 - 1;
                                        arrayListArr2 = arrayListArr3;
                                        c12242o2 = c12242o3;
                                        interfaceC12238k = interfaceC12238k2;
                                        x509Certificate = x509Certificate2;
                                        c3688d = c3688dM16972d;
                                        certificates = list;
                                        trustAnchorM16941d = trustAnchor;
                                        i12 = 1;
                                        size2 = i28;
                                        c3821a2 = c3821a;
                                        arrayList3 = arrayList;
                                        initialPolicies = set2;
                                        pKIXCertPathValidatorSpi_8 = this;
                                    } catch (AnnotatedException e11) {
                                        throw new CertPathValidatorException(e11.getMessage(), e11.f33719a, certPath, size2);
                                    }
                                }
                                C12242o c12242o4 = c12242o2;
                                int i29 = size2;
                                Set<String> set3 = initialPolicies;
                                TrustAnchor trustAnchor2 = trustAnchorM16941d;
                                PKIXPolicyNode pKIXPolicyNode3 = pKIXPolicyNode2;
                                ArrayList[] arrayListArr4 = arrayListArr2;
                                ArrayList arrayList5 = arrayList3;
                                Class cls = RFC3280CertPathUtilities.f33786a;
                                if (!CertPathValidatorUtilities.m16952o(x509Certificate) && i17 != 0) {
                                    i17--;
                                }
                                int i31 = i29 + 1;
                                int iM17005x = RFC3280CertPathUtilities.m17005x(certPath2, i31, i17);
                                Set<String> criticalExtensionOIDs2 = x509Certificate.getCriticalExtensionOIDs();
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
                                RFC3280CertPathUtilities.m17006y(i31, certPath2, hashSet, arrayList5);
                                PKIXPolicyNode pKIXPolicyNodeM17007z = RFC3280CertPathUtilities.m17007z(certPath2, c12242o4, set3, i31, arrayListArr4, pKIXPolicyNode3, hashSet4);
                                if (iM17005x > 0 || pKIXPolicyNodeM17007z != null) {
                                    return new PKIXCertPathValidatorResult(trustAnchor2, pKIXPolicyNodeM17007z, x509Certificate.getPublicKey());
                                }
                                throw new CertPathValidatorException("Path processing failed on policy.", null, certPath2, i29);
                            } catch (CertPathValidatorException e12) {
                                throw new C4534b("Algorithm identifier of public key of trust anchor could not be read.", e12, certPath2, -1);
                            }
                        } catch (RuntimeException e13) {
                            throw new C4534b("Subject of trust anchor could not be (re)encoded.", e13, certPath2, -1);
                        }
                    }
                    PKIXCertPathChecker next = it.next();
                    next.init(false);
                    if (!(next instanceof PKIXRevocationChecker)) {
                        arrayList2.add(next);
                    } else {
                        if (provRevocationChecker != null) {
                            throw new CertPathValidatorException("only one PKIXRevocationChecker allowed");
                        }
                        provRevocationChecker = next instanceof InterfaceC12238k ? (InterfaceC12238k) next : new WrappedRevocationChecker(next);
                    }
                    i11 = i12;
                }
            } else {
                try {
                    throw new CertPathValidatorException("Trust anchor for certification path not found.", null, certPath2, -1);
                } catch (AnnotatedException e14) {
                    e = e14;
                }
            }
        } catch (AnnotatedException e15) {
            e = e15;
        }
        throw new CertPathValidatorException(e.getMessage(), e.f33719a, certPath2, certificates.size() - 1);
    }

    public PKIXCertPathValidatorSpi_8(boolean z9) {
        this.f33764a = new C3821a();
        this.f33765b = z9;
    }
}
