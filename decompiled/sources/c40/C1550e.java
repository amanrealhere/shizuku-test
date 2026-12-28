package c40;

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
import y20.C12260b;
import y20.C12261c;
import y20.C12262d;

/* JADX INFO: renamed from: c40.e */
/* JADX INFO: loaded from: classes2.dex */
public class C1550e extends AbstractC9722a {
    static {
        HashSet hashSet = new HashSet();
        hashSet.add(InterfaceC9589a.f39622y0);
        hashSet.add(InterfaceC9589a.f39628z0);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C1547b c1547b = new C1547b();
        C12262d c12262d = (C12262d) AbstractC10021d.m19289a(c4478f0);
        c1547b.f6312a = c12262d;
        c1547b.f6313b = AbstractC1071k.m2680h(((C12260b) c12262d.f220b).f46477a);
        return c1547b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C1546a c1546a = new C1546a();
        C12261c c12261c = (C12261c) AbstractC12547o0.m22078a(c12918q);
        c1546a.f6311d = c12918q.f47792d;
        c1546a.f6308a = c12261c;
        c1546a.f6309b = AbstractC1071k.m2680h(((C12260b) c12261c.f220b).f46477a);
        return c1546a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C1546a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C1546a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C1547b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C1547b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C1546a) || (key instanceof C1547b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
