package q40;

import b50.AbstractC1064d;
import c10.C1383r1;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import p410qz.AbstractC8804x;
import p578y9.AbstractC12565p0;
import z40.C12992b;
import z40.C12993c;

/* JADX INFO: renamed from: q40.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8516a implements PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C12993c f36091a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f36092b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8516a) {
            return AbstractC1064d.m2657r(this.f36091a.getEncoded(), ((C8516a) obj).f36091a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS+";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC12565p0.m22087a(this.f36091a, this.f36092b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C12993c c12993c = this.f36091a;
        C12992b c12992b = (C12992b) c12993c.f48004b;
        C1383r1 c1383r1 = c12993c.f48046d;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c1383r1.f5638b, c1383r1.f5639c);
        int iM12096b = c12992b.f48044c.m12096b();
        int i11 = iM12096b * 2;
        if (bArrM2652m.length == i11) {
            return AbstractC1064d.m2664y(AbstractC1064d.m2652m(AbstractC1064d.m2659t(0, iM12096b, bArrM2652m), AbstractC1064d.m2659t(iM12096b, i11, bArrM2652m)));
        }
        throw new IllegalArgumentException("public key encoding does not match parameters");
    }
}
