package org.bouncycastle.jcajce.provider.asymmetric.mlkem;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1332a1;
import c10.C1335b1;
import c10.C1338c1;
import c10.C1406z0;
import c20.C1506r;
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
public class MLKEMKeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public C1406z0 f33208a;

    /* JADX INFO: renamed from: b */
    public final C8473c f33209b;

    /* JADX INFO: renamed from: c */
    public final SecureRandom f33210c;

    /* JADX INFO: renamed from: d */
    public boolean f33211d;

    /* JADX INFO: renamed from: e */
    public final C1332a1 f33212e;

    public static class MLKEM1024 extends MLKEMKeyPairGeneratorSpi {
        public MLKEM1024() {
            super(C1506r.f6053d);
        }
    }

    public static class MLKEM512 extends MLKEMKeyPairGeneratorSpi {
        public MLKEM512() {
            super(C1506r.f6051b);
        }
    }

    public static class MLKEM768 extends MLKEMKeyPairGeneratorSpi {
        public MLKEM768() {
            super(C1506r.f6052c);
        }
    }

    public MLKEMKeyPairGeneratorSpi() {
        super("ML-KEM");
        this.f33209b = new C8473c(5);
        this.f33210c = AbstractC5254o.m12722b();
        this.f33211d = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        boolean z9 = this.f33211d;
        C8473c c8473c = this.f33209b;
        if (!z9) {
            C1406z0 c1406z0 = new C1406z0(this.f33210c, C1332a1.f5470d);
            this.f33208a = c1406z0;
            c8473c.mo2525K(c1406z0);
            this.f33211d = true;
        }
        C5250m c5250mMo2526u = c8473c.mo2526u();
        return new KeyPair(new BCMLKEMPublicKey((C1338c1) ((AbstractC1333b) c5250mMo2526u.f24428a)), new BCMLKEMPrivateKey((C1335b1) ((AbstractC1333b) c5250mMo2526u.f24429b)));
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
    public MLKEMKeyPairGeneratorSpi(C1506r c1506r) {
        String str = c1506r.f6055a;
        super(AbstractC1071k.m2680h(str));
        C8473c c8473c = new C8473c(5);
        this.f33209b = c8473c;
        SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
        this.f33210c = secureRandomM12722b;
        this.f33211d = false;
        C1332a1 c1332a1 = (C1332a1) Utils.f33213a.get(str);
        this.f33212e = c1332a1;
        if (this.f33208a == null) {
            this.f33208a = new C1406z0(secureRandomM12722b, c1332a1);
        }
        c8473c.mo2525K(this.f33208a);
        this.f33211d = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String strM2680h;
        if (algorithmParameterSpec instanceof C1506r) {
            strM2680h = ((C1506r) algorithmParameterSpec).f6055a;
        } else {
            strM2680h = AbstractC1071k.m2680h(AbstractC3825e.m11180a(algorithmParameterSpec));
        }
        C1332a1 c1332a1 = (C1332a1) Utils.f33213a.get(strM2680h);
        if (c1332a1 == null) {
            throw new InvalidAlgorithmParameterException("unknown parameter set name: ".concat(strM2680h));
        }
        C1332a1 c1332a2 = this.f33212e;
        if (c1332a2 != null && !c1332a1.f5472a.equals(c1332a2.f5472a)) {
            throw new InvalidAlgorithmParameterException("key pair generator locked to " + getAlgorithm());
        }
        C1406z0 c1406z0 = new C1406z0(secureRandom, c1332a1);
        this.f33208a = c1406z0;
        this.f33209b.mo2525K(c1406z0);
        this.f33211d = true;
    }
}
