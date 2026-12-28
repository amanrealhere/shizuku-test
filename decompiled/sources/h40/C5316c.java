package h40;

import e30.C4173b;
import e30.C4174c;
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

/* JADX INFO: renamed from: h40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5316c extends AbstractC9722a {

    /* JADX INFO: renamed from: c */
    public static final HashSet f24662c;

    static {
        HashSet hashSet = new HashSet();
        f24662c = hashSet;
        hashSet.add(InterfaceC9589a.f39502e2);
        hashSet.add(InterfaceC9589a.f39509f2);
        hashSet.add(InterfaceC9589a.f39516g2);
        hashSet.add(InterfaceC9589a.f39522h2);
    }

    public C5316c() {
        super(f24662c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        C5315b c5315b = new C5315b();
        c5315b.f24661a = (C4174c) AbstractC10021d.m19289a(c4478f0);
        return c5315b;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        C5314a c5314a = new C5314a();
        c5314a.f24660b = c12918q.f47792d;
        c5314a.f24659a = (C4173b) AbstractC12547o0.m22078a(c12918q);
        return c5314a;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof C5314a) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(((C5314a) key).getEncoded());
            }
        } else {
            if (!(key instanceof C5315b)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(((C5315b) key).getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof C5314a) || (key instanceof C5315b)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
