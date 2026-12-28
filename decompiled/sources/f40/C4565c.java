package f40;

import c30.C1528b;
import c30.C1529c;
import f00.C4478f0;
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
import p410qz.AbstractC8792t;
import p578y9.AbstractC12547o0;
import p599yz.C12918q;
import sz.InterfaceC9589a;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: f40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4565c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f22461c;

    static {
        HashSet hashSet = new HashSet();
        f22461c = hashSet;
        hashSet.add(InterfaceC9589a.f39481b2);
        hashSet.add(InterfaceC9589a.f39488c2);
        hashSet.add(InterfaceC9589a.f39495d2);
    }

    public C4565c() {
        super(f22461c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C4564b c4564b = new C4564b();
        c4564b.f22460a = (C1529c) AbstractC10021d.m19289a(c4478f0);
        return c4564b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C4563a c4563a = new C4563a();
        c4563a.f22459b = c12918q.f47792d;
        c4563a.f22458a = (C1528b) AbstractC12547o0.m22078a(c12918q);
        return c4563a;
    }

    @Override // t40.AbstractC9722a, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
            } catch (Exception e2) {
                throw new InvalidKeySpecException(e2.toString());
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
    }

    @Override // t40.AbstractC9722a, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
            } catch (Exception e2) {
                throw new InvalidKeySpecException(e2.toString());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C4563a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C4563a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C4564b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C4564b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C4563a) || (key instanceof C4564b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
