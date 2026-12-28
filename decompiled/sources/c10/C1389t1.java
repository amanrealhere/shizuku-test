package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: c10.t1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1389t1 extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f5654c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5655d;

    public C1389t1(C1380q1 c1380q1, byte[] bArr) {
        super((Object) c1380q1, false);
        int iM3053c = c1380q1.f5629b.m3053c();
        int i11 = iM3053c * 2;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f5654c = AbstractC1064d.m2659t(0, iM3053c, bArr);
        this.f5655d = AbstractC1064d.m2659t(iM3053c, i11, bArr);
    }
}
