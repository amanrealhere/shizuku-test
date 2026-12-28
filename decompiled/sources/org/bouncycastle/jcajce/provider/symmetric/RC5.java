package org.bouncycastle.jcajce.provider.symmetric;

import h00.AbstractC5254o;
import h00.C5236f;
import h00.InterfaceC5232d;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p080d1.C3705k;
import p180h0.C5201a;
import p257k3.AbstractC6317a;
import p513vy.C10874m;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public final class RC5 {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[8];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("RC5");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for RC5 parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "RC5 IV";
        }
    }

    public static class CBC32 extends BaseBlockCipher {
        public CBC32() {
            super((InterfaceC5232d) new C12204c(new C5201a()), true, 64);
        }
    }

    public static class CFB8Mac32 extends BaseMac {
        public CFB8Mac32() {
            super(new C3705k(new C5201a()));
        }
    }

    public static class ECB32 extends BaseBlockCipher {
        public ECB32() {
            super(new C5201a());
        }
    }

    public static class ECB64 extends BaseBlockCipher {
        public ECB64() {
            C5201a c5201a = new C5201a(3);
            c5201a.f24284b = 12;
            c5201a.f24286d = null;
            super(c5201a);
        }
    }

    public static class KeyGen32 extends BaseKeyGenerator {
        public KeyGen32() {
            super("RC5", 128, new C5236f());
        }
    }

    public static class KeyGen64 extends BaseKeyGenerator {
        public KeyGen64() {
            super("RC5-64", 256, new C5236f());
        }
    }

    public static class Mac32 extends BaseMac {
        public Mac32() {
            super(new C10874m(new C5201a()));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33606a = RC5.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33606a;
            configurableProvider.mo16803e("Cipher.RC5", str.concat("$ECB32"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.RC5-32", "RC5");
            configurableProvider.mo16803e("KeyGenerator.RC5", AbstractC6317a.m14168l(str, "$ECB64", configurableProvider, "Cipher.RC5-64", "$KeyGen32"));
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.RC5-32", "RC5");
            configurableProvider.mo16803e("AlgorithmParameters.RC5", AbstractC6317a.m14168l(str, "$KeyGen64", configurableProvider, "KeyGenerator.RC5-64", "$AlgParams"));
            configurableProvider.mo16803e("Mac.RC5MAC", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.RC5-64", "$Mac32"));
            configurableProvider.mo16803e("Alg.Alias.Mac.RC5", "RC5MAC");
            configurableProvider.mo16803e("Mac.RC5MAC/CFB8", str.concat("$CFB8Mac32"));
            configurableProvider.mo16803e("Alg.Alias.Mac.RC5/CFB8", "RC5MAC/CFB8");
        }
    }
}
