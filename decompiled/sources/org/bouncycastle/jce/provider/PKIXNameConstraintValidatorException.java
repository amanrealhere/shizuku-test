package org.bouncycastle.jce.provider;

import f00.C4506y;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXNameConstraintValidatorException extends Exception {

    /* JADX INFO: renamed from: a */
    public final C4506y f33767a;

    public PKIXNameConstraintValidatorException(String str, C4506y c4506y) {
        super(str);
        this.f33767a = c4506y;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f33767a;
    }
}
