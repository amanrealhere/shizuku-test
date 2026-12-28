package org.bouncycastle.jcajce.provider.asymmetric.slhdsa;

import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1374o1;
import c10.C1380q1;
import c10.C1386s1;
import c10.C1389t1;
import c20.C1514z;
import d20.AbstractC3825e;
import h00.AbstractC5254o;
import h00.C5250m;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import q00.C8473c;

/* JADX INFO: loaded from: classes2.dex */
public class SLHDSAKeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: e */
    public static final HashMap f33288e;

    /* JADX INFO: renamed from: a */
    public C1374o1 f33289a;

    /* JADX INFO: renamed from: b */
    public final C8473c f33290b;

    /* JADX INFO: renamed from: c */
    public final SecureRandom f33291c;

    /* JADX INFO: renamed from: d */
    public boolean f33292d;

    public static class Hash extends SLHDSAKeyPairGeneratorSpi {
        public Hash() throws NoSuchAlgorithmException {
            super("HASH-SLH-DSA");
        }
    }

    public static class HashSha2_128f extends SLHDSAKeyPairGeneratorSpi {
        public HashSha2_128f() {
            super(C1514z.f6078n);
        }
    }

    public static class HashSha2_128s extends SLHDSAKeyPairGeneratorSpi {
        public HashSha2_128s() {
            super(C1514z.f6079o);
        }
    }

    public static class HashSha2_192f extends SLHDSAKeyPairGeneratorSpi {
        public HashSha2_192f() {
            super(C1514z.f6080p);
        }
    }

    public static class HashSha2_192s extends SLHDSAKeyPairGeneratorSpi {
        public HashSha2_192s() {
            super(C1514z.f6081q);
        }
    }

    public static class HashSha2_256f extends SLHDSAKeyPairGeneratorSpi {
        public HashSha2_256f() {
            super(C1514z.f6082r);
        }
    }

    public static class HashSha2_256s extends SLHDSAKeyPairGeneratorSpi {
        public HashSha2_256s() {
            super(C1514z.f6083s);
        }
    }

    public static class HashShake_128f extends SLHDSAKeyPairGeneratorSpi {
        public HashShake_128f() {
            super(C1514z.f6084t);
        }
    }

    public static class HashShake_128s extends SLHDSAKeyPairGeneratorSpi {
        public HashShake_128s() {
            super(C1514z.f6085u);
        }
    }

    public static class HashShake_192f extends SLHDSAKeyPairGeneratorSpi {
        public HashShake_192f() {
            super(C1514z.f6086v);
        }
    }

    public static class HashShake_192s extends SLHDSAKeyPairGeneratorSpi {
        public HashShake_192s() {
            super(C1514z.f6087w);
        }
    }

    public static class HashShake_256f extends SLHDSAKeyPairGeneratorSpi {
        public HashShake_256f() {
            super(C1514z.f6088x);
        }
    }

    public static class HashShake_256s extends SLHDSAKeyPairGeneratorSpi {
        public HashShake_256s() {
            super(C1514z.f6089y);
        }
    }

    public static class Pure extends SLHDSAKeyPairGeneratorSpi {
        public Pure() throws NoSuchAlgorithmException {
            super("SLH-DSA");
        }
    }

    public static class Sha2_128f extends SLHDSAKeyPairGeneratorSpi {
        public Sha2_128f() {
            super(C1514z.f6066b);
        }
    }

    public static class Sha2_128s extends SLHDSAKeyPairGeneratorSpi {
        public Sha2_128s() {
            super(C1514z.f6067c);
        }
    }

    public static class Sha2_192f extends SLHDSAKeyPairGeneratorSpi {
        public Sha2_192f() {
            super(C1514z.f6068d);
        }
    }

    public static class Sha2_192s extends SLHDSAKeyPairGeneratorSpi {
        public Sha2_192s() {
            super(C1514z.f6069e);
        }
    }

    public static class Sha2_256f extends SLHDSAKeyPairGeneratorSpi {
        public Sha2_256f() {
            super(C1514z.f6070f);
        }
    }

    public static class Sha2_256s extends SLHDSAKeyPairGeneratorSpi {
        public Sha2_256s() {
            super(C1514z.f6071g);
        }
    }

    public static class Shake_128f extends SLHDSAKeyPairGeneratorSpi {
        public Shake_128f() {
            super(C1514z.f6072h);
        }
    }

    public static class Shake_128s extends SLHDSAKeyPairGeneratorSpi {
        public Shake_128s() {
            super(C1514z.f6073i);
        }
    }

    public static class Shake_192f extends SLHDSAKeyPairGeneratorSpi {
        public Shake_192f() {
            super(C1514z.f6074j);
        }
    }

    public static class Shake_192s extends SLHDSAKeyPairGeneratorSpi {
        public Shake_192s() {
            super(C1514z.f6075k);
        }
    }

    public static class Shake_256f extends SLHDSAKeyPairGeneratorSpi {
        public Shake_256f() {
            super(C1514z.f6076l);
        }
    }

    public static class Shake_256s extends SLHDSAKeyPairGeneratorSpi {
        public Shake_256s() {
            super(C1514z.f6077m);
        }
    }

    static {
        HashMap map = new HashMap();
        f33288e = map;
        C1514z c1514z = C1514z.f6066b;
        map.put("SLH-DSA-SHA2-128F", C1380q1.f5605d);
        map.put("SLH-DSA-SHA2-128S", C1380q1.f5606e);
        map.put("SLH-DSA-SHA2-192F", C1380q1.f5607f);
        map.put("SLH-DSA-SHA2-192S", C1380q1.f5608g);
        map.put("SLH-DSA-SHA2-256F", C1380q1.f5609h);
        map.put("SLH-DSA-SHA2-256S", C1380q1.f5610i);
        map.put("SLH-DSA-SHAKE-128F", C1380q1.f5611j);
        map.put("SLH-DSA-SHAKE-128S", C1380q1.f5612k);
        map.put("SLH-DSA-SHAKE-192F", C1380q1.f5613l);
        map.put("SLH-DSA-SHAKE-192S", C1380q1.f5614m);
        map.put("SLH-DSA-SHAKE-256F", C1380q1.f5615n);
        map.put("SLH-DSA-SHAKE-256S", C1380q1.f5616o);
        map.put("SLH-DSA-SHA2-128F-WITH-SHA256", C1380q1.f5617p);
        map.put("SLH-DSA-SHA2-128S-WITH-SHA256", C1380q1.f5618q);
        map.put("SLH-DSA-SHA2-192F-WITH-SHA512", C1380q1.f5619r);
        map.put("SLH-DSA-SHA2-192S-WITH-SHA512", C1380q1.f5620s);
        map.put("SLH-DSA-SHA2-256F-WITH-SHA512", C1380q1.f5621t);
        map.put("SLH-DSA-SHA2-256S-WITH-SHA512", C1380q1.f5622u);
        map.put("SLH-DSA-SHAKE-128F-WITH-SHAKE128", C1380q1.f5623v);
        map.put("SLH-DSA-SHAKE-128S-WITH-SHAKE128", C1380q1.f5624w);
        map.put("SLH-DSA-SHAKE-192F-WITH-SHAKE256", C1380q1.f5625x);
        map.put("SLH-DSA-SHAKE-192S-WITH-SHAKE256", C1380q1.f5626y);
        map.put("SLH-DSA-SHAKE-256F-WITH-SHAKE256", C1380q1.f5627z);
        map.put("SLH-DSA-SHAKE-256S-WITH-SHAKE256", C1380q1.f5604A);
    }

    public SLHDSAKeyPairGeneratorSpi(C1514z c1514z) {
        super("SLH-DSA-".concat(AbstractC1071k.m2680h(c1514z.f6090a)));
        C8473c c8473c = new C8473c(6);
        this.f33290b = c8473c;
        SecureRandom secureRandomM12722b = AbstractC5254o.m12722b();
        this.f33291c = secureRandomM12722b;
        this.f33292d = false;
        C1374o1 c1374o1 = new C1374o1(secureRandomM12722b, (C1380q1) f33288e.get(c1514z.f6090a));
        this.f33289a = c1374o1;
        c8473c.f35951b = c1374o1.f24422a;
        c8473c.f35952c = c1374o1.f5588c;
        this.f33292d = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        boolean z9 = this.f33292d;
        C8473c c8473c = this.f33290b;
        if (!z9) {
            boolean zStartsWith = getAlgorithm().startsWith("HASH");
            SecureRandom secureRandom = this.f33291c;
            this.f33289a = zStartsWith ? new C1374o1(secureRandom, C1380q1.f5617p) : new C1374o1(secureRandom, C1380q1.f5605d);
            c8473c.mo2525K(this.f33289a);
            this.f33292d = true;
        }
        C5250m c5250mMo2526u = c8473c.mo2526u();
        C1389t1 c1389t1 = (C1389t1) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1386s1 c1386s1 = (C1386s1) ((AbstractC1333b) c5250mMo2526u.f24429b);
        BCSLHDSAPublicKey bCSLHDSAPublicKey = new BCSLHDSAPublicKey(c1389t1);
        BCSLHDSAPrivateKey bCSLHDSAPrivateKey = new BCSLHDSAPrivateKey();
        bCSLHDSAPrivateKey.f33282a = c1386s1;
        return new KeyPair(bCSLHDSAPublicKey, bCSLHDSAPrivateKey);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String strM2680h = algorithmParameterSpec instanceof C1514z ? ((C1514z) algorithmParameterSpec).f6090a : AbstractC1071k.m2680h(AbstractC3825e.m11180a(algorithmParameterSpec));
        C1380q1 c1380q1 = (C1380q1) f33288e.get(strM2680h);
        if (c1380q1 == null) {
            throw new InvalidAlgorithmParameterException("unknown parameter set name: ".concat(strM2680h));
        }
        C1374o1 c1374o1 = new C1374o1(secureRandom, c1380q1);
        this.f33289a = c1374o1;
        C8473c c8473c = this.f33290b;
        c8473c.getClass();
        c8473c.f35951b = c1374o1.f24422a;
        c8473c.f35952c = c1374o1.f5588c;
        this.f33292d = true;
    }

    public SLHDSAKeyPairGeneratorSpi(String str) {
        super(str);
        this.f33290b = new C8473c(6);
        this.f33291c = AbstractC5254o.m12722b();
        this.f33292d = false;
    }
}
