package org.bouncycastle.jcajce.provider.asymmetric.mldsa;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1397w0;
import c10.C1400x0;
import c10.C1403y0;
import c20.C1503o;
import c20.C1504p;
import c20.C1505q;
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
import java.util.Set;
import org.bouncycastle.jcajce.provider.asymmetric.util.BasePQCKeyFactorySpi;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p522w9.AbstractC11207nb;
import p536wz.InterfaceC11575d;
import p599yz.C12918q;

/* JADX INFO: loaded from: classes2.dex */
public class MLDSAKeyFactorySpi extends BasePQCKeyFactorySpi {

    /* JADX INFO: renamed from: d */
    public static final HashSet f33178d;

    /* JADX INFO: renamed from: e */
    public static final HashSet f33179e;

    /* JADX INFO: renamed from: c */
    public final boolean f33180c;

    public static class Hash extends MLDSAKeyFactorySpi {
        public Hash() {
            super(MLDSAKeyFactorySpi.f33179e);
        }
    }

    public static class HashMLDSA44 extends MLDSAKeyFactorySpi {
        public HashMLDSA44() {
            super(InterfaceC11575d.f44784q0);
        }
    }

    public static class HashMLDSA65 extends MLDSAKeyFactorySpi {
        public HashMLDSA65() {
            super(InterfaceC11575d.f44786r0);
        }
    }

    public static class HashMLDSA87 extends MLDSAKeyFactorySpi {
        public HashMLDSA87() {
            super(InterfaceC11575d.f44788s0);
        }
    }

    public static class MLDSA44 extends MLDSAKeyFactorySpi {
        public MLDSA44() {
            super(InterfaceC11575d.f44778n0);
        }
    }

    public static class MLDSA65 extends MLDSAKeyFactorySpi {
        public MLDSA65() {
            super(InterfaceC11575d.f44780o0);
        }
    }

    public static class MLDSA87 extends MLDSAKeyFactorySpi {
        public MLDSA87() {
            super(InterfaceC11575d.f44782p0);
        }
    }

    public static class Pure extends MLDSAKeyFactorySpi {
        public Pure() {
            super(MLDSAKeyFactorySpi.f33178d);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f33178d = hashSet;
        HashSet hashSet2 = new HashSet();
        f33179e = hashSet2;
        C8783q c8783q = InterfaceC11575d.f44778n0;
        hashSet.add(c8783q);
        C8783q c8783q2 = InterfaceC11575d.f44780o0;
        hashSet.add(c8783q2);
        C8783q c8783q3 = InterfaceC11575d.f44782p0;
        hashSet.add(c8783q3);
        hashSet2.add(c8783q);
        hashSet2.add(c8783q2);
        hashSet2.add(c8783q3);
        hashSet2.add(InterfaceC11575d.f44784q0);
        hashSet2.add(InterfaceC11575d.f44786r0);
        hashSet2.add(InterfaceC11575d.f44788s0);
    }

