package org.bouncycastle.jcajce.provider.keystore;

import b50.AbstractC1068h;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

/* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.keystore.BC */
/* JADX INFO: loaded from: classes2.dex */
public class C7926BC {

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.keystore.BC$Mappings */
    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyStore.BKS", "org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi$Std");
            if (AbstractC1068h.m2669c("org.bouncycastle.bks.enable_v1")) {
                configurableProvider.mo16803e("KeyStore.BKS-V1", "org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi$Version1");
            }
            configurableProvider.mo16803e("KeyStore.BouncyCastle", "org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi$BouncyCastleStore");
            configurableProvider.mo16803e("Alg.Alias.KeyStore.UBER", "BouncyCastle");
            configurableProvider.mo16803e("Alg.Alias.KeyStore.BOUNCYCASTLE", "BouncyCastle");
            configurableProvider.mo16803e("Alg.Alias.KeyStore.bouncycastle", "BouncyCastle");
        }
    }
}
