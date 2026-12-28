package org.bouncycastle.jcajce.provider.asymmetric;

import g40.C5053c;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import sz.InterfaceC9589a;

/* JADX INFO: loaded from: classes2.dex */
public class NTRU {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUKeyFactorySpi");
            configurableProvider.mo16803e("KeyPairGenerator.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUKeyPairGeneratorSpi");
            configurableProvider.mo16803e("KeyGenerator.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUKeyGeneratorSpi");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.KeyGenerator.");
            C8783q c8783q = InterfaceC9589a.f39623y1;
            StringBuilder sbM14173q = AbstractC6317a.m14173q(sb2, c8783q, configurableProvider, "NTRU", "Alg.Alias.KeyGenerator.");
            C8783q c8783q2 = InterfaceC9589a.f39629z1;
            StringBuilder sbM14173q2 = AbstractC6317a.m14173q(sbM14173q, c8783q2, configurableProvider, "NTRU", "Alg.Alias.KeyGenerator.");
            C8783q c8783q3 = InterfaceC9589a.f39317A1;
            StringBuilder sbM14173q3 = AbstractC6317a.m14173q(sbM14173q2, c8783q3, configurableProvider, "NTRU", "Alg.Alias.KeyGenerator.");
            C8783q c8783q4 = InterfaceC9589a.f39323B1;
            StringBuilder sbM14173q4 = AbstractC6317a.m14173q(sbM14173q3, c8783q4, configurableProvider, "NTRU", "Alg.Alias.KeyGenerator.");
            C8783q c8783q5 = InterfaceC9589a.f39335D1;
            StringBuilder sbM14173q5 = AbstractC6317a.m14173q(sbM14173q4, c8783q5, configurableProvider, "NTRU", "Alg.Alias.KeyGenerator.");
            C8783q c8783q6 = InterfaceC9589a.f39329C1;
            StringBuilder sbM14173q6 = AbstractC6317a.m14173q(sbM14173q5, c8783q6, configurableProvider, "NTRU", "Alg.Alias.KeyGenerator.");
            C8783q c8783q7 = InterfaceC9589a.f39341E1;
            sbM14173q6.append(c8783q7);
            configurableProvider.mo16803e(sbM14173q6.toString(), "NTRU");
            C5053c c5053c = new C5053c(2);
            configurableProvider.mo16803e("Cipher.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUCipherSpi$Base");
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q, "NTRU");
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q2, "NTRU");
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q3, "NTRU");
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q4, "NTRU");
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q5, "NTRU");
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q6, "NTRU");
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q7, "NTRU");
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q, "NTRU", c5053c);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q2, "NTRU", c5053c);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q3, "NTRU", c5053c);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q4, "NTRU", c5053c);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q5, "NTRU", c5053c);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q6, "NTRU", c5053c);
            AsymmetricAlgorithmProvider.m16924k(configurableProvider, c8783q7, "NTRU", c5053c);
        }
    }
}
