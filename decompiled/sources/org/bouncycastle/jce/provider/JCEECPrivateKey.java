package org.bouncycastle.jce.provider;

import b50.AbstractC1071k;
import g20.InterfaceC5035b;
import g20.InterfaceC5041h;
import h20.C5288e;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: loaded from: classes2.dex */
public class JCEECPrivateKey implements ECPrivateKey, InterfaceC5035b, InterfaceC5041h {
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

    public final boolean equals(Object obj) {
        if (obj instanceof JCEECPrivateKey) {
            throw null;
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return null;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        Object obj = null;
        obj.getClass();
        throw null;
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // g20.InterfaceC5034a
    public final C5288e getParameters() {
        return null;
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return null;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public final BigInteger getS() {
        return null;
    }

    public final int hashCode() {
        return ECUtil.m16749i(null, ((BouncyCastleProviderConfiguration) BouncyCastleProvider.f33728c).mo16807b());
    }

    @Override // g20.InterfaceC5035b
    /* JADX INFO: renamed from: m */
    public final BigInteger mo12514m() {
        return null;
    }

    public final String toString() {
        String str = AbstractC1071k.f4808a;
        throw null;
    }
}
