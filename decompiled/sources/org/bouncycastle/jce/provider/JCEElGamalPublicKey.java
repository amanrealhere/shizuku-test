package org.bouncycastle.jce.provider;

import g20.InterfaceC5039f;
import h20.C5291h;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import p410qz.C8783q;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class JCEElGamalPublicKey implements InterfaceC5039f, DHPublicKey {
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
        return "X.509";
    }

    @Override // g20.InterfaceC5037d
    public final C5291h getParameters() {
        return null;
    }

    @Override // javax.crypto.interfaces.DHKey
    public final DHParameterSpec getParams() {
        throw null;
    }

    @Override // g20.InterfaceC5039f, javax.crypto.interfaces.DHPublicKey
    public final BigInteger getY() {
        return null;
    }
}
