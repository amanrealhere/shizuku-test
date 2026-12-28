package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7731h0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p080d1.C3705k;
import p257k3.AbstractC6317a;
import p513vy.C10874m;

/* JADX INFO: loaded from: classes2.dex */
public final class Skipjack {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Skipjack IV";
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7731h0());
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Skipjack", 80, new C5236f());
        }
    }

    public static class Mac extends BaseMac {
        public Mac() {
            super(new C10874m(new C7731h0()));
        }
    }

    public static class MacCFB8 extends BaseMac {
        public MacCFB8() {
            super(new C3705k(new C7731h0()));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33619a = Skipjack.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33619a;
            configurableProvider.mo16803e("KeyGenerator.SKIPJACK", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.SKIPJACK", "$KeyGen"));
            configurableProvider.mo16803e("Mac.SKIPJACKMAC", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.SKIPJACK", "$Mac"));
            configurableProvider.mo16803e("Alg.Alias.Mac.SKIPJACK", "SKIPJACKMAC");
            configurableProvider.mo16803e("Mac.SKIPJACKMAC/CFB8", str.concat("$MacCFB8"));
            configurableProvider.mo16803e("Alg.Alias.Mac.SKIPJACK/CFB8", "SKIPJACKMAC/CFB8");
        }
    }
}
