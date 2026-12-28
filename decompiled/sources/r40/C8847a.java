package r40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import s30.C9406b;
import v40.C10685a;

/* JADX INFO: renamed from: r40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8847a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C9406b f36921a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f36922b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8847a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f36921a.f38758b), AbstractC1064d.m2647h(((C8847a) obj).f36921a.f38758b));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f36921a.f38759c.f38755a;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f36921a, this.f36922b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return ((C10685a) C10685a.f42671a.get(AbstractC1071k.m2677e(this.f36921a.f38759c.f38755a))).hashCode();
    }
}
