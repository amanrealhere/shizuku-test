package org.bouncycastle.jcajce.provider.asymmetric.compositesignatures;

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
    public final C8783q f32861a;

    /* JADX INFO: renamed from: b */
    public final KeyPairGenerator[] f32862b;

    public static final class MLDSA44_ECDSA_P256_SHA256 extends KeyPairGeneratorSpi {
        public MLDSA44_ECDSA_P256_SHA256() {
            super(InterfaceC10888a.f43405k);
        }
    }

    public static final class MLDSA44_Ed25519_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA44_Ed25519_SHA512() {
            super(InterfaceC10888a.f43404j);
        }
    }

    public static final class MLDSA44_RSA2048_PKCS15_SHA256 extends KeyPairGeneratorSpi {
        public MLDSA44_RSA2048_PKCS15_SHA256() {
            super(InterfaceC10888a.f43403i);
        }
    }

    public static final class MLDSA44_RSA2048_PSS_SHA256 extends KeyPairGeneratorSpi {
        public MLDSA44_RSA2048_PSS_SHA256() {
            super(InterfaceC10888a.f43402h);
        }
    }

    public static final class MLDSA65_ECDSA_P256_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_ECDSA_P256_SHA512() {
            super(InterfaceC10888a.f43410p);
        }
    }

    public static final class MLDSA65_ECDSA_P384_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_ECDSA_P384_SHA512() {
            super(InterfaceC10888a.f43411q);
        }
    }

    public static final class MLDSA65_ECDSA_brainpoolP256r1_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_ECDSA_brainpoolP256r1_SHA512() {
            super(InterfaceC10888a.f43412r);
        }
    }

    public static final class MLDSA65_Ed25519_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_Ed25519_SHA512() {
            super(InterfaceC10888a.f43413s);
        }
    }

    public static final class MLDSA65_RSA3072_PKCS15_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_RSA3072_PKCS15_SHA512() {
            super(InterfaceC10888a.f43407m);
        }
    }

    public static final class MLDSA65_RSA3072_PSS_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_RSA3072_PSS_SHA512() {
            super(InterfaceC10888a.f43406l);
        }
    }

    public static final class MLDSA65_RSA4096_PKCS15_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_RSA4096_PKCS15_SHA512() {
            super(InterfaceC10888a.f43409o);
        }
    }

    public static final class MLDSA65_RSA4096_PSS_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA65_RSA4096_PSS_SHA512() {
            super(InterfaceC10888a.f43408n);
        }
    }

    public static final class MLDSA87_ECDSA_P384_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA87_ECDSA_P384_SHA512() {
            super(InterfaceC10888a.f43414t);
        }
    }

    public static final class MLDSA87_ECDSA_P521_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA87_ECDSA_P521_SHA512() {
            super(InterfaceC10888a.f43419y);
        }
    }

    public static final class MLDSA87_ECDSA_brainpoolP384r1_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA87_ECDSA_brainpoolP384r1_SHA512() {
            super(InterfaceC10888a.f43415u);
        }
    }

    public static final class MLDSA87_Ed448_SHAKE256 extends KeyPairGeneratorSpi {
        public MLDSA87_Ed448_SHAKE256() {
            super(InterfaceC10888a.f43416v);
        }
    }

    public static final class MLDSA87_RSA3072_PSS_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA87_RSA3072_PSS_SHA512() {
            super(InterfaceC10888a.f43417w);
        }
    }

    public static final class MLDSA87_RSA4096_PSS_SHA512 extends KeyPairGeneratorSpi {
        public MLDSA87_RSA4096_PSS_SHA512() {
            super(InterfaceC10888a.f43418x);
        }
    }

    public KeyPairGeneratorSpi(C8783q c8783q) {
        this.f32861a = c8783q;
        String[] strArr = (String[]) CompositeIndex.f32855a.get(c8783q);
        AlgorithmParameterSpec[] algorithmParameterSpecArr = (AlgorithmParameterSpec[]) CompositeIndex.f32856b.get(c8783q);
        this.f32862b = new KeyPairGenerator[strArr.length];
        for (int i11 = 0; i11 != strArr.length; i11++) {
            try {
                this.f32862b[i11] = KeyPairGenerator.getInstance(CompositeIndex.m16647a(strArr[i11]), "BC");
                AlgorithmParameterSpec algorithmParameterSpec = algorithmParameterSpecArr[i11];
                if (algorithmParameterSpec != null) {
                    this.f32862b[i11].initialize(algorithmParameterSpec);
                }
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, "unable to create base generator");
            }
        }
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        KeyPairGenerator[] keyPairGeneratorArr = this.f32862b;
        PublicKey[] publicKeyArr = new PublicKey[keyPairGeneratorArr.length];
        PrivateKey[] privateKeyArr = new PrivateKey[keyPairGeneratorArr.length];
        for (int i11 = 0; i11 < keyPairGeneratorArr.length; i11++) {
            KeyPair keyPairGenerateKeyPair = keyPairGeneratorArr[i11].generateKeyPair();
            publicKeyArr[i11] = keyPairGenerateKeyPair.getPublic();
            privateKeyArr[i11] = keyPairGenerateKeyPair.getPrivate();
        }
        C8783q c8783q = this.f32861a;
        return new KeyPair(new C12229b(c8783q, publicKeyArr), new C12228a(c8783q, privateKeyArr));
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec != null) {
            throw new IllegalArgumentException("Use initialize only for custom SecureRandom. AlgorithmParameterSpec must be null because it is determined by algorithm name.");
        }
        AlgorithmParameterSpec[] algorithmParameterSpecArr = (AlgorithmParameterSpec[]) CompositeIndex.f32856b.get(this.f32861a);
        for (int i11 = 0; i11 != algorithmParameterSpecArr.length; i11++) {
            AlgorithmParameterSpec algorithmParameterSpec2 = algorithmParameterSpecArr[i11];
            if (algorithmParameterSpec2 != null) {
                this.f32862b[i11].initialize(algorithmParameterSpec2, secureRandom);
            }
        }
    }
}
