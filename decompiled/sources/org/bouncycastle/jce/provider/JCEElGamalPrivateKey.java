package org.bouncycastle.jce.provider;

import g20.InterfaceC5038e;
import g20.InterfaceC5041h;
import h20.C5291h;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class JCEElGamalPrivateKey implements InterfaceC5038e, DHPrivateKey, InterfaceC5041h {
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
        return "ElGamal";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        C8783q c8783q = InterfaceC10920b.f43521a;
        throw null;
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // g20.InterfaceC5037d
    public final C5291h getParameters() {
        return null;
    }

    @Override // javax.crypto.interfaces.DHKey
    public final DHParameterSpec getParams() {
        throw null;
    }

    @Override // g20.InterfaceC5038e, javax.crypto.interfaces.DHPrivateKey
    public final BigInteger getX() {
        return null;
    }
}
