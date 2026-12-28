package e40;

import b30.C0990a;
import b30.C0992c;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: e40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4191b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C0992c f21301a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4191b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f21301a.f4131c), AbstractC1064d.m2647h(((C4191b) obj).f21301a.f4131c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C0990a) this.f21301a.f220b).f4128a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f21301a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f21301a.f4131c));
    }
}
