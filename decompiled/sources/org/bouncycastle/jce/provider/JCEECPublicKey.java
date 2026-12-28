package org.bouncycastle.jce.provider;

import b50.AbstractC1071k;
import g20.InterfaceC5036c;
import h20.C5288e;
import j20.AbstractC6013p;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;

/* JADX INFO: loaded from: classes2.dex */
public class JCEECPublicKey implements ECPublicKey, InterfaceC5036c {
    public final boolean equals(Object obj) {
        if (obj instanceof JCEECPublicKey) {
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
        throw null;
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // g20.InterfaceC5034a
    public final C5288e getParameters() {
        return null;
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return null;
    }

    @Override // g20.InterfaceC5036c
    public final AbstractC6013p getQ() {
        throw null;
    }

    @Override // java.security.interfaces.ECPublicKey
    public final ECPoint getW() {
        EC5Util.m16734e(null);
        throw null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        String str = AbstractC1071k.f4808a;
        throw null;
    }
}
