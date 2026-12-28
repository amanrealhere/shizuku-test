package org.bouncycastle.jcajce.provider.asymmetric;

import c40.C1548c;
import c40.C1549d;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p410qz.C8783q;
import sz.InterfaceC9589a;

/* JADX INFO: loaded from: classes2.dex */
public class Falcon {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.FALCON", "org.bouncycastle.pqc.jcajce.provider.falcon.FalconKeyFactorySpi");
            C8783q c8783q = InterfaceC9589a.f39622y0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "FALCON-512", "org.bouncycastle.pqc.jcajce.provider.falcon.FalconKeyFactorySpi$Falcon512", c8783q, new C1549d(c8783q));
            C8783q c8783q2 = InterfaceC9589a.f39628z0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "FALCON-1024", "org.bouncycastle.pqc.jcajce.provider.falcon.FalconKeyFactorySpi$Falcon1024", c8783q2, new C1548c(c8783q2));
            configurableProvider.mo16803e("KeyPairGenerator.FALCON", "org.bouncycastle.pqc.jcajce.provider.falcon.FalconKeyPairGeneratorSpi");
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "FALCON-512", "org.bouncycastle.pqc.jcajce.provider.falcon.FalconKeyPairGeneratorSpi$Falcon512", c8783q);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "FALCON-1024", "org.bouncycastle.pqc.jcajce.provider.falcon.FalconKeyPairGeneratorSpi$Falcon1024", c8783q2);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "FALCON", "org.bouncycastle.pqc.jcajce.provider.falcon.SignatureSpi$Base", InterfaceC9589a.f39604v0);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "FALCON-512", "org.bouncycastle.pqc.jcajce.provider.falcon.SignatureSpi$Falcon512", c8783q);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "FALCON-1024", "org.bouncycastle.pqc.jcajce.provider.falcon.SignatureSpi$Falcon1024", c8783q2);
            AsymmetricAlgorithmProvider.m16927n("FALCON-512", configurableProvider, InterfaceC9589a.f39610w0);
            AsymmetricAlgorithmProvider.m16927n("FALCON-1024", configurableProvider, InterfaceC9589a.f39616x0);
        }
    }
}
