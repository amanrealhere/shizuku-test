package org.bouncycastle.jcajce.provider.symmetric;

import com.samsung.android.ocr.AbstractC2834b;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
abstract class SymmetricAlgorithmProvider extends AlgorithmProvider {
    /* JADX INFO: renamed from: b */
    public static void m16882b(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.mo16803e("Mac." + str + "-CMAC", str2);
        StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "-CMAC", configurableProvider, AbstractC2834b.m8493j("Alg.Alias.Mac.", str, "CMAC"), "KeyGenerator.");
        sbM14172p.append(str);
        sbM14172p.append("-CMAC");
        configurableProvider.mo16803e(sbM14172p.toString(), str3);
        configurableProvider.mo16803e(AbstractC2834b.m8493j("Alg.Alias.KeyGenerator.", str, "CMAC"), str.concat("-CMAC"));
    }

    /* JADX INFO: renamed from: c */
    public static void m16883c(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.mo16803e("Mac." + str + "-GMAC", str2);
        StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "-GMAC", configurableProvider, AbstractC2834b.m8493j("Alg.Alias.Mac.", str, "GMAC"), "KeyGenerator.");
        sbM14172p.append(str);
        sbM14172p.append("-GMAC");
        configurableProvider.mo16803e(sbM14172p.toString(), str3);
        configurableProvider.mo16803e(AbstractC2834b.m8493j("Alg.Alias.KeyGenerator.", str, "GMAC"), str.concat("-GMAC"));
    }

    /* JADX INFO: renamed from: d */
    public static void m16884d(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.mo16803e("Mac.POLY1305-".concat(str), str2);
        configurableProvider.mo16803e("Alg.Alias.Mac.POLY1305".concat(str), "POLY1305-".concat(str));
        configurableProvider.mo16803e("KeyGenerator.POLY1305-".concat(str), str3);
        configurableProvider.mo16803e("Alg.Alias.KeyGenerator.POLY1305".concat(str), "POLY1305-".concat(str));
    }
}
