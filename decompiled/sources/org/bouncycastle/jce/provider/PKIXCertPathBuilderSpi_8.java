package org.bouncycastle.jce.provider;

import ac.C0222h;
import d20.C3821a;
import f00.C4498q;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathChecker;
import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import y10.C12241n;
import y10.C12242o;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXCertPathBuilderSpi_8 extends CertPathBuilderSpi {

    /* JADX INFO: renamed from: a */
    public final C3821a f33759a;

    /* JADX INFO: renamed from: b */
    public final boolean f33760b;

    /* JADX INFO: renamed from: c */
    public AnnotatedException f33761c;

    public PKIXCertPathBuilderSpi_8() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX INFO: renamed from: a */
    public final CertPathBuilderResult m16962a(X509Certificate x509Certificate, C12241n c12241n, ArrayList arrayList) {
        boolean z9;
        CertPathBuilderResult certPathBuilderResultM16962a = null;
        if (!arrayList.contains(x509Certificate)) {
            Set set = c12241n.f46431b;
            int i11 = c12241n.f46432c;
            C12242o c12242o = c12241n.f46430a;
            if (!set.contains(x509Certificate)) {
                if (i11 == -1 || arrayList.size() - 1 <= i11) {
                    arrayList.add(x509Certificate);
                    try {
                        try {
                            CertificateFactory certificateFactory = new CertificateFactory();
                            PKIXCertPathValidatorSpi_8 pKIXCertPathValidatorSpi_8 = new PKIXCertPathValidatorSpi_8(this.f33760b);
                            try {
                                z9 = CertPathValidatorUtilities.m16941d(x509Certificate, c12242o.f46435M, c12242o.f46436a.getSigProvider()) != null;
                            } catch (Exception unused) {
                            }
                            if (z9) {
                                try {
                                    CertPath certPathEngineGenerateCertPath = certificateFactory.engineGenerateCertPath(arrayList);
                                    try {
                                        PKIXCertPathValidatorResult pKIXCertPathValidatorResult = (PKIXCertPathValidatorResult) pKIXCertPathValidatorSpi_8.engineValidate(certPathEngineGenerateCertPath, c12241n);
                                        return new PKIXCertPathBuilderResult(certPathEngineGenerateCertPath, pKIXCertPathValidatorResult.getTrustAnchor(), pKIXCertPathValidatorResult.getPolicyTree(), pKIXCertPathValidatorResult.getPublicKey());
                                    } catch (Exception e2) {
                                        throw new AnnotatedException(e2, "Certification path could not be validated.");
                                    }
                                } catch (Exception e11) {
                                    throw new AnnotatedException(e11, "Certification path could not be constructed from certificate list.");
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(c12242o.f46440e);
                            try {
                                arrayList2.addAll(CertPathValidatorUtilities.m16943f(x509Certificate.getExtensionValue(C4498q.f22107f.m18019E()), c12242o.f46441f));
                                HashSet hashSet = new HashSet();
                                try {
                                    hashSet.addAll(CertPathValidatorUtilities.m16939b(x509Certificate, c12242o.f46436a.getCertStores(), arrayList2));
                                    if (hashSet.isEmpty()) {
                                        throw new AnnotatedException(null, "No issuer certificate for certificate in certification path found.");
                                    }
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext() && certPathBuilderResultM16962a == null) {
                                        certPathBuilderResultM16962a = m16962a((X509Certificate) it.next(), c12241n, arrayList);
                                    }
                                    if (certPathBuilderResultM16962a == null) {
                                        arrayList.remove(x509Certificate);
                                    }
                                    return certPathBuilderResultM16962a;
                                } catch (AnnotatedException e12) {
                                    throw new AnnotatedException(e12, "Cannot find issuer certificate for certificate in certification path.");
                                }
                            } catch (CertificateParsingException e13) {
                                throw new AnnotatedException(e13, "No additional X.509 stores can be added from certificate locations.");
                            }
                        } catch (Exception unused2) {
                            throw new RuntimeException("Exception creating support classes.");
                        }
                    } catch (AnnotatedException e14) {
                        this.f33761c = e14;
                    }
                    this.f33761c = e14;
                    if (certPathBuilderResultM16962a == null) {
                        arrayList.remove(x509Certificate);
                    }
                    return certPathBuilderResultM16962a;
                }
            }
        }
        return null;
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public final CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        C12241n c12241n;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            new ArrayList();
            new HashMap();
            new ArrayList();
            new HashMap();
            CertSelector targetCertConstraints = pKIXBuilderParameters.getTargetCertConstraints();
            if (targetCertConstraints != null) {
            }
            if (pKIXBuilderParameters.getDate() == null) {
                new Date();
            }
            pKIXBuilderParameters.isRevocationEnabled();
            pKIXBuilderParameters.getTrustAnchors();
            c12241n = new C12241n(new C0222h(pKIXBuilderParameters));
        } else {
            if (!(certPathParameters instanceof C12241n)) {
                throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + C12241n.class.getName() + ".");
            }
            c12241n = (C12241n) certPathParameters;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CertPathValidatorUtilities.m16940c(c12241n).iterator();
        CertPathBuilderResult certPathBuilderResultM16962a = null;
        while (it.hasNext() && certPathBuilderResultM16962a == null) {
            certPathBuilderResultM16962a = m16962a((X509Certificate) it.next(), c12241n, arrayList);
        }
        if (certPathBuilderResultM16962a == null && this.f33761c != null) {
            throw new CertPathBuilderException(this.f33761c.getMessage(), this.f33761c.getCause());
        }
        if (certPathBuilderResultM16962a == null && this.f33761c == null) {
            throw new CertPathBuilderException("Unable to find certificate chain.");
        }
        return certPathBuilderResultM16962a;
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public final CertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.f33759a);
    }

    public PKIXCertPathBuilderSpi_8(boolean z9) {
        this.f33759a = new C3821a();
        this.f33760b = z9;
    }
}
