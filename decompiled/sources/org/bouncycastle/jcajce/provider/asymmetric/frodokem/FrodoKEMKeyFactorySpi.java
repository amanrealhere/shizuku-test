package org.bouncycastle.jcajce.provider.asymmetric.frodokem;

import c10.C1358j0;
import c10.C1361k0;
import c10.C1364l0;
import c20.C1494f;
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
import p599yz.C12918q;
import r10.InterfaceC8823a;

/* JADX INFO: loaded from: classes2.dex */
public class FrodoKEMKeyFactorySpi extends BasePQCKeyFactorySpi {

    /* JADX INFO: renamed from: c */
    public static final HashSet f33143c;

    public static class EFrodokem1344Aes extends FrodoKEMKeyFactorySpi {
        public EFrodokem1344Aes() {
            super(InterfaceC8823a.f36789C);
        }
    }

    public static class EFrodokem1344Shake extends FrodoKEMKeyFactorySpi {
        public EFrodokem1344Shake() {
            super(InterfaceC8823a.f36814y);
        }
    }

    public static class EFrodokem976Aes extends FrodoKEMKeyFactorySpi {
        public EFrodokem976Aes() {
            super(InterfaceC8823a.f36788B);
        }
    }

    public static class EFrodokem976Shake extends FrodoKEMKeyFactorySpi {
        public EFrodokem976Shake() {
            super(InterfaceC8823a.f36813x);
        }
    }

    public static class Frodokem1344Aes extends FrodoKEMKeyFactorySpi {
        public Frodokem1344Aes() {
            super(InterfaceC8823a.f36787A);
        }
    }

    public static class Frodokem1344Shake extends FrodoKEMKeyFactorySpi {
        public Frodokem1344Shake() {
            super(InterfaceC8823a.f36812w);
        }
    }

    public static class Frodokem976Aes extends FrodoKEMKeyFactorySpi {
        public Frodokem976Aes() {
            super(InterfaceC8823a.f36815z);
        }
    }

    public static class Frodokem976Shake extends FrodoKEMKeyFactorySpi {
        public Frodokem976Shake() {
            super(InterfaceC8823a.f36811v);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f33143c = hashSet;
        hashSet.add(InterfaceC8823a.f36811v);
        hashSet.add(InterfaceC8823a.f36812w);
        hashSet.add(InterfaceC8823a.f36813x);
        hashSet.add(InterfaceC8823a.f36814y);
        hashSet.add(InterfaceC8823a.f36815z);
        hashSet.add(InterfaceC8823a.f36787A);
        hashSet.add(InterfaceC8823a.f36788B);
        hashSet.add(InterfaceC8823a.f36789C);
    }

    public FrodoKEMKeyFactorySpi() {
        super(f33143c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        BCFrodoKEMPublicKey bCFrodoKEMPublicKey = new BCFrodoKEMPublicKey();
        C1364l0 c1364l0 = (C1364l0) AbstractC5989e.m13700a(c4478f0);
        bCFrodoKEMPublicKey.f33134a = c1364l0;
        bCFrodoKEMPublicKey.f33135b = C1494f.m3340a(((C1358j0) c1364l0.f220b).f5549a).f6020a;
        return bCFrodoKEMPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        BCFrodoKEMPrivateKey bCFrodoKEMPrivateKey = new BCFrodoKEMPrivateKey();
        C1361k0 c1361k0 = (C1361k0) AbstractC11207nb.m20501a(c12918q);
        bCFrodoKEMPrivateKey.f33132a = c1361k0;
        bCFrodoKEMPrivateKey.f33133b = C1494f.m3340a(((C1358j0) c1361k0.f220b).f5549a).f6020a;
        return bCFrodoKEMPrivateKey;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCFrodoKEMPrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof BCFrodoKEMPublicKey)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof BCFrodoKEMPrivateKey) || (key instanceof BCFrodoKEMPublicKey)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
