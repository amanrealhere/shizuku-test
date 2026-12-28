package l40;

import b50.AbstractC1064d;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import x40.C11615b;

/* JADX INFO: renamed from: l40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6576a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C11615b f28747a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f28748b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6576a) {
            return AbstractC1064d.m2657r(AbstractC1064d.m2647h(this.f28747a.f44994c), AbstractC1064d.m2647h(((C6576a) obj).f28747a.f44994c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Picnic";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f28747a, this.f28748b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f28747a.f44994c);
        int length = (bArrM2647h.length - 1) / 3;
        int i11 = length * 2;
        byte[] bArr = new byte[i11 + 1];
        bArr[0] = bArrM2647h[0];
        System.arraycopy(bArrM2647h, length + 1, bArr, 1, i11);
        Object obj = this.f28747a.f220b;
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(AbstractC1064d.m2647h(bArr)));
    }
}
