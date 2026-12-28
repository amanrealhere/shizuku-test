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
import o00.C7726f;
import o00.C7760y;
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
import v10.InterfaceC10639a;
import x00.C11594d;
import y00.C12204c;
import y00.C12214m;

/* JADX INFO: loaded from: classes2.dex */
public final class Camellia {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("Camellia");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for Camellia parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Camellia IV";
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7726f(1)), true, 128);
        }
    }

    public static class CBC128 extends BaseBlockCipher {
        public CBC128() {
            super(128, new C12204c(new C7726f(1)));
        }
    }

    public static class CBC192 extends BaseBlockCipher {
        public CBC192() {
            super(192, new C12204c(new C7726f(1)));
        }
    }

    public static class CBC256 extends BaseBlockCipher {
        public CBC256() {
            super(256, new C12204c(new C7726f(1)));
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Camellia$ECB$1 */
        public class C79361 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7726f(1);
            }
        }

        public ECB() {
            super(new C79361());
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(C12214m.m21755p(new C7726f(1))));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("Camellia", null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i11) {
            super("Camellia", i11, new C5236f());
        }
    }

    public static class KeyGen128 extends KeyGen {
        public KeyGen128() {
            super(128);
        }
    }

    public static class KeyGen192 extends KeyGen {
        public KeyGen192() {
            super(192);
        }
    }

    public static class KeyGen256 extends KeyGen {
        public KeyGen256() {
            super(256);
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33556a = Camellia.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33556a;
            configurableProvider.mo16803e("AlgorithmParameters.CAMELLIA", str.concat("$AlgParams"));
            C8783q c8783q = InterfaceC10639a.f42508a;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q, "CAMELLIA");
            C8783q c8783q2 = InterfaceC10639a.f42509b;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q2, "CAMELLIA");
            C8783q c8783q3 = InterfaceC10639a.f42510c;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q3, "CAMELLIA");
            configurableProvider.mo16803e("AlgorithmParameterGenerator.CAMELLIA", str.concat("$AlgParamGen"));
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q, "CAMELLIA");
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q2, "CAMELLIA");
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q3, "CAMELLIA");
            configurableProvider.mo16802d("Cipher", c8783q, AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.CAMELLIA", "$CBC128"));
            configurableProvider.mo16802d("Cipher", c8783q2, str.concat("$CBC192"));
            configurableProvider.mo16802d("Cipher", c8783q3, str.concat("$CBC256"));
            configurableProvider.mo16803e("Cipher.CAMELLIAWRAP", AbstractC6317a.m14168l(str, "$RFC3211Wrap", configurableProvider, "Cipher.CAMELLIARFC3211WRAP", "$Wrap"));
            C8783q c8783q4 = InterfaceC10639a.f42511d;
            configurableProvider.mo16802d("Cipher", c8783q4, str.concat("$Wrap128"));
            C8783q c8783q5 = InterfaceC10639a.f42512e;
            configurableProvider.mo16802d("Cipher", c8783q5, str.concat("$Wrap192"));
            C8783q c8783q6 = InterfaceC10639a.f42513f;
            configurableProvider.mo16802d("Cipher", c8783q6, str.concat("$Wrap256"));
            configurableProvider.mo16803e("SecretKeyFactory.CAMELLIA", str.concat("$KeyFactory"));
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q, "CAMELLIA");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q2, "CAMELLIA");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q3, "CAMELLIA");
            configurableProvider.mo16802d("KeyGenerator", c8783q4, AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.CAMELLIA", "$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q5, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q6, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q2, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q3, str.concat("$KeyGen256"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "CAMELLIA", str.concat("$GMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "CAMELLIA", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7726f(1)));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-Camellia", 256, new C8474d(1));
        }
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
        public RFC3211Wrap() {
            super(new C7760y(new C7726f(1), 1), 16);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new C7718b(2), 0);
        }
    }

    public static class Wrap128 extends BaseWrapCipher {
        public Wrap128() {
            super(new C7718b(2));
        }
    }

    public static class Wrap192 extends BaseWrapCipher {
        public Wrap192() {
            super(new C7718b(2));
        }
    }

    public static class Wrap256 extends BaseWrapCipher {
        public Wrap256() {
            super(new C7718b(2));
        }
    }
}
