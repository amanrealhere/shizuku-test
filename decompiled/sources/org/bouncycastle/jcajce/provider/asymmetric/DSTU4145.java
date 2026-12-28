package org.bouncycastle.jcajce.provider.asymmetric;

import b00.InterfaceC0970e;
import org.bouncycastle.jcajce.provider.asymmetric.dstu.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p410qz.C8783q;

/* JADX INFO: loaded from: classes2.dex */
public class DSTU4145 {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.KeyFactorySpi");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.DSTU-4145-2002", "DSTU4145");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.DSTU4145-3410", "DSTU4145");
            C8783q c8783q = InterfaceC0970e.f4066a;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q, "DSTU4145", new KeyFactorySpi());
            AsymmetricAlgorithmProvider.m16926m("DSTU4145", configurableProvider, c8783q);
            C8783q c8783q2 = InterfaceC0970e.f4067b;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q2, "DSTU4145", new KeyFactorySpi());
            AsymmetricAlgorithmProvider.m16926m("DSTU4145", configurableProvider, c8783q2);
            configurableProvider.mo16803e("KeyPairGenerator.DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.KeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.DSTU-4145", "DSTU4145");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.DSTU-4145-2002", "DSTU4145");
            configurableProvider.mo16803e("Signature.DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi");
            configurableProvider.mo16803e("Alg.Alias.Signature.DSTU-4145", "DSTU4145");
            configurableProvider.mo16803e("Alg.Alias.Signature.DSTU-4145-2002", "DSTU4145");
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "GOST3411", "DSTU4145LE", "org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpiLe", c8783q);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "GOST3411", "DSTU4145", "org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi", c8783q2);
        }
    }
}
