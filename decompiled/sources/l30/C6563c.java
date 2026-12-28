package l30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: l30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6563c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f28730c;

    /* JADX INFO: renamed from: d */
    public final byte[] f28731d;

    public C6563c(C6561a c6561a, byte[] bArr) {
        super((Object) c6561a, false);
        if (bArr.length != c6561a.f28725a) {
            throw new IllegalArgumentException("'encoding' has invalid length");
        }
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, 32, bArr);
        this.f28730c = bArrM2659t;
        this.f28731d = AbstractC1064d.m2659t(bArrM2659t.length, bArr.length, bArr);
    }
}
