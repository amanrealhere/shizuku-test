package g30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: g30.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5046d extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f23773c;

    /* JADX INFO: renamed from: d */
    public final byte[] f23774d;

    public C5046d(C5044b c5044b, byte[] bArr) {
        super((Object) c5044b, false);
        C5043a c5043a = c5044b.f23765b;
        if (bArr.length != c5043a.f23759e) {
            throw new IllegalArgumentException("'encoding' has invalid length");
        }
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, bArr.length - 32, bArr);
        this.f23773c = bArrM2659t;
        this.f23774d = AbstractC1064d.m2659t(bArr.length - 32, bArr.length, bArr);
        if (!c5043a.m12518a(bArrM2659t)) {
            throw new IllegalArgumentException("Modulus check failed for ML-KEM public key");
        }
    }

    public C5046d(C5044b c5044b, byte[] bArr, byte[] bArr2) {
        super((Object) c5044b, false);
        C5043a c5043a = c5044b.f23765b;
        if (bArr.length != c5043a.f23757c) {
            throw new IllegalArgumentException("'t' has invalid length");
        }
        if (bArr2.length != 32) {
            throw new IllegalArgumentException("'rho' has invalid length");
        }
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
        this.f23773c = bArrM2647h;
        this.f23774d = AbstractC1064d.m2647h(bArr2);
        if (!c5043a.m12518a(bArrM2647h)) {
            throw new IllegalArgumentException("Modulus check failed for ML-KEM public key");
        }
    }
}
