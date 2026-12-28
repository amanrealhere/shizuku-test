package org.bouncycastle.jcajce.provider.asymmetric;

import java.util.HashMap;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;
import uz.InterfaceC10491b;

/* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.GM */
/* JADX INFO: loaded from: classes2.dex */
public class C7893GM {

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.GM$Mappings */
    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyAgreement.SM2", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMKeyExchangeSpi$SM2");
            configurableProvider.mo16802d("KeyAgreement", InterfaceC10491b.f41955g, "org.bouncycastle.jcajce.provider.asymmetric.ec.GMKeyExchangeSpi$SM2");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Signature.SHA256WITHSM2", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMSignatureSpi$sha256WithSM2", "Alg.Alias.Signature."), InterfaceC10491b.f41972x, configurableProvider, "SHA256WITHSM2");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Signature.SM3WITHSM2", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMSignatureSpi$sm3WithSM2", "Alg.Alias.Signature."), InterfaceC10491b.f41971w, configurableProvider, "SM3WITHSM2");
            configurableProvider.mo16803e("KeyPairGenerator.SM2", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMKeyPairGeneratorSpi$SM2");
            configurableProvider.mo16803e("Cipher.SM2", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2");
            configurableProvider.mo16803e("Alg.Alias.Cipher.SM2WITHSM3", "SM2");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Cipher."), InterfaceC10491b.f41958j, configurableProvider, "SM2");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHBLAKE2B", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withBlake2b", "Alg.Alias.Cipher."), InterfaceC10491b.f41966r, configurableProvider, "SM2WITHBLAKE2B");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHBLAKE2S", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withBlake2s", "Alg.Alias.Cipher."), InterfaceC10491b.f41967s, configurableProvider, "SM2WITHBLAKE2S");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHWHIRLPOOL", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withWhirlpool", "Alg.Alias.Cipher."), InterfaceC10491b.f41965q, configurableProvider, "SM2WITHWHIRLPOOL");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHMD5", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withMD5", "Alg.Alias.Cipher."), InterfaceC10491b.f41968t, configurableProvider, "SM2WITHMD5");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHRIPEMD160", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withRMD", "Alg.Alias.Cipher."), InterfaceC10491b.f41964p, configurableProvider, "SM2WITHRIPEMD160");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHSHA1", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withSha1", "Alg.Alias.Cipher."), InterfaceC10491b.f41959k, configurableProvider, "SM2WITHSHA1");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHSHA224", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withSha224", "Alg.Alias.Cipher."), InterfaceC10491b.f41960l, configurableProvider, "SM2WITHSHA224");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHSHA256", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withSha256", "Alg.Alias.Cipher."), InterfaceC10491b.f41961m, configurableProvider, "SM2WITHSHA256");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHSHA384", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withSha384", "Alg.Alias.Cipher."), InterfaceC10491b.f41962n, configurableProvider, "SM2WITHSHA384");
            AbstractC6317a.m14179w(AbstractC6317a.m14174r(configurableProvider, "Cipher.SM2WITHSHA512", "org.bouncycastle.jcajce.provider.asymmetric.ec.GMCipherSpi$SM2withSha512", "Alg.Alias.Cipher."), InterfaceC10491b.f41963o, configurableProvider, "SM2WITHSHA512");
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("SupportedKeyClasses", "java.security.interfaces.ECPublicKey|java.security.interfaces.ECPrivateKey");
        map.put("SupportedKeyFormats", "PKCS#8|X.509");
    }
}
