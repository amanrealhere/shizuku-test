package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1071k;
import c10.C1368m1;
import f00.C4469b;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p410qz.C8799v0;
import p599yz.C12922u;
import p599yz.InterfaceC12916o;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCRSAPublicKey implements RSAPublicKey, InterfaceC12962a {

    /* JADX INFO: renamed from: e */
    public static final C4469b f33228e = new C4469b(InterfaceC12916o.f47729N0, C8799v0.f36735b);

    /* JADX INFO: renamed from: a */
    public BigInteger f33229a;

    /* JADX INFO: renamed from: b */
    public BigInteger f33230b;

    /* JADX INFO: renamed from: c */
    public transient C4469b f33231c;

    /* JADX INFO: renamed from: d */
    public transient C1368m1 f33232d;

    public BCRSAPublicKey(C4469b c4469b, C1368m1 c1368m1) {
        this.f33231c = c4469b;
        this.f33229a = c1368m1.f5571b;
        this.f33230b = c1368m1.f5572c;
        this.f33232d = c1368m1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPublicKey)) {
            return false;
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) obj;
        return this.f33229a.equals(rSAPublicKey.getModulus()) && this.f33230b.equals(rSAPublicKey.getPublicExponent());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33231c.f21996a.m18033x(InterfaceC12916o.f47745V0) ? "RSASSA-PSS" : "RSA";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        return KeyUtil.m16759b(this.f33231c, new C12922u(this.f33229a, this.f33230b));
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.RSAKey
    public final BigInteger getModulus() {
        return this.f33229a;
    }

    @Override // java.security.interfaces.RSAPublicKey
    public final BigInteger getPublicExponent() {
        return this.f33230b;
    }

    public final int hashCode() {
        return this.f33230b.hashCode() ^ this.f33229a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RSA Public Key [");
        String str = AbstractC1071k.f4808a;
        sb2.append(RSAUtil.m16722b(this.f33229a));
        sb2.append("],[");
        sb2.append(RSAUtil.m16721a(this.f33230b));
        sb2.append("]");
        sb2.append(str);
        sb2.append("        modulus: ");
        sb2.append(this.f33229a.toString(16));
        sb2.append(str);
        sb2.append("public exponent: ");
        sb2.append(this.f33230b.toString(16));
        sb2.append(str);
        return sb2.toString();
    }
}
