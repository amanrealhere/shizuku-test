package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.InterfaceC5232d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p080d1.C3705k;
import p115e8.C4208e;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8783q;
import p410qz.C8805x0;
import p513vy.C10874m;
import t10.C9704b;
import t10.InterfaceC9705c;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public final class IDEA {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[8];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("IDEA");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for IDEA parameter generation.");
        }
    }

    public static class AlgParams extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public byte[] f33582a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return new IvParameterSpec(this.f33582a);
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to IV parameters object.");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return engineGetEncoded("ASN.1");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (!(algorithmParameterSpec instanceof IvParameterSpec)) {
                throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
            }
            this.f33582a = ((IvParameterSpec) algorithmParameterSpec).getIV();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "IDEA Parameters";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                if (!str.equals("RAW")) {
                    return null;
                }
                byte[] bArr = this.f33582a;
                byte[] bArr2 = new byte[bArr.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                return bArr2;
            }
            C8805x0 c8805x0 = new C8805x0(AbstractC1064d.m2647h(engineGetEncoded("RAW")));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8756h c8756h = new C8756h(1);
            c8756h.m17969a(c8805x0);
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
            return byteArrayOutputStream.toByteArray();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            byte[] bArr2 = new byte[bArr.length];
            this.f33582a = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            C9704b c9704b;
            if (str.equals("RAW")) {
                engineInit(bArr);
                return;
            }
            if (!str.equals("ASN.1")) {
                throw new IOException("Unknown parameters format in IV parameters object");
            }
            if (bArr instanceof C9704b) {
                c9704b = (C9704b) bArr;
            } else if (bArr != 0) {
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(bArr);
                C9704b c9704b2 = new C9704b();
                if (abstractC8801wM18046D.size() == 1) {
                    c9704b2.f40032a = (AbstractC8786r) abstractC8801wM18046D.mo18042F(0);
                } else {
                    c9704b2.f40032a = null;
                }
                c9704b = c9704b2;
            } else {
                c9704b = null;
            }
            AbstractC8786r abstractC8786r = c9704b.f40032a;
            engineInit(abstractC8786r != null ? AbstractC1064d.m2647h(abstractC8786r.f36714a) : null);
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C4208e(28)), true, 64);
        }
    }

    public static class CFB8Mac extends BaseMac {
        public CFB8Mac() {
            super(new C3705k(new C4208e(28)));
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C4208e(28));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("IDEA", 128, new C5236f());
        }
    }

    public static class Mac extends BaseMac {
        public Mac() {
            super(new C10874m(new C4208e(28)));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33583a = IDEA.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33583a;
            configurableProvider.mo16803e("AlgorithmParameterGenerator.1.3.6.1.4.1.188.7.1.1.2", AbstractC6317a.m14168l(str, "$AlgParamGen", configurableProvider, "AlgorithmParameterGenerator.IDEA", "$AlgParamGen"));
            configurableProvider.mo16803e("AlgorithmParameters.1.3.6.1.4.1.188.7.1.1.2", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.IDEA", "$AlgParams"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDIDEA", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDIDEA-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("Cipher.IDEA", str.concat("$ECB"));
            C8783q c8783q = InterfaceC9705c.f40049f;
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC"));
            configurableProvider.mo16803e("KeyGenerator.IDEA", AbstractC6317a.m14168l(str, "$PBEWithSHAAndIDEA", configurableProvider, "Cipher.PBEWITHSHAANDIDEA-CBC", "$KeyGen"));
            configurableProvider.mo16802d("KeyGenerator", c8783q, str.concat("$KeyGen"));
            configurableProvider.mo16803e("Mac.IDEAMAC", AbstractC6317a.m14168l(str, "$PBEWithSHAAndIDEAKeyGen", configurableProvider, "SecretKeyFactory.PBEWITHSHAANDIDEA-CBC", "$Mac"));
            configurableProvider.mo16803e("Alg.Alias.Mac.IDEA", "IDEAMAC");
            configurableProvider.mo16803e("Mac.IDEAMAC/CFB8", str.concat("$CFB8Mac"));
            configurableProvider.mo16803e("Alg.Alias.Mac.IDEA/CFB8", "IDEAMAC/CFB8");
        }
    }

    public static class PBEWithSHAAndIDEA extends BaseBlockCipher {
        public PBEWithSHAAndIDEA() {
            super(new C12204c(new C4208e(28)), 2, 1, 128, 8);
        }
    }

    public static class PBEWithSHAAndIDEAKeyGen extends PBESecretKeyFactory {
        public PBEWithSHAAndIDEAKeyGen() {
            super("PBEwithSHAandIDEA-CBC", null, true, 2, 1, 128, 64);
        }
    }
}
