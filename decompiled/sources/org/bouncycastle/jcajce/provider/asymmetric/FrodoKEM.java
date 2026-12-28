package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p410qz.C8783q;
import r10.InterfaceC8823a;

/* JADX INFO: loaded from: classes2.dex */
public class FrodoKEM {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.FRODOKEM", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.FrodoKEM", "FRODOKEM");
            C8783q c8783q = InterfaceC8823a.f36811v;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "frodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$Frodokem976Shake", c8783q, new FrodoKEMKeyFactorySpi.Frodokem976Shake());
            C8783q c8783q2 = InterfaceC8823a.f36812w;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "frodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$Frodokem1344Shake", c8783q2, new FrodoKEMKeyFactorySpi.Frodokem1344Shake());
            C8783q c8783q3 = InterfaceC8823a.f36813x;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "efrodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$EFrodokem976Shake", c8783q3, new FrodoKEMKeyFactorySpi.EFrodokem976Shake());
            C8783q c8783q4 = InterfaceC8823a.f36814y;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "efrodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$EFrodokem1344Shake", c8783q4, new FrodoKEMKeyFactorySpi.EFrodokem1344Shake());
            C8783q c8783q5 = InterfaceC8823a.f36815z;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "frodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$Frodokem976Aes", c8783q5, new FrodoKEMKeyFactorySpi.Frodokem976Aes());
            C8783q c8783q6 = InterfaceC8823a.f36787A;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "frodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$Frodokem1344Aes", c8783q6, new FrodoKEMKeyFactorySpi.Frodokem1344Aes());
            C8783q c8783q7 = InterfaceC8823a.f36788B;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "efrodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$EFrodokem976Aes", c8783q7, new FrodoKEMKeyFactorySpi.EFrodokem976Aes());
            C8783q c8783q8 = InterfaceC8823a.f36789C;
            AsymmetricAlgorithmProvider.m16916c(configurableProvider, "efrodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyFactorySpi$EFrodokem1344Aes", c8783q8, new FrodoKEMKeyFactorySpi.EFrodokem1344Aes());
            configurableProvider.mo16803e("KeyPairGenerator.FRODOKEM", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.FrodoKEM", "FRODOKEM");
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "frodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$Frodokem976Shake", c8783q);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "frodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$Frodokem1344Shake", c8783q2);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "efrodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$EFrodokem976Shake", c8783q3);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "efrodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$EFrodokem1344Shake", c8783q4);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "frodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$Frodokem976Aes", c8783q5);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "frodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$Frodokem1344Aes", c8783q6);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "efrodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$EFrodokem976Aes", c8783q7);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "efrodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyPairGeneratorSpi$EFrodokem1344Aes", c8783q8);
            configurableProvider.mo16803e("KeyGenerator.FRODOKEM", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.FrodoKEM", "FRODOKEM");
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "frodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$Frodokem976Shake", c8783q);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "frodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$Frodokem1344Shake", c8783q2);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "efrodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$EFrodokem976Shake", c8783q3);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "efrodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$EFrodokem1344Shake", c8783q4);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "frodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$Frodokem976Aes", c8783q5);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "frodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$Frodokem1344Aes", c8783q6);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "efrodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$EFrodokem976Aes", c8783q7);
            AsymmetricAlgorithmProvider.m16917d(configurableProvider, "efrodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMKeyGeneratorSpi$EFrodokem1344Aes", c8783q8);
            FrodoKEMKeyFactorySpi frodoKEMKeyFactorySpi = new FrodoKEMKeyFactorySpi();
            configurableProvider.mo16803e("Cipher.FRODOKEM", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$Base");
            configurableProvider.mo16803e("Alg.Alias.Cipher.FrodoKEM", "FRODOKEM");
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "frodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$Frodokem976Shake", c8783q);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "frodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$Frodokem1344Shake", c8783q2);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "efrodokem976shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$EFrodokem976Shake", c8783q3);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "efrodokem1344shake", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$EFrodokem1344Shake", c8783q4);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "frodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$Frodokem976Aes", c8783q5);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "frodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$Frodokem1344Aes", c8783q6);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "efrodokem976aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$EFrodokem976Aes", c8783q7);
            AsymmetricAlgorithmProvider.m16915b(configurableProvider, "efrodokem1344aes", "org.bouncycastle.jcajce.provider.asymmetric.frodokem.FrodoKEMCipherSpi$EFrodokem1344Aes", c8783q8);
            configurableProvider.mo16805g(c8783q, frodoKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q2, frodoKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q3, frodoKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q4, frodoKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q5, frodoKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q6, frodoKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q7, frodoKEMKeyFactorySpi);
            configurableProvider.mo16805g(c8783q8, frodoKEMKeyFactorySpi);
        }
    }
}
