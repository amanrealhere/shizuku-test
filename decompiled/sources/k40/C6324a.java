package k40;

import b50.AbstractC1064d;
import j30.C6037b;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: k40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6324a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C6037b f27944a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f27945b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6324a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f27944a.f26980c), AbstractC1064d.m2647h(((C6324a) obj).f27944a.f26980c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NTRU";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f27944a, this.f27945b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return 2407049;
    }
}
