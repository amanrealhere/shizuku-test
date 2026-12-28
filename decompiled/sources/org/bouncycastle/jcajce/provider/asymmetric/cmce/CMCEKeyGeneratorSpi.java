package org.bouncycastle.jcajce.provider.asymmetric.cmce;

import b50.AbstractC1064d;
import c10.C1339d;
import c20.C1490b;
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
import p359ow.C8056e;
import q00.C8473c;
import u30.C10022e;
import y10.C12243p;

/* JADX INFO: loaded from: classes2.dex */
public class CMCEKeyGeneratorSpi extends KeyGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final C1339d f32829a;

    /* JADX INFO: renamed from: b */
    public C1499k f32830b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f32831c;

    /* JADX INFO: renamed from: d */
    public C1498j f32832d;

    public static class Mceliece460896 extends CMCEKeyGeneratorSpi {
        public Mceliece460896() {
            super(C1339d.f5503s);
        }
    }

    public static class Mceliece460896F extends CMCEKeyGeneratorSpi {
        public Mceliece460896F() {
            super(C1339d.f5488H);
        }
    }

    public static class Mceliece460896Pc extends CMCEKeyGeneratorSpi {
        public Mceliece460896Pc() {
            super(C1339d.f5489L);
        }
    }

    public static class Mceliece460896Pcf extends CMCEKeyGeneratorSpi {
        public Mceliece460896Pcf() {
            super(C1339d.f5490M);
        }
    }

    public static class Mceliece6688128 extends CMCEKeyGeneratorSpi {
        public Mceliece6688128() {
            super(C1339d.f5491Q);
        }
    }

    public static class Mceliece6688128F extends CMCEKeyGeneratorSpi {
        public Mceliece6688128F() {
            super(C1339d.f5493X);
        }
    }

    public static class Mceliece6688128Pc extends CMCEKeyGeneratorSpi {
        public Mceliece6688128Pc() {
            super(C1339d.f5494Y);
        }
    }

    public static class Mceliece6688128Pcf extends CMCEKeyGeneratorSpi {
        public Mceliece6688128Pcf() {
            super(C1339d.f5495Z);
        }
    }

    public static class Mceliece6960119 extends CMCEKeyGeneratorSpi {
        public Mceliece6960119() {
            super(C1339d.f5492V1);
        }
    }

    public static class Mceliece6960119F extends CMCEKeyGeneratorSpi {
        public Mceliece6960119F() {
            super(C1339d.f5496h2);
        }
    }

    public static class Mceliece6960119Pc extends CMCEKeyGeneratorSpi {
        public Mceliece6960119Pc() {
            super(C1339d.f5497i2);
        }
    }

    public static class Mceliece6960119Pcf extends CMCEKeyGeneratorSpi {
        public Mceliece6960119Pcf() {
            super(C1339d.f5498j2);
        }
    }

    public static class Mceliece8192128 extends CMCEKeyGeneratorSpi {
        public Mceliece8192128() {
            super(C1339d.f5499k2);
        }
    }

    public static class Mceliece8192128F extends CMCEKeyGeneratorSpi {
        public Mceliece8192128F() {
            super(C1339d.f5500l2);
        }
    }

    public static class Mceliece8192128Pc extends CMCEKeyGeneratorSpi {
        public Mceliece8192128Pc() {
            super(C1339d.f5501m2);
        }
    }

    public static class Mceliece8192128Pcf extends CMCEKeyGeneratorSpi {
        public Mceliece8192128Pcf() {
            super(C1339d.f5502n2);
        }
    }

    public CMCEKeyGeneratorSpi() {
        this(null);
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final SecretKey engineGenerateKey() {
        C1499k c1499k = this.f32830b;
        if (c1499k != null) {
            C10022e c10022eM17152P = new C8056e(this.f32831c).m17152P(((BCCMCEPublicKey) c1499k.f6030e).f32819a);
            try {
                return new C12243p(new SecretKeySpec(KdfUtil.m16756b(this.f32830b, c10022eM17152P.m19291b()), (String) this.f32830b.f6032b), c10022eM17152P.m19290a());
            } finally {
                try {
                    c10022eM17152P.destroy();
                } catch (DestroyFailedException unused) {
                }
            }
        }
        C8473c c8473c = new C8473c(((BCCMCEPrivateKey) this.f32832d.f6027e).f32817a);
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f32832d.f6028f);
        byte[] bArrM16756b = KdfUtil.m16756b(this.f32832d, c8473c.m17576k(bArrM2647h));
        try {
            return new C12243p(new SecretKeySpec(bArrM16756b, (String) this.f32832d.f6032b), bArrM2647h);
        } finally {
            Arrays.fill(bArrM16756b, (byte) 0);
        }
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported");
    }

    public CMCEKeyGeneratorSpi(C1339d c1339d) {
        this.f32829a = c1339d;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported");
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        this.f32831c = secureRandom;
        boolean z9 = algorithmParameterSpec instanceof C1499k;
        C1339d c1339d = this.f32829a;
        if (z9) {
            this.f32830b = (C1499k) algorithmParameterSpec;
            this.f32832d = null;
            if (c1339d != null) {
                String str = C1490b.m3338a(c1339d.f5504a).f6002a;
                if (!str.equals(this.f32830b.f6030e.getAlgorithm())) {
                    throw new InvalidAlgorithmParameterException("key generator locked to ".concat(str));
                }
                return;
            }
            return;
        }
        if (!(algorithmParameterSpec instanceof C1498j)) {
            throw new InvalidAlgorithmParameterException("unknown spec");
        }
        this.f32830b = null;
        this.f32832d = (C1498j) algorithmParameterSpec;
        if (c1339d != null) {
            String str2 = C1490b.m3338a(c1339d.f5504a).f6002a;
            if (!str2.equals(this.f32832d.f6027e.getAlgorithm())) {
                throw new InvalidAlgorithmParameterException("key generator locked to ".concat(str2));
            }
        }
    }
}
