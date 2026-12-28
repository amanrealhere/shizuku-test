package org.bouncycastle.jcajce.provider.util;

import java.util.Map;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AsymmetricAlgorithmProvider extends AlgorithmProvider {
    /* JADX INFO: renamed from: b */
    public static void m16915b(ConfigurableProvider configurableProvider, String str, String str2, C8783q c8783q) {
        configurableProvider.mo16803e("Cipher.".concat(str), str2);
        if (c8783q != null) {
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q, str);
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Cipher.OID."), c8783q, configurableProvider, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16916c(ConfigurableProvider configurableProvider, String str, String str2, C8783q c8783q, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        configurableProvider.mo16803e("KeyFactory.".concat(str), str2);
        if (c8783q != null) {
            m16922i(configurableProvider, c8783q, str, asymmetricKeyInfoConverter);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m16917d(ConfigurableProvider configurableProvider, String str, String str2, C8783q c8783q) {
        configurableProvider.mo16803e("KeyGenerator.".concat(str), str2);
        if (c8783q != null) {
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator." + c8783q, str);
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.KeyGenerator.OID."), c8783q, configurableProvider, str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m16918e(ConfigurableProvider configurableProvider, String str, String str2, C8783q c8783q) {
        configurableProvider.mo16803e("KeyPairGenerator.".concat(str), str2);
        if (c8783q != null) {
            m16923j(str, configurableProvider, c8783q);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m16919f(ConfigurableProvider configurableProvider, String str, String str2, String str3, C8783q c8783q) {
        String strM19442h = AbstractC10177l0.m19442h(str, "WITH", str2);
        String strM19442h2 = AbstractC10177l0.m19442h(str, "with", str2);
        String strM19442h3 = AbstractC10177l0.m19442h(str, "With", str2);
        String strM19442h4 = AbstractC10177l0.m19442h(str, "/", str2);
        configurableProvider.mo16803e("Signature." + strM19442h, str3);
        configurableProvider.mo16803e("Alg.Alias.Signature." + strM19442h2, strM19442h);
        configurableProvider.mo16803e("Alg.Alias.Signature." + strM19442h3, strM19442h);
        configurableProvider.mo16803e("Alg.Alias.Signature." + strM19442h4, strM19442h);
        if (c8783q != null) {
            m16927n(strM19442h, configurableProvider, c8783q);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m16920g(ConfigurableProvider configurableProvider, String str, String str2, String str3, C8783q c8783q, Map map) {
        String strM19442h = AbstractC10177l0.m19442h(str, "WITH", str2);
        String strM19442h2 = AbstractC10177l0.m19442h(str, "with", str2);
        String strM19442h3 = AbstractC10177l0.m19442h(str, "With", str2);
        String strM19442h4 = AbstractC10177l0.m19442h(str, "/", str2);
        configurableProvider.mo16803e("Signature." + strM19442h, str3);
        configurableProvider.mo16803e("Alg.Alias.Signature." + strM19442h2, strM19442h);
        configurableProvider.mo16803e("Alg.Alias.Signature." + strM19442h3, strM19442h);
        configurableProvider.mo16803e("Alg.Alias.Signature." + strM19442h4, strM19442h);
        if (c8783q != null) {
            m16927n(strM19442h, configurableProvider, c8783q);
        }
        configurableProvider.mo16801c("Signature." + strM19442h, map);
    }

    /* JADX INFO: renamed from: h */
    public static void m16921h(ConfigurableProvider configurableProvider, String str, String str2, C8783q c8783q) {
        configurableProvider.mo16803e("Signature.".concat(str), str2);
        if (c8783q != null) {
            m16927n(str, configurableProvider, c8783q);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m16922i(ConfigurableProvider configurableProvider, C8783q c8783q, String str, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        configurableProvider.mo16803e("Alg.Alias.KeyFactory." + c8783q, str);
        AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.KeyFactory.OID."), c8783q, configurableProvider, str);
        configurableProvider.mo16805g(c8783q, asymmetricKeyInfoConverter);
    }

    /* JADX INFO: renamed from: j */
    public static void m16923j(String str, ConfigurableProvider configurableProvider, C8783q c8783q) {
        configurableProvider.mo16803e("Alg.Alias.KeyPairGenerator." + c8783q, str);
        AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.KeyPairGenerator.OID."), c8783q, configurableProvider, str);
    }

    /* JADX INFO: renamed from: k */
    public static void m16924k(ConfigurableProvider configurableProvider, C8783q c8783q, String str, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        m16922i(configurableProvider, c8783q, str, asymmetricKeyInfoConverter);
        m16923j(str, configurableProvider, c8783q);
    }

    /* JADX INFO: renamed from: l */
    public static void m16925l(String str, ConfigurableProvider configurableProvider, C8783q c8783q) {
        configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator." + c8783q, str);
        AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.AlgorithmParameters."), c8783q, configurableProvider, str);
    }

    /* JADX INFO: renamed from: m */
    public static void m16926m(String str, ConfigurableProvider configurableProvider, C8783q c8783q) {
        configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q, str);
    }

    /* JADX INFO: renamed from: n */
    public static void m16927n(String str, ConfigurableProvider configurableProvider, C8783q c8783q) {
        configurableProvider.mo16803e("Alg.Alias.Signature." + c8783q, str);
        AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Signature.OID."), c8783q, configurableProvider, str);
    }
}
