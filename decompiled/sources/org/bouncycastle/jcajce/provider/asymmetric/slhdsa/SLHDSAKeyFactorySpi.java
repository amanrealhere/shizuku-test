package org.bouncycastle.jcajce.provider.asymmetric.slhdsa;

import c10.C1386s1;
import c10.C1389t1;
import f00.C4478f0;
import j10.AbstractC5989e;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p522w9.AbstractC11207nb;
import p536wz.InterfaceC11575d;
import p599yz.C12918q;
import t40.AbstractC9722a;

/* JADX INFO: loaded from: classes2.dex */
public class SLHDSAKeyFactorySpi extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f33286c;

    /* JADX INFO: renamed from: d */
    public static final HashSet f33287d;

    public static class Hash extends SLHDSAKeyFactorySpi {
        public Hash() {
            super(SLHDSAKeyFactorySpi.f33287d);
        }
    }

    public static class HashSha2_128f extends SLHDSAKeyFactorySpi {
        public HashSha2_128f() {
            super(InterfaceC11575d.f44718G0);
        }
    }

    public static class HashSha2_128s extends SLHDSAKeyFactorySpi {
        public HashSha2_128s() {
            super(InterfaceC11575d.f44716F0);
        }
    }

    public static class HashSha2_192f extends SLHDSAKeyFactorySpi {
        public HashSha2_192f() {
            super(InterfaceC11575d.f44722I0);
        }
    }

    public static class HashSha2_192s extends SLHDSAKeyFactorySpi {
        public HashSha2_192s() {
            super(InterfaceC11575d.f44720H0);
        }
    }

    public static class HashSha2_256f extends SLHDSAKeyFactorySpi {
        public HashSha2_256f() {
            super(InterfaceC11575d.f44726K0);
        }
    }

    public static class HashSha2_256s extends SLHDSAKeyFactorySpi {
        public HashSha2_256s() {
            super(InterfaceC11575d.f44724J0);
        }
    }

    public static class HashShake_128f extends SLHDSAKeyFactorySpi {
        public HashShake_128f() {
            super(InterfaceC11575d.f44730M0);
        }
    }

    public static class HashShake_128s extends SLHDSAKeyFactorySpi {
        public HashShake_128s() {
            super(InterfaceC11575d.f44728L0);
        }
    }

    public static class HashShake_192f extends SLHDSAKeyFactorySpi {
        public HashShake_192f() {
            super(InterfaceC11575d.f44734O0);
        }
    }

    public static class HashShake_192s extends SLHDSAKeyFactorySpi {
        public HashShake_192s() {
            super(InterfaceC11575d.f44732N0);
        }
    }

    public static class HashShake_256f extends SLHDSAKeyFactorySpi {
        public HashShake_256f() {
            super(InterfaceC11575d.f44738Q0);
        }
    }

    public static class HashShake_256s extends SLHDSAKeyFactorySpi {
        public HashShake_256s() {
            super(InterfaceC11575d.f44736P0);
        }
    }

    public static class Pure extends SLHDSAKeyFactorySpi {
        public Pure() {
            super(SLHDSAKeyFactorySpi.f33286c);
        }
    }

    public static class Sha2_128f extends SLHDSAKeyFactorySpi {
        public Sha2_128f() {
            super(InterfaceC11575d.f44792u0);
        }
    }

    public static class Sha2_128s extends SLHDSAKeyFactorySpi {
        public Sha2_128s() {
            super(InterfaceC11575d.f44790t0);
        }
    }

    public static class Sha2_192f extends SLHDSAKeyFactorySpi {
        public Sha2_192f() {
            super(InterfaceC11575d.f44796w0);
        }
    }

    public static class Sha2_192s extends SLHDSAKeyFactorySpi {
        public Sha2_192s() {
            super(InterfaceC11575d.f44794v0);
        }
    }

    public static class Sha2_256f extends SLHDSAKeyFactorySpi {
        public Sha2_256f() {
            super(InterfaceC11575d.f44800y0);
        }
    }

    public static class Sha2_256s extends SLHDSAKeyFactorySpi {
        public Sha2_256s() {
            super(InterfaceC11575d.f44798x0);
        }
    }

    public static class Shake_128f extends SLHDSAKeyFactorySpi {
        public Shake_128f() {
            super(InterfaceC11575d.f44706A0);
        }
    }

    public static class Shake_128s extends SLHDSAKeyFactorySpi {
        public Shake_128s() {
            super(InterfaceC11575d.f44802z0);
        }
    }

    public static class Shake_192f extends SLHDSAKeyFactorySpi {
        public Shake_192f() {
            super(InterfaceC11575d.f44710C0);
        }
    }

    public static class Shake_192s extends SLHDSAKeyFactorySpi {
        public Shake_192s() {
            super(InterfaceC11575d.f44708B0);
        }
    }

    public static class Shake_256f extends SLHDSAKeyFactorySpi {
        public Shake_256f() {
            super(InterfaceC11575d.f44714E0);
        }
    }

    public static class Shake_256s extends SLHDSAKeyFactorySpi {
        public Shake_256s() {
            super(InterfaceC11575d.f44712D0);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f33286c = hashSet;
        HashSet hashSet2 = new HashSet();
        f33287d = hashSet2;
        C8783q c8783q = InterfaceC11575d.f44792u0;
        hashSet.add(c8783q);
        C8783q c8783q2 = InterfaceC11575d.f44790t0;
        hashSet.add(c8783q2);
        C8783q c8783q3 = InterfaceC11575d.f44796w0;
        hashSet.add(c8783q3);
        C8783q c8783q4 = InterfaceC11575d.f44794v0;
        hashSet.add(c8783q4);
        C8783q c8783q5 = InterfaceC11575d.f44800y0;
        hashSet.add(c8783q5);
        C8783q c8783q6 = InterfaceC11575d.f44798x0;
        hashSet.add(c8783q6);
        C8783q c8783q7 = InterfaceC11575d.f44706A0;
        hashSet.add(c8783q7);
        C8783q c8783q8 = InterfaceC11575d.f44802z0;
        hashSet.add(c8783q8);
        C8783q c8783q9 = InterfaceC11575d.f44710C0;
        hashSet.add(c8783q9);
        C8783q c8783q10 = InterfaceC11575d.f44708B0;
        hashSet.add(c8783q10);
        C8783q c8783q11 = InterfaceC11575d.f44714E0;
        hashSet.add(c8783q11);
        C8783q c8783q12 = InterfaceC11575d.f44712D0;
        hashSet.add(c8783q12);
        hashSet2.add(c8783q);
        hashSet2.add(c8783q2);
        AbstractC0073a.m147C(hashSet2, c8783q3, c8783q4, c8783q5, c8783q6);
        AbstractC0073a.m147C(hashSet2, c8783q7, c8783q8, c8783q9, c8783q10);
        hashSet2.add(c8783q11);
        hashSet2.add(c8783q12);
        hashSet2.add(InterfaceC11575d.f44718G0);
        hashSet2.add(InterfaceC11575d.f44716F0);
        hashSet2.add(InterfaceC11575d.f44722I0);
        hashSet2.add(InterfaceC11575d.f44720H0);
        hashSet2.add(InterfaceC11575d.f44726K0);
        hashSet2.add(InterfaceC11575d.f44724J0);
        hashSet2.add(InterfaceC11575d.f44730M0);
        hashSet2.add(InterfaceC11575d.f44728L0);
        hashSet2.add(InterfaceC11575d.f44734O0);
        hashSet2.add(InterfaceC11575d.f44732N0);
        hashSet2.add(InterfaceC11575d.f44738Q0);
        hashSet2.add(InterfaceC11575d.f44736P0);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        BCSLHDSAPublicKey bCSLHDSAPublicKey = new BCSLHDSAPublicKey();
        bCSLHDSAPublicKey.f33284a = (C1389t1) AbstractC5989e.m13700a(c4478f0);
        return bCSLHDSAPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        BCSLHDSAPrivateKey bCSLHDSAPrivateKey = new BCSLHDSAPrivateKey();
        bCSLHDSAPrivateKey.f33283b = c12918q.f47792d;
        bCSLHDSAPrivateKey.f33282a = (C1386s1) AbstractC11207nb.m20501a(c12918q);
        return bCSLHDSAPrivateKey;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCSLHDSAPrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof BCSLHDSAPublicKey)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof BCSLHDSAPrivateKey) || (key instanceof BCSLHDSAPublicKey)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
