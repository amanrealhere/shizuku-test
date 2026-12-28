package z40;

import b50.AbstractC1064d;
import c10.C1383r1;

/* JADX INFO: renamed from: z40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12993c extends AbstractC12991a {

    /* JADX INFO: renamed from: c */
    public final C1383r1 f48045c;

    /* JADX INFO: renamed from: d */
    public final C1383r1 f48046d;

    public C12993c(C12992b c12992b, byte[] bArr) {
        super(c12992b, true);
        int iM12096b = c12992b.f48044c.m12096b();
        int i11 = iM12096b * 4;
        if (bArr.length != i11) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i12 = iM12096b * 2;
        this.f48045c = new C1383r1(7, AbstractC1064d.m2659t(0, iM12096b, bArr), AbstractC1064d.m2659t(iM12096b, i12, bArr));
        int i13 = iM12096b * 3;
        this.f48046d = new C1383r1(6, AbstractC1064d.m2659t(i12, i13, bArr), AbstractC1064d.m2659t(i13, i11, bArr));
    }

    public final byte[] getEncoded() {
        C1383r1 c1383r1 = this.f48045c;
        byte[] bArr = c1383r1.f5638b;
        byte[] bArr2 = c1383r1.f5639c;
        C1383r1 c1383r2 = this.f48046d;
        return AbstractC1064d.m2655p(new byte[][]{bArr, bArr2, c1383r2.f5638b, c1383r2.f5639c});
    }

    public C12993c(C12992b c12992b, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(c12992b, true);
        this.f48045c = new C1383r1(7, bArr, bArr2);
        this.f48046d = new C1383r1(6, bArr3, bArr4);
    }
}
