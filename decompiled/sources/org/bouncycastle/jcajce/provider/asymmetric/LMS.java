package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class LMS {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            StringBuilder sbM14174r = AbstractC6317a.m14174r(configurableProvider, "KeyFactory.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyFactorySpi", "Alg.Alias.KeyFactory.");
            C8783q c8783q = InterfaceC12916o.f47730N1;
            AbstractC6317a.m14179w(sbM14174r, c8783q, configurableProvider, "LMS");
            configurableProvider.mo16803e("KeyPairGenerator.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator." + c8783q, "LMS");
            configurableProvider.mo16803e("Signature.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSSignatureSpi$generic");
            configurableProvider.mo16803e("Alg.Alias.Signature." + c8783q, "LMS");
        }
    }
}
