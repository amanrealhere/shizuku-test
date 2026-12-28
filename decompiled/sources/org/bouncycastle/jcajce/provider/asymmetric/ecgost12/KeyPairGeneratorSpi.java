package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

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
import p410qz.C8783q;
import p522w9.AbstractC11246pc;
import q00.C8473c;
import tz.AbstractC9929b;
import tz.C9933f;
import tz.InterfaceC9928a;
import x10.InterfaceC11602a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public AlgorithmParameterSpec f33064a;

    /* JADX INFO: renamed from: b */
    public final C8473c f33065b;

    /* JADX INFO: renamed from: c */
    public final String f33066c;

    /* JADX INFO: renamed from: d */
    public boolean f33067d;

    public KeyPairGeneratorSpi() {
        super("ECGOST3410-2012");
        this.f33064a = null;
        this.f33065b = new C8473c(1);
        this.f33066c = "ECGOST3410-2012";
        this.f33067d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m16693a(C1497i c1497i, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        C8783q c8783q = c1497i.f6024a;
        C5005i c5005iM19185d = AbstractC9929b.m19185d(c8783q);
        if (c5005iM19185d == null) {
            throw new InvalidAlgorithmParameterException(AbstractC2834b.m8495l("unknown curve: ", c8783q));
        }
        this.f33064a = new C5287d(AbstractC9929b.m19186e(c8783q), c5005iM19185d.f23591b.f23586a, c5005iM19185d.f23592c.m12423q(), c5005iM19185d.f23593d, c5005iM19185d.f23594e, c5005iM19185d.m12420r());
        C8783q c8783q2 = c1497i.f6025b;
        if (InterfaceC9928a.f40647o.m18033x(c8783q2)) {
            c8783q2 = InterfaceC11602a.f44918a;
        }
        C1396w c1396w = new C1396w(c5005iM19185d);
        c1396w.f5662s = c8783q;
        C1387t c1387t = new C1387t(c1396w, c8783q, c8783q2, null);
        c1387t.f5643d.bitLength();
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        C8473c c8473c = this.f33065b;
        c8473c.getClass();
        c8473c.f35951b = secureRandom;
        c8473c.f35952c = c1387t;
        AbstractC11246pc.m20524a(c1387t.f5640a);
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        this.f33067d = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        if (!this.f33067d) {
            throw new IllegalStateException("EC Key Pair Generator not initialised");
        }
        C5250m c5250mMo2526u = this.f33065b.mo2526u();
        C1402y c1402y = (C1402y) ((AbstractC1333b) c5250mMo2526u.f24428a);
        BigInteger bigInteger = ((C1399x) ((AbstractC1333b) c5250mMo2526u.f24429b)).f5673c;
        AlgorithmParameterSpec algorithmParameterSpec = this.f33064a;
        boolean z9 = algorithmParameterSpec instanceof C5288e;
        String str = this.f33066c;
        if (z9) {
            C5288e c5288e = (C5288e) algorithmParameterSpec;
            AbstractC6005h abstractC6005h = c5288e.f24521a;
            BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = new BCECGOST3410_2012PublicKey();
            bCECGOST3410_2012PublicKey.f33047a = "ECGOST3410-2012";
            C1384s c1384s = c1402y.f5659b;
            bCECGOST3410_2012PublicKey.f33047a = str;
            bCECGOST3410_2012PublicKey.f33048b = c1402y;
            bCECGOST3410_2012PublicKey.f33049c = EC5Util.m16736g(EC5Util.m16731b(abstractC6005h), c5288e);
            BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = new BCECGOST3410_2012PrivateKey();
            bCECGOST3410_2012PrivateKey.f33041a = "ECGOST3410-2012";
            bCECGOST3410_2012PrivateKey.f33046f = new PKCS12BagAttributeCarrierImpl();
            bCECGOST3410_2012PrivateKey.f33041a = str;
            bCECGOST3410_2012PrivateKey.f33043c = bigInteger;
            bCECGOST3410_2012PrivateKey.f33044d = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c5288e.f24523c), c5288e.f24524d, c5288e.f24525e.intValue());
            bCECGOST3410_2012PrivateKey.f33042b = bCECGOST3410_2012PublicKey.m16691c();
            bCECGOST3410_2012PrivateKey.f33045e = C4478f0.m11895q(bCECGOST3410_2012PublicKey.getEncoded()).f22023b;
            return new KeyPair(bCECGOST3410_2012PublicKey, bCECGOST3410_2012PrivateKey);
        }
        if (algorithmParameterSpec == null) {
            BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey2 = new BCECGOST3410_2012PublicKey();
            bCECGOST3410_2012PublicKey2.f33047a = str;
            bCECGOST3410_2012PublicKey2.f33048b = c1402y;
            bCECGOST3410_2012PublicKey2.f33049c = null;
            BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey2 = new BCECGOST3410_2012PrivateKey();
            bCECGOST3410_2012PrivateKey2.f33041a = "ECGOST3410-2012";
            bCECGOST3410_2012PrivateKey2.f33046f = new PKCS12BagAttributeCarrierImpl();
            bCECGOST3410_2012PrivateKey2.f33041a = str;
            bCECGOST3410_2012PrivateKey2.f33043c = bigInteger;
            bCECGOST3410_2012PrivateKey2.f33044d = null;
            return new KeyPair(bCECGOST3410_2012PublicKey2, bCECGOST3410_2012PrivateKey2);
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey3 = new BCECGOST3410_2012PublicKey();
        bCECGOST3410_2012PublicKey3.f33047a = "ECGOST3410-2012";
        C1384s c1384s2 = c1402y.f5659b;
        bCECGOST3410_2012PublicKey3.f33047a = str;
        bCECGOST3410_2012PublicKey3.f33048b = c1402y;
        if (c1384s2 instanceof C1387t) {
            C1387t c1387t = (C1387t) c1384s2;
            bCECGOST3410_2012PublicKey3.f33050d = new C9933f(c1387t.f5650H, c1387t.f5651L, c1387t.f5652M);
        }
        bCECGOST3410_2012PublicKey3.f33049c = eCParameterSpec;
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey3 = new BCECGOST3410_2012PrivateKey();
        bCECGOST3410_2012PrivateKey3.f33041a = "ECGOST3410-2012";
        bCECGOST3410_2012PrivateKey3.f33046f = new PKCS12BagAttributeCarrierImpl();
        bCECGOST3410_2012PrivateKey3.f33041a = str;
        bCECGOST3410_2012PrivateKey3.f33043c = bigInteger;
        bCECGOST3410_2012PrivateKey3.f33044d = eCParameterSpec;
        bCECGOST3410_2012PrivateKey3.f33042b = bCECGOST3410_2012PublicKey3.m16691c();
        bCECGOST3410_2012PrivateKey3.f33045e = C4478f0.m11895q(bCECGOST3410_2012PublicKey3.getEncoded()).f22023b;
        return new KeyPair(bCECGOST3410_2012PublicKey3, bCECGOST3410_2012PrivateKey3);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        AlgorithmParameterSpec algorithmParameterSpec = this.f33064a;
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
            m16693a((C1497i) algorithmParameterSpec, secureRandom);
            return;
        }
        boolean z9 = algorithmParameterSpec instanceof C5288e;
        C8473c c8473c = this.f33065b;
        if (z9) {
            C5288e c5288e = (C5288e) algorithmParameterSpec;
            this.f33064a = algorithmParameterSpec;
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
            this.f33067d = true;
            return;
        }
        if (algorithmParameterSpec instanceof ECParameterSpec) {
            ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
            this.f33064a = algorithmParameterSpec;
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
            this.f33067d = true;
            return;
        }
        boolean z11 = algorithmParameterSpec instanceof ECGenParameterSpec;
        if (z11 || (algorithmParameterSpec instanceof C5285b)) {
            String name = z11 ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : ((C5285b) algorithmParameterSpec).f24518a;
            C8783q c8783qM19187f = AbstractC9929b.m19187f(name);
            if (c8783qM19187f.m18033x(InterfaceC11602a.f44929l) || c8783qM19187f.m18033x(InterfaceC11602a.f44930m) || c8783qM19187f.m18033x(InterfaceC11602a.f44931n)) {
                m16693a(new C1497i(AbstractC9929b.m19187f(name), null), secureRandom);
                return;
            } else {
                m16693a(new C1497i(name), secureRandom);
                return;
            }
        }
        if (algorithmParameterSpec == null) {
            ProviderConfiguration providerConfiguration = BouncyCastleProvider.f33728c;
            if (providerConfiguration.mo16807b() != null) {
                C5288e c5288eMo16807b = providerConfiguration.mo16807b();
                this.f33064a = algorithmParameterSpec;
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
                this.f33067d = true;
                return;
            }
        }
        if (algorithmParameterSpec != null || BouncyCastleProvider.f33728c.mo16807b() != null) {
            throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec: ".concat(algorithmParameterSpec.getClass().getName()));
        }
        throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
    }
}
