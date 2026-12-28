package org.bouncycastle.jce.provider;

import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreSpi;
import java.security.cert.X509CertSelector;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class X509LDAPCertStoreSpi extends CertStoreSpi {
    @Override // java.security.cert.CertStoreSpi
    public final Collection engineGetCRLs(CRLSelector cRLSelector) {
        throw null;
    }

    @Override // java.security.cert.CertStoreSpi
    public final Collection engineGetCertificates(CertSelector certSelector) throws CertStoreException {
        if (!(certSelector instanceof X509CertSelector)) {
            throw new CertStoreException("selector is not a X509CertSelector");
        }
        new HashSet();
        throw null;
    }
}
