package org.bouncycastle.jcajce.provider.asymmetric.frodokem;

import b50.AbstractC1064d;
import c10.C1358j0;
import c10.C1361k0;
import c10.C1364l0;
import j10.AbstractC5987c;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import v00.C10632a;

/* JADX INFO: loaded from: classes2.dex */
public class BCFrodoKEMPrivateKey implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1361k0 f33132a;

    /* JADX INFO: renamed from: b */
    public transient String f33133b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCFrodoKEMPrivateKey) {
            return AbstractC1064d.m2657r(getEncoded(), ((BCFrodoKEMPrivateKey) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33133b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC5987c.m13697a(this.f33132a, null).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C10632a c10632aM19945b = C10632a.m19945b((C1358j0) this.f33132a.f220b);
        C1361k0 c1361k0 = this.f33132a;
        int i11 = ((C1358j0) c1361k0.f220b).f5554f / 8;
        return new BCFrodoKEMPublicKey(new C1364l0((C1358j0) this.f33132a.f220b, AbstractC1064d.m2659t(i11, c10632aM19945b.f42475e + i11, AbstractC1064d.m2647h(c1361k0.f5558c)))).hashCode();
    }
}
