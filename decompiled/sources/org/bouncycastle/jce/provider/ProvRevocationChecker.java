package org.bouncycastle.jce.provider;

import b50.AbstractC1068h;
import d20.C3821a;
import g00.InterfaceC5009m;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import k10.InterfaceC6280a;
import n10.InterfaceC7458a;
import org.tensorflow.lite.C7965d;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import q10.InterfaceC8491a;
import tz.InterfaceC9928a;
import w10.InterfaceC10920b;
import x10.InterfaceC11602a;
import y10.InterfaceC12238k;

/* JADX INFO: loaded from: classes2.dex */
class ProvRevocationChecker extends PKIXRevocationChecker implements InterfaceC12238k {

    /* JADX INFO: renamed from: a */
    public final ProvCrlRevocationChecker f33784a;

    /* JADX INFO: renamed from: b */
    public final ProvOcspRevocationChecker f33785b;

    static {
        HashMap map = new HashMap();
        map.put(new C8783q("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        map.put(InterfaceC12916o.f47752Z0, "SHA224WITHRSA");
        map.put(InterfaceC12916o.f47746W0, "SHA256WITHRSA");
        map.put(InterfaceC12916o.f47748X0, "SHA384WITHRSA");
        map.put(InterfaceC12916o.f47750Y0, "SHA512WITHRSA");
        map.put(InterfaceC9928a.f40645m, "GOST3411WITHGOST3410");
        map.put(InterfaceC9928a.f40646n, "GOST3411WITHECGOST3410");
        map.put(InterfaceC11602a.f44924g, "GOST3411-2012-256WITHECGOST3410-2012-256");
        map.put(InterfaceC11602a.f44925h, "GOST3411-2012-512WITHECGOST3410-2012-512");
        map.put(InterfaceC6280a.f27748a, "SHA1WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27749b, "SHA224WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27750c, "SHA256WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27751d, "SHA384WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27752e, "SHA512WITHPLAIN-ECDSA");
        map.put(InterfaceC6280a.f27753f, "RIPEMD160WITHPLAIN-ECDSA");
        map.put(InterfaceC7458a.f31213a, "SHA1WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31214b, "SHA224WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31215c, "SHA256WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31216d, "SHA384WITHCVC-ECDSA");
        map.put(InterfaceC7458a.f31217e, "SHA512WITHCVC-ECDSA");
        map.put(InterfaceC8491a.f36004a, "XMSS");
        map.put(InterfaceC8491a.f36005b, "XMSSMT");
        map.put(new C8783q("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        map.put(new C8783q("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        map.put(new C8783q("1.2.840.10040.4.3"), "SHA1WITHDSA");
        map.put(InterfaceC5009m.f23603B, "SHA1WITHECDSA");
        map.put(InterfaceC5009m.f23606E, "SHA224WITHECDSA");
        map.put(InterfaceC5009m.f23607F, "SHA256WITHECDSA");
        map.put(InterfaceC5009m.f23608G, "SHA384WITHECDSA");
        map.put(InterfaceC5009m.f23609I, "SHA512WITHECDSA");
        map.put(InterfaceC10920b.f43528h, "SHA1WITHRSA");
        map.put(InterfaceC10920b.f43527g, "SHA1WITHDSA");
        map.put(InterfaceC11575d.f44748X, "SHA224WITHDSA");
        map.put(InterfaceC11575d.f44749Y, "SHA256WITHDSA");
    }

    public ProvRevocationChecker(C3821a c3821a) {
        this.f33784a = new ProvCrlRevocationChecker(c3821a);
        this.f33785b = new ProvOcspRevocationChecker(this, c3821a);
    }

    @Override // y10.InterfaceC12238k
    /* JADX INFO: renamed from: a */
    public final void mo16974a(C7965d c7965d) {
        this.f33784a.mo16974a(c7965d);
        this.f33785b.mo16974a(c7965d);
    }

    @Override // java.security.cert.PKIXCertPathChecker
    public final void check(Certificate certificate, Collection collection) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certificate;
        if (!getOptions().contains(PKIXRevocationChecker.Option.ONLY_END_ENTITY) || x509Certificate.getBasicConstraints() == -1) {
            boolean zContains = getOptions().contains(PKIXRevocationChecker.Option.PREFER_CRLS);
            ProvOcspRevocationChecker provOcspRevocationChecker = this.f33785b;
            ProvCrlRevocationChecker provCrlRevocationChecker = this.f33784a;
            if (zContains) {
                try {
                    provCrlRevocationChecker.check(certificate);
                    return;
                } catch (RecoverableCertPathValidatorException e2) {
                    if (getOptions().contains(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                        throw e2;
                    }
                    provOcspRevocationChecker.check(certificate);
                    return;
                }
            }
            try {
                provOcspRevocationChecker.check(certificate);
            } catch (RecoverableCertPathValidatorException e11) {
                if (getOptions().contains(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                    throw e11;
                }
                provCrlRevocationChecker.check(certificate);
            }
        }
    }

    @Override // java.security.cert.PKIXRevocationChecker
    public final List getSoftFailExceptions() {
        this.f33785b.getClass();
        return null;
    }

    @Override // java.security.cert.PKIXCertPathChecker
    public final Set getSupportedExtensions() {
        return null;
    }

    @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
    public final void init(boolean z9) throws CertPathValidatorException {
        ProvCrlRevocationChecker provCrlRevocationChecker = this.f33784a;
        if (z9) {
            provCrlRevocationChecker.getClass();
            throw new CertPathValidatorException("forward checking not supported");
        }
        provCrlRevocationChecker.f33776b = null;
        provCrlRevocationChecker.f33777c = new Date();
        ProvOcspRevocationChecker provOcspRevocationChecker = this.f33785b;
        if (z9) {
            provOcspRevocationChecker.getClass();
            throw new CertPathValidatorException("forward checking not supported");
        }
        provOcspRevocationChecker.f33781c = null;
        provOcspRevocationChecker.f33782d = AbstractC1068h.m2669c("ocsp.enable");
        provOcspRevocationChecker.f33783e = AbstractC1068h.m2668b("ocsp.responderURL");
    }

    @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
    public final boolean isForwardCheckingSupported() {
        return false;
    }
}
