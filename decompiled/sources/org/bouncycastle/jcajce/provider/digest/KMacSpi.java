package org.bouncycastle.jcajce.provider.digest;

import b50.AbstractC1064d;
import c20.C1501m;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.MacSpi;
import x00.C11593c;

/* JADX INFO: loaded from: classes2.dex */
abstract class KMacSpi extends MacSpi {

    /* JADX INFO: renamed from: a */
    public final int f33389a;

    /* JADX INFO: renamed from: b */
    public final int f33390b;

    /* JADX INFO: renamed from: c */
    public C11593c f33391c;

    /* JADX INFO: renamed from: d */
    public int f33392d;

    public static class KMac128 extends KMacSpi {
        public KMac128() {
            super(128);
        }
    }

    public static class KMac256 extends KMacSpi {
        public KMac256() {
            super(256);
        }
    }

    public KMacSpi(int i11) {
        this.f33389a = i11;
        int i12 = (i11 * 2) / 8;
        this.f33390b = i12;
        this.f33391c = new C11593c(i11, new byte[0]);
        this.f33392d = i12;
    }

    @Override // javax.crypto.MacSpi
    public final byte[] engineDoFinal() {
        int i11 = this.f33392d;
        byte[] bArr = new byte[i11];
        this.f33391c.mo12729h(0, i11, bArr);
        return bArr;
    }

    @Override // javax.crypto.MacSpi
    public final int engineGetMacLength() {
        return this.f33392d;
    }

    @Override // javax.crypto.MacSpi
    public final void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (key == null) {
            throw new InvalidKeyException("key is null");
        }
        byte[] encoded = key.getEncoded();
        if (encoded == null) {
            throw new InvalidKeyException("key has no encoding");
        }
        int i11 = this.f33389a;
        if (algorithmParameterSpec == null) {
            this.f33391c = new C11593c(i11, new byte[0]);
            this.f33392d = this.f33390b;
        } else {
            if (!(algorithmParameterSpec instanceof C1501m)) {
                throw new InvalidAlgorithmParameterException("unknown parameter spec for KMAC: ".concat(algorithmParameterSpec.getClass().getName()));
            }
            C1501m c1501m = (C1501m) algorithmParameterSpec;
            this.f33391c = new C11593c(i11, AbstractC1064d.m2647h(c1501m.f6036b));
            this.f33392d = c1501m.f6035a / 8;
        }
        try {
            C11593c c11593c = this.f33391c;
            int length = encoded.length;
            byte[] bArr = new byte[length];
            System.arraycopy(encoded, 0, bArr, 0, length);
            c11593c.getClass();
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
            c11593c.f44861d = bArrM2647h;
            if (bArrM2647h.length > 255) {
                throw new IllegalArgumentException("key length must be between 0 and 2040 bits");
            }
            c11593c.f44862e = true;
            c11593c.reset();
        } catch (IllegalArgumentException e2) {
            throw ((InvalidKeyException) new InvalidKeyException(e2.getMessage()).initCause(e2));
        }
    }

    @Override // javax.crypto.MacSpi
    public final void engineReset() {
        this.f33391c.reset();
    }

    @Override // javax.crypto.MacSpi
    public final void engineUpdate(byte b9) {
        this.f33391c.mo310d(b9);
    }

    @Override // javax.crypto.MacSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33391c.mo311e(i11, i12, bArr);
    }
}
