package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import h00.InterfaceC5232d;
import o00.C7724e;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import t10.InterfaceC9705c;
import v30.C10679t;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public final class Blowfish {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Blowfish IV";
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7724e((byte) 0, 0)), true, 64);
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new C10679t(new C7724e((byte) 0, 0)));
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7724e((byte) 0, 0));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Blowfish", 128, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33551a = Blowfish.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33551a;
            configurableProvider.mo16803e("Cipher.BLOWFISH", AbstractC6317a.m14168l(str, "$CMAC", configurableProvider, "Mac.BLOWFISHCMAC", "$ECB"));
            C8783q c8783q = InterfaceC9705c.f40051h;
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC"));
            configurableProvider.mo16803e("KeyGenerator.BLOWFISH", str.concat("$KeyGen"));
            configurableProvider.mo16802d("Alg.Alias.KeyGenerator", c8783q, "BLOWFISH");
            configurableProvider.mo16803e("AlgorithmParameters.BLOWFISH", str.concat("$AlgParams"));
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q, "BLOWFISH");
        }
    }
}
