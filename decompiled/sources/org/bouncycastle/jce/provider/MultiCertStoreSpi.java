package org.bouncycastle.jce.provider;

import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreSpi;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class MultiCertStoreSpi extends CertStoreSpi {
    @Override // java.security.cert.CertStoreSpi
    public final Collection engineGetCRLs(CRLSelector cRLSelector) {
        throw null;
    }

    @Override // java.security.cert.CertStoreSpi
    public final Collection engineGetCertificates(CertSelector certSelector) {
        throw null;
    }
}
