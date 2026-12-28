package org.bouncycastle.jcajce.provider.asymmetric.compositekem;

import b50.AbstractC1064d;
import c20.AbstractC1500l;
import c20.C1498j;
import c20.C1499k;
import f00.C4469b;
import java.security.InvalidAlgorithmParameterException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.KdfUtil;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;
import q00.AbstractC8471a;
import u30.C10022e;
import y10.C12228a;
import y10.C12229b;
import y10.C12243p;

/* JADX INFO: loaded from: classes2.dex */
public class CompositeKeyGeneratorSpi extends KeyGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final C8783q f32843a;

    /* JADX INFO: renamed from: b */
    public C1499k f32844b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f32845c;

    /* JADX INFO: renamed from: d */
    public C1498j f32846d;

    public static class MLKEM1024_ECDH_BP384_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM1024_ECDH_BP384_SHA3_256() {
            super(InterfaceC10888a.f43392I);
        }
    }

    public static class MLKEM1024_ECDH_P384_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM1024_ECDH_P384_SHA3_256() {
            super(InterfaceC10888a.f43391H);
        }
    }

    public static class MLKEM1024_ECDH_P521_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM1024_ECDH_P521_SHA3_256() {
            super(InterfaceC10888a.f43394K);
        }
    }

    public static class MLKEM1024_RSA3072_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM1024_RSA3072_SHA3_256() {
            super(InterfaceC10888a.f43390G);
        }
    }

    public static class MLKEM1024_X448_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM1024_X448_SHA3_256() {
            super(InterfaceC10888a.f43393J);
        }
    }

    public static class MLKEM768_ECDH_BP256_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM768_ECDH_BP256_SHA3_256() {
            super(InterfaceC10888a.f43389F);
        }
    }

    public static class MLKEM768_ECDH_P256_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM768_ECDH_P256_SHA3_256() {
            super(InterfaceC10888a.f43387D);
        }
    }

    public static class MLKEM768_ECDH_P384_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM768_ECDH_P384_SHA3_256() {
            super(InterfaceC10888a.f43388E);
        }
    }

    public static class MLKEM768_RSA2048_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM768_RSA2048_SHA3_256() {
            super(InterfaceC10888a.f43420z);
        }
    }

    public static class MLKEM768_RSA3072_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM768_RSA3072_SHA3_256() {
            super(InterfaceC10888a.f43384A);
        }
    }

    public static class MLKEM768_RSA4096_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM768_RSA4096_SHA3_256() {
            super(InterfaceC10888a.f43385B);
        }
    }

    public static class MLKEM768_X25519_SHA3_256 extends CompositeKeyGeneratorSpi {
        public MLKEM768_X25519_SHA3_256() {
            super(InterfaceC10888a.f43386C);
        }
    }

    public CompositeKeyGeneratorSpi(C8783q c8783q) {
        this.f32843a = c8783q;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final SecretKey engineGenerateKey() {
        byte[] bArrM16643a;
        String str;
        byte[] bArrM19290a;
        AbstractC1500l abstractC1500l;
        CompositeMLKEMEngine compositeMLKEMEngine = new CompositeMLKEMEngine(this.f32843a, this.f32845c);
        C1499k c1499k = this.f32844b;
        if (c1499k != null) {
            C12229b c12229b = (C12229b) c1499k.f6030e;
            str = (String) c1499k.f6032b;
            try {
                C10022e c10022eM16644b = compositeMLKEMEngine.m16644b(c12229b);
                bArrM16643a = c10022eM16644b.m19291b();
                bArrM19290a = c10022eM16644b.m19290a();
                abstractC1500l = c1499k;
            } catch (Exception e2) {
                throw new IllegalStateException(AbstractC8471a.m17565z(e2, new StringBuilder("Encapsulation failed: ")), e2);
            }
        } else {
            C1498j c1498j = this.f32846d;
            C12228a c12228a = (C12228a) c1498j.f6027e;
            byte[] bArrM2647h = AbstractC1064d.m2647h(c1498j.f6028f);
            String str2 = (String) this.f32846d.f6032b;
            try {
                bArrM16643a = compositeMLKEMEngine.m16643a(c12228a, bArrM2647h);
                str = str2;
                bArrM19290a = bArrM2647h;
                abstractC1500l = c1498j;
            } catch (Exception e11) {
                throw new IllegalStateException(AbstractC8471a.m17565z(e11, new StringBuilder("Decapsulation failed: ")), e11);
            }
        }
        return new C12243p(new SecretKeySpec(KdfUtil.m16756b(abstractC1500l, bArrM16643a), str), bArrM19290a);
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported; use KEMGenerateSpec or KEMExtractSpec");
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported; use KEMGenerateSpec or KEMExtractSpec");
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        C4469b c4469b;
        this.f32845c = secureRandom;
        if (algorithmParameterSpec instanceof C1499k) {
            C1499k c1499k = (C1499k) algorithmParameterSpec;
            this.f32844b = c1499k;
            this.f32846d = null;
            PublicKey publicKey = c1499k.f6030e;
            if (publicKey instanceof C12229b) {
                c4469b = ((C12229b) publicKey).f46409c;
            } else {
                throw new InvalidAlgorithmParameterException("Public key must be a CompositePublicKey");
            }
        } else {
            if (!(algorithmParameterSpec instanceof C1498j)) {
                throw new InvalidAlgorithmParameterException("Unknown spec: ".concat(algorithmParameterSpec.getClass().getName()));
            }
            this.f32844b = null;
            C1498j c1498j = (C1498j) algorithmParameterSpec;
            this.f32846d = c1498j;
            PrivateKey privateKey = c1498j.f6027e;
            if (!(privateKey instanceof C12228a)) {
                throw new InvalidAlgorithmParameterException("Private key must be a CompositePrivateKey");
            }
            c4469b = ((C12228a) privateKey).f46406c;
        }
        C8783q c8783q = c4469b.f21996a;
        C8783q c8783q2 = this.f32843a;
        if (c8783q2 == null || c8783q2.m18033x(c8783q)) {
            return;
        }
        throw new InvalidAlgorithmParameterException("Key generator locked to " + c8783q2 + ", but key uses " + c8783q);
    }
}
