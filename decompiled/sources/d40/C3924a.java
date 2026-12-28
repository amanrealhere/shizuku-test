package d40;

import a30.C0085b;
import a30.C0086c;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: d40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3924a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C0086c f20512a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f20513b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3924a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f20512a.f230c), AbstractC1064d.m2647h(((C3924a) obj).f20512a.f230c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C0085b) this.f20512a.f220b).f224a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f20512a, this.f20513b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, ((C0085b) this.f20512a.f220b).f228e, AbstractC1064d.m2647h(this.f20512a.f230c));
        if (bArrM2659t.length == ((C0085b) this.f20512a.f220b).f228e) {
            return AbstractC1064d.m2664y(AbstractC1064d.m2647h(AbstractC1064d.m2647h(bArrM2659t)));
        }
        throw new IllegalArgumentException("'p' has invalid length");
    }
}
