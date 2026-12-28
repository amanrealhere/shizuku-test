package n40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import o30.C7793c;
import p578y9.AbstractC12583q0;

/* JADX INFO: renamed from: n40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7478b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C7793c f31292a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7478b)) {
            return false;
        }
        C7793c c7793c = this.f31292a;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c7793c.f32586c, c7793c.f32587d);
        C7793c c7793c2 = ((C7478b) obj).f31292a;
        return Arrays.equals(bArrM2652m, AbstractC1064d.m2652m(c7793c2.f32586c, c7793c2.f32587d));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(this.f31292a.f32585b.f32572a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12583q0.m22121a(this.f31292a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        C7793c c7793c = this.f31292a;
        return AbstractC1064d.m2664y(AbstractC1064d.m2652m(c7793c.f32586c, c7793c.f32587d));
    }
}
