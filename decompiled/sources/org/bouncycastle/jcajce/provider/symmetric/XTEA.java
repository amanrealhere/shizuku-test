package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7759x;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public final class XTEA {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "XTEA IV";
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            C7759x c7759x = new C7759x();
            c7759x.f32497d = new int[4];
            c7759x.f32498e = new int[32];
            c7759x.f32499f = new int[32];
            c7759x.f32495b = false;
            super(c7759x);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("XTEA", 128, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33628a = XTEA.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33628a;
            configurableProvider.mo16803e("KeyGenerator.XTEA", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.XTEA", "$KeyGen"));
            configurableProvider.mo16803e("AlgorithmParameters.XTEA", str.concat("$AlgParams"));
        }
    }
}
