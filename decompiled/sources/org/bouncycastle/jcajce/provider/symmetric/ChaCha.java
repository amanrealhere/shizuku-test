package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7730h;
import o00.C7732i;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p599yz.InterfaceC12916o;
import x00.C11594d;
import y00.C12208g;

/* JADX INFO: loaded from: classes2.dex */
public final class ChaCha {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "ChaCha7539 IV";
        }
    }

    public static class AlgParamsCC1305 extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "ChaCha20-Poly1305 IV";
        }
    }

    public static class Base extends BaseStreamCipher {
        public Base() {
            super(new C7732i(), 8, -1, -1);
        }
    }

    public static class Base7539 extends BaseStreamCipher {
        public Base7539() {
            super(new C7730h(), 12, -1, -1);
        }
    }

    public static class BaseCC20P1305 extends BaseBlockCipher {
        public BaseCC20P1305() {
            super(new C12208g(new C11594d(), new C7730h(), 12), 12);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("ChaCha", 128, new C5236f());
        }
    }

    public static class KeyGen7539 extends BaseKeyGenerator {
        public KeyGen7539() {
            super("ChaCha7539", 256, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33557a = ChaCha.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33557a;
            configurableProvider.mo16803e("KeyGenerator.CHACHA", AbstractC6317a.m14168l(str, "$Base", configurableProvider, "Cipher.CHACHA", "$KeyGen"));
            configurableProvider.mo16803e("KeyGenerator.CHACHA7539", AbstractC6317a.m14168l(str, "$Base7539", configurableProvider, "Cipher.CHACHA7539", "$KeyGen7539"));
            configurableProvider.mo16803e("AlgorithmParameters.CHACHA7539", str.concat("$AlgParams"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.CHACHA20", "CHACHA7539");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.CHACHA20", "CHACHA7539");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.CHACHA20", "CHACHA7539");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.CHACHA20-POLY1305", "CHACHA7539");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.KeyGenerator.");
            C8783q c8783q = InterfaceC12916o.f47732O1;
            AbstractC6317a.m14179w(sb2, c8783q, configurableProvider, "CHACHA7539");
            configurableProvider.mo16803e("AlgorithmParameters.CHACHA20-POLY1305", AbstractC6317a.m14168l(str, "$BaseCC20P1305", configurableProvider, "Cipher.CHACHA20-POLY1305", "$AlgParamsCC1305"));
            configurableProvider.mo16803e("Alg.Alias.Cipher." + c8783q, "CHACHA20-POLY1305");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q, "CHACHA20-POLY1305");
            configurableProvider.mo16803e("Alg.Alias.Cipher.OID." + c8783q, "CHACHA20-POLY1305");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.OID." + c8783q, "CHACHA20-POLY1305");
        }
    }
}
