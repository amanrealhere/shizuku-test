package org.bouncycastle.jcajce.provider.asymmetric.cmce;

import b50.AbstractC1064d;
import c10.C1342e;
import j10.AbstractC5987c;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes2.dex */
public class BCCMCEPrivateKey implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1342e f32817a;

    /* JADX INFO: renamed from: b */
    public transient String f32818b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCCMCEPrivateKey) {
            return AbstractC1064d.m2657r(getEncoded(), ((BCCMCEPrivateKey) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f32818b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC5987c.m13697a(this.f32817a, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return this.f32818b.hashCode();
    }
}
