package org.bouncycastle.jcajce.provider.asymmetric;

import g40.C5053c;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import sz.InterfaceC9589a;

/* JADX INFO: loaded from: classes2.dex */
public class SPHINCSPlus {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyFactory.SPHINCSPLUS", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyFactorySpi");
            configurableProvider.mo16803e("KeyPairGenerator.SPHINCSPLUS", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory.SPHINCS+", "SPHINCSPLUS");
            configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator.SPHINCS+", "SPHINCSPLUS");
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHA2-128S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_128s", InterfaceC9589a.f39447W);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHA2-128F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_128f", InterfaceC9589a.f39441V);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHA2-192S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_192s", InterfaceC9589a.f39459Y);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHA2-192F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_192f", InterfaceC9589a.f39453X);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHA2-256S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_256s", InterfaceC9589a.f39472a0);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHA2-256F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_256f", InterfaceC9589a.f39465Z);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHAKE-128S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_128s", InterfaceC9589a.f39486c0);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHAKE-128F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_128f", InterfaceC9589a.f39479b0);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHAKE-192S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_192s", InterfaceC9589a.f39500e0);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHAKE-192F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_192f", InterfaceC9589a.f39493d0);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHAKE-256S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_256s", InterfaceC9589a.f39514g0);
            AsymmetricAlgorithmProvider.m16918e(configurableProvider, "SPHINCS+-SHAKE-256F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_256f", InterfaceC9589a.f39507f0);
            AsymmetricAlgorithmProvider.m16921h(configurableProvider, "SPHINCSPLUS", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SignatureSpi$Direct", InterfaceC9589a.f39531j);
            for (int i11 = 1; i11 <= 36; i11++) {
                StringBuilder sb2 = new StringBuilder("Alg.Alias.Signature.");
                C8783q c8783q = InterfaceC9589a.f39531j;
                sb2.append(c8783q);
                sb2.append(".");
                sb2.append(i11);
                configurableProvider.mo16803e(sb2.toString(), "SPHINCSPLUS");
                configurableProvider.mo16803e("Alg.Alias.Signature.OID." + c8783q + "." + i11, "SPHINCSPLUS");
            }
            C8783q[] c8783qArr = {InterfaceC9589a.f39447W, InterfaceC9589a.f39441V, InterfaceC9589a.f39486c0, InterfaceC9589a.f39479b0, InterfaceC9589a.f39459Y, InterfaceC9589a.f39453X, InterfaceC9589a.f39500e0, InterfaceC9589a.f39493d0, InterfaceC9589a.f39472a0, InterfaceC9589a.f39465Z, InterfaceC9589a.f39514g0, InterfaceC9589a.f39507f0};
            for (int i12 = 0; i12 != 12; i12++) {
                StringBuilder sbM14173q = AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.Signature."), c8783qArr[i12], configurableProvider, "SPHINCSPLUS", "Alg.Alias.Signature.OID.");
                sbM14173q.append(c8783qArr[i12]);
                configurableProvider.mo16803e(sbM14173q.toString(), "SPHINCSPLUS");
            }
            configurableProvider.mo16803e("Alg.Alias.Signature.SPHINCS+", "SPHINCSPLUS");
            C5053c c5053c = new C5053c(5);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39537k, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39543l, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39549m, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39555n, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39561o, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39567p, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39573q, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39579r, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39585s, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39591t, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39597u, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39603v, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39609w, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39615x, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39621y, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39627z, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39315A, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39321B, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39327C, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39333D, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39339E, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39345F, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39351G, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39357H, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39363I, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39369J, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39375K, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39381L, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39387M, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39393N, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39399O, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39405P, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39411Q, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39417R, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39423S, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39429T, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39447W, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39441V, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39459Y, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39453X, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39472a0, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39465Z, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39486c0, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39479b0, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39500e0, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39493d0, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39514g0, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16922i(configurableProvider, InterfaceC9589a.f39507f0, "SPHINCSPLUS", c5053c);
            AsymmetricAlgorithmProvider.m16926m("SPHINCSPLUS", configurableProvider, InterfaceC9589a.f39531j);
        }
    }
}
