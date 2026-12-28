package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: c10.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1386s1 extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final C1383r1 f5648c;

    /* JADX INFO: renamed from: d */
    public final C1383r1 f5649d;

    public C1386s1(C1380q1 c1380q1, byte[] bArr) {
        super((Object) c1380q1, true);
        int iM3053c = c1380q1.f5629b.m3053c();
        int i11 = iM3053c * 4;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i12 = iM3053c * 2;
        this.f5648c = new C1383r1(1, AbstractC1064d.m2659t(0, iM3053c, bArr), AbstractC1064d.m2659t(iM3053c, i12, bArr));
        int i13 = iM3053c * 3;
        this.f5649d = new C1383r1(0, AbstractC1064d.m2659t(i12, i13, bArr), AbstractC1064d.m2659t(i13, i11, bArr));
    }

    public final byte[] getEncoded() {
        C1383r1 c1383r1 = this.f5648c;
        byte[] bArr = c1383r1.f5638b;
        byte[] bArr2 = c1383r1.f5639c;
        C1383r1 c1383r2 = this.f5649d;
        return AbstractC1064d.m2655p(new byte[][]{bArr, bArr2, c1383r2.f5638b, c1383r2.f5639c});
    }

    public C1386s1(C1380q1 c1380q1, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super((Object) c1380q1, true);
        this.f5648c = new C1383r1(1, bArr, bArr2);
        this.f5649d = new C1383r1(0, bArr3, bArr4);
    }
}
