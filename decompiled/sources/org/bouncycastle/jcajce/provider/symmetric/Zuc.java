package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7751r0;
import o00.C7753s0;
import o00.C7755t0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p257k3.AbstractC6317a;
import p313n2.C7460b;
import x00.C11598h;

/* JADX INFO: loaded from: classes2.dex */
public class Zuc {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Zuc IV";
        }
    }

    public static class KeyGen128 extends BaseKeyGenerator {
        public KeyGen128() {
            super("ZUC128", 128, new C5236f());
        }
    }

    public static class KeyGen256 extends BaseKeyGenerator {
        public KeyGen256() {
            super("ZUC256", 256, new C5236f());
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33629a = Zuc.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33629a;
            configurableProvider.mo16803e("KeyGenerator.ZUC-128", AbstractC6317a.m14168l(str, "$Zuc128", configurableProvider, "Cipher.ZUC-128", "$KeyGen128"));
            configurableProvider.mo16803e("Cipher.ZUC-256", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.ZUC-128", "$Zuc256"));
            configurableProvider.mo16803e("AlgorithmParameters.ZUC-256", AbstractC6317a.m14168l(str, "$KeyGen256", configurableProvider, "KeyGenerator.ZUC-256", "$AlgParams"));
            configurableProvider.mo16803e("Mac.ZUC-256", AbstractC6317a.m14168l(str, "$ZucMac128", configurableProvider, "Mac.ZUC-128", "$ZucMac256"));
            configurableProvider.mo16803e("Alg.Alias.Mac.ZUC-256-128", "ZUC-256");
            configurableProvider.mo16803e("Mac.ZUC-256-32", AbstractC6317a.m14168l(str, "$ZucMac256_64", configurableProvider, "Mac.ZUC-256-64", "$ZucMac256_32"));
        }
    }

    public static class Zuc128 extends BaseStreamCipher {
        public Zuc128() {
            super(new C7751r0(0), 16, 128, -1);
        }
    }

    public static class Zuc256 extends BaseStreamCipher {
        public Zuc256() {
            C7755t0 c7755t0 = new C7755t0(0);
            c7755t0.f32464Q = C7753s0.f32461X;
            super(c7755t0, 25, 256, -1);
        }
    }

    public static class ZucMac128 extends BaseMac {
        public ZucMac128() {
            super(new C7460b(2));
        }
    }

    public static class ZucMac256 extends BaseMac {
        public ZucMac256() {
            super(new C11598h(128));
        }
    }

    public static class ZucMac256_32 extends BaseMac {
        public ZucMac256_32() {
            super(new C11598h(32));
        }
    }

    public static class ZucMac256_64 extends BaseMac {
        public ZucMac256_64() {
            super(new C11598h(64));
        }
    }
}
