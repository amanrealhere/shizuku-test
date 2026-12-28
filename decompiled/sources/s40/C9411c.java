package s40;

import b50.AbstractC1071k;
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
import t30.C9712a;
import t30.C9713b;
import t30.C9714c;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: s40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9411c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f38771c;

    static {
        HashSet hashSet = new HashSet();
        f38771c = hashSet;
        hashSet.add(InterfaceC9589a.f39463Y3);
        hashSet.add(InterfaceC9589a.f39469Z3);
        hashSet.add(InterfaceC9589a.f39476a4);
        hashSet.add(InterfaceC9589a.f39483b4);
        hashSet.add(InterfaceC9589a.f39490c4);
        hashSet.add(InterfaceC9589a.f39497d4);
        hashSet.add(InterfaceC9589a.f39504e4);
        hashSet.add(InterfaceC9589a.f39511f4);
        hashSet.add(InterfaceC9589a.f39518g4);
        hashSet.add(InterfaceC9589a.f39524h4);
        hashSet.add(InterfaceC9589a.f39530i4);
        hashSet.add(InterfaceC9589a.f39536j4);
    }

    public C9411c() {
        super(f38771c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C9410b c9410b = new C9410b();
        c9410b.f38770c = null;
        C9714c c9714c = (C9714c) AbstractC10021d.m19289a(c4478f0);
        c9410b.f38768a = c9714c;
        c9410b.f38769b = AbstractC1071k.m2680h(((C9712a) c9714c.f220b).f40093a);
        return c9410b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C9409a c9409a = new C9409a();
        c9409a.f38766c = c12918q.getEncoded();
        c9409a.f38767d = c12918q.f47792d;
        C9713b c9713b = (C9713b) AbstractC12547o0.m22078a(c12918q);
        c9409a.f38764a = c9713b;
        c9409a.f38765b = AbstractC1071k.m2680h(((C9712a) c9713b.f220b).f40093a);
        return c9409a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C9409a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C9409a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C9410b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C9410b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C9409a) || (key instanceof C9410b)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
