package p40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p410qz.C8783q;
import p578y9.AbstractC12565p0;
import r30.C8836b;

/* JADX INFO: renamed from: p40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8121a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C8783q f34367a;

    /* JADX INFO: renamed from: b */
    public transient C8836b f34368b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC8804x f34369c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8121a)) {
            return false;
        }
        C8121a c8121a = (C8121a) obj;
        return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f34368b.f36844c), AbstractC1064d.m2647h(c8121a.f34368b.f36844c)) & this.f34367a.m18033x(c8121a.f34367a);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C8836b c8836b = this.f34368b;
            String str = c8836b.f36843b;
            return AbstractC12565p0.m22087a(c8836b, this.f34369c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f34367a.f36700a);
    }
}
