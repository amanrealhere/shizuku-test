package x30;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import u20.C10014a;
import u20.C10015b;

/* JADX INFO: renamed from: x30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11609b implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10015b f44977a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f44978b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C11609b) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f44977a.f40963c), AbstractC1064d.m2647h(((C11609b) obj).f44977a.f40963c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C10014a) this.f44977a.f220b).f40962a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f44977a, this.f44978b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f44977a.f40963c));
    }
}
