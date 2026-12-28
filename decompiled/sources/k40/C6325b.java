package k40;

import b50.AbstractC1064d;
import j30.C6038c;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: k40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6325b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C6038c f27946a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6325b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f27946a.f26981c), AbstractC1064d.m2647h(((C6325b) obj).f27946a.f26981c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NTRU";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f27946a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f27946a.f26981c));
    }
}
