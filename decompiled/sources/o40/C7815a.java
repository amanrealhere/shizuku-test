package o40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import q30.C8504b;

/* JADX INFO: renamed from: o40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7815a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C8504b f32633a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f32634b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7815a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f32633a.f36065b), AbstractC1064d.m2647h(((C7815a) obj).f32633a.f36065b));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(this.f32633a.f36066c.f36062a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f32633a, this.f32634b).getEncoded();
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
