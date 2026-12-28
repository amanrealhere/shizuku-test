package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: loaded from: classes2.dex */
public class SLHDSA {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.SLH-DSA", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Pure");
            configurableProvider.mo16803e("KeyPairGenerator.SLH-DSA", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Pure");
            configurableProvider.mo16803e("KeyFactory.HASH-SLH-DSA", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Hash");
            configurableProvider.mo16803e("KeyPairGenerator.HASH-SLH-DSA", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Hash");
            SLHDSAKeyFactorySpi.Hash hash = new SLHDSAKeyFactorySpi.Hash();
            C8783q c8783q = InterfaceC11575d.f44790t0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-128S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Sha2_128s", c8783q, hash);
            C8783q c8783q2 = InterfaceC11575d.f44792u0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-128F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Sha2_128f", c8783q2, hash);
            C8783q c8783q3 = InterfaceC11575d.f44794v0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-192S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Sha2_192s", c8783q3, hash);
            C8783q c8783q4 = InterfaceC11575d.f44796w0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-192F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Sha2_192f", c8783q4, hash);
            C8783q c8783q5 = InterfaceC11575d.f44798x0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-256S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Sha2_256s", c8783q5, hash);
            C8783q c8783q6 = InterfaceC11575d.f44800y0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-256F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Sha2_256f", c8783q6, hash);
            C8783q c8783q7 = InterfaceC11575d.f44802z0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-128S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Shake_128s", c8783q7, hash);
            C8783q c8783q8 = InterfaceC11575d.f44706A0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-128F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Shake_128f", c8783q8, hash);
            C8783q c8783q9 = InterfaceC11575d.f44708B0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-192S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Shake_192s", c8783q9, hash);
            C8783q c8783q10 = InterfaceC11575d.f44710C0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-192F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Shake_192f", c8783q10, hash);
            C8783q c8783q11 = InterfaceC11575d.f44712D0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-256S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Shake_256s", c8783q11, hash);
            C8783q c8783q12 = InterfaceC11575d.f44714E0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-256F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$Shake_256f", c8783q12, hash);
            C8783q c8783q13 = InterfaceC11575d.f44716F0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-128S-WITH-SHA256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashSha2_128s", c8783q13, hash);
            C8783q c8783q14 = InterfaceC11575d.f44718G0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-128F-WITH-SHA256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashSha2_128f", c8783q14, hash);
            C8783q c8783q15 = InterfaceC11575d.f44720H0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-192S-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashSha2_192s", c8783q15, hash);
            C8783q c8783q16 = InterfaceC11575d.f44722I0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-192F-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashSha2_192f", c8783q16, hash);
            C8783q c8783q17 = InterfaceC11575d.f44724J0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-256S-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashSha2_256s", c8783q17, hash);
            C8783q c8783q18 = InterfaceC11575d.f44726K0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHA2-256F-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashSha2_256f", c8783q18, hash);
            C8783q c8783q19 = InterfaceC11575d.f44728L0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-128S-WITH-SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashShake_128s", c8783q19, hash);
            C8783q c8783q20 = InterfaceC11575d.f44730M0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-128F-WITH-SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashShake_128f", c8783q20, hash);
            C8783q c8783q21 = InterfaceC11575d.f44732N0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-192S-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashShake_192s", c8783q21, hash);
            C8783q c8783q22 = InterfaceC11575d.f44734O0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-192F-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashShake_192f", c8783q22, hash);
            C8783q c8783q23 = InterfaceC11575d.f44736P0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-256S-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashShake_256s", c8783q23, hash);
            C8783q c8783q24 = InterfaceC11575d.f44738Q0;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "SLH-DSA-SHAKE-256F-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyFactorySpi$HashShake_256f", c8783q24, hash);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-128S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Sha2_128s", c8783q);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-128F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Sha2_128f", c8783q2);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-192S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Sha2_192s", c8783q3);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-192F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Sha2_192f", c8783q4);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-256S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Sha2_256s", c8783q5);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-256F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Sha2_256f", c8783q6);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-128S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Shake_128s", c8783q7);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-128F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Shake_128f", c8783q8);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-192S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Shake_192s", c8783q9);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-192F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Shake_192f", c8783q10);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-256S", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Shake_256s", c8783q11);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-256F", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$Shake_256f", c8783q12);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-128S-WITH-SHA256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashSha2_128s", c8783q13);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-128F-WITH-SHA256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashSha2_128f", c8783q14);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-192S-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashSha2_192s", c8783q15);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-192F-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashSha2_192f", c8783q16);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-256S-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashSha2_256s", c8783q17);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHA2-256F-WITH-SHA512", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashSha2_256f", c8783q18);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-128S-WITH-SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashShake_128s", c8783q19);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-128F-WITH-SHAKE128", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashShake_128f", c8783q20);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-192S-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashShake_192s", c8783q21);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-192F-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashShake_192f", c8783q22);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-256S-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashShake_256s", c8783q23);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SLH-DSA-SHAKE-256F-WITH-SHAKE256", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SLHDSAKeyPairGeneratorSpi$HashShake_256f", c8783q24);
            String[] strArr = {"SLH-DSA-SHA2-128S", "SLH-DSA-SHA2-128F", "SLH-DSA-SHA2-192S", "SLH-DSA-SHA2-192F", "SLH-DSA-SHA2-256S", "SLH-DSA-SHA2-256F", "SLH-DSA-SHAKE-128S", "SLH-DSA-SHAKE-128F", "SLH-DSA-SHAKE-192S", "SLH-DSA-SHAKE-192F", "SLH-DSA-SHAKE-256S", "SLH-DSA-SHAKE-256F"};
            String[] strArr2 = {"SLH-DSA-SHA2-128S-WITH-SHA256", "SLH-DSA-SHA2-128F-WITH-SHA256", "SLH-DSA-SHA2-192S-WITH-SHA512", "SLH-DSA-SHA2-192F-WITH-SHA512", "SLH-DSA-SHA2-256S-WITH-SHA512", "SLH-DSA-SHA2-256F-WITH-SHA512", "SLH-DSA-SHAKE-128S-WITH-SHAKE128", "SLH-DSA-SHAKE-128F-WITH-SHAKE128", "SLH-DSA-SHAKE-192S-WITH-SHAKE256", "SLH-DSA-SHAKE-192F-WITH-SHAKE256", "SLH-DSA-SHAKE-256S-WITH-SHAKE256", "SLH-DSA-SHAKE-256F-WITH-SHAKE256"};
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "SLH-DSA", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.SignatureSpi$Direct", null);
            configurableProvider.mo16803e("Alg.Alias.Signature.SLHDSA", "SLH-DSA");
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "HASH-SLH-DSA", "org.bouncycastle.jcajce.provider.asymmetric.slhdsa.HashSignatureSpi$Direct", null);
            configurableProvider.mo16803e("Alg.Alias.Signature.HASHWITHSLHDSA", "HASH-SLH-DSA");
            for (int i11 = 0; i11 != 12; i11++) {
                configurableProvider.mo16803e("Alg.Alias.Signature." + strArr[i11], "SLH-DSA");
            }
            for (int i12 = 0; i12 != 12; i12++) {
                configurableProvider.mo16803e("Alg.Alias.Signature." + strArr2[i12], "HASH-SLH-DSA");
            }
            C8783q[] c8783qArr = {InterfaceC11575d.f44790t0, InterfaceC11575d.f44792u0, InterfaceC11575d.f44794v0, InterfaceC11575d.f44796w0, InterfaceC11575d.f44798x0, InterfaceC11575d.f44800y0, InterfaceC11575d.f44802z0, InterfaceC11575d.f44706A0, InterfaceC11575d.f44708B0, InterfaceC11575d.f44710C0, InterfaceC11575d.f44712D0, InterfaceC11575d.f44714E0};
            for (int i13 = 0; i13 != 12; i13++) {
                StringBuilder sbM14173q = AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.Signature."), c8783qArr[i13], configurableProvider, "SLH-DSA", "Alg.Alias.Signature.OID.");
                sbM14173q.append(c8783qArr[i13]);
                configurableProvider.mo16803e(sbM14173q.toString(), "SLH-DSA");
            }
            C8783q[] c8783qArr2 = {InterfaceC11575d.f44716F0, InterfaceC11575d.f44718G0, InterfaceC11575d.f44728L0, InterfaceC11575d.f44730M0, InterfaceC11575d.f44720H0, InterfaceC11575d.f44722I0, InterfaceC11575d.f44732N0, InterfaceC11575d.f44734O0, InterfaceC11575d.f44724J0, InterfaceC11575d.f44726K0, InterfaceC11575d.f44736P0, InterfaceC11575d.f44738Q0};
            for (int i14 = 0; i14 != 12; i14++) {
                StringBuilder sbM14173q2 = AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.Signature."), c8783qArr2[i14], configurableProvider, "HASH-SLH-DSA", "Alg.Alias.Signature.OID.");
                sbM14173q2.append(c8783qArr2[i14]);
                configurableProvider.mo16803e(sbM14173q2.toString(), "HASH-SLH-DSA");
            }
        }
    }
}
