package x20;

import b50.AbstractC1064d;
import c10.AbstractC1333b;

/* JADX INFO: renamed from: x20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C11605c extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C11603a f44953b;

    /* JADX INFO: renamed from: c */
    public final byte[] f44954c;

    public C11605c(C11603a c11603a, byte[] bArr) {
        super(false);
        if (bArr.length == c11603a.f44949b) {
            this.f44953b = c11603a;
            this.f44954c = AbstractC1064d.m2647h(bArr);
        } else {
            throw new IllegalArgumentException("public key length must be " + c11603a.f44949b + ", got " + bArr.length);
        }
    }
}
