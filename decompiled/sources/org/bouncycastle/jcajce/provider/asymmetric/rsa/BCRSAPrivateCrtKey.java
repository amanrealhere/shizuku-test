package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1062b;
import b50.AbstractC1071k;
import c10.C1371n1;
import f00.C4469b;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p599yz.C12921t;

/* JADX INFO: loaded from: classes2.dex */
public class BCRSAPrivateCrtKey extends BCRSAPrivateKey implements RSAPrivateCrtKey {

    /* JADX INFO: renamed from: H */
    public BigInteger f33216H;

    /* JADX INFO: renamed from: L */
    public BigInteger f33217L;

    /* JADX INFO: renamed from: M */
    public BigInteger f33218M;

    /* JADX INFO: renamed from: Q */
    public BigInteger f33219Q;

    /* JADX INFO: renamed from: X */
    public BigInteger f33220X;

    /* JADX INFO: renamed from: s */
    public BigInteger f33221s;

    public BCRSAPrivateCrtKey(C4469b c4469b, C1371n1 c1371n1) {
        super(c4469b, c1371n1);
        this.f33221s = c1371n1.f5580e;
        this.f33216H = c1371n1.f5581f;
        this.f33217L = c1371n1.f5582s;
        this.f33218M = c1371n1.f5577H;
        this.f33219Q = c1371n1.f5578L;
        this.f33220X = c1371n1.f5579M;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey
    public final boolean equals(Object obj) {
        BigInteger bigInteger = this.f33217L;
        BigInteger bigInteger2 = this.f33216H;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPrivateCrtKey)) {
            return false;
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) obj;
        int iMax = Math.max((this.f33223a.bitLength() + 7) / 8, (rSAPrivateCrtKey.getModulus().bitLength() + 7) / 8);
        int iMax2 = Math.max((bigInteger2.bitLength() + 7) / 8, (rSAPrivateCrtKey.getPrimeP().bitLength() + 7) / 8);
        int iMax3 = Math.max((bigInteger.bitLength() + 7) / 8, (rSAPrivateCrtKey.getPrimeQ().bitLength() + 7) / 8);
        if (this.f33223a.equals(rSAPrivateCrtKey.getModulus()) && this.f33221s.equals(rSAPrivateCrtKey.getPublicExponent())) {
            if (AbstractC1062b.m2603a(iMax2, this.f33220X, rSAPrivateCrtKey.getCrtCoefficient()) & AbstractC1062b.m2603a(iMax3, bigInteger, rSAPrivateCrtKey.getPrimeQ()) & AbstractC1062b.m2603a(iMax2, bigInteger2, rSAPrivateCrtKey.getPrimeP()) & AbstractC1062b.m2603a(iMax, this.f33224b, rSAPrivateCrtKey.getPrivateExponent()) & AbstractC1062b.m2603a(iMax2, this.f33218M, rSAPrivateCrtKey.getPrimeExponentP()) & AbstractC1062b.m2603a(iMax3, this.f33219Q, rSAPrivateCrtKey.getPrimeExponentQ())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getCrtCoefficient() {
        return this.f33220X;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey, java.security.Key
    public final byte[] getEncoded() {
        return KeyUtil.m16758a(this.f33225c, new C12921t(this.f33223a, this.f33221s, this.f33224b, this.f33216H, this.f33217L, this.f33218M, this.f33219Q, this.f33220X));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey, java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeExponentP() {
        return this.f33218M;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeExponentQ() {
        return this.f33219Q;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeP() {
        return this.f33216H;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeQ() {
        return this.f33217L;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPublicExponent() {
        return this.f33221s;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey
    public final int hashCode() {
        return (this.f33221s.hashCode() * 37) + this.f33223a.hashCode();
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RSA Private CRT Key [");
        String str = AbstractC1071k.f4808a;
        sb2.append(RSAUtil.m16722b(this.f33223a));
        sb2.append("],[");
        BigInteger bigInteger = this.f33221s;
        sb2.append(RSAUtil.m16721a(bigInteger));
        sb2.append("]");
        sb2.append(str);
        sb2.append("             modulus: ");
        sb2.append(this.f33223a.toString(16));
        sb2.append(str);
        sb2.append("     public exponent: ");
        sb2.append(bigInteger.toString(16));
        sb2.append(str);
        return sb2.toString();
    }

    public BCRSAPrivateCrtKey(C4469b c4469b, C12921t c12921t) {
        super(c4469b, new C1371n1(c12921t.f47806b, c12921t.f47807c, c12921t.f47808d, c12921t.f47809e, c12921t.f47810f, c12921t.f47811s, c12921t.f47802H, c12921t.f47803L, false));
        this.f33223a = c12921t.f47806b;
        this.f33221s = c12921t.f47807c;
        this.f33224b = c12921t.f47808d;
        this.f33216H = c12921t.f47809e;
        this.f33217L = c12921t.f47810f;
        this.f33218M = c12921t.f47811s;
        this.f33219Q = c12921t.f47802H;
        this.f33220X = c12921t.f47803L;
    }
}
