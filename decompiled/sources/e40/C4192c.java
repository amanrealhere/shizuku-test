package e40;

import b30.C0991b;
import b30.C0992c;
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
import p578y9.AbstractC12547o0;
import p599yz.C12918q;
import sz.InterfaceC9589a;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: e40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4192c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f21302c;

    static {
        HashSet hashSet = new HashSet();
        f21302c = hashSet;
        hashSet.add(InterfaceC9589a.f39620x4);
        hashSet.add(InterfaceC9589a.f39626y4);
        hashSet.add(InterfaceC9589a.f39632z4);
    }

    public C4192c() {
        super(f21302c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C4191b c4191b = new C4191b();
        c4191b.f21301a = (C0992c) AbstractC10021d.m19289a(c4478f0);
        return c4191b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C4190a c4190a = new C4190a();
        c4190a.f21300b = c12918q.f47792d;
        c4190a.f21299a = (C0991b) AbstractC12547o0.m22078a(c12918q);
        return c4190a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C4190a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C4190a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C4191b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C4191b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C4190a) || (key instanceof C4191b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
