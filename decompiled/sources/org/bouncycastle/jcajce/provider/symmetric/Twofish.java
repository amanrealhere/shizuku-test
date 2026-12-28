package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import h00.InterfaceC5232d;
import o00.C7739l0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p005a4.C0099k;
import p257k3.AbstractC6317a;
import q00.C8474d;
import x00.C11594d;
import y00.C12204c;
import y00.C12214m;

/* JADX INFO: loaded from: classes2.dex */
public final class Twofish {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Twofish IV";
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Twofish$ECB$1 */
        public class C79531 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7739l0();
            }
        }

        public ECB() {
            super(new C79531());
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(C12214m.m21755p(new C7739l0())));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Twofish", 256, new C5236f());
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33623a = Twofish.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33623a;
            configurableProvider.mo16803e("KeyGenerator.Twofish", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.Twofish", "$KeyGen"));
            configurableProvider.mo16803e("AlgorithmParameters.Twofish", str.concat("$AlgParams"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHAANDTWOFISH-CBC", AbstractC6317a.m14168l(str, "$PBEWithSHA", configurableProvider, "Cipher.PBEWITHSHAANDTWOFISH-CBC", "$PBEWithSHAKeyFactory"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "Twofish", str.concat("$GMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "Twofish", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
        }
    }

    public static class PBEWithSHA extends BaseBlockCipher {
        public PBEWithSHA() {
            super(new C12204c(new C7739l0()), 2, 1, 256, 16);
        }
    }

    public static class PBEWithSHAKeyFactory extends PBESecretKeyFactory {
        public PBEWithSHAKeyFactory() {
            super("PBEwithSHAandTwofish-CBC", null, true, 2, 1, 256, 128);
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7739l0()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-Twofish", 256, new C8474d(1));
        }
    }
}
