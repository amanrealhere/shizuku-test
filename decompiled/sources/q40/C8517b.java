package q40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1383r1;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import p578y9.AbstractC12583q0;
import z40.C12992b;
import z40.C12994d;

/* JADX INFO: renamed from: q40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8517b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C12994d f36093a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8517b)) {
            return false;
        }
        C1383r1 c1383r1 = this.f36093a.f48047c;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c1383r1.f5638b, c1383r1.f5639c);
        C1383r1 c1383r2 = ((C8517b) obj).f36093a.f48047c;
        return Arrays.equals(bArrM2652m, AbstractC1064d.m2652m(c1383r2.f5638b, c1383r2.f5639c));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS+-".concat(AbstractC1071k.m2680h(((C12992b) this.f36093a.f48004b).f48043b));
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f36093a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        C1383r1 c1383r1 = this.f36093a.f48047c;
        return AbstractC1064d.m2664y(AbstractC1064d.m2652m(c1383r1.f5638b, c1383r1.f5639c));
    }
}
