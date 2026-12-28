package c10;

import a30.AbstractC0084a;
import b50.AbstractC1064d;
import h10.C5272a;

/* JADX INFO: renamed from: c10.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1403y0 extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f5685c;

    /* JADX INFO: renamed from: d */
    public final byte[] f5686d;

    public C1403y0(C1397w0 c1397w0, byte[] bArr) {
        super((Object) c1397w0, false);
        if (bArr.length != (C5272a.m12745d(c1397w0, null).f24472f * 320) + 32) {
            throw new IllegalArgumentException("'encoding' has invalid length");
        }
        this.f5685c = AbstractC1064d.m2659t(0, 32, bArr);
        this.f5686d = AbstractC1064d.m2659t(32, bArr.length, bArr);
    }

    public final byte[] getEncoded() {
        return AbstractC1064d.m2652m(this.f5685c, this.f5686d);
    }

    public C1403y0(C1397w0 c1397w0, byte[] bArr, byte[] bArr2) {
        super((Object) c1397w0, false);
        if (bArr == null) {
            throw new NullPointerException("rho cannot be null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("t1 cannot be null");
        }
        this.f5685c = AbstractC1064d.m2647h(bArr);
        this.f5686d = AbstractC1064d.m2647h(bArr2);
    }
}