    public MLDSAKeyFactorySpi(Set set) {
        super(set);
        this.f33180c = false;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        BCMLDSAPublicKey bCMLDSAPublicKey = new BCMLDSAPublicKey();
        C1403y0 c1403y0 = (C1403y0) AbstractC5989e.m13700a(c4478f0);
        bCMLDSAPublicKey.f33173a = c1403y0;
        bCMLDSAPublicKey.f33174b = AbstractC1071k.m2680h(C1503o.m3347a(((C1397w0) c1403y0.f220b).f5670b).f6044a);
        return bCMLDSAPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C1397w0 c1397w0;
        BCMLDSAPrivateKey bCMLDSAPrivateKey = new BCMLDSAPrivateKey();
        bCMLDSAPrivateKey.f33171c = c12918q.getEncoded();
        C1400x0 c1400x0 = (C1400x0) AbstractC11207nb.m20501a(c12918q);
        bCMLDSAPrivateKey.f33172d = c12918q.f47792d;
        bCMLDSAPrivateKey.f33169a = c1400x0;
        String strM2680h = AbstractC1071k.m2680h(C1503o.m3347a(((C1397w0) c1400x0.f220b).f5670b).f6044a);
        bCMLDSAPrivateKey.f33170b = strM2680h;
        if (!this.f33180c || strM2680h.indexOf("WITH") > 0) {
            return bCMLDSAPrivateKey;
        }
        C1400x0 c1400x1 = bCMLDSAPrivateKey.f33169a;
        C1397w0 c1397w1 = (C1397w0) c1400x1.f220b;
        C1397w0 c1397w2 = (C1397w0) c1400x1.f220b;
        if (c1397w1.equals(C1397w0.f5663d)) {
            c1397w0 = C1397w0.f5666g;
        } else if (c1397w2.equals(C1397w0.f5664e)) {
            c1397w0 = C1397w0.f5667h;
        } else {
            if (!c1397w2.equals(C1397w0.f5665f)) {
                throw new IllegalStateException("unknown ML-DSA parameters");
            }
            c1397w0 = C1397w0.f5668i;
        }
        return new BCMLDSAPrivateKey(new C1400x0(c1397w0, AbstractC1064d.m2647h(c1400x1.f5678c), AbstractC1064d.m2647h(c1400x1.f5679d), AbstractC1064d.m2647h(c1400x1.f5680e), AbstractC1064d.m2647h(c1400x1.f5681f), AbstractC1064d.m2647h(c1400x1.f5682s), AbstractC1064d.m2647h(c1400x1.f5674H), AbstractC1064d.m2647h(c1400x1.f5675L), AbstractC1064d.m2647h(c1400x1.f5676M)));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BasePQCKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        C1400x0 c1400x0;
        if (!(keySpec instanceof C1504p)) {
            return super.engineGeneratePrivate(keySpec);
        }
        C1504p c1504p = (C1504p) keySpec;
        byte[] bArr = c1504p.f6045a;
        boolean z9 = c1504p.f6048d;
        C1397w0 c1397w0 = (C1397w0) Utils.f33189a.get(c1504p.f6047c.f6044a);
        if (z9) {
            if (!z9) {
                throw new IllegalStateException("KeySpec represents long form");
            }
            c1400x0 = new C1400x0(c1397w0, AbstractC1064d.m2647h(bArr), null);
        } else {
            if (z9) {
                throw new IllegalStateException("KeySpec represents seed");
            }
            C1400x0 c1400x1 = new C1400x0(c1397w0, AbstractC1064d.m2647h(bArr), null);
            if (z9) {
                throw new IllegalStateException("KeySpec represents long form");
            }
            byte[] bArrM2647h = AbstractC1064d.m2647h(c1504p.f6046b);
            if (bArrM2647h != null && !AbstractC1064d.m2657r(bArrM2647h, AbstractC1064d.m2652m(c1400x1.f5678c, c1400x1.f5675L))) {
                throw new InvalidKeySpecException("public key data does not match private key data");
            }
            c1400x0 = c1400x1;
        }
        return new BCMLDSAPrivateKey(c1400x0);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BasePQCKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof C1505q)) {
            return super.engineGeneratePublic(keySpec);
        }
        C1505q c1505q = (C1505q) keySpec;
        return new BCMLDSAPublicKey(new C1403y0((C1397w0) Utils.f33189a.get(c1505q.f6049a.f6044a), AbstractC1064d.m2647h(c1505q.f6050b)));
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCMLDSAPrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
            if (C1504p.class.isAssignableFrom(cls)) {
                BCMLDSAPrivateKey bCMLDSAPrivateKey = (BCMLDSAPrivateKey) key;
                byte[] bArrM2647h = AbstractC1064d.m2647h(bCMLDSAPrivateKey.f33169a.f5676M);
                return bArrM2647h != null ? new C1504p(C1503o.m3347a(((C1397w0) bCMLDSAPrivateKey.f33169a.f220b).f5670b), bArrM2647h) : new C1504p(C1503o.m3347a(((C1397w0) bCMLDSAPrivateKey.f33169a.f220b).f5670b), bCMLDSAPrivateKey.f33169a.getEncoded(), bCMLDSAPrivateKey.m16710a().f33173a.getEncoded());
            }
            if (C1505q.class.isAssignableFrom(cls)) {
                BCMLDSAPrivateKey bCMLDSAPrivateKey2 = (BCMLDSAPrivateKey) key;
                return new C1505q(C1503o.m3347a(((C1397w0) bCMLDSAPrivateKey2.f33169a.f220b).f5670b), bCMLDSAPrivateKey2.m16710a().f33173a.getEncoded());
            }
        } else {
            if (!(key instanceof BCMLDSAPublicKey)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
            if (C1505q.class.isAssignableFrom(cls)) {
                BCMLDSAPublicKey bCMLDSAPublicKey = (BCMLDSAPublicKey) key;
                return new C1505q(C1503o.m3347a(((C1397w0) bCMLDSAPublicKey.f33173a.f220b).f5670b), bCMLDSAPublicKey.f33173a.getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof BCMLDSAPrivateKey) || (key instanceof BCMLDSAPublicKey)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }

    public MLDSAKeyFactorySpi(C8783q c8783q) {
        super(c8783q);
        this.f33180c = c8783q.m18033x(InterfaceC11575d.f44784q0) || c8783q.m18033x(InterfaceC11575d.f44786r0) || c8783q.m18033x(InterfaceC11575d.f44788s0);
    }
}
