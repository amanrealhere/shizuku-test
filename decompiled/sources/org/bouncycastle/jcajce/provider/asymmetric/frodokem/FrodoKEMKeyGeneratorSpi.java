package org.bouncycastle.jcajce.provider.asymmetric.frodokem;

import b50.AbstractC1064d;
import c10.C1358j0;
import c20.C1494f;
import c20.C1498j;
import c20.C1499k;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;
import org.bouncycastle.jcajce.provider.asymmetric.util.KdfUtil;
import q00.C8473c;
import q00.C8489s;
import u30.C10022e;
import y10.C12243p;

/* JADX INFO: loaded from: classes2.dex */
public class FrodoKEMKeyGeneratorSpi extends KeyGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final C1358j0 f33144a;

    /* JADX INFO: renamed from: b */
    public C1499k f33145b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f33146c;

    /* JADX INFO: renamed from: d */
    public C1498j f33147d;

    public static class EFrodokem1344Aes extends FrodoKEMKeyGeneratorSpi {
        public EFrodokem1344Aes() {
            super(C1358j0.f5547Z);
        }
    }

    public static class EFrodokem1344Shake extends FrodoKEMKeyGeneratorSpi {
        public EFrodokem1344Shake() {
            super(C1358j0.f5543M);
        }
    }

    public static class EFrodokem976Aes extends FrodoKEMKeyGeneratorSpi {
        public EFrodokem976Aes() {
            super(C1358j0.f5546Y);
        }
    }

    public static class EFrodokem976Shake extends FrodoKEMKeyGeneratorSpi {
        public EFrodokem976Shake() {
            super(C1358j0.f5542L);
        }
    }

    public static class Frodokem1344Aes extends FrodoKEMKeyGeneratorSpi {
        public Frodokem1344Aes() {
            super(C1358j0.f5545X);
        }
    }

    public static class Frodokem1344Shake extends FrodoKEMKeyGeneratorSpi {
        public Frodokem1344Shake() {
            super(C1358j0.f5541H);
        }
    }

    public static class Frodokem976Aes extends FrodoKEMKeyGeneratorSpi {
        public Frodokem976Aes() {
            super(C1358j0.f5544Q);
        }
    }

    public static class Frodokem976Shake extends FrodoKEMKeyGeneratorSpi {
        public Frodokem976Shake() {
            super(C1358j0.f5548s);
        }
    }

    public FrodoKEMKeyGeneratorSpi() {
        this(null);
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final SecretKey engineGenerateKey() {
        C1499k c1499k = this.f33145b;
        if (c1499k != null) {
            C10022e c10022eM17605a = new C8489s(this.f33146c).m17605a(((BCFrodoKEMPublicKey) c1499k.f6030e).f33134a);
            try {
                return new C12243p(new SecretKeySpec(KdfUtil.m16756b(this.f33145b, c10022eM17605a.m19291b()), (String) this.f33145b.f6032b), c10022eM17605a.m19290a());
            } finally {
                try {
                    c10022eM17605a.destroy();
                } catch (DestroyFailedException unused) {
                }
            }
        }
        C8473c c8473c = new C8473c(((BCFrodoKEMPrivateKey) this.f33147d.f6027e).f33132a);
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33147d.f6028f);
        byte[] bArrM16756b = KdfUtil.m16756b(this.f33147d, c8473c.m17576k(bArrM2647h));
        try {
            return new C12243p(new SecretKeySpec(bArrM16756b, (String) this.f33147d.f6032b), bArrM2647h);
        } finally {
            Arrays.fill(bArrM16756b, (byte) 0);
        }
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported");
    }

    public FrodoKEMKeyGeneratorSpi(C1358j0 c1358j0) {
        this.f33144a = c1358j0;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported");
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        this.f33146c = secureRandom;
        boolean z9 = algorithmParameterSpec instanceof C1499k;
        C1358j0 c1358j0 = this.f33144a;
        if (z9) {
            this.f33145b = (C1499k) algorithmParameterSpec;
            this.f33147d = null;
            if (c1358j0 != null) {
                String str = C1494f.m3340a(c1358j0.f5549a).f6020a;
                if (!str.equals(this.f33145b.f6030e.getAlgorithm())) {
                    throw new InvalidAlgorithmParameterException("key generator locked to ".concat(str));
                }
                return;
            }
            return;
        }
        if (!(algorithmParameterSpec instanceof C1498j)) {
            throw new InvalidAlgorithmParameterException("unknown spec");
        }
        this.f33145b = null;
        this.f33147d = (C1498j) algorithmParameterSpec;
        if (c1358j0 != null) {
            String str2 = C1494f.m3340a(c1358j0.f5549a).f6020a;
            if (!str2.equals(this.f33147d.f6027e.getAlgorithm())) {
                throw new InvalidAlgorithmParameterException("key generator locked to ".concat(str2));
            }
        }
    }
}
