package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import x00.C11595e;

/* JADX INFO: loaded from: classes2.dex */
public final class SipHash128 {

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("SipHash128", 128, new C5236f());
        }
    }

    public static class Mac24 extends BaseMac {
        public Mac24() {
            super(new C11595e());
        }
    }

    public static class Mac48 extends BaseMac {
        public Mac48() {
            super(new C11595e(0));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33618a = SipHash128.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33618a;
            configurableProvider.mo16803e("Mac.SIPHASH128-2-4", str.concat("$Mac24"));
            configurableProvider.mo16803e("Alg.Alias.Mac.SIPHASH128", "SIPHASH128-2-4");
            configurableProvider.mo16803e("KeyGenerator.SIPHASH128", AbstractC6317a.m14168l(str, "$Mac48", configurableProvider, "Mac.SIPHASH128-4-8", "$KeyGen"));
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.SIPHASH128-2-4", "SIPHASH128");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.SIPHASH128-4-8", "SIPHASH128");
        }
    }
}
