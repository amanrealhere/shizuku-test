package n30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: n30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7469c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f31267c;

    public C7469c(C7467a c7467a, byte[] bArr) {
        super((Object) c7467a, false);
        if (bArr.length != c7467a.f31265a.f1921b) {
            throw new IllegalArgumentException("'publicKey' has invalid length");
        }
        this.f31267c = AbstractC1064d.m2647h(bArr);
    }
}
