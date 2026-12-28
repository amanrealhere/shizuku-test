package org.bouncycastle.jce.provider;

import f00.C4469b;
import g20.InterfaceC5041h;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.InterfaceC8753g;
import p599yz.C12921t;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class JCERSAPrivateKey implements RSAPrivateKey, InterfaceC5041h {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f33755a = BigInteger.valueOf(0);

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        throw null;
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        throw null;
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        throw null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        throw null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        C4469b c4469b = new C4469b(InterfaceC12916o.f47729N0, C8799v0.f36735b);
        BigInteger bigInteger = f33755a;
        return KeyUtil.m16758a(c4469b, new C12921t(null, bigInteger, null, bigInteger, bigInteger, bigInteger, bigInteger, bigInteger));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAKey
    public final BigInteger getModulus() {
        return null;
    }

    @Override // java.security.interfaces.RSAPrivateKey
    public final BigInteger getPrivateExponent() {
        return null;
    }

    public int hashCode() {
        throw null;
    }
}
