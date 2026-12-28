package k30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: k30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6323c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f27943c;

    public C6323c(C6321a c6321a, byte[] bArr) {
        super((Object) c6321a, false);
        if (bArr.length != c6321a.f27940a) {
            throw new IllegalArgumentException("'p' has invalid length");
        }
        this.f27943c = AbstractC1064d.m2647h(bArr);
    }
}
