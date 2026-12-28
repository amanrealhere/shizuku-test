package g40;

import d30.AbstractC3852g;
import f00.C4478f0;
import i30.C5625a;
import i30.C5626b;
import j30.C6037b;
import j30.C6038c;
import j40.C6097a;
import j40.C6098b;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import k40.C6324a;
import k40.C6325b;
import l40.C6576a;
import l40.C6577b;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p40.C8121a;
import p40.C8122b;
import p410qz.AbstractC8792t;
import p578y9.AbstractC12547o0;
import p578y9.AbstractC12655u0;
import p599yz.C12918q;
import q40.C8516a;
import q40.C8517b;
import r30.C8836b;
import r30.C8837c;
import s20.C9396f;
import u30.AbstractC10021d;
import u40.C10031a;
import u40.C10032b;
import u40.C10033c;
import u40.C10034d;
import v20.C10656c;
import v20.C10657d;
import v30.C10675p;
import v30.C10676q;
import v30.C10680u;
import v30.C10681v;
import w40.C10931b;
import w40.C10932c;
import x40.C11615b;
import x40.C11616c;
import y30.C12264a;
import y30.C12265b;
import z30.C12988a;
import z30.C12989b;
import z40.C12993c;
import z40.C12994d;

/* JADX INFO: renamed from: g40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5053c extends KeyFactorySpi implements AsymmetricKeyInfoConverter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23782a;

    public /* synthetic */ C5053c(int i11) {
        this.f23782a = i11;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        switch (this.f23782a) {
            case 0:
                C5052b c5052b = new C5052b();
                c5052b.f23781a = (AbstractC3852g) AbstractC10021d.m19289a(c4478f0);
                return c5052b;
            case 1:
                C6098b c6098b = new C6098b();
                c6098b.f27182a = (C5626b) AbstractC10021d.m19289a(c4478f0);
                return c6098b;
            case 2:
                C6325b c6325b = new C6325b();
                c6325b.f27946a = (C6038c) AbstractC10021d.m19289a(c4478f0);
                return c6325b;
            case 3:
                C6577b c6577b = new C6577b();
                c6577b.f28749a = (C11616c) AbstractC10021d.m19289a(c4478f0);
                return c6577b;
            case 4:
                C8122b c8122b = new C8122b();
                c8122b.f34370a = C9396f.m18533q(c4478f0.f22022a.f21997b).f38718b.f21996a;
                c8122b.f34371b = (C8837c) AbstractC10021d.m19289a(c4478f0);
                return c8122b;
            case 5:
                C8517b c8517b = new C8517b();
                c8517b.f36093a = (C12994d) AbstractC10021d.m19289a(c4478f0);
                return c8517b;
            case 6:
                C10034d c10034d = new C10034d();
                C10681v c10681v = (C10681v) AbstractC10021d.m19289a(c4478f0);
                c10034d.f41059a = c10681v;
                c10034d.f41060b = AbstractC12655u0.m22176a(c10681v.f36843b);
                return c10034d;
            case 7:
                C10032b c10032b = new C10032b();
                C10676q c10676q = (C10676q) AbstractC10021d.m19289a(c4478f0);
                c10032b.f41055b = c10676q;
                c10032b.f41054a = AbstractC12655u0.m22176a(c10676q.f36843b);
                return c10032b;
            case 8:
                C12265b c12265b = new C12265b();
                c12265b.f46486a = (C10932c) AbstractC10021d.m19289a(c4478f0);
                return c12265b;
            default:
                C12989b c12989b = new C12989b();
                c12989b.f48001a = (C10657d) AbstractC10021d.m19289a(c4478f0);
                return c12989b;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        switch (this.f23782a) {
            case 0:
                C5051a c5051a = new C5051a();
                c5051a.f23780b = c12918q.f47792d;
                c5051a.f23779a = (AbstractC3852g) AbstractC12547o0.m22078a(c12918q);
                return c5051a;
            case 1:
                C6097a c6097a = new C6097a();
                c6097a.f27181b = c12918q.f47792d;
                c6097a.f27180a = (C5625a) AbstractC12547o0.m22078a(c12918q);
                return c6097a;
            case 2:
                C6324a c6324a = new C6324a();
                c6324a.f27945b = c12918q.f47792d;
                c6324a.f27944a = (C6037b) AbstractC12547o0.m22078a(c12918q);
                return c6324a;
            case 3:
                C6576a c6576a = new C6576a();
                c6576a.f28748b = c12918q.f47792d;
                c6576a.f28747a = (C11615b) AbstractC12547o0.m22078a(c12918q);
                return c6576a;
            case 4:
                C8121a c8121a = new C8121a();
                c8121a.f34369c = c12918q.f47792d;
                c8121a.f34367a = C9396f.m18533q(c12918q.f47790b.f21997b).f38718b.f21996a;
                c8121a.f34368b = (C8836b) AbstractC12547o0.m22078a(c12918q);
                return c8121a;
            case 5:
                C8516a c8516a = new C8516a();
                c8516a.f36092b = c12918q.f47792d;
                c8516a.f36091a = (C12993c) AbstractC12547o0.m22078a(c12918q);
                return c8516a;
            case 6:
                C10033c c10033c = new C10033c();
                c10033c.f41058c = c12918q.f47792d;
                C10680u c10680u = (C10680u) AbstractC12547o0.m22078a(c12918q);
                c10033c.f41056a = c10680u;
                c10033c.f41057b = AbstractC12655u0.m22176a(c10680u.f36843b);
                return c10033c;
            case 7:
                C10031a c10031a = new C10031a();
                c10031a.f41053c = c12918q.f47792d;
                C10675p c10675p = (C10675p) AbstractC12547o0.m22078a(c12918q);
                c10031a.f41052b = c10675p;
                c10031a.f41051a = AbstractC12655u0.m22176a(c10675p.f36843b);
                return c10031a;
            case 8:
                C12264a c12264a = new C12264a();
                c12264a.f46485b = c12918q.f47792d;
                c12264a.f46484a = (C10931b) AbstractC12547o0.m22078a(c12918q);
                return c12264a;
            default:
                C12988a c12988a = new C12988a();
                c12988a.f48000b = c12918q.f47792d;
                c12988a.f47999a = (C10656c) AbstractC12547o0.m22078a(c12918q);
                return c12988a;
        }
    }

    @Override // java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        switch (this.f23782a) {
            case 0:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e2) {
                        throw new InvalidKeySpecException(e2.toString(), e2);
                    }
                }
                throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
            case 1:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e11) {
                        throw new InvalidKeySpecException(e11.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 2:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e12) {
                        throw new InvalidKeySpecException(e12.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 3:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e13) {
                        throw new InvalidKeySpecException(e13.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 4:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e14) {
                        throw new InvalidKeySpecException(e14.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 5:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e15) {
                        throw new InvalidKeySpecException(e15.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            case 6:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e16) {
                        throw new InvalidKeySpecException(e16.toString());
                    }
                }
                throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
            case 7:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e17) {
                        throw new InvalidKeySpecException(e17.toString());
                    }
                }
                throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
            case 8:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e18) {
                        throw new InvalidKeySpecException(e18.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
            default:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return mo331b(C12918q.m22409q(AbstractC8792t.m18030y(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e19) {
                        throw new InvalidKeySpecException(e19.toString());
                    }
                }
                throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
    }

    @Override // java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        switch (this.f23782a) {
            case 0:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e2) {
                        throw new InvalidKeySpecException(e2.toString(), e2);
                    }
                }
                throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
            case 1:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e11) {
                        throw new InvalidKeySpecException(e11.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 2:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e12) {
                        throw new InvalidKeySpecException(e12.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 3:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e13) {
                        throw new InvalidKeySpecException(e13.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 4:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e14) {
                        throw new InvalidKeySpecException(e14.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 5:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e15) {
                        throw new InvalidKeySpecException(e15.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            case 6:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e16) {
                        throw new InvalidKeySpecException(e16.toString());
                    }
                }
                throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
            case 7:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e17) {
                        throw new InvalidKeySpecException(e17.toString());
                    }
                }
                throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
            case 8:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e18) {
                        throw new InvalidKeySpecException(e18.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
            default:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return mo330a(C4478f0.m11895q(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e19) {
                        throw new InvalidKeySpecException(e19.toString());
                    }
                }
                throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
        }
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        switch (this.f23782a) {
            case 0:
                if (key instanceof C5051a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C5051a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C5052b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C5052b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
            case 1:
                if (key instanceof C6097a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C6097a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C6098b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C6098b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
            case 2:
                if (key instanceof C6324a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C6324a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C6325b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C6325b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
            case 3:
                if (key instanceof C6576a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C6576a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C6577b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C6577b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
            case 4:
                if (key instanceof C8121a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C8121a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C8122b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C8122b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
            case 5:
                if (key instanceof C8516a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C8516a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C8517b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C8517b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
            case 6:
                if (key instanceof C10033c) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C10033c) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C10034d)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C10034d) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
            case 7:
                if (key instanceof C10031a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C10031a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C10032b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C10032b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
            case 8:
                if (key instanceof C12264a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C12264a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C12265b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C12265b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
            default:
                if (key instanceof C12988a) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(((C12988a) key).getEncoded());
                    }
                } else {
                    if (!(key instanceof C12989b)) {
                        throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
                    }
                    if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new X509EncodedKeySpec(((C12989b) key).getEncoded());
                    }
                }
                throw new InvalidKeySpecException(AbstractC0073a.m161m("Unknown key specification: ", cls, "."));
        }
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        switch (this.f23782a) {
            case 0:
                if ((key instanceof C5051a) || (key instanceof C5052b)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            case 1:
                if ((key instanceof C6097a) || (key instanceof C6098b)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 2:
                if ((key instanceof C6324a) || (key instanceof C6325b)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 3:
                if ((key instanceof C6576a) || (key instanceof C6577b)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 4:
                if ((key instanceof C8121a) || (key instanceof C8122b)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 5:
                if ((key instanceof C8516a) || (key instanceof C8517b)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 6:
                if ((key instanceof C10033c) || (key instanceof C10034d)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            case 7:
                if ((key instanceof C10031a) || (key instanceof C10032b)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            case 8:
                if ((key instanceof C12264a) || (key instanceof C12265b)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            default:
                if ((key instanceof C12988a) || (key instanceof C12989b)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
        }
    }
}
