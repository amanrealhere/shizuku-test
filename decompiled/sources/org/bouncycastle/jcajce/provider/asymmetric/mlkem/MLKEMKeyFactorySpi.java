package org.bouncycastle.jcajce.provider.asymmetric.mlkem;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1332a1;
import c10.C1335b1;
import c10.C1338c1;
import c20.C1506r;
import c20.C1507s;
import c20.C1508t;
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
import org.bouncycastle.jcajce.provider.asymmetric.util.BasePQCKeyFactorySpi;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11207nb;
import p536wz.InterfaceC11575d;
import p599yz.C12918q;

/* JADX INFO: loaded from: classes2.dex */
public class MLKEMKeyFactorySpi extends BasePQCKeyFactorySpi {

    /* JADX INFO: renamed from: c */
    public static final HashSet f33203c;

    public static class MLKEM1024 extends MLKEMKeyFactorySpi {
        public MLKEM1024() {
            super(InterfaceC11575d.f44744T0);
        }
    }

    public static class MLKEM512 extends MLKEMKeyFactorySpi {
        public MLKEM512() {
            super(InterfaceC11575d.f44740R0);
        }
    }

    public static class MLKEM768 extends MLKEMKeyFactorySpi {
        public MLKEM768() {
            super(InterfaceC11575d.f44742S0);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f33203c = hashSet;
        hashSet.add(InterfaceC11575d.f44740R0);
        hashSet.add(InterfaceC11575d.f44742S0);
        hashSet.add(InterfaceC11575d.f44744T0);
    }

    public MLKEMKeyFactorySpi() {
        super(f33203c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        BCMLKEMPublicKey bCMLKEMPublicKey = new BCMLKEMPublicKey();
        C1338c1 c1338c1 = (C1338c1) AbstractC5989e.m13700a(c4478f0);
        bCMLKEMPublicKey.f33194a = c1338c1;
        bCMLKEMPublicKey.f33195b = AbstractC1071k.m2680h(C1506r.m3348a(((C1332a1) c1338c1.f220b).f5472a).f6055a);
        return bCMLKEMPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        BCMLKEMPrivateKey bCMLKEMPrivateKey = new BCMLKEMPrivateKey();
        bCMLKEMPrivateKey.f33192c = c12918q.f47792d;
        bCMLKEMPrivateKey.f33193d = c12918q.getEncoded();
        C1335b1 c1335b1 = (C1335b1) AbstractC11207nb.m20501a(c12918q);
        bCMLKEMPrivateKey.f33190a = c1335b1;
        bCMLKEMPrivateKey.f33191b = AbstractC1071k.m2680h(C1506r.m3348a(((C1332a1) c1335b1.f220b).f5472a).f6055a);
        return bCMLKEMPrivateKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BasePQCKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        C1335b1 c1335b1;
        if (!(keySpec instanceof C1507s)) {
            return super.engineGeneratePrivate(keySpec);
        }
        C1507s c1507s = (C1507s) keySpec;
        byte[] bArr = c1507s.f6056a;
        boolean z9 = c1507s.f6059d;
        C1332a1 c1332a1 = (C1332a1) Utils.f33213a.get(c1507s.f6058c.f6055a);
        if (z9) {
            if (!z9) {
                throw new IllegalStateException("KeySpec represents long form");
            }
            c1335b1 = new C1335b1(c1332a1, AbstractC1064d.m2647h(bArr), null);
        } else {
            if (z9) {
                throw new IllegalStateException("KeySpec represents seed");
            }
            C1335b1 c1335b2 = new C1335b1(c1332a1, AbstractC1064d.m2647h(bArr), null);
            if (z9) {
                throw new IllegalStateException("KeySpec represents long form");
            }
            byte[] bArrM2647h = AbstractC1064d.m2647h(c1507s.f6057b);
            if (bArrM2647h != null && !AbstractC1064d.m2657r(bArrM2647h, AbstractC1064d.m2652m(c1335b2.f5482f, c1335b2.f5483s))) {
                throw new InvalidKeySpecException("public key data does not match private key data");
            }
            c1335b1 = c1335b2;
        }
        return new BCMLKEMPrivateKey(c1335b1);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BasePQCKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof C1508t)) {
            return super.engineGeneratePublic(keySpec);
        }
        C1508t c1508t = (C1508t) keySpec;
        return new BCMLKEMPublicKey(new C1338c1((C1332a1) Utils.f33213a.get(c1508t.f6060a.f6055a), AbstractC1064d.m2647h(c1508t.f6061b)));
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCMLKEMPrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
            if (C1507s.class.isAssignableFrom(cls)) {
                BCMLKEMPrivateKey bCMLKEMPrivateKey = (BCMLKEMPrivateKey) key;
                byte[] bArrM2647h = AbstractC1064d.m2647h(bCMLKEMPrivateKey.f33190a.f5477H);
                return bArrM2647h != null ? new C1507s(C1506r.m3348a(((C1332a1) bCMLKEMPrivateKey.f33190a.f220b).f5472a), bArrM2647h) : new C1507s(C1506r.m3348a(((C1332a1) bCMLKEMPrivateKey.f33190a.f220b).f5472a), bCMLKEMPrivateKey.f33190a.getEncoded(), bCMLKEMPrivateKey.m16716a().f33194a.getEncoded());
            }
            if (C1508t.class.isAssignableFrom(cls)) {
                BCMLKEMPrivateKey bCMLKEMPrivateKey2 = (BCMLKEMPrivateKey) key;
                return new C1508t(C1506r.m3348a(((C1332a1) bCMLKEMPrivateKey2.f33190a.f220b).f5472a), bCMLKEMPrivateKey2.m16716a().f33194a.getEncoded());
            }
        } else {
            if (!(key instanceof BCMLKEMPublicKey)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
            if (C1508t.class.isAssignableFrom(cls)) {
                BCMLKEMPublicKey bCMLKEMPublicKey = (BCMLKEMPublicKey) key;
                return new C1508t(C1506r.m3348a(((C1332a1) bCMLKEMPublicKey.f33194a.f220b).f5472a), bCMLKEMPublicKey.f33194a.getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof BCMLKEMPrivateKey) || (key instanceof BCMLKEMPublicKey)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
