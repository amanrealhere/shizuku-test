package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7733i0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public final class TEA {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "TEA IV";
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            C7733i0 c7733i0 = new C7733i0();
            c7733i0.f32333e = false;
            super(c7733i0);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("TEA", 128, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33620a = TEA.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33620a;
            configurableProvider.mo16803e("KeyGenerator.TEA", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.TEA", "$KeyGen"));
            configurableProvider.mo16803e("AlgorithmParameters.TEA", str.concat("$AlgParams"));
        }
    }
}
