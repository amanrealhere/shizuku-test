package y30;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import w40.C10930a;
import w40.C10932c;

/* JADX INFO: renamed from: y30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12265b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10932c f46486a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12265b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f46486a.f43561c), AbstractC1064d.m2647h(((C12265b) obj).f46486a.f43561c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C10930a) this.f46486a.f220b).f43556a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f46486a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f46486a.f43561c));
    }
}
