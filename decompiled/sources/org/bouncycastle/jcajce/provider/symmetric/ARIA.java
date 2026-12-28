package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import c20.C1489a;
import h00.AbstractC5254o;
import h00.C5234e;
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
import l10.C6522a;
import l10.C6523b;
import o00.C7718b;
import o00.C7720c;
import o00.C7722d;
import o00.C7760y;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p005a4.C0099k;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import q00.C8474d;
import u10.InterfaceC9999a;
import x00.C11594d;
import y00.C12204c;
import y00.C12205d;
import y00.C12206e;
import y00.C12214m;
import y00.C12222u;

/* JADX INFO: loaded from: classes2.dex */
public final class ARIA {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("ARIA");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for ARIA parameter generation.");
        }
    }

    public static class AlgParamGenCCM extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            SecureRandom secureRandomM12722b = this.f33642b;
            if (secureRandomM12722b == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            this.f33642b = secureRandomM12722b;
            byte[] bArr = new byte[12];
            secureRandomM12722b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("ARIACCM");
                byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
                C6522a.m14543r(12);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C8756h c8756h = new C8756h(2);
                c8756h.m17969a(new C8805x0(bArrM2647h));
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
                algorithmParametersM16887a.init(byteArrayOutputStream.toByteArray());
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for ARIA parameter generation.");
        }
    }

    public static class AlgParamGenGCM extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            SecureRandom secureRandomM12722b = this.f33642b;
            if (secureRandomM12722b == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            this.f33642b = secureRandomM12722b;
            byte[] bArr = new byte[12];
            secureRandomM12722b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("ARIAGCM");
                byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
                C6523b.m14545r(16);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C8756h c8756h = new C8756h(2);
                c8756h.m17969a(new C8805x0(bArrM2647h));
                c8756h.m17969a(C8768l.m17997K(16));
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
                algorithmParametersM16887a.init(byteArrayOutputStream.toByteArray());
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for ARIA parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "ARIA IV";
        }
    }

    public static class AlgParamsCCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6522a f33548a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33548a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33548a.f28611a), this.f33548a.f28612b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33548a.f28611a), this.f33548a.f28612b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33548a.f28611a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33548a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33548a = C6522a.m14542q(GcmSpecUtil.m16902a(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33548a = new C6522a(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "CCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33548a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33548a = C6522a.m14542q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33548a = C6522a.m14542q(bArr);
        }
    }

    public static class AlgParamsGCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6523b f33549a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33549a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33549a.f28613a), this.f33549a.f28614b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33549a.f28613a), this.f33549a.f28614b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33549a.f28613a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33549a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33549a = C6523b.m14544q(GcmSpecUtil.m16903b(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33549a = new C6523b(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "GCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33549a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33549a = C6523b.m14544q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33549a = C6523b.m14544q(bArr);
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7722d()), true, 128);
        }
    }

    public static class CCM extends BaseBlockCipher {
        public CCM() {
            super(0, C12205d.m21744k(new C7722d()));
        }
    }

    public static class CFB extends BaseBlockCipher {
        public CFB() {
            super(new C5234e(new C12206e(new C7722d(), 128)), true, 128);
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.ARIA$ECB$1 */
        public class C79341 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7722d();
            }
        }

        public ECB() {
            super(new C79341());
        }
    }

    public static class GCM extends BaseBlockCipher {
        public GCM() {
            super(0, C12214m.m21755p(new C7722d()));
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(C12214m.m21755p(new C7722d())));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("ARIA", null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i11) {
            super("ARIA", i11, new C5236f());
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
        public static final String f33550a = ARIA.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33550a;
            configurableProvider.mo16803e("AlgorithmParameters.ARIA", str.concat("$AlgParams"));
            C8783q c8783q = InterfaceC9999a.f40908b;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q, "ARIA");
            C8783q c8783q2 = InterfaceC9999a.f40912f;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q2, "ARIA");
            C8783q c8783q3 = InterfaceC9999a.f40916j;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q3, "ARIA");
            configurableProvider.mo16803e("AlgorithmParameterGenerator.ARIA", str.concat("$AlgParamGen"));
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q, "ARIA");
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q2, "ARIA");
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q3, "ARIA");
            C8783q c8783q4 = InterfaceC9999a.f40910d;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q4, "ARIA");
            C8783q c8783q5 = InterfaceC9999a.f40914h;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q5, "ARIA");
            C8783q c8783q6 = InterfaceC9999a.f40918l;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q6, "ARIA");
            C8783q c8783q7 = InterfaceC9999a.f40909c;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q7, "ARIA");
            C8783q c8783q8 = InterfaceC9999a.f40913g;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q8, "ARIA");
            C8783q c8783q9 = InterfaceC9999a.f40917k;
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameterGenerator", c8783q9, "ARIA");
            configurableProvider.mo16803e("Cipher.ARIA", str.concat("$ECB"));
            C8783q c8783q10 = InterfaceC9999a.f40907a;
            configurableProvider.mo16802d("Cipher", c8783q10, str.concat("$ECB"));
            C8783q c8783q11 = InterfaceC9999a.f40911e;
            configurableProvider.mo16802d("Cipher", c8783q11, str.concat("$ECB"));
            C8783q c8783q12 = InterfaceC9999a.f40915i;
            configurableProvider.mo16802d("Cipher", c8783q12, str.concat("$ECB"));
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC"));
            configurableProvider.mo16802d("Cipher", c8783q2, str.concat("$CBC"));
            configurableProvider.mo16802d("Cipher", c8783q3, str.concat("$CBC"));
            configurableProvider.mo16802d("Cipher", c8783q7, str.concat("$CFB"));
            configurableProvider.mo16802d("Cipher", c8783q8, str.concat("$CFB"));
            configurableProvider.mo16802d("Cipher", c8783q9, str.concat("$CFB"));
            configurableProvider.mo16802d("Cipher", c8783q4, str.concat("$OFB"));
            configurableProvider.mo16802d("Cipher", c8783q5, str.concat("$OFB"));
            configurableProvider.mo16802d("Cipher", c8783q6, str.concat("$OFB"));
            configurableProvider.mo16803e("Cipher.ARIAWRAP", AbstractC6317a.m14168l(str, "$RFC3211Wrap", configurableProvider, "Cipher.ARIARFC3211WRAP", "$Wrap"));
            C8783q c8783q13 = InterfaceC9999a.f40925s;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q13, "ARIAWRAP");
            C8783q c8783q14 = InterfaceC9999a.f40926t;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q14, "ARIAWRAP");
            C8783q c8783q15 = InterfaceC9999a.f40927u;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q15, "ARIAWRAP");
            configurableProvider.mo16803e("Alg.Alias.Cipher.ARIAKW", "ARIAWRAP");
            configurableProvider.mo16803e("Cipher.ARIAWRAPPAD", str.concat("$WrapPad"));
            C8783q c8783q16 = InterfaceC9999a.f40928v;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q16, "ARIAWRAPPAD");
            C8783q c8783q17 = InterfaceC9999a.f40929w;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q17, "ARIAWRAPPAD");
            C8783q c8783q18 = InterfaceC9999a.f40930x;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q18, "ARIAWRAPPAD");
            configurableProvider.mo16803e("Alg.Alias.Cipher.ARIAKWP", "ARIAWRAPPAD");
            configurableProvider.mo16802d("KeyGenerator", c8783q13, AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.ARIA", "$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q14, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q15, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q16, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q17, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q18, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q10, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q11, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q12, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q2, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q3, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q7, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q8, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q9, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q4, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q5, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q6, str.concat("$KeyGen256"));
            C8783q c8783q19 = InterfaceC9999a.f40922p;
            configurableProvider.mo16802d("KeyGenerator", c8783q19, str.concat("$KeyGen128"));
            C8783q c8783q20 = InterfaceC9999a.f40923q;
            configurableProvider.mo16802d("KeyGenerator", c8783q20, str.concat("$KeyGen192"));
            C8783q c8783q21 = InterfaceC9999a.f40924r;
            configurableProvider.mo16802d("KeyGenerator", c8783q21, str.concat("$KeyGen256"));
            C8783q c8783q22 = InterfaceC9999a.f40919m;
            configurableProvider.mo16802d("KeyGenerator", c8783q22, str.concat("$KeyGen128"));
            C8783q c8783q23 = InterfaceC9999a.f40920n;
            configurableProvider.mo16802d("KeyGenerator", c8783q23, str.concat("$KeyGen192"));
            C8783q c8783q24 = InterfaceC9999a.f40921o;
            configurableProvider.mo16802d("KeyGenerator", c8783q24, str.concat("$KeyGen256"));
            configurableProvider.mo16803e("SecretKeyFactory.ARIA", str.concat("$KeyFactory"));
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q, "ARIA");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q2, "ARIA");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q3, "ARIA");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$AlgParamGenCCM", configurableProvider, "AlgorithmParameterGenerator.ARIACCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q19, configurableProvider, "ARIACCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q20, configurableProvider, "ARIACCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q21, configurableProvider, "ARIACCM");
            configurableProvider.mo16803e("Cipher.ARIACCM", str.concat("$CCM"));
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q19, "ARIACCM");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q20, "ARIACCM");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q21, "ARIACCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$AlgParamsCCM", configurableProvider, "AlgorithmParameters.ARIACCM", "Alg.Alias.AlgorithmParameters."), c8783q19, configurableProvider, "ARIACCM", "Alg.Alias.AlgorithmParameters."), c8783q20, configurableProvider, "ARIACCM", "Alg.Alias.AlgorithmParameters."), c8783q21, configurableProvider, "ARIACCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$AlgParamGenGCM", configurableProvider, "AlgorithmParameterGenerator.ARIAGCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q22, configurableProvider, "ARIAGCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q23, configurableProvider, "ARIAGCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q24, configurableProvider, "ARIAGCM");
            configurableProvider.mo16803e("Cipher.ARIAGCM", str.concat("$GCM"));
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q22, "ARIAGCM");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q23, "ARIAGCM");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q24, "ARIAGCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$AlgParamsGCM", configurableProvider, "AlgorithmParameters.ARIAGCM", "Alg.Alias.AlgorithmParameters."), c8783q22, configurableProvider, "ARIAGCM", "Alg.Alias.AlgorithmParameters."), c8783q23, configurableProvider, "ARIAGCM", "Alg.Alias.AlgorithmParameters."), c8783q24, configurableProvider, "ARIAGCM");
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "ARIA", str.concat("$GMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "ARIA", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            super(new C5234e(new C12222u(new C7722d(), 128)), true, 128);
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7722d()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-ARIA", 256, new C8474d(1));
        }
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
        public RFC3211Wrap() {
            super(new C7760y(new C7722d(), 1), 16);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new C7718b(new C7722d()), 0);
        }
    }

    public static class WrapPad extends BaseWrapCipher {
        public WrapPad() {
            super(new C7720c(new C7722d(), 0), 0);
        }
    }
}
