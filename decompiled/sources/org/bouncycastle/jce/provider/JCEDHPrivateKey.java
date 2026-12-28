package org.bouncycastle.jce.provider;

import g20.InterfaceC5041h;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class JCEDHPrivateKey implements DHPrivateKey, InterfaceC5041h {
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

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C8783q c8783q = InterfaceC12916o.f47729N0;
            throw null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // javax.crypto.interfaces.DHKey
    public final DHParameterSpec getParams() {
        return null;
    }

    @Override // javax.crypto.interfaces.DHPrivateKey
    public final BigInteger getX() {
        return null;
    }
}
