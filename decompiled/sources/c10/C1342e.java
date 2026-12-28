package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import u00.C9994b;

/* JADX INFO: renamed from: c10.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C1342e extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f5513c;

    public C1342e(C1339d c1339d, byte[] bArr) {
        super((Object) c1339d, true);
        int length = bArr.length;
        C9994b c9994bM19269c = C9994b.m19269c(c1339d);
        if (length != (c9994bM19269c.f40875a / 8) + 12800 + c9994bM19269c.f40877c + 40) {
            throw new IllegalArgumentException("'privateKey' has invalid length");
        }
        this.f5513c = AbstractC1064d.m2647h(bArr);
    }
}
