package f40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c30.C1527a;
import c30.C1529c;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: f40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4564b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1529c f22460a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4564b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f22460a.f6230c), AbstractC1064d.m2647h(((C4564b) obj).f22460a.f6230c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C1527a) this.f22460a.f220b).f6226a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f22460a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f22460a.f6230c));
    }
}
