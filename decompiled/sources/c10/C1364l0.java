package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import v00.C10632a;

/* JADX INFO: renamed from: c10.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1364l0 extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f5564c;

    public C1364l0(C1358j0 c1358j0, byte[] bArr) {
        super((Object) c1358j0, false);
        if (bArr.length != C10632a.m19945b(c1358j0).f42475e) {
            throw new IllegalArgumentException("'publicKey' has invalid length");
        }
        this.f5564c = AbstractC1064d.m2647h(bArr);
    }
}
