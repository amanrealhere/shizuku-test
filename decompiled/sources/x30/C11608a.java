package x30;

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
import u20.C10015b;
import u20.C10016c;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: x30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11608a extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f44976c;

    static {
        HashSet hashSet = new HashSet();
        f44976c = hashSet;
        hashSet.add(InterfaceC9589a.f39477a5);
        hashSet.add(InterfaceC9589a.f39484b5);
        hashSet.add(InterfaceC9589a.f39491c5);
        hashSet.add(InterfaceC9589a.f39498d5);
        hashSet.add(InterfaceC9589a.f39505e5);
        hashSet.add(InterfaceC9589a.f39512f5);
    }

    public C11608a() {
        super(f44976c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C11610c c11610c = new C11610c();
        c11610c.f44979a = (C10016c) AbstractC10021d.m19289a(c4478f0);
        return c11610c;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C11609b c11609b = new C11609b();
        c11609b.f44978b = c12918q.f47792d;
        c11609b.f44977a = (C10015b) AbstractC12547o0.m22078a(c12918q);
        return c11609b;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C11609b) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C11609b) key).getEncoded());
            }
        } else {
            if (!(key instanceof C11610c)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C11610c) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C11609b) || (key instanceof C11610c)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
