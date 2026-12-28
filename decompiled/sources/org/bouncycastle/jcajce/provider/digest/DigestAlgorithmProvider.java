package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;

/* JADX INFO: loaded from: classes2.dex */
abstract class DigestAlgorithmProvider extends AlgorithmProvider {
    /* JADX INFO: renamed from: b */
    public static void m16811b(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        String strConcat = "HMAC".concat(str);
        configurableProvider.mo16803e("Mac." + strConcat, str2);
        configurableProvider.mo16803e("Alg.Alias.Mac.HMAC-".concat(str), strConcat);
        configurableProvider.mo16803e("Alg.Alias.Mac.HMAC/".concat(str), strConcat);
        configurableProvider.mo16803e("KeyGenerator." + strConcat, str3);
        configurableProvider.mo16803e("Alg.Alias.KeyGenerator.HMAC-".concat(str), strConcat);
        configurableProvider.mo16803e("Alg.Alias.KeyGenerator.HMAC/".concat(str), strConcat);
    }

    /* JADX INFO: renamed from: c */
    public static void m16812c(String str, ConfigurableProvider configurableProvider, C8783q c8783q) {
        String strConcat = "HMAC".concat(str);
        configurableProvider.mo16803e("Alg.Alias.Mac." + c8783q, strConcat);
        AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.KeyGenerator."), c8783q, configurableProvider, strConcat);
    }

    /* JADX INFO: renamed from: d */
    public static void m16813d(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        String strConcat = "KMAC".concat(str);
        configurableProvider.mo16803e("Mac." + strConcat, str2);
        configurableProvider.mo16803e("KeyGenerator." + strConcat, str3);
        configurableProvider.mo16803e("Alg.Alias.KeyGenerator.KMAC".concat(str), strConcat);
    }

    /* JADX INFO: renamed from: e */
    public static void m16814e(String str, ConfigurableProvider configurableProvider, C8783q c8783q) {
        String strConcat = "KMAC".concat(str);
        configurableProvider.mo16803e("Alg.Alias.Mac." + c8783q, strConcat);
        AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.KeyGenerator."), c8783q, configurableProvider, strConcat);
    }
}
