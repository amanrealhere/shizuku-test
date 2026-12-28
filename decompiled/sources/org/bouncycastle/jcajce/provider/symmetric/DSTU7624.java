package org.bouncycastle.jcajce.provider.symmetric;

import b00.InterfaceC0970e;
import h00.AbstractC5254o;
import h00.C5234e;
import h00.C5236f;
import h00.InterfaceC5232d;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import o00.C7724e;
import o00.C7742n;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p005a4.C0099k;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import y00.C12204c;
import y00.C12206e;
import y00.C12218q;
import y00.C12219r;
import y00.C12220s;
import y00.C12222u;

/* JADX INFO: loaded from: classes2.dex */
public class DSTU7624 {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {

        /* JADX INFO: renamed from: c */
        public final int f33566c;

        public AlgParamGen(int i11) {
            this.f33566c = i11 / 8;
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[this.f33566c];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("DSTU7624");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSTU7624 parameter generation.");
        }
    }

    public static class AlgParamGen128 extends AlgParamGen {
        public AlgParamGen128() {
            super(128);
        }
    }

    public static class AlgParamGen256 extends AlgParamGen {
        public AlgParamGen256() {
            super(256);
        }
    }

    public static class AlgParamGen512 extends AlgParamGen {
        public AlgParamGen512() {
            super(512);
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "DSTU7624 IV";
        }
    }

    public static class CBC128 extends BaseBlockCipher {
        public CBC128() {
            super((InterfaceC5232d) new C12204c(new C7742n(128)), true, 128);
        }
    }

    public static class CBC256 extends BaseBlockCipher {
        public CBC256() {
            super((InterfaceC5232d) new C12204c(new C7742n(256)), true, 256);
        }
    }

    public static class CBC512 extends BaseBlockCipher {
        public CBC512() {
            super((InterfaceC5232d) new C12204c(new C7742n(512)), true, 512);
        }
    }

    public static class CCM128 extends BaseBlockCipher {
        public CCM128() {
            super(0, new C12218q(new C7742n(128)));
        }
    }

    public static class CCM256 extends BaseBlockCipher {
        public CCM256() {
            super(0, new C12218q(new C7742n(256)));
        }
    }

    public static class CCM512 extends BaseBlockCipher {
        public CCM512() {
            super(0, new C12218q(new C7742n(512)));
        }
    }

    public static class CFB128 extends BaseBlockCipher {
        public CFB128() {
            super(new C5234e(new C12206e(new C7742n(128), 128)), true, 128);
        }
    }

    public static class CFB256 extends BaseBlockCipher {
        public CFB256() {
            super(new C5234e(new C12206e(new C7742n(256), 256)), true, 256);
        }
    }

    public static class CFB512 extends BaseBlockCipher {
        public CFB512() {
            super(new C5234e(new C12206e(new C7742n(512), 512)), true, 512);
        }
    }

    public static class CTR128 extends BaseBlockCipher {
        public CTR128() {
            super(new C5234e(new C12219r(new C7742n(128))), true, 128);
        }
    }

    public static class CTR256 extends BaseBlockCipher {
        public CTR256() {
            super(new C5234e(new C12219r(new C7742n(256))), true, 256);
        }
    }

    public static class CTR512 extends BaseBlockCipher {
        public CTR512() {
            super(new C5234e(new C12219r(new C7742n(512))), true, 512);
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.DSTU7624$ECB$1 */
        public class C79371 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7742n(128);
            }
        }

