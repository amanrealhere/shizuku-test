package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import v00.C10632a;

/* JADX INFO: renamed from: c10.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1361k0 extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f5558c;

    public C1361k0(C1358j0 c1358j0, byte[] bArr) {
        super((Object) c1358j0, true);
        if (bArr.length != C10632a.m19945b(c1358j0).f42474d) {
            throw new IllegalArgumentException("'privateKey' has invalid length");
        }
        this.f5558c = AbstractC1064d.m2647h(bArr);
    }
}
