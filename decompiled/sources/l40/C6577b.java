package l40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import x40.C11616c;

/* JADX INFO: renamed from: l40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6577b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C11616c f28749a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6577b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f28749a.f44995c), AbstractC1064d.m2647h(((C6577b) obj).f28749a.f44995c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Picnic";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f28749a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f28749a.f44995c));
    }
}
