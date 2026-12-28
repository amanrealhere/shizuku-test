package i40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import h30.C5306a;
import h30.C5307b;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: i40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5640a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C5307b f25721a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f25722b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5640a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f25721a.f24615c), AbstractC1064d.m2647h(((C5640a) obj).f25721a.f24615c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C5306a) this.f25721a.f220b).f24609a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f25721a, this.f25722b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C5307b c5307b = this.f25721a;
        C5306a c5306a = (C5306a) c5307b.f220b;
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, c5306a.m12761a(), c5307b.f24615c);
        if (bArrM2659t.length == c5306a.m12761a()) {
            return AbstractC1064d.m2664y(AbstractC1064d.m2647h(AbstractC1064d.m2647h(bArrM2659t)));
        }
        throw new IllegalArgumentException("public key length wrong for " + c5306a.f24609a + ": expected " + c5306a.m12761a() + " bytes, got " + bArrM2659t.length);
    }
}
