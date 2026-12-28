package g40;

import b50.AbstractC1064d;
import d30.AbstractC3852g;
import d30.C3847b;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: g40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5051a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient AbstractC3852g f23779a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f23780b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5051a)) {
            return false;
        }
        try {
            return AbstractC1064d.m2657r(this.f23779a.getEncoded(), ((C5051a) obj).f23779a.getEncoded());
        } catch (IOException e2) {
            throw AbstractC1064d.m2614B(e2, "unable to perform equals");
        }
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f23779a, this.f23780b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        try {
            return AbstractC1064d.m2664y(((C3847b) this.f23779a).m11230b().getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }
}
