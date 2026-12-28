package org.bouncycastle.jce.provider;

import g00.InterfaceC5009m;
import g20.InterfaceC5041h;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.util.Enumeration;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: loaded from: classes2.dex */
public class JDKDSAPrivateKey implements DSAPrivateKey, InterfaceC5041h {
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
        if (obj instanceof DSAPrivateKey) {
            throw null;
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C8783q c8783q = InterfaceC5009m.f23643x;
            throw null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.DSAKey
    public final DSAParams getParams() {
        return null;
    }

    @Override // java.security.interfaces.DSAPrivateKey
    public final BigInteger getX() {
        return null;
    }

    public final int hashCode() {
        return 0;
    }
}
