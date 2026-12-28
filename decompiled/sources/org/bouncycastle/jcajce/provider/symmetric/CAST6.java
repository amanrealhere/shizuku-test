package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import h00.InterfaceC5232d;
import o00.C7728g;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p005a4.C0099k;
import p257k3.AbstractC6317a;
import q00.C8474d;
import x00.C11594d;
import y00.C12214m;

/* JADX INFO: loaded from: classes2.dex */
public final class CAST6 {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "CAST6 IV";
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.CAST6$ECB$1 */
        public class C79351 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7728g();
            }
        }

        public ECB() {
            super(new C79351());
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(C12214m.m21755p(new C7728g())));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("CAST6", 256, new C5236f());
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33555a = CAST6.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33555a;
            configurableProvider.mo16803e("KeyGenerator.CAST6", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.CAST6", "$KeyGen"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "CAST6", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.CAST6", "$GMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "CAST6", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7728g()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-CAST6", 256, new C8474d(1));
        }
    }
}
