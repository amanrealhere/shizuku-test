package org.bouncycastle.jcajce.provider.symmetric;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import h00.C5236f;
import h00.InterfaceC5232d;
import o00.C7717a0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public final class Rijndael {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Rijndael IV";
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Rijndael$ECB$1 */
        public class C79441 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                C7717a0 c7717a0 = new C7717a0();
                c7717a0.f32242a = 32;
                c7717a0.f32243b = SeslTokenColorPrimitives.basic_token_gray_white;
                c7717a0.f32240Q = C7717a0.f32235j2[0];
                c7717a0.f32241X = C7717a0.f32236k2[0];
                c7717a0.f32245d = 128;
                return c7717a0;
            }
        }

        public ECB() {
            super(new C79441());
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Rijndael", 192, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33608a = Rijndael.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33608a;
            configurableProvider.mo16803e("KeyGenerator.RIJNDAEL", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.RIJNDAEL", "$KeyGen"));
            configurableProvider.mo16803e("AlgorithmParameters.RIJNDAEL", str.concat("$AlgParams"));
        }
    }
}
