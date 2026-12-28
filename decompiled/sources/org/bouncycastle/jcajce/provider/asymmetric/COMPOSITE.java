package org.bouncycastle.jcajce.provider.asymmetric;

import f00.C4478f0;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import org.bouncycastle.jcajce.provider.asymmetric.compositekem.CompositeIndex;
import org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p115e8.C4206c;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p599yz.C12918q;
import t10.InterfaceC9705c;

/* JADX INFO: loaded from: classes2.dex */
public class COMPOSITE {

    /* JADX INFO: renamed from: a */
    public static KeyFactorySpi f32808a;

    /* JADX INFO: renamed from: b */
    public static org.bouncycastle.jcajce.provider.asymmetric.compositekem.KeyFactorySpi f32809b;

    public static class KeyFactory extends BaseKeyFactorySpi {
        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        /* JADX INFO: renamed from: a */
        public final PublicKey mo330a(C4478f0 c4478f0) {
            return CompositeIndex.f32839a.containsKey(c4478f0.f22022a.f21996a) ? COMPOSITE.f32809b.mo330a(c4478f0) : COMPOSITE.f32808a.mo330a(c4478f0);
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        /* JADX INFO: renamed from: b */
        public final PrivateKey mo331b(C12918q c12918q) {
            return CompositeIndex.f32839a.containsKey(c12918q.f47790b.f21996a) ? COMPOSITE.f32809b.mo331b(c12918q) : COMPOSITE.f32808a.mo331b(c12918q);
        }

        @Override // java.security.KeyFactorySpi
        public final Key engineTranslateKey(Key key) throws InvalidKeyException {
            try {
                if (key instanceof PrivateKey) {
                    return mo331b(C12918q.m22409q(key.getEncoded()));
                }
                if (key instanceof PublicKey) {
                    return mo330a(C4478f0.m11895q(key.getEncoded()));
                }
                throw new InvalidKeyException("key not recognized");
            } catch (IOException e2) {
                throw new InvalidKeyException("key could not be parsed: " + e2.getMessage());
            }
        }
    }

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            StringBuilder sbM14174r = AbstractC6317a.m14174r(configurableProvider, "KeyFactory.COMPOSITE", "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory", "KeyFactory.");
            C8783q c8783q = InterfaceC9705c.f40064u;
            StringBuilder sbM14173q = AbstractC6317a.m14173q(AbstractC6317a.m14173q(sbM14174r, c8783q, configurableProvider, "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory", "KeyFactory.OID."), c8783q, configurableProvider, "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory", "KeyFactory.");
            C8783q c8783q2 = InterfaceC9705c.f40065v;
            StringBuilder sbM14173q2 = AbstractC6317a.m14173q(sbM14173q, c8783q2, configurableProvider, "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory", "KeyFactory.OID.");
            sbM14173q2.append(c8783q2);
            configurableProvider.mo16803e(sbM14173q2.toString(), "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            BouncyCastleProvider bouncyCastleProvider = (BouncyCastleProvider) configurableProvider;
            COMPOSITE.f32808a = new KeyFactorySpi(new C4206c(6, bouncyCastleProvider));
            COMPOSITE.f32809b = new org.bouncycastle.jcajce.provider.asymmetric.compositekem.KeyFactorySpi(new C4206c(6, bouncyCastleProvider));
            configurableProvider.mo16805g(c8783q, COMPOSITE.f32808a);
            configurableProvider.mo16805g(c8783q2, COMPOSITE.f32808a);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("SupportedKeyClasses", "org.bouncycastle.jcajce.CompositePublicKey|org.bouncycastle.jcajce.CompositePrivateKey");
        map.put("SupportedKeyFormats", "PKCS#8|X.509");
    }
}
