package i40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import h30.C5306a;
import h30.C5308c;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: i40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5641b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C5308c f25723a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5641b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f25723a.f24616c), AbstractC1064d.m2647h(((C5641b) obj).f25723a.f24616c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C5306a) this.f25723a.f220b).f24609a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f25723a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f25723a.f24616c));
    }
}
