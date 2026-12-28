package org.bouncycastle.jce.provider;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
public class X509CRLObject extends X509CRL {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f33805a = 0;

    @Override // java.security.cert.X509CRL
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X509CRL)) {
            return false;
        }
        if (!(obj instanceof X509CRLObject)) {
            return super.equals(obj);
        }
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final Set getCriticalExtensionOIDs() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getEncoded() {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final byte[] getExtensionValue(String str) {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final Principal getIssuerDN() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final X500Principal getIssuerX500Principal() {
        try {
            throw null;
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509CRL
    public final Date getNextUpdate() {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final Set getNonCriticalExtensionOIDs() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final Set getRevokedCertificates() {
        new HashSet();
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final String getSigAlgName() {
        return null;
    }

    @Override // java.security.cert.X509CRL
    public final String getSigAlgOID() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getSigAlgParams() {
        return null;
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getSignature() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final byte[] getTBSCertList() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final Date getThisUpdate() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final int getVersion() {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final boolean hasUnsupportedCriticalExtension() {
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final int hashCode() {
        return 0;
    }

    @Override // java.security.cert.CRL
    public final boolean isRevoked(Certificate certificate) {
        if (certificate.getType().equals("X.509")) {
            throw null;
        }
        throw new RuntimeException("X.509 CRL used with non X.509 Cert");
    }

    @Override // java.security.cert.CRL
    public final String toString() {
        String str = AbstractC1071k.f4808a;
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final void verify(PublicKey publicKey) throws NoSuchAlgorithmException {
        try {
            Signature.getInstance((String) null, "BC");
            throw null;
        } catch (Exception unused) {
            Signature.getInstance(null);
            throw null;
        }
    }

    @Override // java.security.cert.X509CRL
    public final void verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        if (str != null) {
            Signature.getInstance((String) null, str);
            throw null;
        }
        Signature.getInstance(null);
        throw null;
    }

    @Override // java.security.cert.X509CRL
    public final void verify(PublicKey publicKey, Provider provider) throws NoSuchAlgorithmException {
        if (provider != null) {
            Signature.getInstance((String) null, provider);
            throw null;
        }
        Signature.getInstance(null);
        throw null;
    }
}
