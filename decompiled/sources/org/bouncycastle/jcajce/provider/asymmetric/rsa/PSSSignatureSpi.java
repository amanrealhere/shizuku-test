package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import c10.C1347f1;
import c10.C1368m1;
import com.samsung.android.security.keystore.AttestationUtils;
import d20.C3821a;
import g10.C5026k;
import h00.C5240h;
import h00.InterfaceC5263v;
import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import o00.C7761z;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class PSSSignatureSpi extends SignatureSpi {

    /* JADX INFO: renamed from: b */
    public AlgorithmParameters f33258b;

    /* JADX INFO: renamed from: c */
    public PSSParameterSpec f33259c;

    /* JADX INFO: renamed from: d */
    public final PSSParameterSpec f33260d;

    /* JADX INFO: renamed from: e */
    public final C7761z f33261e;

    /* JADX INFO: renamed from: f */
    public InterfaceC5263v f33262f;

    /* JADX INFO: renamed from: g */
    public Object f33263g;

    /* JADX INFO: renamed from: h */
    public int f33264h;

    /* JADX INFO: renamed from: i */
    public byte f33265i;

    /* JADX INFO: renamed from: j */
    public final boolean f33266j;

    /* JADX INFO: renamed from: k */
    public C1368m1 f33267k;

    /* JADX INFO: renamed from: l */
    public SecureRandom f33268l;

    /* JADX INFO: renamed from: m */
    public C5026k f33269m;

    /* JADX INFO: renamed from: a */
    public final C3821a f33257a = new C3821a();

    /* JADX INFO: renamed from: n */
    public boolean f33270n = true;

    public static class NullPssDigest implements InterfaceC5263v {

        /* JADX INFO: renamed from: a */
        public ByteArrayOutputStream f33271a;

        /* JADX INFO: renamed from: b */
        public Object f33272b;

        /* JADX INFO: renamed from: c */
        public boolean f33273c;

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: b */
        public final String mo11224b() {
            return "NULL";
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: c */
        public final int mo11225c(int i11, byte[] bArr) {
            ?? r1 = this.f33272b;
            byte[] byteArray = this.f33271a.toByteArray();
            if (this.f33273c) {
                System.arraycopy(byteArray, 0, bArr, i11, byteArray.length);
            } else {
                r1.mo11227e(0, byteArray.length, byteArray);
                r1.mo11225c(i11, bArr);
            }
            reset();
            this.f33273c = !this.f33273c;
            return byteArray.length;
        }

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: d */
        public final void mo11226d(byte b9) {
            this.f33271a.write(b9);
        }

        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: e */
        public final void mo11227e(int i11, int i12, byte[] bArr) {
            this.f33271a.write(bArr, i11, i12);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [h00.v, java.lang.Object] */
        @Override // h00.InterfaceC5263v
        /* JADX INFO: renamed from: i */
        public final int mo11228i() {
            return this.f33272b.mo11228i();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [h00.v, java.lang.Object] */
        @Override // h00.InterfaceC5263v
        public final void reset() {
            this.f33271a.reset();
            this.f33272b.reset();
        }
    }

    public static class PSSwithRSA extends PSSSignatureSpi {
        public PSSwithRSA() {
            super(new C7761z(), null, false);
        }
    }

    public static class SHA1withRSA extends PSSSignatureSpi {
        public SHA1withRSA() {
            super(new C7761z(), PSSParameterSpec.DEFAULT, false);
        }
    }

    public static class SHA1withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA1withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA1", "SHAKE128", null, 20, 1), false);
        }
    }

    public static class SHA1withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA1withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA1", "SHAKE256", null, 20, 1), false);
        }
    }

    public static class SHA224withRSA extends PSSSignatureSpi {
        public SHA224withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA-224", "MGF1", new MGF1ParameterSpec("SHA-224"), 28, 1), false);
        }
    }

    public static class SHA224withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA224withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA-224", "SHAKE128", null, 28, 1), false);
        }
    }

    public static class SHA224withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA224withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA-224", "SHAKE256", null, 28, 1), false);
        }
    }

    public static class SHA256withRSA extends PSSSignatureSpi {
        public SHA256withRSA() {
            super(new C7761z(), new PSSParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "MGF1", new MGF1ParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM), 32, 1), false);
        }
    }

    public static class SHA256withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA256withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "SHAKE128", null, 32, 1), false);
        }
    }

    public static class SHA256withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA256withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "SHAKE256", null, 32, 1), false);
        }
    }

    public static class SHA384withRSA extends PSSSignatureSpi {
        public SHA384withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA-384", "MGF1", new MGF1ParameterSpec("SHA-384"), 48, 1), false);
        }
    }

    public static class SHA384withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA384withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA-384", "SHAKE128", null, 48, 1), false);
        }
    }

    public static class SHA384withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA384withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA-384", "SHAKE256", null, 48, 1), false);
        }
    }

    public static class SHA3_224withRSA extends PSSSignatureSpi {
        public SHA3_224withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA3-224", "MGF1", new MGF1ParameterSpec("SHA3-224"), 28, 1), false);
        }
    }

    public static class SHA3_224withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA3_224withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA3-224", "SHAKE128", null, 28, 1), false);
        }
    }

    public static class SHA3_224withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA3_224withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA3-224", "SHAKE256", null, 28, 1), false);
        }
    }

    public static class SHA3_256withRSA extends PSSSignatureSpi {
        public SHA3_256withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA3-256", "MGF1", new MGF1ParameterSpec("SHA3-256"), 32, 1), false);
        }
    }

    public static class SHA3_256withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA3_256withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA3-256", "SHAKE128", null, 32, 1), false);
        }
    }

    public static class SHA3_256withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA3_256withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA3-256", "SHAKE256", null, 32, 1), false);
        }
    }

    public static class SHA3_384withRSA extends PSSSignatureSpi {
        public SHA3_384withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA3-384", "MGF1", new MGF1ParameterSpec("SHA3-384"), 48, 1), false);
        }
    }

    public static class SHA3_384withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA3_384withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA3-384", "SHAKE128", null, 48, 1), false);
        }
    }

    public static class SHA3_384withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA3_384withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA3-384", "SHAKE256", null, 48, 1), false);
        }
    }

    public static class SHA3_512withRSA extends PSSSignatureSpi {
        public SHA3_512withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA3-512", "MGF1", new MGF1ParameterSpec("SHA3-512"), 64, 1), false);
        }
    }

    public static class SHA3_512withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA3_512withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA3-512", "SHAKE128", null, 64, 1), false);
        }
    }

    public static class SHA3_512withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA3_512withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA3-512", "SHAKE256", null, 64, 1), false);
        }
    }

    public static class SHA512_224withRSA extends PSSSignatureSpi {
        public SHA512_224withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA-512(224)", "MGF1", new MGF1ParameterSpec("SHA-512(224)"), 28, 1), false);
        }
    }

    public static class SHA512_224withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA512_224withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA-512(224)", "SHAKE128", null, 28, 1), false);
        }
    }

    public static class SHA512_224withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA512_224withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA-512(224)", "SHAKE256", null, 28, 1), false);
        }
    }

    public static class SHA512_256withRSA extends PSSSignatureSpi {
        public SHA512_256withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA-512(256)", "MGF1", new MGF1ParameterSpec("SHA-512(256)"), 32, 1), false);
        }
    }

    public static class SHA512_256withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA512_256withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA-512(256)", "SHAKE128", null, 32, 1), false);
        }
    }

    public static class SHA512_256withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA512_256withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA-512(256)", "SHAKE256", null, 32, 1), false);
        }
    }

    public static class SHA512withRSA extends PSSSignatureSpi {
        public SHA512withRSA() {
            super(new C7761z(), new PSSParameterSpec("SHA-512", "MGF1", new MGF1ParameterSpec("SHA-512"), 64, 1), false);
        }
    }

    public static class SHA512withRSAandSHAKE128 extends PSSSignatureSpi {
        public SHA512withRSAandSHAKE128() {
            super(new C7761z(), new PSSParameterSpec("SHA-512", "SHAKE128", null, 64, 1), false);
        }
    }

    public static class SHA512withRSAandSHAKE256 extends PSSSignatureSpi {
        public SHA512withRSAandSHAKE256() {
            super(new C7761z(), new PSSParameterSpec("SHA-512", "SHAKE256", null, 64, 1), false);
        }
    }

    public static class SHAKE128WithRSAPSS extends PSSSignatureSpi {
        public SHAKE128WithRSAPSS() {
            super(new C7761z(), new PSSParameterSpec("SHAKE128", "SHAKE128", null, 32, 1), false);
        }
    }

    public static class SHAKE256WithRSAPSS extends PSSSignatureSpi {
        public SHAKE256WithRSAPSS() {
            super(new C7761z(), new PSSParameterSpec("SHAKE256", "SHAKE256", null, 64, 1), false);
        }
    }

    public static class nonePSS extends PSSSignatureSpi {
        public nonePSS() {
            super(new C7761z(), null, true);
        }
    }

    public PSSSignatureSpi(C7761z c7761z, PSSParameterSpec pSSParameterSpec, boolean z9) {
        this.f33261e = c7761z;
        this.f33260d = pSSParameterSpec;
        if (pSSParameterSpec == null) {
            this.f33259c = PSSParameterSpec.DEFAULT;
        } else {
            this.f33259c = pSSParameterSpec;
        }
        this.f33263g = DigestFactory.m16928a("MGF1".equals(this.f33259c.getMGFAlgorithm()) ? this.f33259c.getDigestAlgorithm() : this.f33259c.getMGFAlgorithm());
        this.f33264h = this.f33259c.getSaltLength();
        if (this.f33259c.getTrailerField() != 1) {
            throw new IllegalArgumentException("unknown trailer field");
        }
        this.f33265i = (byte) -68;
        this.f33266j = z9;
        m16720a();
    }

    /* JADX INFO: renamed from: a */
    public final void m16720a() {
        InterfaceC5263v interfaceC5263vM16928a = DigestFactory.m16928a(this.f33259c.getDigestAlgorithm());
        this.f33262f = interfaceC5263vM16928a;
        if (this.f33266j) {
            NullPssDigest nullPssDigest = new NullPssDigest();
            nullPssDigest.f33271a = new ByteArrayOutputStream();
            nullPssDigest.f33273c = true;
            nullPssDigest.f33272b = interfaceC5263vM16928a;
            this.f33262f = nullPssDigest;
        }
    }

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        if (this.f33258b == null && this.f33259c != null) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("PSS", (Provider) this.f33257a.f21320b);
                this.f33258b = algorithmParameters;
                algorithmParameters.init(this.f33259c);
            } catch (Exception e2) {
                throw new RuntimeException(e2.toString());
            }
        }
        return this.f33258b;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [h00.v, java.lang.Object] */
    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof RSAPrivateKey)) {
            throw new InvalidKeyException("Supplied key is not a RSAPrivateKey instance");
        }
        this.f33267k = RSAUtil.m16723c((RSAPrivateKey) privateKey);
        C5026k c5026k = new C5026k(this.f33261e, this.f33262f, this.f33263g, this.f33264h, this.f33265i);
        this.f33269m = c5026k;
        SecureRandom secureRandom = this.f33268l;
        if (secureRandom != null) {
            c5026k.mo1363a(true, new C1347f1(this.f33267k, secureRandom));
        } else {
            c5026k.mo1363a(true, this.f33267k);
        }
        this.f33270n = true;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [h00.v, java.lang.Object] */
    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof RSAPublicKey)) {
            throw new InvalidKeyException("Supplied key is not a RSAPublicKey instance");
        }
        this.f33267k = RSAUtil.m16724d((RSAPublicKey) publicKey);
        C5026k c5026k = new C5026k(this.f33261e, this.f33262f, this.f33263g, this.f33264h, this.f33265i);
        this.f33269m = c5026k;
        c5026k.mo1363a(false, this.f33267k);
        this.f33270n = true;
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        this.f33270n = true;
        try {
            return this.f33269m.mo1373k();
        } catch (C5240h e2) {
            throw new SignatureException(e2.getMessage());
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33269m.mo1366d(b9);
        this.f33270n = false;
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) {
        this.f33270n = true;
        return this.f33269m.mo1371i(bArr);
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        this.f33268l = secureRandom;
        engineInitSign(privateKey);
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        String digestAlgorithm;
        PSSParameterSpec pSSParameterSpec = this.f33260d;
        if (algorithmParameterSpec == null) {
            if (pSSParameterSpec == null) {
                return;
            } else {
                algorithmParameterSpec = pSSParameterSpec;
            }
        }
        if (!this.f33270n) {
            throw new ProviderException("cannot call setParameter in the middle of update");
        }
        if (!(algorithmParameterSpec instanceof PSSParameterSpec)) {
            throw new InvalidAlgorithmParameterException("Only PSSParameterSpec supported");
        }
        PSSParameterSpec pSSParameterSpec2 = (PSSParameterSpec) algorithmParameterSpec;
        if (pSSParameterSpec != null && !DigestFactory.m16929b(pSSParameterSpec.getDigestAlgorithm(), pSSParameterSpec2.getDigestAlgorithm())) {
            throw new InvalidAlgorithmParameterException("parameter must be using " + pSSParameterSpec.getDigestAlgorithm());
        }
        if (pSSParameterSpec2.getMGFAlgorithm().equalsIgnoreCase("MGF1") || pSSParameterSpec2.getMGFAlgorithm().equals(InterfaceC12916o.f47741T0.m18019E())) {
            if (!(pSSParameterSpec2.getMGFParameters() instanceof MGF1ParameterSpec)) {
                throw new InvalidAlgorithmParameterException("unknown MGF parameters");
            }
            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) pSSParameterSpec2.getMGFParameters();
            if (!DigestFactory.m16929b(mGF1ParameterSpec.getDigestAlgorithm(), pSSParameterSpec2.getDigestAlgorithm())) {
                throw new InvalidAlgorithmParameterException("digest algorithm for MGF should be the same as for PSS parameters.");
            }
            digestAlgorithm = mGF1ParameterSpec.getDigestAlgorithm();
        } else {
            if (!pSSParameterSpec2.getMGFAlgorithm().equals("SHAKE128") && !pSSParameterSpec2.getMGFAlgorithm().equals("SHAKE256")) {
                throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
            }
            digestAlgorithm = pSSParameterSpec2.getMGFAlgorithm();
        }
        InterfaceC5263v interfaceC5263vM16928a = DigestFactory.m16928a(digestAlgorithm);
        if (interfaceC5263vM16928a == null) {
            throw new InvalidAlgorithmParameterException("no match on MGF algorithm: " + pSSParameterSpec2.getMGFAlgorithm());
        }
        this.f33258b = null;
        this.f33259c = pSSParameterSpec2;
        this.f33263g = interfaceC5263vM16928a;
        this.f33264h = pSSParameterSpec2.getSaltLength();
        if (this.f33259c.getTrailerField() != 1) {
            throw new IllegalArgumentException("unknown trailer field");
        }
        this.f33265i = (byte) -68;
        m16720a();
        if (this.f33267k != null) {
            C5026k c5026k = new C5026k(this.f33261e, this.f33262f, interfaceC5263vM16928a, this.f33264h, this.f33265i);
            this.f33269m = c5026k;
            C1368m1 c1368m1 = this.f33267k;
            if (c1368m1.f5474a) {
                c5026k.mo1363a(true, c1368m1);
            } else {
                c5026k.mo1363a(false, c1368m1);
            }
        }
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33269m.mo1367e(i11, i12, bArr);
        this.f33270n = false;
    }
}
