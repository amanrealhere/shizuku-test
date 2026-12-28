package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXCertPathChecker;
import org.tensorflow.lite.C7965d;
import y10.InterfaceC12238k;

/* JADX INFO: loaded from: classes2.dex */
class WrappedRevocationChecker implements InterfaceC12238k {

    /* JADX INFO: renamed from: a */
    public final PKIXCertPathChecker f33802a;

    public WrappedRevocationChecker(PKIXCertPathChecker pKIXCertPathChecker) {
        this.f33802a = pKIXCertPathChecker;
    }

    @Override // y10.InterfaceC12238k
    /* JADX INFO: renamed from: a */
    public final void mo16974a(C7965d c7965d) throws CertPathValidatorException {
        this.f33802a.init(false);
    }

    @Override // y10.InterfaceC12238k
    public final void check(Certificate certificate) throws CertPathValidatorException {
        this.f33802a.check(certificate);
    }
}
