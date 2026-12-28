package h40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import e30.C4172a;
import e30.C4174c;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: h40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5315b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C4174c f24661a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5315b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f24661a.f21270c), AbstractC1064d.m2647h(((C5315b) obj).f24661a.f21270c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C4172a) this.f24661a.f220b).f21266a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f24661a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f24661a.f21270c));
    }
}
