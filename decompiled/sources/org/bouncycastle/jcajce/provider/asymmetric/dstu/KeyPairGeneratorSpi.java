package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import b00.AbstractC0968c;
import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import f00.C4478f0;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.C5250m;
import h20.C5285b;
import h20.C5287d;
import h20.C5288e;
import j20.AbstractC6005h;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8792t;
import p410qz.C8783q;
import p522w9.AbstractC11246pc;
import q00.C8480j;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public AlgorithmParameterSpec f32947a;

    /* JADX INFO: renamed from: b */
    public final C8480j f32948b;

    /* JADX INFO: renamed from: c */
    public final String f32949c;

    /* JADX INFO: renamed from: d */
    public boolean f32950d;

    public KeyPairGeneratorSpi() {
        super("DSTU4145");
        this.f32947a = null;
        this.f32948b = new C8480j(1);
        this.f32949c = "DSTU4145";
        this.f32950d = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        if (!this.f32950d) {
            throw new IllegalStateException("DSTU Key Pair Generator not initialised");
        }
        C5250m c5250mMo2526u = this.f32948b.mo2526u();
        C1402y c1402y = (C1402y) ((AbstractC1333b) c5250mMo2526u.f24428a);
        BigInteger bigInteger = ((C1399x) ((AbstractC1333b) c5250mMo2526u.f24429b)).f5673c;
        AlgorithmParameterSpec algorithmParameterSpec = this.f32947a;
        boolean z9 = algorithmParameterSpec instanceof C5288e;
        AbstractC8741c abstractC8741c = null;
        String str = this.f32949c;
        if (z9) {
            C5288e c5288e = (C5288e) algorithmParameterSpec;
            AbstractC6005h abstractC6005h = c5288e.f24521a;
            BCDSTU4145PublicKey bCDSTU4145PublicKey = new BCDSTU4145PublicKey();
            bCDSTU4145PublicKey.f32943a = "DSTU4145";
            C1384s c1384s = c1402y.f5659b;
            bCDSTU4145PublicKey.f32943a = str;
            bCDSTU4145PublicKey.f32945c = EC5Util.m16736g(EC5Util.m16731b(abstractC6005h), c5288e);
            bCDSTU4145PublicKey.f32944b = c1402y;
            BCDSTU4145PrivateKey bCDSTU4145PrivateKey = new BCDSTU4145PrivateKey();
            bCDSTU4145PrivateKey.f32938a = "DSTU4145";
            bCDSTU4145PrivateKey.f32942e = new PKCS12BagAttributeCarrierImpl();
            bCDSTU4145PrivateKey.f32938a = str;
            bCDSTU4145PrivateKey.f32939b = bigInteger;
            bCDSTU4145PrivateKey.f32940c = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c5288e.f24523c), c5288e.f24524d, c5288e.f24525e.intValue());
            try {
                abstractC8741c = C4478f0.m11895q(AbstractC8792t.m18030y(bCDSTU4145PublicKey.getEncoded())).f22023b;
            } catch (IOException unused) {
            }
            bCDSTU4145PrivateKey.f32941d = abstractC8741c;
            return new KeyPair(bCDSTU4145PublicKey, bCDSTU4145PrivateKey);
        }
        if (algorithmParameterSpec == null) {
            BCDSTU4145PublicKey bCDSTU4145PublicKey2 = new BCDSTU4145PublicKey();
            bCDSTU4145PublicKey2.f32943a = str;
            bCDSTU4145PublicKey2.f32944b = c1402y;
            bCDSTU4145PublicKey2.f32945c = null;
            BCDSTU4145PrivateKey bCDSTU4145PrivateKey2 = new BCDSTU4145PrivateKey();
            bCDSTU4145PrivateKey2.f32938a = "DSTU4145";
            bCDSTU4145PrivateKey2.f32942e = new PKCS12BagAttributeCarrierImpl();
            bCDSTU4145PrivateKey2.f32938a = str;
            bCDSTU4145PrivateKey2.f32939b = bigInteger;
            bCDSTU4145PrivateKey2.f32940c = null;
            return new KeyPair(bCDSTU4145PublicKey2, bCDSTU4145PrivateKey2);
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
        BCDSTU4145PublicKey bCDSTU4145PublicKey3 = new BCDSTU4145PublicKey();
        bCDSTU4145PublicKey3.f32943a = "DSTU4145";
        C1384s c1384s2 = c1402y.f5659b;
        bCDSTU4145PublicKey3.f32943a = str;
        bCDSTU4145PublicKey3.f32944b = c1402y;
        bCDSTU4145PublicKey3.f32945c = eCParameterSpec;
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey3 = new BCDSTU4145PrivateKey();
        bCDSTU4145PrivateKey3.f32938a = "DSTU4145";
        bCDSTU4145PrivateKey3.f32942e = new PKCS12BagAttributeCarrierImpl();
        bCDSTU4145PrivateKey3.f32938a = str;
        bCDSTU4145PrivateKey3.f32939b = bigInteger;
        bCDSTU4145PrivateKey3.f32940c = eCParameterSpec;
        try {
            abstractC8741c = C4478f0.m11895q(AbstractC8792t.m18030y(bCDSTU4145PublicKey3.getEncoded())).f22023b;
        } catch (IOException unused2) {
        }
        bCDSTU4145PrivateKey3.f32941d = abstractC8741c;
        return new KeyPair(bCDSTU4145PublicKey3, bCDSTU4145PrivateKey3);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        AlgorithmParameterSpec algorithmParameterSpec = this.f32947a;
        if (algorithmParameterSpec == null) {
            throw new InvalidParameterException("unknown key size.");
        }
        try {
            initialize((ECGenParameterSpec) algorithmParameterSpec, secureRandom);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("key size not configurable.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021 A[PHI: r3
      0x0021: PHI (r3v7 c10.s) = (r3v3 c10.s), (r3v4 c10.s), (r3v8 c10.s) binds: [B:25:0x00a2, B:14:0x0073, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026 A[PHI: r3
      0x0026: PHI (r3v5 c10.s) = (r3v3 c10.s), (r3v4 c10.s), (r3v8 c10.s) binds: [B:25:0x00a2, B:14:0x0073, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        AbstractC6005h abstractC6005h;
        C1384s c1384s;
        boolean z9 = algorithmParameterSpec instanceof C5288e;
        C8480j c8480j = this.f32948b;
        if (z9) {
            C5288e c5288e = (C5288e) algorithmParameterSpec;
            this.f32947a = algorithmParameterSpec;
            c1384s = new C1384s(c5288e.f24521a, c5288e.f24523c, c5288e.f24524d, c5288e.f24525e, null);
            c1384s.f5643d.bitLength();
            if (secureRandom == null) {
                secureRandom = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            c8480j.getClass();
            c8480j.f35951b = secureRandom;
            c8480j.f35952c = c1384s;
            abstractC6005h = c1384s.f5640a;
        } else if (algorithmParameterSpec instanceof ECParameterSpec) {
            ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
            this.f32947a = algorithmParameterSpec;
            AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
            c1384s = new C1384s(abstractC6005hM16730a, EC5Util.m16732c(abstractC6005hM16730a, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), null);
            c1384s.f5643d.bitLength();
            if (secureRandom == null) {
                secureRandom = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal2 = AbstractC5254o.f24432a;
            }
            c8480j.getClass();
            c8480j.f35951b = secureRandom;
            c8480j.f35952c = c1384s;
            abstractC6005h = c1384s.f5640a;
        } else {
            boolean z11 = algorithmParameterSpec instanceof ECGenParameterSpec;
            if (!z11 && !(algorithmParameterSpec instanceof C5285b)) {
                if (algorithmParameterSpec == null) {
                    ProviderConfiguration providerConfiguration = BouncyCastleProvider.f33728c;
                    if (providerConfiguration.mo16807b() != null) {
                        C5288e c5288eMo16807b = providerConfiguration.mo16807b();
                        this.f32947a = algorithmParameterSpec;
                        c1384s = new C1384s(c5288eMo16807b.f24521a, c5288eMo16807b.f24523c, c5288eMo16807b.f24524d, c5288eMo16807b.f24525e, null);
                        c1384s.f5643d.bitLength();
                        if (secureRandom == null) {
                            secureRandom = AbstractC5254o.m12722b();
                        } else {
                            ThreadLocal threadLocal3 = AbstractC5254o.f24432a;
                        }
                        c8480j.getClass();
                        c8480j.f35951b = secureRandom;
                        c8480j.f35952c = c1384s;
                        abstractC6005h = c1384s.f5640a;
                    }
                }
                if (algorithmParameterSpec != null || BouncyCastleProvider.f33728c.mo16807b() != null) {
                    throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
            }
            String name = z11 ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : ((C5285b) algorithmParameterSpec).f24518a;
            C8783q c8783qM18016L = C8783q.m18016L(name);
            if (c8783qM18016L == null) {
                throw new InvalidAlgorithmParameterException("non-OID curve name not supported: ".concat(name));
            }
            C1384s c1384sM2507b = AbstractC0968c.m2507b(c8783qM18016L);
            if (c1384sM2507b == null) {
                throw new InvalidAlgorithmParameterException("unknown curve name: ".concat(name));
            }
            C5287d c5287d = new C5287d(name, c1384sM2507b.f5640a, c1384sM2507b.f5642c, c1384sM2507b.f5643d, c1384sM2507b.f5644e, AbstractC1064d.m2647h(c1384sM2507b.f5641b));
            this.f32947a = c5287d;
            AbstractC6005h abstractC6005hM16730a2 = EC5Util.m16730a(c5287d.getCurve());
            C1384s c1384s2 = new C1384s(abstractC6005hM16730a2, EC5Util.m16732c(abstractC6005hM16730a2, c5287d.getGenerator()), c5287d.getOrder(), BigInteger.valueOf(c5287d.getCofactor()), null);
            c1384s2.f5643d.bitLength();
            if (secureRandom == null) {
                secureRandom = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal4 = AbstractC5254o.f24432a;
            }
            c8480j.getClass();
            c8480j.f35951b = secureRandom;
            c8480j.f35952c = c1384s2;
            abstractC6005h = c1384s2.f5640a;
        }
        AbstractC11246pc.m20524a(abstractC6005h);
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        this.f32950d = true;
    }
}
