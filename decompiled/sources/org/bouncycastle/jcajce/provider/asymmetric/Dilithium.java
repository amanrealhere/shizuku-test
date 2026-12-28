package org.bouncycastle.jcajce.provider.asymmetric;

import a40.C0107c;
import a40.C0108d;
import a40.C0109e;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p410qz.C8783q;
import sz.InterfaceC9589a;

/* JADX INFO: loaded from: classes2.dex */
public class Dilithium {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.DILITHIUM", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyFactorySpi");
            C8783q c8783q = InterfaceC9589a.f39322B0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "DILITHIUM2", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyFactorySpi$Base2", c8783q, new C0107c(c8783q));
            C8783q c8783q2 = InterfaceC9589a.f39328C0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "DILITHIUM3", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyFactorySpi$Base3", c8783q2, new C0108d(c8783q2));
            C8783q c8783q3 = InterfaceC9589a.f39334D0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "DILITHIUM5", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyFactorySpi$Base5", c8783q3, new C0109e(c8783q3));
            configurableProvider.mo16803e("KeyPairGenerator.DILITHIUM", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyPairGeneratorSpi");
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "DILITHIUM2", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyPairGeneratorSpi$Base2", c8783q);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "DILITHIUM3", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyPairGeneratorSpi$Base3", c8783q2);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "DILITHIUM5", "org.bouncycastle.pqc.jcajce.provider.dilithium.DilithiumKeyPairGeneratorSpi$Base5", c8783q3);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "DILITHIUM", "org.bouncycastle.pqc.jcajce.provider.dilithium.SignatureSpi$Base", InterfaceC9589a.f39316A0);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "DILITHIUM2", "org.bouncycastle.pqc.jcajce.provider.dilithium.SignatureSpi$Base2", c8783q);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "DILITHIUM3", "org.bouncycastle.pqc.jcajce.provider.dilithium.SignatureSpi$Base3", c8783q2);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "DILITHIUM5", "org.bouncycastle.pqc.jcajce.provider.dilithium.SignatureSpi$Base5", c8783q3);
        }
    }
}
