package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: loaded from: classes2.dex */
public class MLDSA {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.ML-DSA", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$Pure");
            configurableProvider.mo16803e("KeyPairGenerator.ML-DSA", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$Pure");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.MLDSA", "ML-DSA");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.MLDSA", "ML-DSA");
            configurableProvider.mo16803e("KeyFactory.HASH-ML-DSA", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$Hash");
            configurableProvider.mo16803e("KeyPairGenerator.HASH-ML-DSA", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$Hash");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.SHA512WITHMLDSA", "HASH-ML-DSA");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.SHA512WITHMLDSA", "HASH-ML-DSA");
            C8783q c8783q = InterfaceC11575d.f44778n0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-DSA-44", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$MLDSA44", c8783q, new MLDSAKeyFactorySpi.MLDSA44());
            C8783q c8783q2 = InterfaceC11575d.f44780o0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-DSA-65", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$MLDSA65", c8783q2, new MLDSAKeyFactorySpi.MLDSA65());
            C8783q c8783q3 = InterfaceC11575d.f44782p0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-DSA-87", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$MLDSA87", c8783q3, new MLDSAKeyFactorySpi.MLDSA87());
            C8783q c8783q4 = InterfaceC11575d.f44784q0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-DSA-44-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$HashMLDSA44", c8783q4, new MLDSAKeyFactorySpi.HashMLDSA44());
            C8783q c8783q5 = InterfaceC11575d.f44786r0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-DSA-65-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$HashMLDSA65", c8783q5, new MLDSAKeyFactorySpi.HashMLDSA65());
            C8783q c8783q6 = InterfaceC11575d.f44788s0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "ML-DSA-87-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyFactorySpi$HashMLDSA87", c8783q6, new MLDSAKeyFactorySpi.HashMLDSA87());
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-DSA-44", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$MLDSA44", c8783q);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-DSA-65", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$MLDSA65", c8783q2);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-DSA-87", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$MLDSA87", c8783q3);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-DSA-44-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$MLDSA44withSHA512", c8783q4);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-DSA-65-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$MLDSA65withSHA512", c8783q5);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "ML-DSA-87-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.MLDSAKeyPairGeneratorSpi$MLDSA87withSHA512", c8783q6);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi$MLDSA", null);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-44", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi$MLDSA44", c8783q);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-65", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi$MLDSA65", c8783q2);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-87", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi$MLDSA87", c8783q3);
            configurableProvider.mo16803e("Alg.Alias.Signature.MLDSA", "ML-DSA");
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-CALCULATE-MU", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi$MLDSACalcMu", null);
            configurableProvider.mo16803e("Alg.Alias.Signature.MLDSA-CALCULATE-MU", "ML-DSA-CALCULATE-MU");
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-EXTERNAL-MU", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.SignatureSpi$MLDSAExtMu", null);
            configurableProvider.mo16803e("Alg.Alias.Signature.MLDSA-EXTERNAL-MU", "ML-DSA-EXTERNAL-MU");
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "HASH-ML-DSA", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSA", null);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-44-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSA44", c8783q4);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-65-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSA65", c8783q5);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-87-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSA87", c8783q6);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "HASH-ML-DSA-EXTERNAL-HASH", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSAExtHash", null);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-44-WITH-SHA512-EXTERNAL-HASH", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSA44ExtHash", null);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-65-WITH-SHA512-EXTERNAL-HASH", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSA65ExtHash", null);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "ML-DSA-87-WITH-SHA512-EXTERNAL-HASH", "org.bouncycastle.jcajce.provider.asymmetric.mldsa.HashSignatureSpi$MLDSA87ExtHash", null);
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHMLDSA", "HASH-ML-DSA");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHMLDSA44", "ML-DSA-44-WITH-SHA512");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHMLDSA65", "ML-DSA-65-WITH-SHA512");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHMLDSA87", "ML-DSA-87-WITH-SHA512");
            configurableProvider.mo16803e("Alg.Alias.Signature.MLDSA-EXTERNAL-HASH", "HASH-ML-DSA-EXTERNAL-HASH");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHMLDSA44EXTERNALHASH", "ML-DSA-44-WITH-SHA512-EXTERNAL-HASH");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHMLDSA65EXTERNALHASH", "ML-DSA-65-WITH-SHA512-EXTERNAL-HASH");
            configurableProvider.mo16803e("Alg.Alias.Signature.SHA512WITHMLDSA87EXTERNALHASH", "ML-DSA-87-WITH-SHA512-EXTERNAL-HASH");
            MLDSAKeyFactorySpi.Hash hash = new MLDSAKeyFactorySpi.Hash();
            configurableProvider.mo16805g(c8783q, hash);
            configurableProvider.mo16805g(c8783q2, hash);
            configurableProvider.mo16805g(c8783q3, hash);
            configurableProvider.mo16805g(c8783q4, hash);
            configurableProvider.mo16805g(c8783q5, hash);
            configurableProvider.mo16805g(c8783q6, hash);
        }
    }
}
