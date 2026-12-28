package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import x00.C11596f;

/* JADX INFO: loaded from: classes2.dex */
public final class SipHash {

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("SipHash", 128, new C5236f());
        }
    }

    public static class Mac24 extends BaseMac {
        public Mac24() {
            super(new C11596f());
        }
    }

    public static class Mac48 extends BaseMac {
        public Mac48() {
            super(new C11596f(0));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33617a = SipHash.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33617a;
            configurableProvider.mo16803e("Mac.SIPHASH-2-4", str.concat("$Mac24"));
            configurableProvider.mo16803e("Alg.Alias.Mac.SIPHASH", "SIPHASH-2-4");
            configurableProvider.mo16803e("KeyGenerator.SIPHASH", AbstractC6317a.m14168l(str, "$Mac48", configurableProvider, "Mac.SIPHASH-4-8", "$KeyGen"));
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.SIPHASH-2-4", "SIPHASH");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.SIPHASH-4-8", "SIPHASH");
        }
    }
}
