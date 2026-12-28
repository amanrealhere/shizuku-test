package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.asymmetric.dsa.DSAUtil;
import org.bouncycastle.jcajce.provider.asymmetric.dsa.KeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: loaded from: classes2.dex */
public class DSA {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("AlgorithmParameters.DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.AlgorithmParametersSpi");
            configurableProvider.mo16803e("AlgorithmParameterGenerator.DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.AlgorithmParameterGeneratorSpi");
            configurableProvider.mo16803e("KeyPairGenerator.DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.KeyPairGeneratorSpi");
            configurableProvider.mo16803e("KeyFactory.DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.KeyFactorySpi");
            configurableProvider.mo16803e("Signature.DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$stdDSA");
            configurableProvider.mo16803e("Signature.NONEWITHDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$noneDSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.RAWDSA", "NONEWITHDSA");
            configurableProvider.mo16803e("Signature.DETDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            configurableProvider.mo16803e("Signature.SHA1WITHDETDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            configurableProvider.mo16803e("Signature.SHA224WITHDETDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA224");
            configurableProvider.mo16803e("Signature.SHA256WITHDETDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA256");
            configurableProvider.mo16803e("Signature.SHA384WITHDETDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA384");
            configurableProvider.mo16803e("Signature.SHA512WITHDETDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA512");
            configurableProvider.mo16803e("Signature.DDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            configurableProvider.mo16803e("Signature.SHA1WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA");
            configurableProvider.mo16803e("Signature.SHA224WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA224");
            configurableProvider.mo16803e("Signature.SHA256WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA256");
            configurableProvider.mo16803e("Signature.SHA384WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA384");
            configurableProvider.mo16803e("Signature.SHA512WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSA512");
            configurableProvider.mo16803e("Signature.SHA3-224WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_224");
            configurableProvider.mo16803e("Signature.SHA3-256WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_256");
            configurableProvider.mo16803e("Signature.SHA3-384WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_384");
            configurableProvider.mo16803e("Signature.SHA3-512WITHDDSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$detDSASha3_512");
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA224", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa224", InterfaceC11575d.f44748X);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA256", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa256", InterfaceC11575d.f44749Y);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA384", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa384", InterfaceC11575d.f44750Z);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA512", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsa512", InterfaceC11575d.f44752a0);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA3-224", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_224", InterfaceC11575d.f44754b0);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA3-256", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_256", InterfaceC11575d.f44756c0);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA3-384", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_384", InterfaceC11575d.f44758d0);
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "SHA3-512", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaSha3_512", InterfaceC11575d.f44760e0);
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA/DSA", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA1withDSA", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA1WITHDSA", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.1.3.14.3.2.26with1.2.840.10040.4.1", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.1.3.14.3.2.26with1.2.840.10040.4.3", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.DSAwithSHA1", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.DSAWITHSHA1", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA1WithDSA", "DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.DSAWithSHA1", "DSA");
            AsymmetricAlgorithmProvider.m16919f(configurableProvider, "RIPEMD160", "DSA", "org.bouncycastle.jcajce.provider.asymmetric.dsa.DSASigner$dsaRMD160", null);
            KeyFactorySpi keyFactorySpi = new KeyFactorySpi();
            int i11 = 0;
            while (true) {
                C8783q[] c8783qArr = DSAUtil.f32929a;
                if (i11 == c8783qArr.length) {
                    return;
                }
                AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Signature."), c8783qArr[i11], configurableProvider, "DSA");
                AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783qArr[i11], "DSA", keyFactorySpi);
                AsymmetricAlgorithmProvider.m16925l("DSA", configurableProvider, c8783qArr[i11]);
                i11++;
            }
        }
    }
}
