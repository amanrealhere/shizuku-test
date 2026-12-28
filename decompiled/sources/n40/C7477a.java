package n40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import o30.C7791a;
import o30.C7792b;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: n40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7477a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C7792b f31290a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f31291b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7477a) {
            return AbstractC1064d.m2657r(this.f31290a.getEncoded(), ((C7477a) obj).f31290a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(this.f31290a.f32579b.f32572a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f31290a, this.f31291b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C7792b c7792b = this.f31290a;
        C7791a c7791a = c7792b.f32579b;
        byte[] bArr = c7792b.f32580c;
        byte[] bArr2 = c7792b.f32581d;
        if (bArr == null || bArr2 == null) {
            throw new NullPointerException("hASeed and y must not be null");
        }
        if (bArr.length != c7791a.f32578g) {
            throw new IllegalArgumentException("hASeed length mismatch");
        }
        if (bArr2.length == c7791a.f32574c - c7791a.f32575d) {
            return AbstractC1064d.m2664y(AbstractC1064d.m2652m(AbstractC1064d.m2647h(bArr), AbstractC1064d.m2647h(bArr2)));
        }
        throw new IllegalArgumentException("y length mismatch");
    }
}
