package org.bouncycastle.jcajce.provider.symmetric;

import h00.AbstractC5254o;
import h00.C5236f;
import h00.InterfaceC5232d;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import o00.C7718b;
import o00.C7756u;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p005a4.C0099k;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import q00.C8474d;
import s10.InterfaceC9389a;
import v30.C10679t;
import x00.C11594d;
import y00.C12204c;
import y00.C12214m;

/* JADX INFO: loaded from: classes2.dex */
public final class SEED {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("SEED");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for SEED parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "SEED IV";
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(128, new C12204c(new C7756u(1, false)));
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new C10679t(new C7756u(1, false)));
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.SEED$ECB$1 */
        public class C79451 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7756u(1, false);
            }
        }

        public ECB() {
            super(128, new C79451());
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(C12214m.m21755p(new C7756u(1, false))));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("SEED", null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("SEED", 128, new C5236f());
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33610a = SEED.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33610a;
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$AlgParams", configurableProvider, "AlgorithmParameters.SEED", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q = InterfaceC9389a.f38695a;
            AbstractC6317a.m14179w(sbM14172p, c8783q, configurableProvider, "SEED");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamGen", configurableProvider, "AlgorithmParameterGenerator.SEED", "Alg.Alias.AlgorithmParameterGenerator."), c8783q, configurableProvider, "SEED");
            configurableProvider.mo16802d("Cipher", c8783q, AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.SEED", "$CBC"));
            configurableProvider.mo16803e("Cipher.SEEDWRAP", str.concat("$Wrap"));
            C8783q c8783q2 = InterfaceC9389a.f38697c;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q2, "SEEDWRAP");
            configurableProvider.mo16803e("Alg.Alias.Cipher.SEEDKW", "SEEDWRAP");
            configurableProvider.mo16802d("KeyGenerator", c8783q, AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.SEED", "$KeyGen"));
            configurableProvider.mo16802d("KeyGenerator", c8783q2, str.concat("$KeyGen"));
            configurableProvider.mo16803e("SecretKeyFactory.SEED", str.concat("$KeyFactory"));
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q, "SEED");
            SymmetricAlgorithmProvider.m16882b(configurableProvider, "SEED", str.concat("$CMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "SEED", str.concat("$GMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "SEED", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7756u(1, false)));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-SEED", 256, new C8474d(1));
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new C7718b(new C7756u(1, false)));
        }
    }
}
