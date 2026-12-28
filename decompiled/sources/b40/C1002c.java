package b40;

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
import x20.C11604b;
import x20.C11605c;

/* JADX INFO: renamed from: b40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1002c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f4157c;

    static {
        HashSet hashSet = new HashSet();
        f4157c = hashSet;
        hashSet.add(InterfaceC9589a.f39489c3);
        hashSet.add(InterfaceC9589a.f39496d3);
        hashSet.add(InterfaceC9589a.f39503e3);
        hashSet.add(InterfaceC9589a.f39510f3);
        hashSet.add(InterfaceC9589a.f39517g3);
        hashSet.add(InterfaceC9589a.f39523h3);
        hashSet.add(InterfaceC9589a.f39529i3);
        hashSet.add(InterfaceC9589a.f39535j3);
        hashSet.add(InterfaceC9589a.f39541k3);
        hashSet.add(InterfaceC9589a.f39547l3);
        hashSet.add(InterfaceC9589a.f39553m3);
        hashSet.add(InterfaceC9589a.f39559n3);
    }

    public C1002c() {
        super(f4157c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C1001b c1001b = new C1001b();
        c1001b.f4156a = (C11605c) AbstractC10021d.m19289a(c4478f0);
        return c1001b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C1000a c1000a = new C1000a();
        c1000a.f4155b = c12918q.f47792d;
        c1000a.f4154a = (C11604b) AbstractC12547o0.m22078a(c12918q);
        return c1000a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C1000a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C1000a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C1001b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C1001b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C1000a) || (key instanceof C1001b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
