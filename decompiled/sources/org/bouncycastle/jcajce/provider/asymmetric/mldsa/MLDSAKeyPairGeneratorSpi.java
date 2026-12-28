package org.bouncycastle.jcajce.provider.asymmetric.mldsa;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1394v0;
import c10.C1397w0;
import c10.C1400x0;
import c10.C1403y0;
import c20.C1503o;
import d20.AbstractC3825e;
import d20.C3821a;
import h00.AbstractC5254o;
import h00.C5250m;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import q00.C8473c;

/* JADX INFO: loaded from: classes2.dex */
public class MLDSAKeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public final C1397w0 f33181a;

    /* JADX INFO: renamed from: b */
    public C1394v0 f33182b;

    /* JADX INFO: renamed from: c */
    public final C8473c f33183c;

    /* JADX INFO: renamed from: d */
    public final SecureRandom f33184d;

    /* JADX INFO: renamed from: e */
    public boolean f33185e;

    public static class Hash extends MLDSAKeyPairGeneratorSpi {
        public Hash() throws NoSuchAlgorithmException {
            super("HASH-ML-DSA");
        }
    }

    public static class MLDSA44 extends MLDSAKeyPairGeneratorSpi {
        public MLDSA44() throws NoSuchAlgorithmException {
            super(C1503o.f6037b);
        }
    }

    public static class MLDSA44withSHA512 extends MLDSAKeyPairGeneratorSpi {
        public MLDSA44withSHA512() throws NoSuchAlgorithmException {
            super(C1503o.f6040e);
        }
    }

    public static class MLDSA65 extends MLDSAKeyPairGeneratorSpi {
        public MLDSA65() throws NoSuchAlgorithmException {
            super(C1503o.f6038c);
        }
    }

    public static class MLDSA65withSHA512 extends MLDSAKeyPairGeneratorSpi {
        public MLDSA65withSHA512() throws NoSuchAlgorithmException {
            super(C1503o.f6041f);
        }
    }

    public static class MLDSA87 extends MLDSAKeyPairGeneratorSpi {
        public MLDSA87() throws NoSuchAlgorithmException {
            super(C1503o.f6039d);
        }
    }

    public static class MLDSA87withSHA512 extends MLDSAKeyPairGeneratorSpi {
        public MLDSA87withSHA512() throws NoSuchAlgorithmException {
            super(C1503o.f6042g);
        }
    }

    public static class Pure extends MLDSAKeyPairGeneratorSpi {
        public Pure() throws NoSuchAlgorithmException {
            super("ML-DSA");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MLDSAKeyPairGeneratorSpi(C1503o c1503o) {
        String str = c1503o.f6044a;
        super(AbstractC1071k.m2680h(str));
        C8473c c8473c = new C8473c(4);
        this.f33183c = c8473c;
        SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
        this.f33184d = secureRandomM12722b;
        this.f33185e = false;
        C1397w0 c1397w0 = (C1397w0) Utils.f33189a.get(str);
        this.f33181a = c1397w0;
        if (this.f33182b == null) {
            this.f33182b = new C1394v0(c1397w0, secureRandomM12722b);
        }
        c8473c.mo2525K(this.f33182b);
        this.f33185e = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        boolean z9 = this.f33185e;
        C8473c c8473c = this.f33183c;
        if (!z9) {
            boolean zStartsWith = getAlgorithm().startsWith("HASH");
            SecureRandom secureRandom = this.f33184d;
            this.f33182b = zStartsWith ? new C1394v0(C1397w0.f5668i, secureRandom) : new C1394v0(C1397w0.f5665f, secureRandom);
            c8473c.mo2525K(this.f33182b);
            this.f33185e = true;
        }
        C5250m c5250mMo2526u = c8473c.mo2526u();
        return new KeyPair(new BCMLDSAPublicKey((C1403y0) ((AbstractC1333b) c5250mMo2526u.f24428a)), new BCMLDSAPrivateKey((C1400x0) ((AbstractC1333b) c5250mMo2526u.f24429b)));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    @Override // java.security.KeyPairGenerator
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        try {
            initialize(algorithmParameterSpec, SecureRandom.getInstance("DEFAULT", (Provider) new C3821a().f21320b));
        } catch (NoSuchAlgorithmException e2) {
            throw AbstractC1064d.m2614B(e2, "unable to find DEFAULT DRBG");
        }
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String strM2680h;
        if (algorithmParameterSpec instanceof C1503o) {
            strM2680h = ((C1503o) algorithmParameterSpec).f6044a;
        } else {
            strM2680h = AbstractC1071k.m2680h(AbstractC3825e.m11180a(algorithmParameterSpec));
        }
        C1397w0 c1397w0 = (C1397w0) Utils.f33189a.get(strM2680h);
        if (c1397w0 == null) {
            throw new InvalidAlgorithmParameterException("unknown parameter set name: ".concat(strM2680h));
        }
        this.f33182b = new C1394v0(c1397w0, secureRandom);
        C1397w0 c1397w1 = this.f33181a;
        if (c1397w1 != null) {
            String str = c1397w1.f5670b;
            if (!c1397w0.f5670b.equals(str)) {
                throw new InvalidAlgorithmParameterException("key pair generator locked to ".concat(C1503o.m3347a(str).f6044a));
            }
        }
        this.f33183c.mo2525K(this.f33182b);
        this.f33185e = true;
    }

    public MLDSAKeyPairGeneratorSpi(String str) {
        super(str);
        this.f33183c = new C8473c(4);
        this.f33184d = AbstractC5254o.m12722b();
        this.f33185e = false;
        this.f33181a = null;
    }
}
