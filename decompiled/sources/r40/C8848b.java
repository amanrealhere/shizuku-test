package r40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import s30.C9407c;

/* JADX INFO: renamed from: r40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8848b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C9407c f36923a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8848b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f36923a.f38760b), AbstractC1064d.m2647h(((C8848b) obj).f36923a.f38760b));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f36923a.f38761c.f38755a;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f36923a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f36923a.f38760b));
    }
}
