package h40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import e30.C4172a;
import e30.C4173b;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: h40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5314a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C4173b f24659a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f24660b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5314a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f24659a.f21269c), AbstractC1064d.m2647h(((C5314a) obj).f24659a.f21269c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C4172a) this.f24659a.f220b).f21266a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f24659a, this.f24660b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return getAlgorithm().hashCode();
    }
}
