package z30;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import v20.C10655b;
import v20.C10657d;

/* JADX INFO: renamed from: z30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12989b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10657d f48001a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12989b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f48001a.f42559c), AbstractC1064d.m2647h(((C12989b) obj).f48001a.f42559c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C10655b) this.f48001a.f220b).f42555a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f48001a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f48001a.f42559c));
    }
}
