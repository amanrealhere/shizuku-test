package org.bouncycastle.jce.provider;

/* JADX INFO: loaded from: classes2.dex */
public class AnnotatedException extends Exception {

    /* JADX INFO: renamed from: a */
    public final Throwable f33719a;

    public AnnotatedException(Exception exc, String str) {
        super(str);
        this.f33719a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f33719a;
    }
}
