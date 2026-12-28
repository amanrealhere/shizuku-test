package y10;

import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.X509CRLSelector;

/* JADX INFO: renamed from: y10.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12236i extends X509CRLSelector {

    /* JADX INFO: renamed from: a */
    public final C12237j f46421a;

    public C12236i(C12237j c12237j) {
        this.f46421a = c12237j;
        CRLSelector cRLSelector = c12237j.f46422a;
        if (cRLSelector instanceof X509CRLSelector) {
            X509CRLSelector x509CRLSelector = (X509CRLSelector) cRLSelector;
            setCertificateChecking(x509CRLSelector.getCertificateChecking());
            setDateAndTime(x509CRLSelector.getDateAndTime());
            setIssuers(x509CRLSelector.getIssuers());
            setMinCRLNumber(x509CRLSelector.getMinCRL());
            setMaxCRLNumber(x509CRLSelector.getMaxCRL());
        }
    }

    @Override // java.security.cert.X509CRLSelector, java.security.cert.CRLSelector
    public final boolean match(CRL crl) {
        C12237j c12237j = this.f46421a;
        if (c12237j == null) {
            return crl != null;
        }
        return c12237j.mo2672y(crl);
    }
}
