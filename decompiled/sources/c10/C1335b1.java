package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import w00.C10894a;

/* JADX INFO: renamed from: c10.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1335b1 extends AbstractC0084a {

    /* JADX INFO: renamed from: H */
    public final byte[] f5477H;

    /* JADX INFO: renamed from: L */
    public final int f5478L;

    /* JADX INFO: renamed from: c */
    public final byte[] f5479c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5480d;

    /* JADX INFO: renamed from: e */
    public final byte[] f5481e;

    /* JADX INFO: renamed from: f */
    public final byte[] f5482f;

    /* JADX INFO: renamed from: s */
    public final byte[] f5483s;

    public C1335b1(C1332a1 c1332a1, byte[] bArr, C1338c1 c1338c1) {
        super((Object) c1332a1, true);
        C10894a c10894aM20284c = C10894a.m20284c(c1332a1);
        if (bArr.length == 64) {
            byte[][] bArrM20288b = c10894aM20284c.m20288b(AbstractC1064d.m2659t(0, 32, bArr), AbstractC1064d.m2659t(32, bArr.length, bArr));
            this.f5479c = bArrM20288b[2];
            this.f5480d = bArrM20288b[3];
            this.f5481e = bArrM20288b[4];
            this.f5482f = bArrM20288b[0];
            this.f5483s = bArrM20288b[1];
            this.f5477H = bArrM20288b[5];
        } else {
            int i11 = c10894aM20284c.f43439h;
            int i12 = c10894aM20284c.f43438g;
            this.f5479c = AbstractC1064d.m2659t(0, i11, bArr);
            int i13 = c10894aM20284c.f43439h;
            this.f5482f = AbstractC1064d.m2659t(i13, (i13 + i12) - 32, bArr);
            int i14 = (i12 - 32) + i13;
            int i15 = i14 + 32;
            this.f5483s = AbstractC1064d.m2659t(i14, i15, bArr);
            int i16 = i14 + 64;
            this.f5480d = AbstractC1064d.m2659t(i15, i16, bArr);
            this.f5481e = AbstractC1064d.m2659t(i16, i14 + 96, bArr);
            this.f5477H = null;
        }
        m3046a();
        if (c1338c1 != null && (!AbstractC1064d.m2657r(this.f5482f, c1338c1.f5486c) || !AbstractC1064d.m2657r(this.f5483s, c1338c1.f5487d))) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        this.f5478L = this.f5477H != null ? 0 : 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m3046a() {
        C10894a c10894aM20284c = C10894a.m20284c((C1332a1) this.f220b);
        byte[] encoded = getEncoded();
        int i11 = c10894aM20284c.f43433b;
        int i12 = i11 * 384;
        int i13 = i11 * 768;
        if (i13 + 96 != encoded.length) {
            throw new IllegalArgumentException("'encoding' has invalid length");
        }
        byte[] bArr = new byte[32];
        C10894a.m20286e(encoded, i12, i12 + 32, bArr, 0);
        if (!AbstractC1064d.m2656q(bArr, 32, 0, encoded, i13 + 32)) {
            throw new IllegalArgumentException("'encoding' fails hash check");
        }
    }

    public final byte[] getEncoded() {
        return AbstractC1064d.m2655p(new byte[][]{this.f5479c, this.f5482f, this.f5483s, this.f5480d, this.f5481e});
    }

    public C1335b1(C1332a1 c1332a1, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        super((Object) c1332a1, true);
        this.f5479c = AbstractC1064d.m2647h(bArr);
        this.f5480d = AbstractC1064d.m2647h(bArr2);
        this.f5481e = AbstractC1064d.m2647h(bArr3);
        this.f5482f = AbstractC1064d.m2647h(bArr4);
        this.f5483s = AbstractC1064d.m2647h(bArr5);
        this.f5477H = AbstractC1064d.m2647h(bArr6);
        this.f5478L = 0;
        m3046a();
    }
}
