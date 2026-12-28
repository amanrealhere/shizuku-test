package org.bouncycastle.jce.provider;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import f00.C4498q;
import g20.InterfaceC5041h;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: loaded from: classes2.dex */
public class X509CertificateObject extends X509Certificate implements InterfaceC5041h {
    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final void checkValidity() {
        new Date().getTime();
        throw null;
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        throw null;
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        throw null;
    }

    @Override // java.security.cert.Certificate
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Certificate)) {
            return false;
        }
        try {
            throw null;
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    @Override // java.security.cert.X509Certificate
    public final int getBasicConstraints() {
        return -1;
    }

    @Override // java.security.cert.X509Extension
    public final Set getCriticalExtensionOIDs() {
        throw null;
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final List getExtendedKeyUsage() {
        C8783q c8783q = C4498q.f22105d;
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final byte[] getExtensionValue(String str) {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final Collection getIssuerAlternativeNames() {
        C8783q c8783q = C4498q.f22105d;
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final Principal getIssuerDN() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getIssuerUniqueID() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final X500Principal getIssuerX500Principal() {
        try {
            throw null;
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getKeyUsage() {
        return null;
    }

    @Override // java.security.cert.X509Extension
    public final Set getNonCriticalExtensionOIDs() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final Date getNotAfter() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final Date getNotBefore() {
        throw null;
    }

    @Override // java.security.cert.Certificate
    public final PublicKey getPublicKey() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final BigInteger getSerialNumber() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final String getSigAlgName() {
        if (Security.getProvider("BC") != null) {
            throw null;
        }
        Provider[] providers = Security.getProviders();
        if (providers.length == 0) {
            throw null;
        }
        Provider provider = providers[0];
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final String getSigAlgOID() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getSigAlgParams() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getSignature() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final Collection getSubjectAlternativeNames() {
        C8783q c8783q = C4498q.f22105d;
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final Principal getSubjectDN() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getSubjectUniqueID() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final X500Principal getSubjectX500Principal() {
        try {
            throw null;
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getTBSCertificate() {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final int getVersion() {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final boolean hasUnsupportedCriticalExtension() {
        throw null;
    }

    @Override // java.security.cert.Certificate
    public final synchronized int hashCode() {
        return 0;
    }

    @Override // java.security.cert.Certificate
    public final String toString() {
        String str = AbstractC1071k.f4808a;
        throw null;
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey) {
        throw null;
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey, String str) {
        throw null;
    }

    @Override // java.security.cert.X509Certificate
    public final void checkValidity(Date date) {
        date.getTime();
        throw null;
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public final void verify(PublicKey publicKey, Provider provider) {
        throw null;
    }
}
