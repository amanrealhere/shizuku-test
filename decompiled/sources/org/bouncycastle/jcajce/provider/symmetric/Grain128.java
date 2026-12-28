package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7750r;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public final class Grain128 {

    public static class Base extends BaseStreamCipher {
        public Base() {
            C7750r c7750r = new C7750r(0);
            c7750r.f32445H = 4;
            c7750r.f32446L = false;
            super(c7750r, 12, -1, -1);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Grain128", 128, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33577a = Grain128.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("KeyGenerator.Grain128", AbstractC6317a.m14168l(f33577a, "$Base", configurableProvider, "Cipher.Grain128", "$KeyGen"));
        }
    }
}
