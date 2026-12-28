package e40;

import b30.C0990a;
import b30.C0991b;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: e40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4190a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C0991b f21299a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f21300b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4190a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f21299a.f4130c), AbstractC1064d.m2647h(((C4190a) obj).f21299a.f4130c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C0990a) this.f21299a.f220b).f4128a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f21299a, this.f21300b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return getAlgorithm().hashCode();
    }
}
