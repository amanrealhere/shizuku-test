package r40;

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
import s30.C9406b;
import s30.C9407c;
import sz.InterfaceC9589a;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: r40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8849c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f36924c;

    static {
        HashSet hashSet = new HashSet();
        f36924c = hashSet;
        hashSet.add(InterfaceC9589a.f39548l4);
        hashSet.add(InterfaceC9589a.f39554m4);
        hashSet.add(InterfaceC9589a.f39560n4);
    }

    public C8849c() {
        super(f36924c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C8848b c8848b = new C8848b();
        c8848b.f36923a = (C9407c) AbstractC10021d.m19289a(c4478f0);
        return c8848b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C8847a c8847a = new C8847a();
        c8847a.f36922b = c12918q.f47792d;
        c8847a.f36921a = (C9406b) AbstractC12547o0.m22078a(c12918q);
        return c8847a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C8847a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C8847a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C8848b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C8848b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C8847a) || (key instanceof C8848b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
