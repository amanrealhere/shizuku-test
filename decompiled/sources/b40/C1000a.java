package b40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import x20.C11604b;

/* JADX INFO: renamed from: b40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1000a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C11604b f4154a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f4155b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1000a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f4154a.f44952c), AbstractC1064d.m2647h(((C1000a) obj).f4154a.f44952c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(this.f4154a.f44951b.f44948a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f4154a, this.f4155b).getEncoded();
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
