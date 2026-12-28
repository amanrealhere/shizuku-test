package org.bouncycastle.jce.provider;

import java.security.cert.CRLException;

/* JADX INFO: loaded from: classes2.dex */
class ExtCRLException extends CRLException {

    /* JADX INFO: renamed from: a */
    public Exception f33754a;

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f33754a;
    }
}
