package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.asymmetric.gost.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class GOST {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyPairGenerator.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.KeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.GOST-3410", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.GOST-3410-94", "GOST3410");
            configurableProvider.mo16803e("KeyFactory.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.KeyFactorySpi");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.GOST-3410", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.GOST-3410-94", "GOST3410");
            configurableProvider.mo16803e("AlgorithmParameters.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.AlgorithmParametersSpi");
            configurableProvider.mo16803e("AlgorithmParameterGenerator.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.AlgorithmParameterGeneratorSpi");
            C8783q c8783q = InterfaceC9928a.f40643k;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q, "GOST3410", new KeyFactorySpi());
            AsymmetricAlgorithmProvider.m16925l("GOST3410", configurableProvider, c8783q);
            configurableProvider.mo16803e("Signature.GOST3410", "org.bouncycastle.jcajce.provider.asymmetric.gost.SignatureSpi");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST-3410", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST-3410-94", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST3411withGOST3410", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST3411WITHGOST3410", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST3411WithGOST3410", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST3411/GOST3410", "GOST3410");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Signature."), InterfaceC9928a.f40645m, configurableProvider, "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator.GOST-3410", "GOST3410");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.GOST-3410", "GOST3410");
        }
    }
}
