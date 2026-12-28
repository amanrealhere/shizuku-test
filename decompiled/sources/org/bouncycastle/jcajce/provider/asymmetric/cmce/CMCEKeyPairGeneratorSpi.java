package org.bouncycastle.jcajce.provider.asymmetric.cmce;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1336c;
import c10.C1339d;
import c10.C1342e;
import c10.C1345f;
import c20.C1490b;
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
public class CMCEKeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public C1336c f32833a;

    /* JADX INFO: renamed from: b */
    public final C8473c f32834b;

    /* JADX INFO: renamed from: c */
    public final SecureRandom f32835c;

    /* JADX INFO: renamed from: d */
    public boolean f32836d;

    /* JADX INFO: renamed from: e */
    public final C1339d f32837e;

    public static class Mceliece460896 extends CMCEKeyPairGeneratorSpi {
        public Mceliece460896() {
            super(C1490b.f5985b);
        }
    }

    public static class Mceliece460896F extends CMCEKeyPairGeneratorSpi {
        public Mceliece460896F() {
            super(C1490b.f5986c);
        }
    }

    public static class Mceliece460896Pc extends CMCEKeyPairGeneratorSpi {
        public Mceliece460896Pc() {
            super(C1490b.f5987d);
        }
    }

    public static class Mceliece460896Pcf extends CMCEKeyPairGeneratorSpi {
        public Mceliece460896Pcf() {
            super(C1490b.f5988e);
        }
    }

    public static class Mceliece6688128 extends CMCEKeyPairGeneratorSpi {
        public Mceliece6688128() {
            super(C1490b.f5989f);
        }
    }

    public static class Mceliece6688128F extends CMCEKeyPairGeneratorSpi {
        public Mceliece6688128F() {
            super(C1490b.f5990g);
        }
    }

    public static class Mceliece6688128Pc extends CMCEKeyPairGeneratorSpi {
        public Mceliece6688128Pc() {
            super(C1490b.f5991h);
        }
    }

    public static class Mceliece6688128Pcf extends CMCEKeyPairGeneratorSpi {
        public Mceliece6688128Pcf() {
            super(C1490b.f5992i);
        }
    }

    public static class Mceliece6960119 extends CMCEKeyPairGeneratorSpi {
        public Mceliece6960119() {
            super(C1490b.f5993j);
        }
    }

    public static class Mceliece6960119F extends CMCEKeyPairGeneratorSpi {
        public Mceliece6960119F() {
            super(C1490b.f5994k);
        }
    }

    public static class Mceliece6960119Pc extends CMCEKeyPairGeneratorSpi {
        public Mceliece6960119Pc() {
            super(C1490b.f5995l);
        }
    }

    public static class Mceliece6960119Pcf extends CMCEKeyPairGeneratorSpi {
        public Mceliece6960119Pcf() {
            super(C1490b.f5996m);
        }
    }

    public static class Mceliece8192128 extends CMCEKeyPairGeneratorSpi {
        public Mceliece8192128() {
            super(C1490b.f5997n);
        }
    }

    public static class Mceliece8192128F extends CMCEKeyPairGeneratorSpi {
        public Mceliece8192128F() {
            super(C1490b.f5998o);
        }
    }

    public static class Mceliece8192128Pc extends CMCEKeyPairGeneratorSpi {
        public Mceliece8192128Pc() {
            super(C1490b.f5999p);
        }
    }

    public static class Mceliece8192128Pcf extends CMCEKeyPairGeneratorSpi {
        public Mceliece8192128Pcf() {
            super(C1490b.f6000q);
        }
    }

    public CMCEKeyPairGeneratorSpi() {
        super("CMCE");
        this.f32834b = new C8473c(0);
        this.f32835c = AbstractC5254o.m12722b();
        this.f32836d = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        boolean z9 = this.f32836d;
        C8473c c8473c = this.f32834b;
        if (!z9) {
            C1336c c1336c = new C1336c(this.f32835c, C1339d.f5503s);
            this.f32833a = c1336c;
            c8473c.mo2525K(c1336c);
            this.f32836d = true;
        }
        C5250m c5250mMo2526u = c8473c.mo2526u();
        C1345f c1345f = (C1345f) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1342e c1342e = (C1342e) ((AbstractC1333b) c5250mMo2526u.f24429b);
        BCCMCEPublicKey bCCMCEPublicKey = new BCCMCEPublicKey();
        bCCMCEPublicKey.f32819a = c1345f;
        bCCMCEPublicKey.f32820b = C1490b.m3338a(((C1339d) c1345f.f220b).f5504a).f6002a;
        BCCMCEPrivateKey bCCMCEPrivateKey = new BCCMCEPrivateKey();
        bCCMCEPrivateKey.f32817a = c1342e;
        bCCMCEPrivateKey.f32818b = C1490b.m3338a(((C1339d) c1342e.f220b).f5504a).f6002a;
        return new KeyPair(bCCMCEPublicKey, bCCMCEPrivateKey);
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

    public CMCEKeyPairGeneratorSpi(C1490b c1490b) {
        super(c1490b.f6002a);
        C8473c c8473c = new C8473c(0);
        this.f32834b = c8473c;
        SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
        this.f32835c = secureRandomM12722b;
        this.f32836d = false;
        C1339d c1339d = (C1339d) Utils.f32838a.get(c1490b.f6002a);
        this.f32837e = c1339d;
        if (this.f32833a == null) {
            this.f32833a = new C1336c(secureRandomM12722b, c1339d);
        }
        c8473c.mo2525K(this.f32833a);
        this.f32836d = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String strM2677e;
        if (algorithmParameterSpec instanceof C1490b) {
            strM2677e = ((C1490b) algorithmParameterSpec).f6002a;
        } else {
            strM2677e = AbstractC1071k.m2677e(AbstractC3825e.m11180a(algorithmParameterSpec));
        }
        C1339d c1339d = (C1339d) Utils.f32838a.get(strM2677e);
        if (c1339d == null) {
            throw new InvalidAlgorithmParameterException("unknown parameter set name: ".concat(strM2677e));
        }
        C1339d c1339d2 = this.f32837e;
        if (c1339d2 != null && !c1339d.f5504a.equals(c1339d2.f5504a)) {
            throw new InvalidAlgorithmParameterException("key pair generator locked to " + getAlgorithm());
        }
        C1336c c1336c = new C1336c(secureRandom, c1339d);
        this.f32833a = c1336c;
        this.f32834b.mo2525K(c1336c);
        this.f32836d = true;
    }
}
