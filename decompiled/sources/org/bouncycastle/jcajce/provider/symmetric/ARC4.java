package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7758w;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public final class ARC4 {

    public static class Base extends BaseStreamCipher {
        public Base() {
            super(new C7758w(), 0, -1, -1);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("RC4", 128, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33546a = ARC4.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33546a;
            configurableProvider.mo16803e("Cipher.ARC4", str.concat("$Base"));
            configurableProvider.mo16802d("Alg.Alias.Cipher", InterfaceC12916o.f47775o1, "ARC4");
            configurableProvider.mo16803e("Alg.Alias.Cipher.ARCFOUR", "ARC4");
            configurableProvider.mo16803e("Alg.Alias.Cipher.RC4", "ARC4");
            configurableProvider.mo16803e("KeyGenerator.ARC4", str.concat("$KeyGen"));
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.RC4", "ARC4");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.1.2.840.113549.3.4", "ARC4");
            StringBuilder sbM14174r = AbstractC6317a.m14174r(configurableProvider, "SecretKeyFactory.PBEWITHSHAAND40BITRC4", AbstractC6317a.m14168l(str, "$PBEWithSHAAnd128BitKeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHSHAAND128BITRC4", "$PBEWithSHAAnd40BitKeyFactory"), "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q = InterfaceC12916o.f47757b2;
            StringBuilder sbM14173q = AbstractC6317a.m14173q(sbM14174r, c8783q, configurableProvider, "PKCS12PBE", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q2 = InterfaceC12916o.f47759c2;
            AbstractC6317a.m14179w(sbM14173q, c8783q2, configurableProvider, "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND40BITRC4", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITRC4", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDRC4", "PKCS12PBE");
            configurableProvider.mo16803e("Cipher.PBEWITHSHAAND40BITRC4", AbstractC6317a.m14168l(str, "$PBEWithSHAAnd128Bit", configurableProvider, "Cipher.PBEWITHSHAAND128BITRC4", "$PBEWithSHAAnd40Bit"));
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q, "PBEWITHSHAAND128BITRC4");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q2, "PBEWITHSHAAND40BITRC4");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND128BITRC4", "PBEWITHSHAAND128BITRC4");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND40BITRC4", "PBEWITHSHAAND40BITRC4");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q, "PBEWITHSHAAND128BITRC4");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q2, "PBEWITHSHAAND40BITRC4");
        }
    }

    public static class PBEWithSHAAnd128Bit extends BaseStreamCipher {
        public PBEWithSHAAnd128Bit() {
            super(new C7758w(), 0, 128, 1);
        }
    }

    public static class PBEWithSHAAnd128BitKeyFactory extends PBESecretKeyFactory {
        public PBEWithSHAAnd128BitKeyFactory() {
            super("PBEWithSHAAnd128BitRC4", InterfaceC12916o.f47757b2, true, 2, 1, 128, 0);
        }
    }

    public static class PBEWithSHAAnd40Bit extends BaseStreamCipher {
        public PBEWithSHAAnd40Bit() {
            super(new C7758w(), 0, 40, 1);
        }
    }

    public static class PBEWithSHAAnd40BitKeyFactory extends PBESecretKeyFactory {
        public PBEWithSHAAnd40BitKeyFactory() {
            super("PBEWithSHAAnd128BitRC4", InterfaceC12916o.f47757b2, true, 2, 1, 40, 0);
        }
    }
}
