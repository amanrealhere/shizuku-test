package org.bouncycastle.jcajce.provider.asymmetric;

import java.util.HashMap;
import org.bouncycastle.jcajce.provider.asymmetric.compositekem.CompositeIndex;
import org.bouncycastle.jcajce.provider.asymmetric.compositekem.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p410qz.C8783q;

/* JADX INFO: loaded from: classes2.dex */
public class CompositeKEMs {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            for (C8783q c8783q : CompositeIndex.f32839a.keySet()) {
                String str = (String) CompositeIndex.f32840b.get(c8783q);
                String strReplace = str.replace('-', '_');
                configurableProvider.mo16802d("Alg.Alias.KeyFactory", c8783q, "COMPOSITE");
                configurableProvider.mo16803e("Alg.Alias.KeyFactory.".concat(str), "COMPOSITE");
                configurableProvider.mo16803e("KeyPairGenerator.".concat(str), "org.bouncycastle.jcajce.provider.asymmetric.compositekem.KeyPairGeneratorSpi$" + strReplace);
                configurableProvider.mo16802d("Alg.Alias.KeyPairGenerator", c8783q, str);
                configurableProvider.mo16803e("KeyGenerator.".concat(str), "org.bouncycastle.jcajce.provider.asymmetric.compositekem.CompositeKeyGeneratorSpi$" + strReplace);
                configurableProvider.mo16802d("Alg.Alias.KeyGenerator", c8783q, str);
                configurableProvider.mo16805g(c8783q, new KeyFactorySpi());
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("SupportedKeyClasses", "org.bouncycastle.jcajce.CompositePublicKey|org.bouncycastle.jcajce.CompositePrivateKey");
        map.put("SupportedKeyFormats", "PKCS#8|X.509");
    }
}
