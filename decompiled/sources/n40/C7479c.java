package n40;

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
import o30.C7792b;
import o30.C7793c;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p578y9.AbstractC12547o0;
import p599yz.C12918q;
import sz.InterfaceC9589a;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: n40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7479c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f31293c;

    static {
        HashSet hashSet = new HashSet();
        f31293c = hashSet;
        hashSet.add(InterfaceC9589a.f39320A4);
        hashSet.add(InterfaceC9589a.f39326B4);
        hashSet.add(InterfaceC9589a.f39332C4);
        hashSet.add(InterfaceC9589a.f39338D4);
        hashSet.add(InterfaceC9589a.f39344E4);
        hashSet.add(InterfaceC9589a.f39350F4);
        hashSet.add(InterfaceC9589a.f39356G4);
        hashSet.add(InterfaceC9589a.f39362H4);
        hashSet.add(InterfaceC9589a.f39368I4);
        hashSet.add(InterfaceC9589a.f39374J4);
        hashSet.add(InterfaceC9589a.f39380K4);
        hashSet.add(InterfaceC9589a.f39386L4);
    }

    public C7479c() {
        super(f31293c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C7478b c7478b = new C7478b();
        c7478b.f31292a = (C7793c) AbstractC10021d.m19289a(c4478f0);
        return c7478b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C7477a c7477a = new C7477a();
        c7477a.f31291b = c12918q.f47792d;
        c7477a.f31290a = (C7792b) AbstractC12547o0.m22078a(c12918q);
        return c7477a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C7477a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C7477a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C7478b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C7478b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C7477a) || (key instanceof C7478b)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
