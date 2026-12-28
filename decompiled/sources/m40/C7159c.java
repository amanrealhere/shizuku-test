package m40;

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
import m30.C7147b;
import m30.C7148c;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p578y9.AbstractC12547o0;
import p599yz.C12918q;
import sz.InterfaceC9589a;
import t40.AbstractC9722a;
import u30.AbstractC10021d;

/* JADX INFO: renamed from: m40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7159c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f30444c;

    static {
        HashSet hashSet = new HashSet();
        f30444c = hashSet;
        hashSet.add(InterfaceC9589a.f39398N4);
        hashSet.add(InterfaceC9589a.f39404O4);
        hashSet.add(InterfaceC9589a.f39410P4);
        hashSet.add(InterfaceC9589a.f39416Q4);
        hashSet.add(InterfaceC9589a.f39422R4);
        hashSet.add(InterfaceC9589a.f39428S4);
        hashSet.add(InterfaceC9589a.f39434T4);
        hashSet.add(InterfaceC9589a.f39440U4);
        hashSet.add(InterfaceC9589a.f39446V4);
        hashSet.add(InterfaceC9589a.f39452W4);
        hashSet.add(InterfaceC9589a.f39458X4);
        hashSet.add(InterfaceC9589a.f39464Y4);
    }

    public C7159c() {
        super(f30444c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C7158b c7158b = new C7158b();
        c7158b.f30443a = (C7148c) AbstractC10021d.m19289a(c4478f0);
        return c7158b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C7157a c7157a = new C7157a();
        c7157a.f30442b = c12918q.f47792d;
        c7157a.f30441a = (C7147b) AbstractC12547o0.m22078a(c12918q);
        return c7157a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C7157a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C7157a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C7158b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C7158b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C7157a) || (key instanceof C7158b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
