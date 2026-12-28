package org.bouncycastle.jcajce.provider.util;

import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: classes2.dex */
public class BadBlockException extends BadPaddingException {

    /* JADX INFO: renamed from: a */
    public final Throwable f33703a;

    public BadBlockException(Exception exc, String str) {
        super(str);
        this.f33703a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f33703a;
    }
}
