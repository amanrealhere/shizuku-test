package org.bouncycastle.jce.provider;

import b50.AbstractC1071k;
import java.math.BigInteger;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
public class X509CRLEntryObject extends X509CRLEntry {

    /* JADX INFO: renamed from: a */
    public int f33803a;

    /* JADX INFO: renamed from: b */
    public boolean f33804b;

    @Override // java.security.cert.X509CRLEntry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CRLEntryObject) {
            throw null;
        }
        return super.equals(this);
    }

    @Override // java.security.cert.X509CRLEntry
    public final X500Principal getCertificateIssuer() {
        return null;
    }

    @Override // java.security.cert.X509Extension
    public final Set getCriticalExtensionOIDs() {
        throw null;
    }

    @Override // java.security.cert.X509CRLEntry
    public final byte[] getEncoded() {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final byte[] getExtensionValue(String str) {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final Set getNonCriticalExtensionOIDs() {
        throw null;
    }

    @Override // java.security.cert.X509CRLEntry
    public final Date getRevocationDate() {
        throw null;
    }

    @Override // java.security.cert.X509CRLEntry
    public final BigInteger getSerialNumber() {
        throw null;
    }

    @Override // java.security.cert.X509CRLEntry
    public final boolean hasExtensions() {
        throw null;
    }

    @Override // java.security.cert.X509Extension
    public final boolean hasUnsupportedCriticalExtension() {
        throw null;
    }

    @Override // java.security.cert.X509CRLEntry
    public final int hashCode() {
        if (!this.f33804b) {
            this.f33803a = super.hashCode();
            this.f33804b = true;
        }
        return this.f33803a;
    }

    @Override // java.security.cert.X509CRLEntry
    public final String toString() {
        String str = AbstractC1071k.f4808a;
        throw null;
    }
}
