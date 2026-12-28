package b40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import x20.C11605c;

/* JADX INFO: renamed from: b40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1001b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C11605c f4156a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1001b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f4156a.f44954c), AbstractC1064d.m2647h(((C1001b) obj).f4156a.f44954c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(this.f4156a.f44953b.f44948a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f4156a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f4156a.f44954c));
    }
}
