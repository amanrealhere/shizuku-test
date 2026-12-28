package o40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import q30.C8505c;

/* JADX INFO: renamed from: o40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7816b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C8505c f32635a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7816b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f32635a.f36067b), AbstractC1064d.m2647h(((C7816b) obj).f32635a.f36067b));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(this.f32635a.f36068c.f36062a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f32635a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f32635a.f36067b));
    }
}
