package j40;

import b50.AbstractC1064d;
import i30.C5625a;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;

/* JADX INFO: renamed from: j40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6097a implements Key, PrivateKey {

    /* JADX INFO: renamed from: a */
    public transient C5625a f27180a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f27181b;

    public final boolean equals(Object obj) {
        if (obj instanceof C6097a) {
            return AbstractC1064d.m2657r(getEncoded(), ((C6097a) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f27180a, this.f27181b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return 2490;
    }
}
