package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1390u;
import c10.C1399x;
import c10.C1402y;
import com.samsung.android.ocr.AbstractC2834b;
import d20.AbstractC3825e;
import g00.C5004h;
import g00.C5005i;
import g00.C5007k;
import h00.AbstractC5254o;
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
import java.util.Hashtable;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import q00.C8473c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class KeyPairGeneratorSpi extends KeyPairGenerator {

    public static class ECDH extends C7902EC {
        public ECDH() {
            super("ECDH", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECDHC extends C7902EC {
        public ECDHC() {
            super("ECDHC", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECDSA extends C7902EC {
        public ECDSA() {
            super("ECDSA", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECMQV extends C7902EC {
        public ECMQV() {
            super("ECMQV", BouncyCastleProvider.f33728c);
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi$EC */
    public static class C7902EC extends KeyPairGeneratorSpi {

        /* JADX INFO: renamed from: h */
        public static final Hashtable f33012h;

        /* JADX INFO: renamed from: a */
        public C1390u f33013a;

        /* JADX INFO: renamed from: b */
        public final C8473c f33014b;

        /* JADX INFO: renamed from: c */
        public AlgorithmParameterSpec f33015c;

        /* JADX INFO: renamed from: d */
        public int f33016d;

        /* JADX INFO: renamed from: e */
        public boolean f33017e;

        /* JADX INFO: renamed from: f */
        public final String f33018f;

        /* JADX INFO: renamed from: g */
        public final ProviderConfiguration f33019g;

        static {
            Hashtable hashtable = new Hashtable();
            f33012h = hashtable;
            hashtable.put(192, new ECGenParameterSpec("prime192v1"));
            hashtable.put(239, new ECGenParameterSpec("prime239v1"));
            hashtable.put(256, new ECGenParameterSpec("prime256v1"));
            hashtable.put(224, new ECGenParameterSpec("P-224"));
            hashtable.put(384, new ECGenParameterSpec("P-384"));
            hashtable.put(521, new ECGenParameterSpec("P-521"));
        }

        public C7902EC() {
            super("EC");
            this.f33014b = new C8473c(1);
            this.f33015c = null;
            this.f33016d = 239;
            AbstractC5254o.m12722b();
            this.f33017e = false;
            this.f33018f = "EC";
            this.f33019g = BouncyCastleProvider.f33728c;
        }

        /* JADX INFO: renamed from: a */
        public final void m16682a(String str, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            C5005i c5005iM16678d = ECUtils.m16678d(str, this.f33019g);
            if (c5005iM16678d == null) {
                throw new InvalidAlgorithmParameterException(AbstractC2834b.m8492i("unknown curve name: ", str));
            }
            C5007k c5007k = c5005iM16678d.f23592c;
            C5004h c5004h = c5005iM16678d.f23591b;
            this.f33015c = new C5287d(str, c5004h.f23586a, c5007k.m12423q(), c5005iM16678d.f23593d, c5005iM16678d.f23594e, null);
            this.f33013a = new C1390u(new C1384s(c5004h.f23586a, c5007k.m12423q(), c5005iM16678d.f23593d, c5005iM16678d.f23594e, null), secureRandom);
        }

        @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
        public final KeyPair generateKeyPair() {
            if (!this.f33017e) {
                initialize(this.f33016d, new SecureRandom());
            }
            C5250m c5250mMo2526u = this.f33014b.mo2526u();
            C1402y c1402y = (C1402y) ((AbstractC1333b) c5250mMo2526u.f24428a);
            C1399x c1399x = (C1399x) ((AbstractC1333b) c5250mMo2526u.f24429b);
            AlgorithmParameterSpec algorithmParameterSpec = this.f33015c;
            boolean z9 = algorithmParameterSpec instanceof C5288e;
            ProviderConfiguration providerConfiguration = this.f33019g;
            String str = this.f33018f;
            if (z9) {
                C5288e c5288e = (C5288e) algorithmParameterSpec;
                BCECPublicKey bCECPublicKey = new BCECPublicKey(str, c1402y, c5288e, providerConfiguration);
                return new KeyPair(bCECPublicKey, new BCECPrivateKey(this.f33018f, c1399x, bCECPublicKey, c5288e, this.f33019g));
            }
            if (algorithmParameterSpec == null) {
                return new KeyPair(new BCECPublicKey(str, c1402y, providerConfiguration), new BCECPrivateKey(str, c1399x, providerConfiguration));
            }
            ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
            BCECPublicKey bCECPublicKey2 = new BCECPublicKey(str, c1402y, eCParameterSpec, providerConfiguration);
            return new KeyPair(bCECPublicKey2, new BCECPrivateKey(this.f33018f, c1399x, bCECPublicKey2, eCParameterSpec, this.f33019g));
        }

        @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
        public final void initialize(int i11, SecureRandom secureRandom) {
            this.f33016d = i11;
            ECGenParameterSpec eCGenParameterSpec = (ECGenParameterSpec) f33012h.get(Integer.valueOf(i11));
            if (eCGenParameterSpec == null) {
                throw new InvalidParameterException("unknown key size.");
            }
            try {
                initialize(eCGenParameterSpec, secureRandom);
            } catch (InvalidAlgorithmParameterException unused) {
                throw new InvalidParameterException("key size not configurable.");
            }
        }

        @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
        public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            String name;
            C1390u c1390u;
            C5005i c5005iM16678d;
            C1390u c1390u2;
            ProviderConfiguration providerConfiguration = this.f33019g;
            if (algorithmParameterSpec != null) {
                if (algorithmParameterSpec instanceof C5288e) {
                    this.f33015c = algorithmParameterSpec;
                    C5288e c5288e = (C5288e) algorithmParameterSpec;
                    c1390u2 = new C1390u(new C1384s(c5288e.f24521a, c5288e.f24523c, c5288e.f24524d, c5288e.f24525e, null), secureRandom);
                } else if (algorithmParameterSpec instanceof ECParameterSpec) {
                    this.f33015c = algorithmParameterSpec;
                    ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
                    if ((eCParameterSpec instanceof C5287d) && (c5005iM16678d = ECUtils.m16678d(((C5287d) eCParameterSpec).f24520a, providerConfiguration)) != null) {
                        c1390u = new C1390u(new C1384s(c5005iM16678d.f23591b.f23586a, c5005iM16678d.f23592c.m12423q(), c5005iM16678d.f23593d, c5005iM16678d.f23594e, null), secureRandom);
                    } else {
                        AbstractC6005h abstractC6005hM16730a = EC5Util.m16730a(eCParameterSpec.getCurve());
                        c1390u = new C1390u(new C1384s(abstractC6005hM16730a, EC5Util.m16732c(abstractC6005hM16730a, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), null), secureRandom);
                    }
                    this.f33013a = c1390u;
                } else {
                    if (algorithmParameterSpec instanceof ECGenParameterSpec) {
                        name = ((ECGenParameterSpec) algorithmParameterSpec).getName();
                    } else if (algorithmParameterSpec instanceof C5285b) {
                        name = ((C5285b) algorithmParameterSpec).f24518a;
                    } else {
                        String strM11180a = AbstractC3825e.m11180a(algorithmParameterSpec);
                        if (strM11180a == null) {
                            throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + algorithmParameterSpec);
                        }
                        m16682a(strM11180a, secureRandom);
                    }
                    m16682a(name, secureRandom);
                }
                this.f33014b.mo2525K(this.f33013a);
                this.f33017e = true;
            }
            C5288e c5288eMo16807b = providerConfiguration.mo16807b();
            if (c5288eMo16807b == null) {
                throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
            }
            this.f33015c = null;
            c1390u2 = new C1390u(new C1384s(c5288eMo16807b.f24521a, c5288eMo16807b.f24523c, c5288eMo16807b.f24524d, c5288eMo16807b.f24525e, null), secureRandom);
            this.f33013a = c1390u2;
            this.f33014b.mo2525K(this.f33013a);
            this.f33017e = true;
        }

        public C7902EC(String str, ProviderConfiguration providerConfiguration) {
            super(str);
            this.f33014b = new C8473c(1);
            this.f33015c = null;
            this.f33016d = 239;
            AbstractC5254o.m12722b();
            this.f33017e = false;
            this.f33018f = str;
            this.f33019g = providerConfiguration;
        }
    }
}