        public ECB() {
            super(new C79371());
        }
    }

    public static class ECB128 extends BaseBlockCipher {
        public ECB128() {
            super(new C7742n(128));
        }
    }

    public static class ECB256 extends BaseBlockCipher {
        public ECB256() {
            super(new C7742n(256));
        }
    }

    public static class ECB512 extends BaseBlockCipher {
        public ECB512() {
            super(new C7742n(512));
        }
    }

    public static class ECB_128 extends BaseBlockCipher {
        public ECB_128() {
            super(new C7742n(128));
        }
    }

    public static class ECB_256 extends BaseBlockCipher {
        public ECB_256() {
            super(new C7742n(256));
        }
    }

    public static class ECB_512 extends BaseBlockCipher {
        public ECB_512() {
            super(new C7742n(512));
        }
    }

    public static class GCM128 extends BaseBlockCipher {
        public GCM128() {
            super(0, new C12220s(new C7742n(128)));
        }
    }

    public static class GCM256 extends BaseBlockCipher {
        public GCM256() {
            super(0, new C12220s(new C7742n(256)));
        }
    }

    public static class GCM512 extends BaseBlockCipher {
        public GCM512() {
            super(0, new C12220s(new C7742n(512)));
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(128, 11, new C12220s(new C7742n(128))));
        }
    }

    public static class GMAC128 extends BaseMac {
        public GMAC128() {
            super(new C0099k(128, 11, new C12220s(new C7742n(128))));
        }
    }

    public static class GMAC256 extends BaseMac {
        public GMAC256() {
            super(new C0099k(256, 11, new C12220s(new C7742n(256))));
        }
    }

    public static class GMAC512 extends BaseMac {
        public GMAC512() {
            super(new C0099k(512, 11, new C12220s(new C7742n(512))));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i11) {
            super("DSTU7624", i11, new C5236f());
        }
    }

    public static class KeyGen128 extends KeyGen {
        public KeyGen128() {
            super(128);
        }
    }

    public static class KeyGen256 extends KeyGen {
        public KeyGen256() {
            super(256);
        }
    }

    public static class KeyGen512 extends KeyGen {
        public KeyGen512() {
            super(512);
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33567a = DSTU7624.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33567a;
            configurableProvider.mo16803e("AlgorithmParameters.DSTU7624", str.concat("$AlgParams"));
            C8783q c8783q = InterfaceC0970e.f4083r;
            configurableProvider.mo16802d("AlgorithmParameters", c8783q, str.concat("$AlgParams"));
            C8783q c8783q2 = InterfaceC0970e.f4084s;
            configurableProvider.mo16802d("AlgorithmParameters", c8783q2, str.concat("$AlgParams"));
            C8783q c8783q3 = InterfaceC0970e.f4085t;
            configurableProvider.mo16802d("AlgorithmParameters", c8783q3, str.concat("$AlgParams"));
            configurableProvider.mo16802d("AlgorithmParameterGenerator", c8783q, AbstractC6317a.m14168l(str, "$AlgParamGen128", configurableProvider, "AlgorithmParameterGenerator.DSTU7624", "$AlgParamGen128"));
            configurableProvider.mo16802d("AlgorithmParameterGenerator", c8783q2, str.concat("$AlgParamGen256"));
            configurableProvider.mo16802d("AlgorithmParameterGenerator", c8783q3, str.concat("$AlgParamGen512"));
            configurableProvider.mo16803e("Cipher.DSTU7624-128", AbstractC6317a.m14168l(str, "$ECB_128", configurableProvider, "Cipher.DSTU7624", "$ECB_128"));
            configurableProvider.mo16803e("Cipher.DSTU7624-512", AbstractC6317a.m14168l(str, "$ECB_256", configurableProvider, "Cipher.DSTU7624-256", "$ECB_512"));
            C8783q c8783q4 = InterfaceC0970e.f4074i;
            configurableProvider.mo16802d("Cipher", c8783q4, str.concat("$ECB128"));
            C8783q c8783q5 = InterfaceC0970e.f4075j;
            configurableProvider.mo16802d("Cipher", c8783q5, str.concat("$ECB256"));
            C8783q c8783q6 = InterfaceC0970e.f4076k;
            configurableProvider.mo16802d("Cipher", c8783q6, str.concat("$ECB512"));
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC128"));
            configurableProvider.mo16802d("Cipher", c8783q2, str.concat("$CBC256"));
            configurableProvider.mo16802d("Cipher", c8783q3, str.concat("$CBC512"));
            C8783q c8783q7 = InterfaceC0970e.f4086u;
            configurableProvider.mo16802d("Cipher", c8783q7, str.concat("$OFB128"));
            C8783q c8783q8 = InterfaceC0970e.f4087v;
            configurableProvider.mo16802d("Cipher", c8783q8, str.concat("$OFB256"));
            C8783q c8783q9 = InterfaceC0970e.f4088w;
            configurableProvider.mo16802d("Cipher", c8783q9, str.concat("$OFB512"));
            C8783q c8783q10 = InterfaceC0970e.f4080o;
            configurableProvider.mo16802d("Cipher", c8783q10, str.concat("$CFB128"));
            C8783q c8783q11 = InterfaceC0970e.f4081p;
            configurableProvider.mo16802d("Cipher", c8783q11, str.concat("$CFB256"));
            C8783q c8783q12 = InterfaceC0970e.f4082q;
            configurableProvider.mo16802d("Cipher", c8783q12, str.concat("$CFB512"));
            C8783q c8783q13 = InterfaceC0970e.f4077l;
            configurableProvider.mo16802d("Cipher", c8783q13, str.concat("$CTR128"));
            C8783q c8783q14 = InterfaceC0970e.f4078m;
            configurableProvider.mo16802d("Cipher", c8783q14, str.concat("$CTR256"));
            C8783q c8783q15 = InterfaceC0970e.f4079n;
            configurableProvider.mo16802d("Cipher", c8783q15, str.concat("$CTR512"));
            C8783q c8783q16 = InterfaceC0970e.f4060A;
            configurableProvider.mo16802d("Cipher", c8783q16, str.concat("$CCM128"));
            C8783q c8783q17 = InterfaceC0970e.f4061B;
            configurableProvider.mo16802d("Cipher", c8783q17, str.concat("$CCM256"));
            C8783q c8783q18 = InterfaceC0970e.f4062C;
            configurableProvider.mo16802d("Cipher", c8783q18, str.concat("$CCM512"));
            configurableProvider.mo16803e("Cipher.DSTU7624KW", str.concat("$Wrap"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.DSTU7624WRAP", "DSTU7624KW");
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$Wrap128", configurableProvider, "Cipher.DSTU7624-128KW", "Alg.Alias.Cipher.");
            C8783q c8783q19 = InterfaceC0970e.f4063D;
            sbM14172p.append(c8783q19.m18019E());
            configurableProvider.mo16803e(sbM14172p.toString(), "DSTU7624-128KW");
            configurableProvider.mo16803e("Alg.Alias.Cipher.DSTU7624-128WRAP", "DSTU7624-128KW");
            StringBuilder sbM14172p2 = AbstractC6317a.m14172p(str, "$Wrap256", configurableProvider, "Cipher.DSTU7624-256KW", "Alg.Alias.Cipher.");
            C8783q c8783q20 = InterfaceC0970e.f4064E;
            sbM14172p2.append(c8783q20.m18019E());
            configurableProvider.mo16803e(sbM14172p2.toString(), "DSTU7624-256KW");
            configurableProvider.mo16803e("Alg.Alias.Cipher.DSTU7624-256WRAP", "DSTU7624-256KW");
            StringBuilder sbM14172p3 = AbstractC6317a.m14172p(str, "$Wrap512", configurableProvider, "Cipher.DSTU7624-512KW", "Alg.Alias.Cipher.");
            C8783q c8783q21 = InterfaceC0970e.f4065F;
            sbM14172p3.append(c8783q21.m18019E());
            configurableProvider.mo16803e(sbM14172p3.toString(), "DSTU7624-512KW");
            configurableProvider.mo16803e("Alg.Alias.Cipher.DSTU7624-512WRAP", "DSTU7624-512KW");
            StringBuilder sbM14174r = AbstractC6317a.m14174r(configurableProvider, "Mac.DSTU7624-128GMAC", AbstractC6317a.m14168l(str, "$GMAC", configurableProvider, "Mac.DSTU7624GMAC", "$GMAC128"), "Alg.Alias.Mac.");
            C8783q c8783q22 = InterfaceC0970e.f4089x;
            sbM14174r.append(c8783q22.m18019E());
            configurableProvider.mo16803e(sbM14174r.toString(), "DSTU7624-128GMAC");
            StringBuilder sbM14172p4 = AbstractC6317a.m14172p(str, "$GMAC256", configurableProvider, "Mac.DSTU7624-256GMAC", "Alg.Alias.Mac.");
            C8783q c8783q23 = InterfaceC0970e.f4090y;
            sbM14172p4.append(c8783q23.m18019E());
            configurableProvider.mo16803e(sbM14172p4.toString(), "DSTU7624-256GMAC");
            StringBuilder sbM14172p5 = AbstractC6317a.m14172p(str, "$GMAC512", configurableProvider, "Mac.DSTU7624-512GMAC", "Alg.Alias.Mac.");
            C8783q c8783q24 = InterfaceC0970e.f4091z;
            sbM14172p5.append(c8783q24.m18019E());
            configurableProvider.mo16803e(sbM14172p5.toString(), "DSTU7624-512GMAC");
            configurableProvider.mo16802d("KeyGenerator", c8783q19, AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.DSTU7624", "$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q20, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q21, str.concat("$KeyGen512"));
            configurableProvider.mo16802d("KeyGenerator", c8783q4, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q5, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q6, str.concat("$KeyGen512"));
            configurableProvider.mo16802d("KeyGenerator", c8783q, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q2, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q3, str.concat("$KeyGen512"));
            configurableProvider.mo16802d("KeyGenerator", c8783q7, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q8, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q9, str.concat("$KeyGen512"));
            configurableProvider.mo16802d("KeyGenerator", c8783q10, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q11, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q12, str.concat("$KeyGen512"));
            configurableProvider.mo16802d("KeyGenerator", c8783q13, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q14, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q15, str.concat("$KeyGen512"));
            configurableProvider.mo16802d("KeyGenerator", c8783q16, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q17, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q18, str.concat("$KeyGen512"));
            configurableProvider.mo16802d("KeyGenerator", c8783q22, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q23, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q24, str.concat("$KeyGen512"));
        }
    }

    public static class OFB128 extends BaseBlockCipher {
        public OFB128() {
            super(new C5234e(new C12222u(new C7742n(128), 128)), true, 128);
        }
    }

    public static class OFB256 extends BaseBlockCipher {
        public OFB256() {
            super(new C5234e(new C12222u(new C7742n(256), 256)), true, 256);
        }
    }

    public static class OFB512 extends BaseBlockCipher {
        public OFB512() {
            super(new C5234e(new C12222u(new C7742n(512), 512)), true, 512);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new C7724e(128), 0);
        }
    }

    public static class Wrap128 extends BaseWrapCipher {
        public Wrap128() {
            super(new C7724e(128), 0);
        }
    }

    public static class Wrap256 extends BaseWrapCipher {
        public Wrap256() {
            super(new C7724e(256), 0);
        }
    }

    public static class Wrap512 extends BaseWrapCipher {
        public Wrap512() {
            super(new C7724e(512), 0);
        }
    }
}
