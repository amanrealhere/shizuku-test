package d40;

import a30.C0085b;
import a30.C0087d;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: d40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3925b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C0087d f20514a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3925b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f20514a.f231c), AbstractC1064d.m2647h(((C3925b) obj).f20514a.f231c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C0085b) this.f20514a.f220b).f224a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f20514a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f20514a.f231c));
    }
}
