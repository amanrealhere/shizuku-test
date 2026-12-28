package org.bouncycastle.jce.provider;

import b50.AbstractC1071k;
import f00.C4469b;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p410qz.C8799v0;
import p599yz.C12922u;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class JCERSAPublicKey implements RSAPublicKey {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPublicKey)) {
            return false;
        }
        ((RSAPublicKey) obj).getModulus();
        throw null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        return KeyUtil.m16759b(new C4469b(InterfaceC12916o.f47729N0, C8799v0.f36735b), new C12922u(null, null));
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.RSAKey
    public final BigInteger getModulus() {
        return null;
    }

    @Override // java.security.interfaces.RSAPublicKey
    public final BigInteger getPublicExponent() {
        return null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RSA Public Key");
        sb2.append(AbstractC1071k.f4808a);
        sb2.append("            modulus: ");
        throw null;
    }
}
