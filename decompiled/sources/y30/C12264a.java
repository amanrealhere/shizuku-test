package y30;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import w40.C10930a;
import w40.C10931b;

/* JADX INFO: renamed from: y30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12264a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C10931b f46484a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f46485b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12264a)) {
            return false;
        }
        C10931b c10931b = this.f46484a;
        byte[] bArrM2653n = AbstractC1064d.m2653n(c10931b.f43558c, c10931b.f43559d, c10931b.f43560e);
        C10931b c10931b2 = ((C12264a) obj).f46484a;
        return AbstractC1064d.m2657r(bArrM2653n, AbstractC1064d.m2653n(c10931b2.f43558c, c10931b2.f43559d, c10931b2.f43560e));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return AbstractC1071k.m2680h(((C10930a) this.f46484a.f220b).f43556a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f46484a, this.f46485b).getEncoded();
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
