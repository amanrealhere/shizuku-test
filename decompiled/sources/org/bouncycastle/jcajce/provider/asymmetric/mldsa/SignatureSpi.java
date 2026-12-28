package org.bouncycastle.jcajce.provider.asymmetric.mldsa;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1397w0;
import c10.C1403y0;
import c20.C1503o;
import f00.C4478f0;
import g10.C5025j;
import h00.C5258q;
import h00.InterfaceC5238g;
import h10.C5272a;
import j10.AbstractC5989e;
import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import l00.C6489h0;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureSpi extends BaseDeterministicOrRandomSignature {

    /* JADX INFO: renamed from: g */
    public final C5025j f33186g;

    /* JADX INFO: renamed from: h */
    public final C1397w0 f33187h;

    public static class MLDSA extends SignatureSpi {
        public MLDSA() {
            super(new C5025j());
        }
    }

    public static class MLDSA44 extends SignatureSpi {
        public MLDSA44() {
            super(new C5025j(), C1397w0.f5663d);
        }
    }

    public static class MLDSA65 extends SignatureSpi {
        public MLDSA65() {
            super(new C5025j(), C1397w0.f5664e);
        }
    }

    public static class MLDSA87 extends SignatureSpi {
        public MLDSA87() throws NoSuchAlgorithmException {
            super(new C5025j(), C1397w0.f5665f);
        }
    }

    public static class MLDSACalcMu extends SignatureSpi {
        public MLDSACalcMu() {
            super(new C5025j());
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi, java.security.SignatureSpi
        public final byte[] engineSign() throws SignatureException {
            try {
                C5025j c5025j = this.f33186g;
                C5272a c5272a = c5025j.f23703d;
                C6489h0 c6489h0 = c5025j.f23704e;
                c5272a.getClass();
                byte[] bArr = new byte[64];
                c6489h0.mo12729h(0, 64, bArr);
                c5025j.m12468c();
                return bArr;
            } catch (Exception e2) {
                throw new SignatureException(e2.toString());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi, java.security.SignatureSpi
        public final boolean engineVerify(byte[] bArr) {
            C5025j c5025j = this.f33186g;
            c5025j.getClass();
            if (bArr.length != 64) {
                throw new C5258q("mu value must be 64 bytes");
            }
            byte[] bArr2 = new byte[64];
            c5025j.f23703d.f24468b.mo11225c(0, bArr2);
            boolean zM2657r = AbstractC1064d.m2657r(bArr2, bArr);
            c5025j.m12468c();
            return zM2657r;
        }
    }

    public static class MLDSAExtMu extends SignatureSpi {

        /* JADX INFO: renamed from: i */
        public final ByteArrayOutputStream f33188i;

        public MLDSAExtMu() {
            super(new C5025j());
            this.f33188i = new ByteArrayOutputStream(64);
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi, org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
        /* JADX INFO: renamed from: d */
        public final void mo16713d(byte b9) {
            this.f33188i.write(b9);
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi, org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
        /* JADX INFO: renamed from: e */
        public final void mo16714e(int i11, int i12, byte[] bArr) {
            this.f33188i.write(bArr, i11, i12);
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi, java.security.SignatureSpi
        public final byte[] engineSign() throws SignatureException {
            ByteArrayOutputStream byteArrayOutputStream = this.f33188i;
            try {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.reset();
                return this.f33186g.m12467b(byteArray);
            } catch (C5258q e2) {
                throw new SignatureException(e2.getMessage());
            } catch (Exception e11) {
                throw new SignatureException(e11.toString());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi, java.security.SignatureSpi
        public final boolean engineVerify(byte[] bArr) throws SignatureException {
            ByteArrayOutputStream byteArrayOutputStream = this.f33188i;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.reset();
            try {
                return this.f33186g.m12469f(byteArray, bArr);
            } catch (C5258q e2) {
                throw new SignatureException(e2.getMessage());
            }
        }
    }

    public SignatureSpi(C5025j c5025j) {
        this.f33186g = c5025j;
        this.f33187h = null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: b */
    public final void mo16711b(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f33186g.mo1363a(z9, interfaceC5238g);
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
        C1397w0 c1397w0 = this.f33187h;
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
        this.f33186g.mo1366d(b9);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: e */
    public void mo16714e(int i11, int i12, byte[] bArr) {
        this.f33186g.mo1367e(i11, i12, bArr);
    }

    @Override // java.security.SignatureSpi
    public byte[] engineSign() throws SignatureException {
        try {
            return this.f33186g.mo1373k();
        } catch (Exception e2) {
            throw new SignatureException(e2.toString());
        }
    }

    @Override // java.security.SignatureSpi
    public boolean engineVerify(byte[] bArr) {
        return this.f33186g.mo1371i(bArr);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: f */
    public final void mo16715f(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCMLDSAPublicKey) {
            this.f33309e = ((BCMLDSAPublicKey) publicKey).f33173a;
        } else {
            try {
                AbstractC1333b abstractC1333bM13700a = AbstractC5989e.m13700a(C4478f0.m11895q(publicKey.getEncoded()));
                this.f33309e = abstractC1333bM13700a;
                publicKey = new BCMLDSAPublicKey((C1403y0) abstractC1333bM13700a);
            } catch (Exception unused) {
                throw new InvalidKeyException("unknown public key passed to ML-DSA");
            }
        }
        C1397w0 c1397w0 = this.f33187h;
        if (c1397w0 != null) {
            String str = C1503o.m3347a(c1397w0.f5670b).f6044a;
            if (!str.equals(publicKey.getAlgorithm())) {
                throw new InvalidKeyException("signature configured for ".concat(str));
            }
        }
    }

    public SignatureSpi(C5025j c5025j, C1397w0 c1397w0) {
        C1503o.m3347a(c1397w0.f5670b);
        this.f33186g = c5025j;
        this.f33187h = c1397w0;
    }
}
