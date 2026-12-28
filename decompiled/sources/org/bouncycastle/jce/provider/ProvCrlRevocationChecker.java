package org.bouncycastle.jce.provider;

import d20.InterfaceC3822b;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;
import org.tensorflow.lite.C7965d;
import y10.C12242o;
import y10.InterfaceC12238k;

/* JADX INFO: loaded from: classes2.dex */
class ProvCrlRevocationChecker implements InterfaceC12238k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3822b f33775a;

    /* JADX INFO: renamed from: b */
    public C7965d f33776b;

    /* JADX INFO: renamed from: c */
    public Date f33777c = null;

    public ProvCrlRevocationChecker(InterfaceC3822b interfaceC3822b) {
        this.f33775a = interfaceC3822b;
    }

    @Override // y10.InterfaceC12238k
    /* JADX INFO: renamed from: a */
    public final void mo16974a(C7965d c7965d) {
        this.f33776b = c7965d;
        this.f33777c = new Date();
    }

    @Override // y10.InterfaceC12238k
    public final void check(Certificate certificate) throws CertPathValidatorException {
        try {
            C7965d c7965d = this.f33776b;
            C12242o c12242o = (C12242o) c7965d.f33826b;
            Date date = this.f33777c;
            Date dateM17033b = c7965d.m17033b();
            X509Certificate x509Certificate = (X509Certificate) certificate;
            C7965d c7965d2 = this.f33776b;
            RFC3280CertPathUtilities.m16983b(c7965d, c12242o, date, dateM17033b, x509Certificate, (X509Certificate) c7965d2.f33829e, (PublicKey) c7965d2.f33830f, ((CertPath) c7965d2.f33828d).getCertificates(), this.f33775a);
        } catch (AnnotatedException e2) {
            Throwable th2 = e2.f33719a;
            if (th2 == null) {
                th2 = e2;
            }
            String message = e2.getMessage();
            C7965d c7965d3 = this.f33776b;
            throw new CertPathValidatorException(message, th2, (CertPath) c7965d3.f33828d, c7965d3.f33825a);
        }
    }
}
