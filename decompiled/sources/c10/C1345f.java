package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import u00.C9994b;

/* JADX INFO: renamed from: c10.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1345f extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f5517c;

    public C1345f(C1339d c1339d, byte[] bArr) {
        super((Object) c1339d, false);
        if (bArr.length != C9994b.m19269c(c1339d).m19276d()) {
            throw new IllegalArgumentException("'publicKey' has invalid length");
        }
        this.f5517c = AbstractC1064d.m2647h(bArr);
    }
}
