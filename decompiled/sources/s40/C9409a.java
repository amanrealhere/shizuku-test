package s40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import t30.C9713b;

/* JADX INFO: renamed from: s40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9409a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C9713b f38764a;

    /* JADX INFO: renamed from: b */
    public transient String f38765b;

    /* JADX INFO: renamed from: c */
    public transient byte[] f38766c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC8804x f38767d;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9409a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f38764a.f40098c), AbstractC1064d.m2647h(((C9409a) obj).f38764a.f40098c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f38765b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f38766c == null) {
            try {
                this.f38766c = AbstractC12565p0.m22087a(this.f38764a, this.f38767d).getEncoded();
            } catch (IOException unused) {
                return null;
            }
        }
        return AbstractC1064d.m2647h(this.f38766c);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return this.f38765b.hashCode();
    }
}
