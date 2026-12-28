package j40;

import b50.AbstractC1064d;
import i30.C5626b;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: j40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6098b implements Key, PublicKey {

    /* JADX INFO: renamed from: a */
    public transient C5626b f27182a;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C6098b)) {
            return false;
        }
        return Arrays.equals(AbstractC1064d.m2647h(this.f27182a.f25689b), AbstractC1064d.m2647h(((C6098b) obj).f27182a.f25689b));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f27182a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f27182a.f25689b));
    }
}
