package f40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c30.C1527a;
import c30.C1528b;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: f40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4563a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1528b f22458a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f22459b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4563a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f22458a.f6229c), AbstractC1064d.m2647h(((C4563a) obj).f22458a.f6229c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C1527a) this.f22458a.f220b).f6226a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f22458a, this.f22459b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, ((C1527a) this.f22458a.f220b).f6227b, AbstractC1064d.m2647h(this.f22458a.f6229c));
        if (bArrM2659t.length == ((C1527a) this.f22458a.f220b).f6227b) {
            return AbstractC1064d.m2664y(AbstractC1064d.m2647h(AbstractC1064d.m2647h(bArrM2659t)));
        }
        throw new IllegalArgumentException("'pk' has invalid length");
    }
}
