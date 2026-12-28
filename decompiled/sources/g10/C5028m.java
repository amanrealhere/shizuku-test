package g10;

import b50.AbstractC1062b;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: g10.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5028m implements InterfaceC5017b {

    /* JADX INFO: renamed from: c */
    public static final BigInteger f23723c = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a */
    public BigInteger f23724a;

    /* JADX INFO: renamed from: b */
    public SecureRandom f23725b;

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public final BigInteger mo2241a() {
        int iBitLength = this.f23724a.bitLength();
        while (true) {
            BigInteger bigIntegerM2606d = AbstractC1062b.m2606d(iBitLength, this.f23725b);
            if (!bigIntegerM2606d.equals(f23723c) && bigIntegerM2606d.compareTo(this.f23724a) < 0) {
                return bigIntegerM2606d;
            }
        }
    }

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: b */
    public final boolean mo2243b() {
        return false;
    }

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: k */
    public final void mo2260k(BigInteger bigInteger, SecureRandom secureRandom) {
        this.f23724a = bigInteger;
        this.f23725b = secureRandom;
    }

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: n */
    public final void mo2264n(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        throw new IllegalStateException("Operation not supported");
    }
}
