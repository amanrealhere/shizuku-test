package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import w00.C10894a;

/* JADX INFO: renamed from: c10.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1338c1 extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f5486c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5487d;

    public C1338c1(C1332a1 c1332a1, byte[] bArr) {
        super((Object) c1332a1, false);
        C10894a c10894aM20284c = C10894a.m20284c(c1332a1);
        if (bArr.length != c10894aM20284c.f43438g) {
            throw new IllegalArgumentException("'encoding' has invalid length");
        }
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, bArr.length - 32, bArr);
        this.f5486c = bArrM2659t;
        this.f5487d = AbstractC1064d.m2659t(bArr.length - 32, bArr.length, bArr);
        if (!c10894aM20284c.m20287a(bArrM2659t)) {
            throw new IllegalArgumentException("Modulus check failed for ML-KEM public key");
        }
    }

    public final byte[] getEncoded() {
        return AbstractC1064d.m2652m(this.f5486c, this.f5487d);
    }

    public C1338c1(C1332a1 c1332a1, byte[] bArr, byte[] bArr2) {
        super((Object) c1332a1, false);
        C10894a c10894aM20284c = C10894a.m20284c(c1332a1);
        if (bArr.length != c10894aM20284c.f43434c) {
            throw new IllegalArgumentException("'t' has invalid length");
        }
        if (bArr2.length != 32) {
            throw new IllegalArgumentException("'rho' has invalid length");
        }
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
        this.f5486c = bArrM2647h;
        this.f5487d = AbstractC1064d.m2647h(bArr2);
        if (!c10894aM20284c.m20287a(bArrM2647h)) {
            throw new IllegalArgumentException("Modulus check failed for ML-KEM public key");
        }
    }
}
