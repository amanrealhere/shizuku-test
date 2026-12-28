package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1398w1;
import c10.C1404y1;
import f00.C4478f0;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import o10.InterfaceC7769a;
import z10.InterfaceC12964c;

/* JADX INFO: loaded from: classes2.dex */
public class BCXDHPublicKey implements InterfaceC12964c, PublicKey {

    /* JADX INFO: renamed from: a */
    public final transient AbstractC1333b f33082a;

    public BCXDHPublicKey(AbstractC1333b abstractC1333b) {
        this.f33082a = abstractC1333b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PublicKey) {
            return Arrays.equals(((PublicKey) obj).getEncoded(), getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        if (AbstractC1068h.m2669c("org.bouncycastle.emulate.oracle")) {
            return "XDH";
        }
        return this.f33082a instanceof C1404y1 ? "X448" : "X25519";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f33082a instanceof C1404y1) {
            byte[] bArr = KeyFactorySpi.f33095c;
            byte[] bArr2 = new byte[bArr.length + 56];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            C1404y1 c1404y1 = (C1404y1) this.f33082a;
            System.arraycopy(c1404y1.f5687b, 0, bArr2, bArr.length, 56);
            return bArr2;
        }
        byte[] bArr3 = KeyFactorySpi.f33096d;
        byte[] bArr4 = new byte[bArr3.length + 32];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        C1398w1 c1398w1 = (C1398w1) this.f33082a;
        System.arraycopy(c1398w1.f5672b, 0, bArr4, bArr3.length, 32);
        return bArr4;
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(getEncoded());
    }

    public final String toString() {
        return Utils.m16703b("Public Key", getAlgorithm(), this.f33082a);
    }

    public BCXDHPublicKey(C4478f0 c4478f0) {
        byte[] bArrM17955E = c4478f0.f22023b.m17955E();
        this.f33082a = InterfaceC7769a.f32525b.m18033x(c4478f0.f22022a.f21996a) ? new C1404y1(bArrM17955E) : new C1398w1(bArrM17955E);
    }

    public BCXDHPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        AbstractC1333b c1398w1;
        int length = bArr.length;
        if (!Utils.m16702a(bArr, bArr2)) {
            throw new InvalidKeySpecException("raw key data not recognised");
        }
        if (bArr2.length - length == 56) {
            c1398w1 = new C1404y1(bArr2, length);
        } else {
            if (bArr2.length - length != 32) {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            c1398w1 = new C1398w1(bArr2, length);
        }
        this.f33082a = c1398w1;
    }
}
