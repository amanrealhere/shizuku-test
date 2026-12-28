package org.bouncycastle.jce.provider;

import java.security.cert.CRLSelector;
import java.security.cert.CertSelector;
import java.security.cert.CertStoreSpi;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class CertStoreCollectionSpi extends CertStoreSpi {
    @Override // java.security.cert.CertStoreSpi
    public final Collection engineGetCRLs(CRLSelector cRLSelector) {
        new ArrayList();
        throw null;
    }

    @Override // java.security.cert.CertStoreSpi
    public final Collection engineGetCertificates(CertSelector certSelector) {
        new ArrayList();
        throw null;
    }
}
