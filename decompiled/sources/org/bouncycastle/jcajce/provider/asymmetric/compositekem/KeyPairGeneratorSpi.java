package org.bouncycastle.jcajce.provider.asymmetric.compositekem;

import b50.AbstractC1064d;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;
import y10.C12228a;
import y10.C12229b;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends java.security.KeyPairGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final C8783q f32853a;

    /* JADX INFO: renamed from: b */
    public final KeyPairGenerator[] f32854b;

    public static final class MLKEM1024_ECDH_BP384_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM1024_ECDH_BP384_SHA3_256() {
            super(InterfaceC10888a.f43392I);
        }
    }

    public static final class MLKEM1024_ECDH_P384_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM1024_ECDH_P384_SHA3_256() {
            super(InterfaceC10888a.f43391H);
        }
    }

    public static final class MLKEM1024_ECDH_P521_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM1024_ECDH_P521_SHA3_256() {
            super(InterfaceC10888a.f43394K);
        }
    }

    public static final class MLKEM1024_RSA3072_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM1024_RSA3072_SHA3_256() {
            super(InterfaceC10888a.f43390G);
        }
    }

    public static final class MLKEM1024_X448_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM1024_X448_SHA3_256() {
            super(InterfaceC10888a.f43393J);
        }
    }

    public static final class MLKEM768_ECDH_BP256_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM768_ECDH_BP256_SHA3_256() {
            super(InterfaceC10888a.f43389F);
        }
    }

    public static final class MLKEM768_ECDH_P256_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM768_ECDH_P256_SHA3_256() {
            super(InterfaceC10888a.f43387D);
        }
    }

    public static final class MLKEM768_ECDH_P384_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM768_ECDH_P384_SHA3_256() {
            super(InterfaceC10888a.f43388E);
        }
    }

    public static final class MLKEM768_RSA2048_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM768_RSA2048_SHA3_256() {
            super(InterfaceC10888a.f43420z);
        }
    }

    public static final class MLKEM768_RSA3072_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM768_RSA3072_SHA3_256() {
            super(InterfaceC10888a.f43384A);
        }
    }

    public static final class MLKEM768_RSA4096_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM768_RSA4096_SHA3_256() {
            super(InterfaceC10888a.f43385B);
        }
    }

    public static final class MLKEM768_X25519_SHA3_256 extends KeyPairGeneratorSpi {
        public MLKEM768_X25519_SHA3_256() {
            super(InterfaceC10888a.f43386C);
        }
    }

    public KeyPairGeneratorSpi(C8783q c8783q) {
        this.f32853a = c8783q;
        String[] strArr = (String[]) CompositeIndex.f32839a.get(c8783q);
        AlgorithmParameterSpec[] algorithmParameterSpecArr = (AlgorithmParameterSpec[]) CompositeIndex.f32842d.get(c8783q);
        this.f32854b = new KeyPairGenerator[strArr.length];
        for (int i11 = 0; i11 != strArr.length; i11++) {
            try {
                this.f32854b[i11] = KeyPairGenerator.getInstance(CompositeIndex.m16634a(strArr[i11]), "BC");
                AlgorithmParameterSpec algorithmParameterSpec = algorithmParameterSpecArr[i11];
                if (algorithmParameterSpec != null) {
                    this.f32854b[i11].initialize(algorithmParameterSpec);
                }
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, "unable to create base generator: " + e2.getMessage());
            }
        }
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        KeyPairGenerator[] keyPairGeneratorArr = this.f32854b;
        PublicKey[] publicKeyArr = new PublicKey[keyPairGeneratorArr.length];
        PrivateKey[] privateKeyArr = new PrivateKey[keyPairGeneratorArr.length];
        for (int i11 = 0; i11 < keyPairGeneratorArr.length; i11++) {
            KeyPair keyPairGenerateKeyPair = keyPairGeneratorArr[i11].generateKeyPair();
            publicKeyArr[i11] = keyPairGenerateKeyPair.getPublic();
            privateKeyArr[i11] = keyPairGenerateKeyPair.getPrivate();
        }
        C8783q c8783q = this.f32853a;
        return new KeyPair(new C12229b(c8783q, publicKeyArr), new C12228a(c8783q, privateKeyArr));
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec != null) {
            throw new IllegalArgumentException("use initialize only for custom SecureRandom; AlgorithmParameterSpec must be null because it is determined by the algorithm name");
        }
        AlgorithmParameterSpec[] algorithmParameterSpecArr = (AlgorithmParameterSpec[]) CompositeIndex.f32842d.get(this.f32853a);
        for (int i11 = 0; i11 != algorithmParameterSpecArr.length; i11++) {
            AlgorithmParameterSpec algorithmParameterSpec2 = algorithmParameterSpecArr[i11];
            if (algorithmParameterSpec2 != null) {
                this.f32854b[i11].initialize(algorithmParameterSpec2, secureRandom);
            }
        }
    }
}
