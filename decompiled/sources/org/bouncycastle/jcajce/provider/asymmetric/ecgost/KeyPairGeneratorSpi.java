package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1387t;
import c10.C1396w;
import c10.C1399x;
import c10.C1402y;
import c20.C1497i;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4478f0;
import g00.C5005i;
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
import q00.C8473c;
import tz.AbstractC9929b;
import tz.C9933f;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public AlgorithmParameterSpec f33035a;

    /* JADX INFO: renamed from: b */
    public final C8473c f33036b;

    /* JADX INFO: renamed from: c */
    public final String f33037c;

    /* JADX INFO: renamed from: d */
    public boolean f33038d;

    public KeyPairGeneratorSpi() {
        super("ECGOST3410");
        this.f33035a = null;
        this.f33036b = new C8473c(1);
        this.f33037c = "ECGOST3410";
        this.f33038d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m16687a(C1497i c1497i, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        C8783q c8783q = c1497i.f6024a;
        C5005i c5005iM19185d = AbstractC9929b.m19185d(c8783q);
        if (c5005iM19185d == null) {
            throw new InvalidAlgorithmParameterException(AbstractC2834b.m8495l("unknown curve: ", c8783q));
        }
        this.f33035a = new C5287d(AbstractC9929b.m19186e(c8783q), c5005iM19185d.f23591b.f23586a, c5005iM19185d.f23592c.m12423q(), c5005iM19185d.f23593d, c5005iM19185d.f23594e, c5005iM19185d.m12420r());
        C1396w c1396w = new C1396w(c5005iM19185d);
        c1396w.f5662s = c8783q;
        C1387t c1387t = new C1387t(c1396w, c8783q, c1497i.f6025b, null);
        c1387t.f5643d.bitLength();
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        C8473c c8473c = this.f33036b;
        c8473c.getClass();
        c8473c.f35951b = secureRandom;
        c8473c.f35952c = c1387t;
        AbstractC11246pc.m20524a(c1387t.f5640a);
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        this.f33038d = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        if (!this.f33038d) {
            throw new IllegalStateException("EC Key Pair Generator not initialised");
        }
        C5250m c5250mMo2526u = this.f33036b.mo2526u();
        C1402y c1402y = (C1402y) ((AbstractC1333b) c5250mMo2526u.f24428a);
        BigInteger bigInteger = ((C1399x) ((AbstractC1333b) c5250mMo2526u.f24429b)).f5673c;
        AlgorithmParameterSpec algorithmParameterSpec = this.f33035a;
        boolean z9 = algorithmParameterSpec instanceof C5288e;
        AbstractC8741c abstractC8741c = null;
        String str = this.f33037c;
        if (z9) {
            C5288e c5288e = (C5288e) algorithmParameterSpec;
            AbstractC6005h abstractC6005h = c5288e.f24521a;
            BCECGOST3410PublicKey bCECGOST3410PublicKey = new BCECGOST3410PublicKey();
            bCECGOST3410PublicKey.f33026a = "ECGOST3410";
            C1384s c1384s = c1402y.f5659b;
            bCECGOST3410PublicKey.f33026a = str;
            bCECGOST3410PublicKey.f33027b = c1402y;
            bCECGOST3410PublicKey.f33028c = EC5Util.m16736g(EC5Util.m16731b(abstractC6005h), c5288e);
            BCECGOST3410PrivateKey bCECGOST3410PrivateKey = new BCECGOST3410PrivateKey();
            bCECGOST3410PrivateKey.f33020a = "ECGOST3410";
            bCECGOST3410PrivateKey.f33025f = new PKCS12BagAttributeCarrierImpl();
            bCECGOST3410PrivateKey.f33020a = str;
            bCECGOST3410PrivateKey.f33022c = bigInteger;
            bCECGOST3410PrivateKey.f33023d = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c5288e.f24523c), c5288e.f24524d, c5288e.f24525e.intValue());
            bCECGOST3410PrivateKey.f33021b = bCECGOST3410PublicKey.m16686c();
            try {
                abstractC8741c = C4478f0.m11895q(AbstractC8792t.m18030y(bCECGOST3410PublicKey.getEncoded())).f22023b;
            } catch (IOException unused) {
            }
            bCECGOST3410PrivateKey.f33024e = abstractC8741c;
            return new KeyPair(bCECGOST3410PublicKey, bCECGOST3410PrivateKey);
        }
        if (algorithmParameterSpec == null) {
            BCECGOST3410PublicKey bCECGOST3410PublicKey2 = new BCECGOST3410PublicKey();
            bCECGOST3410PublicKey2.f33026a = str;
            bCECGOST3410PublicKey2.f33027b = c1402y;
            bCECGOST3410PublicKey2.f33028c = null;
            BCECGOST3410PrivateKey bCECGOST3410PrivateKey2 = new BCECGOST3410PrivateKey();
            bCECGOST3410PrivateKey2.f33020a = "ECGOST3410";
            bCECGOST3410PrivateKey2.f33025f = new PKCS12BagAttributeCarrierImpl();
            bCECGOST3410PrivateKey2.f33020a = str;
            bCECGOST3410PrivateKey2.f33022c = bigInteger;
            bCECGOST3410PrivateKey2.f33023d = null;
            return new KeyPair(bCECGOST3410PublicKey2, bCECGOST3410PrivateKey2);
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
        BCECGOST3410PublicKey bCECGOST3410PublicKey3 = new BCECGOST3410PublicKey();
        bCECGOST3410PublicKey3.f33026a = "ECGOST3410";
        C1384s c1384s2 = c1402y.f5659b;
        if (c1384s2 instanceof C1387t) {
            C1387t c1387t = (C1387t) c1384s2;
            bCECGOST3410PublicKey3.f33029d = new C9933f(c1387t.f5650H, c1387t.f5651L, c1387t.f5652M);
        }
        bCECGOST3410PublicKey3.f33026a = str;
        bCECGOST3410PublicKey3.f33027b = c1402y;
        bCECGOST3410PublicKey3.f33028c = eCParameterSpec;
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey3 = new BCECGOST3410PrivateKey();
        bCECGOST3410PrivateKey3.f33020a = "ECGOST3410";
        bCECGOST3410PrivateKey3.f33025f = new PKCS12BagAttributeCarrierImpl();
        bCECGOST3410PrivateKey3.f33020a = str;
        bCECGOST3410PrivateKey3.f33022c = bigInteger;
        bCECGOST3410PrivateKey3.f33023d = eCParameterSpec;
        bCECGOST3410PrivateKey3.f33021b = bCECGOST3410PublicKey3.m16686c();
        try {
            abstractC8741c = C4478f0.m11895q(AbstractC8792t.m18030y(bCECGOST3410PublicKey3.getEncoded())).f22023b;
        } catch (IOException unused2) {
        }
        bCECGOST3410PrivateKey3.f33024e = abstractC8741c;
        return new KeyPair(bCECGOST3410PublicKey3, bCECGOST3410PrivateKey3);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        AlgorithmParameterSpec algorithmParameterSpec = this.f33035a;
        if (algorithmParameterSpec == null) {
            throw new InvalidParameterException("unknown key size.");
        }
        try {
            initialize((ECGenParameterSpec) algorithmParameterSpec, secureRandom);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("key size not configurable.");
        }
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof C1497i) {
            m16687a((C1497i) algorithmParameterSpec, secureRandom);
            return;
        }
        boolean z9 = algorithmParameterSpec instanceof C5288e;
        C8473c c8473c = this.f33036b;
        if (z9) {
            C5288e c5288e = (C5288e) algorithmParameterSpec;
            this.f33035a = algorithmParameterSpec;
            C1384s c1384s = new C1384s(c5288e.f24521a, c5288e.f24523c, c5288e.f24524d, c5288e.f24525e, null);
            c1384s.f5643d.bitLength();
            if (secureRandom == null) {
                secureRandom = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            c8473c.getClass();
            c8473c.f35951b = secureRandom;
            c8473c.f35952c = c1384s;
            AbstractC11246pc.m20524a(c1384s.f5640a);
            ((C5248l) AbstractC5254o.f24436e.get()).getClass();
            this.f33038d = true;
            return;
        }
        if (algorithmParameterSpec instanceof ECParameterSpec) {
            ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
            this.f33035a = algorithmParameterSpec;
            AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
            C1384s c1384s2 = new C1384s(abstractC6005hM16730a, EC5Util.m16732c(abstractC6005hM16730a, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), null);
            c1384s2.f5643d.bitLength();
            if (secureRandom == null) {
                secureRandom = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal2 = AbstractC5254o.f24432a;
            }
            c8473c.getClass();
            c8473c.f35951b = secureRandom;
            c8473c.f35952c = c1384s2;
            AbstractC11246pc.m20524a(c1384s2.f5640a);
            ((C5248l) AbstractC5254o.f24436e.get()).getClass();
            this.f33038d = true;
            return;
        }
        boolean z11 = algorithmParameterSpec instanceof ECGenParameterSpec;
        if (z11 || (algorithmParameterSpec instanceof C5285b)) {
            m16687a(new C1497i(z11 ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : ((C5285b) algorithmParameterSpec).f24518a), secureRandom);
            return;
        }
        if (algorithmParameterSpec == null) {
            ProviderConfiguration providerConfiguration = BouncyCastleProvider.f33728c;
            if (providerConfiguration.mo16807b() != null) {
                C5288e c5288eMo16807b = providerConfiguration.mo16807b();
                this.f33035a = algorithmParameterSpec;
                C1384s c1384s3 = new C1384s(c5288eMo16807b.f24521a, c5288eMo16807b.f24523c, c5288eMo16807b.f24524d, c5288eMo16807b.f24525e, null);
                c1384s3.f5643d.bitLength();
                if (secureRandom == null) {
                    secureRandom = AbstractC5254o.m12722b();
                } else {
                    ThreadLocal threadLocal3 = AbstractC5254o.f24432a;
                }
                c8473c.getClass();
                c8473c.f35951b = secureRandom;
                c8473c.f35952c = c1384s3;
                AbstractC11246pc.m20524a(c1384s3.f5640a);
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                this.f33038d = true;
                return;
            }
        }
        if (algorithmParameterSpec != null || BouncyCastleProvider.f33728c.mo16807b() != null) {
            throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec: ".concat(algorithmParameterSpec.getClass().getName()));
        }
        throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
    }
}
