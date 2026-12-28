package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5234e;
import h00.C5236f;
import h00.InterfaceC5232d;
import o00.C7748q;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import v30.C10679t;
import y00.C12210i;
import y00.C12211j;
import y00.C12212k;

/* JADX INFO: loaded from: classes2.dex */
public class GOST3412_2015 {

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            C7748q c7748q = new C7748q();
            C12210i c12210i = new C12210i();
            c12210i.f46244f = false;
            c12210i.f46240b = 16;
            c12210i.f46243e = c7748q;
            super((InterfaceC5232d) c12210i, false, 128);
        }
    }

    public static class CTR extends BaseBlockCipher {
        public CTR() {
            super(new C5234e(new C12212k(new C7748q())), true, 64);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7748q());
        }
    }

    public static class GCFB extends BaseBlockCipher {
        public GCFB() {
            super(new C5234e(new C12211j(new C7748q(), 128)), false, 128);
        }
    }

    public static class GCFB8 extends BaseBlockCipher {
        public GCFB8() {
            super(new C5234e(new C12211j(new C7748q(), 8)), false, 128);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("GOST3412-2015", 256, new C5236f());
        }
    }

    public static class Mac extends BaseMac {
        public Mac() {
            super(new C10679t(new C7748q()));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33576a = GOST3412_2015.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33576a;
            configurableProvider.mo16803e("Cipher.GOST3412-2015/CFB", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.GOST3412-2015", "$GCFB"));
            configurableProvider.mo16803e("Cipher.GOST3412-2015/OFB", AbstractC6317a.m14168l(str, "$GCFB8", configurableProvider, "Cipher.GOST3412-2015/CFB8", "$OFB"));
            configurableProvider.mo16803e("Cipher.GOST3412-2015/CTR", AbstractC6317a.m14168l(str, "$CBC", configurableProvider, "Cipher.GOST3412-2015/CBC", "$CTR"));
            configurableProvider.mo16803e("Mac.GOST3412MAC", AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.GOST3412-2015", "$Mac"));
            configurableProvider.mo16803e("Alg.Alias.Mac.GOST3412-2015", "GOST3412MAC");
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            C7748q c7748q = new C7748q();
            C12212k c12212k = new C12212k((InterfaceC5232d) c7748q);
            c12212k.f46259M = false;
            c12212k.f46262d = 16;
            c12212k.f46257H = c7748q;
            c12212k.f46265s = new byte[16];
            super(new C5234e(c12212k), false, 128);
        }
    }
}
