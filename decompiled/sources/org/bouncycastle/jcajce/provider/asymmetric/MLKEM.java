package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: loaded from: classes2.dex */
public class MLKEM {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.ML-KEM", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyFactorySpi");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.MLKEM", "ML-KEM");
            C8783q c8783q = InterfaceC11575d.f44740R0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-KEM-512", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyFactorySpi$MLKEM512", c8783q, new MLKEMKeyFactorySpi.MLKEM512());
            C8783q c8783q2 = InterfaceC11575d.f44742S0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-KEM-768", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyFactorySpi$MLKEM768", c8783q2, new MLKEMKeyFactorySpi.MLKEM768());
            C8783q c8783q3 = InterfaceC11575d.f44744T0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-KEM-1024", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyFactorySpi$MLKEM1024", c8783q3, new MLKEMKeyFactorySpi.MLKEM1024());
            configurableProvider.mo16803e("KeyPairGenerator.ML-KEM", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.MLKEM", "ML-KEM");
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-KEM-512", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyPairGeneratorSpi$MLKEM512", c8783q);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-KEM-768", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyPairGeneratorSpi$MLKEM768", c8783q2);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-KEM-1024", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyPairGeneratorSpi$MLKEM1024", c8783q3);
            configurableProvider.mo16803e("KeyGenerator.ML-KEM", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyGeneratorSpi");
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "ML-KEM-512", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyGeneratorSpi$MLKEM512", c8783q);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "ML-KEM-768", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyGeneratorSpi$MLKEM768", c8783q2);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "ML-KEM-1024", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMKeyGeneratorSpi$MLKEM1024", c8783q3);
            MLKEMKeyFactorySpi mLKEMKeyFactorySpi = new MLKEMKeyFactorySpi();
            configurableProvider.mo16803e("Cipher.ML-KEM", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMCipherSpi$Base");
            configurableProvider.mo16803e("Alg.Alias.Cipher.MLKEM", "ML-KEM");
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "ML-KEM-512", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMCipherSpi$MLKEM512", c8783q);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "ML-KEM-768", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMCipherSpi$MLKEM768", c8783q2);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "ML-KEM-1024", "org.bouncycastle.jcajce.provider.asymmetric.mlkem.MLKEMCipherSpi$MLKEM1024", c8783q3);
            configurableProvider.mo16805g(c8783q, mLKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q2, mLKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q3, mLKEMKeyFactorySpi);
        }
    }
}
