package a40;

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
import t40.AbstractC9722a;
import u30.AbstractC10021d;
import w20.C10924a;
import w20.C10925b;
import w20.C10926c;

/* JADX INFO: renamed from: a40.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0110f extends AbstractC9722a {
    static {
        HashSet hashSet = new HashSet();
        hashSet.add(InterfaceC9589a.f39322B0);
        hashSet.add(InterfaceC9589a.f39328C0);
        hashSet.add(InterfaceC9589a.f39334D0);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C0106b c0106b = new C0106b();
        C10926c c10926c = (C10926c) AbstractC10021d.m19289a(c4478f0);
        c0106b.f287a = c10926c;
        c0106b.f288b = AbstractC1071k.m2680h(((C10924a) c10926c.f220b).f43539b);
        return c0106b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C0105a c0105a = new C0105a();
        C10925b c10925b = (C10925b) AbstractC12547o0.m22078a(c12918q);
        c0105a.f286d = c12918q.f47792d;
        c0105a.f283a = c10925b;
        c0105a.f284b = AbstractC1071k.m2680h(((C10924a) c10925b.f220b).f43539b);
        return c0105a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C0105a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C0105a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C0106b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C0106b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C0105a) || (key instanceof C0106b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
