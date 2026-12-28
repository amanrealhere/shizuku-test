package org.bouncycastle.jcajce.provider.asymmetric.mldsa;

import c10.C1397w0;
import c20.C1503o;
import g10.C5021f;
import h00.InterfaceC5238g;
import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature;

/* JADX INFO: loaded from: classes2.dex */
public class HashSignatureSpi extends BaseDeterministicOrRandomSignature {

    /* JADX INFO: renamed from: g */
    public final C5021f f33175g;

    /* JADX INFO: renamed from: h */
    public final C1397w0 f33176h;

    public static class MLDSA extends HashSignatureSpi {
        public MLDSA() {
            super(new C5021f());
        }
    }

    public static class MLDSA44 extends HashSignatureSpi {
        public MLDSA44() {
            super(new C5021f(), C1397w0.f5666g);
        }
    }

    public static class MLDSA44ExtHash extends MLDSAExtHash {
        public MLDSA44ExtHash() {
            super(C1397w0.f5666g);
        }
    }

    public static class MLDSA65 extends HashSignatureSpi {
        public MLDSA65() {
            super(new C5021f(), C1397w0.f5667h);
        }
    }

    public static class MLDSA65ExtHash extends MLDSAExtHash {
        public MLDSA65ExtHash() {
            super(C1397w0.f5667h);
        }
    }

    public static class MLDSA87 extends HashSignatureSpi {
        public MLDSA87() throws NoSuchAlgorithmException {
            super(new C5021f(), C1397w0.f5668i);
        }
    }

    public static class MLDSA87ExtHash extends MLDSAExtHash {
        public MLDSA87ExtHash() {
            super(C1397w0.f5668i);
        }
    }

    public HashSignatureSpi(C5021f c5021f) {
        this.f33175g = c5021f;
        this.f33176h = null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: b */
    public final void mo16711b(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f33175g.mo1363a(z9, interfaceC5238g);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: c */
    public final void mo16712c(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        ((java.security.SignatureSpi) this).appRandom = secureRandom;
        if (!(privateKey instanceof BCMLDSAPrivateKey)) {
            throw new InvalidKeyException("unknown private key passed to ML-DSA");
        }
        BCMLDSAPrivateKey bCMLDSAPrivateKey = (BCMLDSAPrivateKey) privateKey;
        this.f33309e = bCMLDSAPrivateKey.f33169a;
        C1397w0 c1397w0 = this.f33176h;
        if (c1397w0 != null) {
            String str = C1503o.m3347a(c1397w0.f5670b).f6044a;
            if (!str.equals(bCMLDSAPrivateKey.f33170b)) {
                throw new InvalidKeyException("signature configured for ".concat(str));
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: d */
    public void mo16713d(byte b9) {
        this.f33175g.mo1366d(b9);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: e */
    public void mo16714e(int i11, int i12, byte[] bArr) {
        this.f33175g.mo1367e(i11, i12, bArr);
    }

    @Override // java.security.SignatureSpi
    public byte[] engineSign() throws SignatureException {
        try {
            return this.f33175g.mo1373k();
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public boolean engineVerify(byte[] bArr) {
        return this.f33175g.mo1371i(bArr);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: f */
    public final void mo16715f(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof BCMLDSAPublicKey)) {
            throw new InvalidKeyException("unknown public key passed to ML-DSA");
        }
        BCMLDSAPublicKey bCMLDSAPublicKey = (BCMLDSAPublicKey) publicKey;
        this.f33309e = bCMLDSAPublicKey.f33173a;
        C1397w0 c1397w0 = this.f33176h;
        if (c1397w0 != null) {
            String str = C1503o.m3347a(c1397w0.f5670b).f6044a;
            if (!str.equals(bCMLDSAPublicKey.f33174b)) {
                throw new InvalidKeyException("signature configured for ".concat(str));
            }
        }
    }

    public static class MLDSAExtHash extends HashSignatureSpi {

        /* JADX INFO: renamed from: i */
        public final ByteArrayOutputStream f33177i;

        public MLDSAExtHash() {
            super(new C5021f());
            this.f33177i = new ByteArrayOutputStream(64);
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi, org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
        /* JADX INFO: renamed from: d */
        public final void mo16713d(byte b9) {
            this.f33177i.write(b9);
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi, org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
        /* JADX INFO: renamed from: e */
        public final void mo16714e(int i11, int i12, byte[] bArr) {
            this.f33177i.write(bArr, i11, i12);
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi, java.security.SignatureSpi
        public final byte[] engineSign() throws SignatureException {
            ByteArrayOutputStream byteArrayOutputStream = this.f33177i;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.reset();
            try {
                return this.f33175g.m12462c(byteArray);
            } catch (IllegalArgumentException e2) {
                throw new SignatureException(e2.getMessage());
            } catch (Exception e11) {
                throw new SignatureException(e11.toString());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi, java.security.SignatureSpi
        public final boolean engineVerify(byte[] bArr) throws SignatureException {
            ByteArrayOutputStream byteArrayOutputStream = this.f33177i;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.reset();
            try {
                return this.f33175g.m12464g(byteArray, bArr);
            } catch (IllegalArgumentException e2) {
                throw new SignatureException(e2.getMessage());
            }
        }

        public MLDSAExtHash(C1397w0 c1397w0) {
            super(new C5021f(), c1397w0);
            this.f33177i = new ByteArrayOutputStream(64);
        }
    }

    public HashSignatureSpi(C5021f c5021f, C1397w0 c1397w0) {
        C1503o.m3347a(c1397w0.f5670b);
        this.f33175g = c5021f;
        this.f33176h = c1397w0;
    }
}
