package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7745o0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import x00.C11594d;
import y00.C12225x;

/* JADX INFO: loaded from: classes2.dex */
public final class XChaCha {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "XChaCha20 IV";
        }
    }

    public static class AlgParamsXC1305 extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "XChaCha20-Poly1305 IV";
        }
    }

    public static class Base extends BaseStreamCipher {
        public Base() {
            super(new C7745o0(), 24, -1, -1);
        }
    }

    public static class BaseXC20P1305 extends BaseBlockCipher {
        public BaseXC20P1305() {
            super(new C12225x(new C11594d(), new C7745o0(), 24), 24);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("XChaCha20", 256, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33626a = XChaCha.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33626a;
            configurableProvider.mo16803e("KeyGenerator.XCHACHA20", AbstractC6317a.m14168l(str, "$Base", configurableProvider, "Cipher.XCHACHA20", "$KeyGen"));
            configurableProvider.mo16803e("Cipher.XCHACHA20-POLY1305", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.XCHACHA20", "$BaseXC20P1305"));
            configurableProvider.mo16803e("AlgorithmParameters.XCHACHA20-POLY1305", str.concat("$AlgParamsXC1305"));
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.XCHACHA20-POLY1305", "XCHACHA20");
        }
    }
}
