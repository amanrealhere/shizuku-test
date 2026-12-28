package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import tz.InterfaceC9928a;
import x10.InterfaceC11602a;

/* JADX INFO: loaded from: classes2.dex */
public class ECGOST {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyFactorySpi");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.GOST-3410-2001", "ECGOST3410");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.ECGOST-3410", "ECGOST3410");
            C8783q c8783q = InterfaceC9928a.f40644l;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q, "ECGOST3410", new KeyFactorySpi());
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, InterfaceC9928a.f40657y, "ECGOST3410", new KeyFactorySpi());
            AsymmetricAlgorithmProvider.m16926m("ECGOST3410", configurableProvider, c8783q);
            configurableProvider.mo16803e("KeyPairGenerator.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.ECGOST-3410", "ECGOST3410");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.GOST-3410-2001", "ECGOST3410");
            configurableProvider.mo16803e("Signature.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.SignatureSpi");
            configurableProvider.mo16803e("Alg.Alias.Signature.ECGOST-3410", "ECGOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST-3410-2001", "ECGOST3410");
            configurableProvider.mo16803e("KeyAgreement.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyAgreementSpi$ECVKO");
            configurableProvider.mo16803e("Alg.Alias.KeyAgreement." + c8783q, "ECGOST3410");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Alg.Alias.KeyAgreement.GOST-3410-2001", "ECGOST3410", "Alg.Alias.KeyAgreement."), InterfaceC9928a.f40656x, configurableProvider, "ECGOST3410");
            configurableProvider.mo16803e("AlgorithmParameters.ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ec.AlgorithmParametersSpi");
            configurableProvider.mo16803e("AlgorithmParameters.ECGOST3410-2012", "org.bouncycastle.jcajce.provider.asymmetric.ec.AlgorithmParametersSpi");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.GOST-3410-2001", "ECGOST3410");
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "GOST3411", "ECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.SignatureSpi", InterfaceC9928a.f40646n);
            configurableProvider.mo16803e("Signature.NONEWITHECGOST3410", "org.bouncycastle.jcajce.provider.asymmetric.ecgost.SignatureSpi$noneEcGost3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEwithECGOST3410", "NONEWITHECGOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWithECGOST3410", "NONEWITHECGOST3410");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWITHGOST-3410-2001", "NONEWITHECGOST3410");
            configurableProvider.mo16803e("KeyFactory.ECGOST3410-2012", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyFactorySpi");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.GOST-3410-2012", "ECGOST3410-2012");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.ECGOST-3410-2012", "ECGOST3410-2012");
            C8783q c8783q2 = InterfaceC11602a.f44922e;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q2, "ECGOST3410-2012", new org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyFactorySpi());
            C8783q c8783q3 = InterfaceC11602a.f44926i;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q3, "ECGOST3410-2012", new org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyFactorySpi());
            AsymmetricAlgorithmProvider.m16926m("ECGOST3410-2012", configurableProvider, c8783q2);
            C8783q c8783q4 = InterfaceC11602a.f44923f;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q4, "ECGOST3410-2012", new org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyFactorySpi());
            C8783q c8783q5 = InterfaceC11602a.f44927j;
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q5, "ECGOST3410-2012", new org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyFactorySpi());
            AsymmetricAlgorithmProvider.m16926m("ECGOST3410-2012", configurableProvider, c8783q4);
            configurableProvider.mo16803e("KeyPairGenerator.ECGOST3410-2012", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.GOST-3410-2012", "ECGOST3410-2012");
            configurableProvider.mo16803e("Signature.ECGOST3410-2012-256", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST-3410-2012-256", "ECGOST3410-2012-256");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST3411WITHECGOST3410-2012-256", "ECGOST3410-2012-256");
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "GOST3411-2012-256", "ECGOST3410-2012-256", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256", InterfaceC11602a.f44924g);
            configurableProvider.mo16803e("Signature.NONEWITHECGOST3410-2012-256", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi256$noneGost2012_256");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEwithECGOST3410-2012-256", "NONEWITHECGOST3410-2012-256");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWithECGOST3410-2012-256", "NONEWITHECGOST3410-2012-256");
            configurableProvider.mo16803e("Signature.ECGOST3410-2012-512", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi512");
            configurableProvider.mo16803e("Alg.Alias.Signature.ECGOST3410-2012-512", "ECGOST3410-2012-512");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST-3410-2012-512", "ECGOST3410-2012-512");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST3411WITHECGOST3410-2012-512", "ECGOST3410-2012-512");
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "GOST3411-2012-512", "ECGOST3410-2012-512", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi512", InterfaceC11602a.f44925h);
            configurableProvider.mo16803e("Signature.NONEWITHECGOST3410-2012-512", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.ECGOST2012SignatureSpi512$noneGost2012_512");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEwithECGOST3410-2012-512", "NONEWITHECGOST3410-2012-512");
            configurableProvider.mo16803e("Alg.Alias.Signature.NONEWithECGOST3410-2012-512", "NONEWITHECGOST3410-2012-512");
            configurableProvider.mo16803e("KeyAgreement.ECGOST3410-2012-256", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi$ECVKO256");
            configurableProvider.mo16803e("KeyAgreement.ECGOST3410-2012-512", "org.bouncycastle.jcajce.provider.asymmetric.ecgost12.KeyAgreementSpi$ECVKO512");
            configurableProvider.mo16803e("Alg.Alias.KeyAgreement." + c8783q3, "ECGOST3410-2012-256");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.KeyAgreement."), c8783q5, configurableProvider, "ECGOST3410-2012-512", "Alg.Alias.KeyAgreement."), c8783q2, configurableProvider, "ECGOST3410-2012-256", "Alg.Alias.KeyAgreement."), c8783q4, configurableProvider, "ECGOST3410-2012-512");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.GOST-3410-2018", "ECGOST3410-2012");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.ECGOST-3410-2018", "ECGOST3410-2012");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.ECGOST3410-2018", "ECGOST3410-2012");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.GOST-3410-2018", "ECGOST3410-2012");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.ECGOST3410-2018", "ECGOST3410-2012");
            configurableProvider.mo16803e("Alg.Alias.Signature.ECGOST3410-2018-256", "ECGOST3410-2012-256");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST-3410-2018-256", "ECGOST3410-2012-256");
            configurableProvider.mo16803e("Alg.Alias.Signature.ECGOST3410-2018-512", "ECGOST3410-2012-512");
            configurableProvider.mo16803e("Alg.Alias.Signature.GOST-3410-2018-512", "ECGOST3410-2012-512");
            configurableProvider.mo16803e("Alg.Alias.KeyAgreement.ECGOST3410-2018-256", "ECGOST3410-2012-256");
            configurableProvider.mo16803e("Alg.Alias.KeyAgreement.ECGOST3410-2018-512", "ECGOST3410-2012-512");
        }
    }
}
