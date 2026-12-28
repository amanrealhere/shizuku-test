package org.bouncycastle.jce.provider;

import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.util.HashSet;
import java.util.List;
import y10.C12236i;
import y10.C12237j;
import y10.InterfaceC12235h;

/* JADX INFO: loaded from: classes2.dex */
abstract class PKIXCRLUtil {
    /* JADX INFO: renamed from: a */
    public static void m16960a(HashSet hashSet, C12237j c12237j, List list) throws AnnotatedException {
        AnnotatedException annotatedException = null;
        boolean z9 = false;
        for (Object obj : list) {
            if (obj instanceof InterfaceC12235h) {
                hashSet.addAll(((CrlCache.LocalCRLStore) ((InterfaceC12235h) obj)).m16957e(c12237j));
            } else {
                try {
                    hashSet.addAll(((CertStore) obj).getCRLs(new C12236i(c12237j)));
                } catch (CertStoreException e2) {
                    annotatedException = new AnnotatedException(e2, "Exception searching in X.509 CRL store.");
                }
            }
            z9 = true;
        }
        if (!z9 && annotatedException != null) {
            throw annotatedException;
        }
    }
}
