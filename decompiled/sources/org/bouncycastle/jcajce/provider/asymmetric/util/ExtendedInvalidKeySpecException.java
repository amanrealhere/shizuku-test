package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.spec.InvalidKeySpecException;

/* JADX INFO: loaded from: classes2.dex */
public class ExtendedInvalidKeySpecException extends InvalidKeySpecException {

    /* JADX INFO: renamed from: a */
    public final Exception f33317a;

    public ExtendedInvalidKeySpecException(Exception exc, String str) {
        super(str);
        this.f33317a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f33317a;
    }
}
