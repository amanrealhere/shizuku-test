package org.bouncycastle.jcajce.provider.asymmetric.frodokem;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1355i0;
import c10.C1358j0;
import c10.C1361k0;
import c10.C1364l0;
import c20.C1494f;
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
public class FrodoKEMKeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public C1355i0 f33148a;

    /* JADX INFO: renamed from: b */
    public final C8473c f33149b;

    /* JADX INFO: renamed from: c */
    public final SecureRandom f33150c;

    /* JADX INFO: renamed from: d */
    public boolean f33151d;

    /* JADX INFO: renamed from: e */
    public final C1358j0 f33152e;

    public static class EFrodokem1344Aes extends FrodoKEMKeyPairGeneratorSpi {
        public EFrodokem1344Aes() {
            super(C1494f.f6018i);
        }
    }

    public static class EFrodokem1344Shake extends FrodoKEMKeyPairGeneratorSpi {
        public EFrodokem1344Shake() {
            super(C1494f.f6014e);
        }
    }

    public static class EFrodokem976Aes extends FrodoKEMKeyPairGeneratorSpi {
        public EFrodokem976Aes() {
            super(C1494f.f6017h);
        }
    }

    public static class EFrodokem976Shake extends FrodoKEMKeyPairGeneratorSpi {
        public EFrodokem976Shake() {
            super(C1494f.f6013d);
        }
    }

    public static class Frodokem1344Aes extends FrodoKEMKeyPairGeneratorSpi {
        public Frodokem1344Aes() {
            super(C1494f.f6016g);
        }
    }

    public static class Frodokem1344Shake extends FrodoKEMKeyPairGeneratorSpi {
        public Frodokem1344Shake() {
            super(C1494f.f6012c);
        }
    }

    public static class Frodokem976Aes extends FrodoKEMKeyPairGeneratorSpi {
        public Frodokem976Aes() {
            super(C1494f.f6015f);
        }
    }

    public static class Frodokem976Shake extends FrodoKEMKeyPairGeneratorSpi {
        public Frodokem976Shake() {
            super(C1494f.f6011b);
        }
    }

    public FrodoKEMKeyPairGeneratorSpi() {
        super("FRODOKEM");
        this.f33149b = new C8473c(3);
        this.f33150c = AbstractC5254o.m12722b();
        this.f33151d = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        boolean z9 = this.f33151d;
        C8473c c8473c = this.f33149b;
        if (!z9) {
            C1355i0 c1355i0 = new C1355i0(this.f33150c, C1358j0.f5548s);
            this.f33148a = c1355i0;
            c8473c.mo2525K(c1355i0);
            this.f33151d = true;
        }
        C5250m c5250mMo2526u = c8473c.mo2526u();
        C1364l0 c1364l0 = (C1364l0) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1361k0 c1361k0 = (C1361k0) ((AbstractC1333b) c5250mMo2526u.f24429b);
        BCFrodoKEMPublicKey bCFrodoKEMPublicKey = new BCFrodoKEMPublicKey(c1364l0);
        BCFrodoKEMPrivateKey bCFrodoKEMPrivateKey = new BCFrodoKEMPrivateKey();
        bCFrodoKEMPrivateKey.f33132a = c1361k0;
        bCFrodoKEMPrivateKey.f33133b = C1494f.m3340a(((C1358j0) c1361k0.f220b).f5549a).f6020a;
        return new KeyPair(bCFrodoKEMPublicKey, bCFrodoKEMPrivateKey);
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

    /* JADX WARN: Illegal instructions before constructor call */
    public FrodoKEMKeyPairGeneratorSpi(C1494f c1494f) {
        String str = c1494f.f6020a;
        super(str);
        C8473c c8473c = new C8473c(3);
        this.f33149b = c8473c;
        SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
        this.f33150c = secureRandomM12722b;
        this.f33151d = false;
        C1358j0 c1358j0 = (C1358j0) Utils.f33153a.get(str);
        this.f33152e = c1358j0;
        if (this.f33148a == null) {
            this.f33148a = new C1355i0(secureRandomM12722b, c1358j0);
        }
        c8473c.mo2525K(this.f33148a);
        this.f33151d = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String strM2677e;
        if (algorithmParameterSpec instanceof C1494f) {
            strM2677e = ((C1494f) algorithmParameterSpec).f6020a;
        } else {
            strM2677e = AbstractC1071k.m2677e(AbstractC3825e.m11180a(algorithmParameterSpec));
        }
        C1358j0 c1358j0 = (C1358j0) Utils.f33153a.get(strM2677e);
        if (c1358j0 == null) {
            throw new InvalidAlgorithmParameterException("unknown parameter set name: ".concat(strM2677e));
        }
        C1358j0 c1358j1 = this.f33152e;
        if (c1358j1 != null && !c1358j0.f5549a.equals(c1358j1.f5549a)) {
            throw new InvalidAlgorithmParameterException("key pair generator locked to " + getAlgorithm());
        }
        C1355i0 c1355i0 = new C1355i0(secureRandom, c1358j0);
        this.f33148a = c1355i0;
        this.f33149b.mo2525K(c1355i0);
        this.f33151d = true;
    }
}
