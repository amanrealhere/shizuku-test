package z30;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import v20.C10655b;
import v20.C10656c;

/* JADX INFO: renamed from: z30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12988a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10656c f47999a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f48000b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12988a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f47999a.f42558c), AbstractC1064d.m2647h(((C12988a) obj).f47999a.f42558c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C10655b) this.f47999a.f220b).f42555a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f47999a, this.f48000b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C10656c c10656c = this.f47999a;
        C10655b c10655b = (C10655b) c10656c.f220b;
        byte[] bArrM19994a = c10656c.m19994a();
        if (bArrM19994a.length == c10655b.f42557c.m19993a()) {
            return AbstractC1064d.m2664y(AbstractC1064d.m2647h(AbstractC1064d.m2647h(bArrM19994a)));
        }
        throw new IllegalArgumentException("'publicKey' has invalid length");
    }
}
