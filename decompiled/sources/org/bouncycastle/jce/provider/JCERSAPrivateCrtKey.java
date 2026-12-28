package org.bouncycastle.jce.provider;

import b50.AbstractC1071k;
import f00.C4469b;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p410qz.C8799v0;
import p599yz.C12921t;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class JCERSAPrivateCrtKey extends JCERSAPrivateKey implements RSAPrivateCrtKey {
    @Override // org.bouncycastle.jce.provider.JCERSAPrivateKey
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RSAPrivateCrtKey) {
            throw null;
        }
        return false;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getCrtCoefficient() {
        return null;
    }

    @Override // org.bouncycastle.jce.provider.JCERSAPrivateKey, java.security.Key
    public final byte[] getEncoded() {
        return KeyUtil.m16758a(new C4469b(InterfaceC12916o.f47729N0, C8799v0.f36735b), new C12921t(null, null, null, null, null, null, null, null));
    }

    @Override // org.bouncycastle.jce.provider.JCERSAPrivateKey, java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeExponentP() {
        return null;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeExponentQ() {
        return null;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeP() {
        return null;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPrimeQ() {
        return null;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public final BigInteger getPublicExponent() {
        return null;
    }

    @Override // org.bouncycastle.jce.provider.JCERSAPrivateKey
    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RSA Private CRT Key");
        sb2.append(AbstractC1071k.f4808a);
        sb2.append("            modulus: ");
        throw null;
    }
}
