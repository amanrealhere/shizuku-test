package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1331a0;
import c10.C1337c0;
import f00.C4478f0;
import java.security.Key;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import o10.InterfaceC7769a;
import p20.AbstractC8115e;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCEdDSAPublicKey implements InterfaceC12962a, Key, PublicKey {

    /* JADX INFO: renamed from: a */
    public final transient AbstractC1333b f33076a;

    public BCEdDSAPublicKey(AbstractC1333b abstractC1333b) {
        this.f33076a = abstractC1333b;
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
            return "EdDSA";
        }
        return this.f33076a instanceof C1337c0 ? "Ed448" : "Ed25519";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f33076a instanceof C1337c0) {
            byte[] bArr = KeyFactorySpi.f33097e;
            byte[] bArr2 = new byte[bArr.length + 57];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            C1337c0 c1337c0 = (C1337c0) this.f33076a;
            AbstractC8115e.m17243o(c1337c0.f5485b, bArr2, bArr.length);
            return bArr2;
        }
        byte[] bArr3 = KeyFactorySpi.f33098f;
        byte[] bArr4 = new byte[bArr3.length + 32];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        C1331a0 c1331a0 = (C1331a0) this.f33076a;
        AbstractC8115e.m17244p(c1331a0.f5468b, bArr4, bArr3.length);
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
        return Utils.m16703b("Public Key", getAlgorithm(), this.f33076a);
    }

    public BCEdDSAPublicKey(C4478f0 c4478f0) {
        byte[] bArrM17955E = c4478f0.f22023b.m17955E();
        this.f33076a = InterfaceC7769a.f32527d.m18033x(c4478f0.f22022a.f21996a) ? new C1337c0(bArrM17955E) : new C1331a0(bArrM17955E);
    }

    public BCEdDSAPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        AbstractC1333b c1331a0;
        int length = bArr.length;
        if (!Utils.m16702a(bArr, bArr2)) {
            throw new InvalidKeySpecException("raw key data not recognised");
        }
        if (bArr2.length - length == 57) {
            c1331a0 = new C1337c0(bArr2, length);
        } else {
            if (bArr2.length - length != 32) {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            c1331a0 = new C1331a0(bArr2, length);
        }
        this.f33076a = c1331a0;
    }
}
