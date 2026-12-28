package org.bouncycastle.jcajce.provider.asymmetric.cmce;

import c10.C1339d;
import c10.C1342e;
import c10.C1345f;
import c20.C1490b;
import f00.C4478f0;
import j10.AbstractC5989e;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import org.bouncycastle.jcajce.provider.asymmetric.util.BasePQCKeyFactorySpi;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11207nb;
import p599yz.C12918q;
import r10.InterfaceC8823a;

/* JADX INFO: loaded from: classes2.dex */
public class CMCEKeyFactorySpi extends BasePQCKeyFactorySpi {

    /* JADX INFO: renamed from: c */
    public static final HashSet f32828c;

    public static class Mceliece460896 extends CMCEKeyFactorySpi {
        public Mceliece460896() {
            super(InterfaceC8823a.f36795f);
        }
    }

    public static class Mceliece460896F extends CMCEKeyFactorySpi {
        public Mceliece460896F() {
            super(InterfaceC8823a.f36796g);
        }
    }

    public static class Mceliece460896Pc extends CMCEKeyFactorySpi {
        public Mceliece460896Pc() {
            super(InterfaceC8823a.f36797h);
        }
    }

    public static class Mceliece460896Pcf extends CMCEKeyFactorySpi {
        public Mceliece460896Pcf() {
            super(InterfaceC8823a.f36798i);
        }
    }

    public static class Mceliece6688128 extends CMCEKeyFactorySpi {
        public Mceliece6688128() {
            super(InterfaceC8823a.f36799j);
        }
    }

    public static class Mceliece6688128F extends CMCEKeyFactorySpi {
        public Mceliece6688128F() {
            super(InterfaceC8823a.f36800k);
        }
    }

    public static class Mceliece6688128Pc extends CMCEKeyFactorySpi {
        public Mceliece6688128Pc() {
            super(InterfaceC8823a.f36801l);
        }
    }

    public static class Mceliece6688128Pcf extends CMCEKeyFactorySpi {
        public Mceliece6688128Pcf() {
            super(InterfaceC8823a.f36802m);
        }
    }

    public static class Mceliece6960119 extends CMCEKeyFactorySpi {
        public Mceliece6960119() {
            super(InterfaceC8823a.f36803n);
        }
    }

    public static class Mceliece6960119F extends CMCEKeyFactorySpi {
        public Mceliece6960119F() {
            super(InterfaceC8823a.f36804o);
        }
    }

    public static class Mceliece6960119Pc extends CMCEKeyFactorySpi {
        public Mceliece6960119Pc() {
            super(InterfaceC8823a.f36805p);
        }
    }

    public static class Mceliece6960119Pcf extends CMCEKeyFactorySpi {
        public Mceliece6960119Pcf() {
            super(InterfaceC8823a.f36806q);
        }
    }

    public static class Mceliece8192128 extends CMCEKeyFactorySpi {
        public Mceliece8192128() {
            super(InterfaceC8823a.f36807r);
        }
    }

    public static class Mceliece8192128F extends CMCEKeyFactorySpi {
        public Mceliece8192128F() {
            super(InterfaceC8823a.f36808s);
        }
    }

    public static class Mceliece8192128Pc extends CMCEKeyFactorySpi {
        public Mceliece8192128Pc() {
            super(InterfaceC8823a.f36809t);
        }
    }

    public static class Mceliece8192128Pcf extends CMCEKeyFactorySpi {
        public Mceliece8192128Pcf() {
            super(InterfaceC8823a.f36810u);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f32828c = hashSet;
        hashSet.add(InterfaceC8823a.f36795f);
        hashSet.add(InterfaceC8823a.f36796g);
        hashSet.add(InterfaceC8823a.f36797h);
        hashSet.add(InterfaceC8823a.f36798i);
        hashSet.add(InterfaceC8823a.f36799j);
        hashSet.add(InterfaceC8823a.f36800k);
        hashSet.add(InterfaceC8823a.f36801l);
        hashSet.add(InterfaceC8823a.f36802m);
        hashSet.add(InterfaceC8823a.f36803n);
        hashSet.add(InterfaceC8823a.f36804o);
        hashSet.add(InterfaceC8823a.f36805p);
        hashSet.add(InterfaceC8823a.f36806q);
        hashSet.add(InterfaceC8823a.f36807r);
        hashSet.add(InterfaceC8823a.f36808s);
        hashSet.add(InterfaceC8823a.f36809t);
        hashSet.add(InterfaceC8823a.f36810u);
    }

    public CMCEKeyFactorySpi() {
        super(f32828c);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) {
        BCCMCEPublicKey bCCMCEPublicKey = new BCCMCEPublicKey();
        C1345f c1345f = (C1345f) AbstractC5989e.m13700a(c4478f0);
        bCCMCEPublicKey.f32819a = c1345f;
        bCCMCEPublicKey.f32820b = C1490b.m3338a(((C1339d) c1345f.f220b).f5504a).f6002a;
        return bCCMCEPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) {
        BCCMCEPrivateKey bCCMCEPrivateKey = new BCCMCEPrivateKey();
        C1342e c1342e = (C1342e) AbstractC11207nb.m20501a(c12918q);
        bCCMCEPrivateKey.f32817a = c1342e;
        bCCMCEPrivateKey.f32818b = C1490b.m3338a(((C1339d) c1342e.f220b).f5504a).f6002a;
        return bCCMCEPrivateKey;
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof BCCMCEPrivateKey) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
        } else {
            if (!(key instanceof BCCMCEPublicKey)) {
                throw new InvalidKeySpecException(AbstractC6317a.m14171o(key, new StringBuilder("Unsupported key type: "), "."));
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
        }
        throw new InvalidKeySpecException(AbstractC0073a.m161m("unknown key specification: ", cls, "."));
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof BCCMCEPrivateKey) || (key instanceof BCCMCEPublicKey)) {
            return key;
        }
        throw new InvalidKeyException("unsupported key type");
    }
}
