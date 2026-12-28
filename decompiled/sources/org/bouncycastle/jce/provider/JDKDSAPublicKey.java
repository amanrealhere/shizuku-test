package org.bouncycastle.jce.provider;

import b50.AbstractC1071k;
import g00.InterfaceC5009m;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import p410qz.C8768l;
import p410qz.C8783q;

/* JADX INFO: loaded from: classes2.dex */
public class JDKDSAPublicKey implements DSAPublicKey {
    public final boolean equals(Object obj) {
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        ((DSAPublicKey) obj).getY();
        throw null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C8783q c8783q = InterfaceC5009m.f23643x;
            new C8768l((BigInteger) null);
            throw null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.DSAKey
    public final DSAParams getParams() {
        return null;
    }

    @Override // java.security.interfaces.DSAPublicKey
    public final BigInteger getY() {
        return null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DSA Public Key");
        sb2.append(AbstractC1071k.f4808a);
        sb2.append("            y: ");
        throw null;
    }
}
