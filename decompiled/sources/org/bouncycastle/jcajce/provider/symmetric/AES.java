package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import c20.C1489a;
import h00.AbstractC5254o;
import h00.C5234e;
import h00.C5236f;
import h00.C5259r;
import h00.C5265x;
import h00.InterfaceC5227a0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import javax.crypto.spec.IvParameterSpec;
import l10.C6522a;
import l10.C6523b;
import o00.C7716a;
import o00.C7718b;
import o00.C7720c;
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
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p005a4.C0099k;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p536wz.InterfaceC11575d;
import q00.C8474d;
import sz.InterfaceC9589a;
import v30.C10679t;
import x00.C11594d;
import y00.C12204c;
import y00.C12205d;
import y00.C12206e;
import y00.C12214m;
import y00.C12222u;

/* JADX INFO: loaded from: classes2.dex */
public final class AES {

    /* JADX INFO: renamed from: a */
    public static final HashMap f33540a;

    public static class AESCCMMAC extends BaseMac {
        public AESCCMMAC() {
            super(new CCMMac());
        }
    }

    public static class AESCCMMAC128 extends BaseMac {
        public AESCCMMAC128() {
            super(new CCMMac(), 0);
        }
    }

    public static class AESCCMMAC192 extends BaseMac {
        public AESCCMMAC192() {
            super(new CCMMac(), 0);
        }
    }

    public static class AESCCMMAC256 extends BaseMac {
        public AESCCMMAC256() {
            super(new CCMMac(), 0);
        }
    }

    public static class AESCMAC extends BaseMac {
        public AESCMAC() {
            super(new C10679t(C7716a.m16260e()));
        }
    }

    public static class AESGMAC extends BaseMac {
        public AESGMAC() {
            super(new C0099k(C12214m.m21755p(C7716a.m16260e())));
        }
    }

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("AES");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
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
                AlgorithmParameters algorithmParametersM16887a = m16887a("CCM");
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
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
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
                AlgorithmParameters algorithmParametersM16887a = m16887a("GCM");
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
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "AES IV";
        }
    }

    public static class AlgParamsCCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6522a f33541a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33541a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33541a.f28611a), this.f33541a.f28612b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33541a.f28611a), this.f33541a.f28612b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33541a.f28611a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33541a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33541a = C6522a.m14542q(GcmSpecUtil.m16902a(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33541a = new C6522a(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "CCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33541a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33541a = C6522a.m14542q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33541a = C6522a.m14542q(bArr);
        }
    }

    public static class AlgParamsGCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6523b f33542a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33542a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33542a.f28613a), this.f33542a.f28614b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33542a.f28613a), this.f33542a.f28614b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33542a.f28613a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33542a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33542a = C6523b.m14544q(GcmSpecUtil.m16903b(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33542a = new C6523b(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "GCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33542a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33542a = C6523b.m14544q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33542a = C6523b.m14544q(bArr);
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(C7716a.m16260e()), true, 128);
        }
    }

    public static class CBC128 extends BaseBlockCipher {
        public CBC128() {
            super(128, new C12204c(C7716a.m16260e()));
        }
    }

    public static class CBC192 extends BaseBlockCipher {
        public CBC192() {
            super(192, new C12204c(C7716a.m16260e()));
        }
    }

    public static class CBC256 extends BaseBlockCipher {
        public CBC256() {
            super(192, new C12204c(C7716a.m16260e()));
        }
    }

    public static class CCM extends BaseBlockCipher {
        public CCM() {
            super(0, C12205d.m21744k(C7716a.m16260e()));
        }
    }

    public static class CCM128 extends BaseBlockCipher {
        public CCM128() {
            super(128, C12205d.m21744k(C7716a.m16260e()));
        }
    }

    public static class CCM192 extends BaseBlockCipher {
        public CCM192() {
            super(192, C12205d.m21744k(C7716a.m16260e()));
        }
    }

    public static class CCM256 extends BaseBlockCipher {
        public CCM256() {
            super(256, C12205d.m21744k(C7716a.m16260e()));
        }
    }

    public static class CCMMac implements InterfaceC5227a0 {

        /* JADX INFO: renamed from: a */
        public final C12205d f33543a = C12205d.m21744k(C7716a.m16260e());

        /* JADX INFO: renamed from: b */
        public int f33544b = 8;

        @Override // h00.InterfaceC5227a0
        /* JADX INFO: renamed from: a */
        public final void mo307a(InterfaceC5238g interfaceC5238g) {
            C12205d c12205d = this.f33543a;
            c12205d.mo21736a(true, interfaceC5238g);
            this.f33544b = c12205d.mo21743i().length;
        }

        @Override // h00.InterfaceC5227a0
        /* JADX INFO: renamed from: b */
        public final String mo308b() {
            return this.f33543a.mo21737b() + "Mac";
        }

        @Override // h00.InterfaceC5227a0
        /* JADX INFO: renamed from: c */
        public final int mo309c(int i11, byte[] bArr) {
            try {
                return this.f33543a.mo21738c(0, bArr);
            } catch (C5265x e2) {
                throw new IllegalStateException("exception on doFinal(): " + e2.toString());
            }
        }

        @Override // h00.InterfaceC5227a0
        /* JADX INFO: renamed from: d */
        public final void mo310d(byte b9) throws IOException {
            this.f33543a.f46202j.write(b9);
        }

        @Override // h00.InterfaceC5227a0
        /* JADX INFO: renamed from: e */
        public final void mo311e(int i11, int i12, byte[] bArr) throws IOException {
            this.f33543a.mo21742h(i11, i12, bArr);
        }

        @Override // h00.InterfaceC5227a0
        /* JADX INFO: renamed from: k */
        public final int mo314k() {
            return this.f33544b;
        }

        @Override // h00.InterfaceC5227a0
        public final void reset() {
            C12205d c12205d = this.f33543a;
            c12205d.f46193a.reset();
            c12205d.f46202j.reset();
            c12205d.f46203k.reset();
        }
    }

    public static class CFB extends BaseBlockCipher {
        public CFB() {
            super((C5234e) new C5259r(new C12206e(C7716a.m16260e(), 128)), true, 128);
        }
    }

    public static class CFB128 extends BaseBlockCipher {
        public CFB128() {
            super(128, new C5259r(new C12206e(C7716a.m16260e(), 128)));
        }
    }

    public static class CFB192 extends BaseBlockCipher {
        public CFB192() {
            super(192, new C5259r(new C12206e(C7716a.m16260e(), 128)));
        }
    }

    public static class CFB256 extends BaseBlockCipher {
        public CFB256() {
            super(256, new C5259r(new C12206e(C7716a.m16260e(), 128)));
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.AES$ECB$1 */
        public class C79301 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return C7716a.m16260e();
            }
        }

        public ECB() {
            super(new C79301());
        }
    }

    public static class ECB128 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.AES$ECB128$1 */
        public class C79311 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return C7716a.m16260e();
            }
        }

        public ECB128() {
            super(128, new C79311());
        }
    }

    public static class ECB192 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.AES$ECB192$1 */
        public class C79321 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return C7716a.m16260e();
            }
        }

        public ECB192() {
            super(192, new C79321());
        }
    }

    public static class ECB256 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.AES$ECB256$1 */
        public class C79331 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return C7716a.m16260e();
            }
        }

        public ECB256() {
            super(256, new C79331());
        }
    }

    public static class GCM extends BaseBlockCipher {
        public GCM() {
            super(0, C12214m.m21755p(C7716a.m16260e()));
        }
    }

    public static class GCM128 extends BaseBlockCipher {
        public GCM128() {
            super(128, C12214m.m21755p(C7716a.m16260e()));
        }
    }

    public static class GCM192 extends BaseBlockCipher {
        public GCM192() {
            super(192, C12214m.m21755p(C7716a.m16260e()));
        }
    }

    public static class GCM256 extends BaseBlockCipher {
        public GCM256() {
            super(256, C12214m.m21755p(C7716a.m16260e()));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("AES", null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(192);
        }

        public KeyGen(int i11) {
            super("AES", i11, new C5236f());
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
        public static final String f33545a = AES.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33545a;
            configurableProvider.mo16803e("AlgorithmParameters.AES", str.concat("$AlgParams"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.2", "AES");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.22", "AES");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.42", "AES");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C8783q c8783q = InterfaceC11575d.f44797x;
            StringBuilder sbM14173q = AbstractC6317a.m14173q(sb2, c8783q, configurableProvider, "AES", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q2 = InterfaceC11575d.f44717G;
            StringBuilder sbM14173q2 = AbstractC6317a.m14173q(sbM14173q, c8783q2, configurableProvider, "AES", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q3 = InterfaceC11575d.f44735P;
            AbstractC6317a.m14179w(sbM14173q2, c8783q3, configurableProvider, "AES");
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$AlgParamsGCM", configurableProvider, "AlgorithmParameters.GCM", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q4 = InterfaceC11575d.f44707B;
            StringBuilder sbM14173q3 = AbstractC6317a.m14173q(sbM14172p, c8783q4, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q5 = InterfaceC11575d.f44725K;
            StringBuilder sbM14173q4 = AbstractC6317a.m14173q(sbM14173q3, c8783q5, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q6 = InterfaceC11575d.f44743T;
            AbstractC6317a.m14179w(sbM14173q4, c8783q6, configurableProvider, "GCM");
            StringBuilder sbM14172p2 = AbstractC6317a.m14172p(str, "$AlgParamsCCM", configurableProvider, "AlgorithmParameters.CCM", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q7 = InterfaceC11575d.f44709C;
            StringBuilder sbM14173q5 = AbstractC6317a.m14173q(sbM14172p2, c8783q7, configurableProvider, "CCM", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q8 = InterfaceC11575d.f44727L;
            StringBuilder sbM14173q6 = AbstractC6317a.m14173q(sbM14173q5, c8783q8, configurableProvider, "CCM", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q9 = InterfaceC11575d.f44745U;
            AbstractC6317a.m14179w(sbM14173q6, c8783q9, configurableProvider, "CCM");
            configurableProvider.mo16803e("AlgorithmParameterGenerator.AES", str.concat("$AlgParamGen"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.2", "AES");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.22", "AES");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.42", "AES");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator." + c8783q, "AES");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.AlgorithmParameterGenerator."), c8783q2, configurableProvider, "AES", "Alg.Alias.AlgorithmParameterGenerator."), c8783q3, configurableProvider, "AES");
            HashMap map = AES.f33540a;
            configurableProvider.mo16801c("Cipher.AES", map);
            configurableProvider.mo16803e("Cipher.AES", str.concat("$ECB"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.2.16.840.1.101.3.4.2", "AES");
            configurableProvider.mo16803e("Alg.Alias.Cipher.2.16.840.1.101.3.4.22", "AES");
            configurableProvider.mo16803e("Alg.Alias.Cipher.2.16.840.1.101.3.4.42", "AES");
            C8783q c8783q10 = InterfaceC11575d.f44795w;
            configurableProvider.mo16802d("Cipher", c8783q10, str.concat("$ECB128"));
            C8783q c8783q11 = InterfaceC11575d.f44715F;
            configurableProvider.mo16802d("Cipher", c8783q11, str.concat("$ECB192"));
            C8783q c8783q12 = InterfaceC11575d.f44733O;
            configurableProvider.mo16802d("Cipher", c8783q12, str.concat("$ECB256"));
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC128"));
            configurableProvider.mo16802d("Cipher", c8783q2, str.concat("$CBC192"));
            configurableProvider.mo16802d("Cipher", c8783q3, str.concat("$CBC256"));
            C8783q c8783q13 = InterfaceC11575d.f44799y;
            configurableProvider.mo16802d("Cipher", c8783q13, str.concat("$OFB128"));
            C8783q c8783q14 = InterfaceC11575d.f44719H;
            configurableProvider.mo16802d("Cipher", c8783q14, str.concat("$OFB192"));
            C8783q c8783q15 = InterfaceC11575d.f44737Q;
            configurableProvider.mo16802d("Cipher", c8783q15, str.concat("$OFB256"));
            C8783q c8783q16 = InterfaceC11575d.f44801z;
            configurableProvider.mo16802d("Cipher", c8783q16, str.concat("$CFB128"));
            C8783q c8783q17 = InterfaceC11575d.f44721I;
            configurableProvider.mo16802d("Cipher", c8783q17, str.concat("$CFB192"));
            C8783q c8783q18 = InterfaceC11575d.f44739R;
            configurableProvider.mo16802d("Cipher", c8783q18, str.concat("$CFB256"));
            configurableProvider.mo16801c("Cipher.AESWRAP", map);
            configurableProvider.mo16803e("Cipher.AESWRAP", str.concat("$Wrap"));
            C8783q c8783q19 = InterfaceC11575d.f44705A;
            configurableProvider.mo16802d("Cipher", c8783q19, str.concat("$Wrap128"));
            C8783q c8783q20 = InterfaceC11575d.f44723J;
            configurableProvider.mo16802d("Cipher", c8783q20, str.concat("$Wrap192"));
            C8783q c8783q21 = InterfaceC11575d.f44741S;
            configurableProvider.mo16802d("Cipher", c8783q21, str.concat("$Wrap256"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.AESKW", "AESWRAP");
            configurableProvider.mo16801c("Cipher.AESWRAPPAD", map);
            configurableProvider.mo16803e("Cipher.AESWRAPPAD", str.concat("$WrapPad"));
            C8783q c8783q22 = InterfaceC11575d.f44711D;
            configurableProvider.mo16802d("Cipher", c8783q22, str.concat("$WrapPad128"));
            C8783q c8783q23 = InterfaceC11575d.f44729M;
            configurableProvider.mo16802d("Cipher", c8783q23, str.concat("$WrapPad192"));
            C8783q c8783q24 = InterfaceC11575d.f44746V;
            configurableProvider.mo16802d("Cipher", c8783q24, str.concat("$WrapPad256"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.AESKWP", "AESWRAPPAD");
            configurableProvider.mo16803e("Cipher.AESRFC5649WRAP", AbstractC6317a.m14168l(str, "$RFC3211Wrap", configurableProvider, "Cipher.AESRFC3211WRAP", "$RFC5649Wrap"));
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$AlgParamGenCCM", configurableProvider, "AlgorithmParameterGenerator.CCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q7, configurableProvider, "CCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q8, configurableProvider, "CCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q9, configurableProvider, "CCM");
            configurableProvider.mo16801c("Cipher.CCM", map);
            configurableProvider.mo16802d("Cipher", c8783q7, AbstractC6317a.m14168l(str, "$CCM", configurableProvider, "Cipher.CCM", "$CCM128"));
            configurableProvider.mo16802d("Cipher", c8783q8, str.concat("$CCM192"));
            configurableProvider.mo16802d("Cipher", c8783q9, str.concat("$CCM256"));
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$AlgParamGenGCM", configurableProvider, "AlgorithmParameterGenerator.GCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q4, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q5, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q6, configurableProvider, "GCM");
            configurableProvider.mo16801c("Cipher.GCM", map);
            configurableProvider.mo16802d("Cipher", c8783q4, AbstractC6317a.m14168l(str, "$GCM", configurableProvider, "Cipher.GCM", "$GCM128"));
            configurableProvider.mo16802d("Cipher", c8783q5, str.concat("$GCM192"));
            configurableProvider.mo16802d("Cipher", c8783q6, str.concat("$GCM256"));
            configurableProvider.mo16803e("KeyGenerator.2.16.840.1.101.3.4.2", AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.AES", "$KeyGen128"));
            configurableProvider.mo16803e("KeyGenerator.2.16.840.1.101.3.4.42", AbstractC6317a.m14168l(str, "$KeyGen192", configurableProvider, "KeyGenerator.2.16.840.1.101.3.4.22", "$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q10, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q13, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q16, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q11, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q2, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q14, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q17, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q12, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q3, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q15, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q18, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q19, AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.AESWRAP", "$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q20, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q21, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q4, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q5, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q6, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q7, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q8, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q9, str.concat("$KeyGen256"));
            configurableProvider.mo16802d("KeyGenerator", c8783q22, AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.AESWRAPPAD", "$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q23, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q24, str.concat("$KeyGen256"));
            StringBuilder sbM14174r = AbstractC6317a.m14174r(configurableProvider, "Mac.AESCCMMAC", AbstractC6317a.m14168l(str, "$AESCMAC", configurableProvider, "Mac.AESCMAC", "$AESCCMMAC"), "Mac.");
            sbM14174r.append(c8783q7.m18019E());
            StringBuilder sbM14172p3 = AbstractC6317a.m14172p(str, "$AESCCMMAC128", configurableProvider, sbM14174r.toString(), "Mac.");
            sbM14172p3.append(c8783q8.m18019E());
            StringBuilder sbM14172p4 = AbstractC6317a.m14172p(str, "$AESCCMMAC192", configurableProvider, sbM14172p3.toString(), "Mac.");
            sbM14172p4.append(c8783q9.m18019E());
            configurableProvider.mo16803e(sbM14172p4.toString(), str.concat("$AESCCMMAC256"));
            C8783q c8783q25 = InterfaceC9589a.f39471a;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q25, "PBEWITHSHAAND128BITAES-CBC-BC");
            C8783q c8783q26 = InterfaceC9589a.f39478b;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q26, "PBEWITHSHAAND192BITAES-CBC-BC");
            C8783q c8783q27 = InterfaceC9589a.f39485c;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q27, "PBEWITHSHAAND256BITAES-CBC-BC");
            C8783q c8783q28 = InterfaceC9589a.f39492d;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q28, "PBEWITHSHA256AND128BITAES-CBC-BC");
            C8783q c8783q29 = InterfaceC9589a.f39499e;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q29, "PBEWITHSHA256AND192BITAES-CBC-BC");
            C8783q c8783q30 = InterfaceC9589a.f39506f;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q30, "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Cipher.PBEWITHSHAAND192BITAES-CBC-BC", AbstractC6317a.m14168l(str, "$PBEWithSHA1AESCBC128", configurableProvider, "Cipher.PBEWITHSHAAND128BITAES-CBC-BC", "$PBEWithSHA1AESCBC192"));
            configurableProvider.mo16803e("Cipher.PBEWITHSHA256AND128BITAES-CBC-BC", AbstractC6317a.m14168l(str, "$PBEWithSHA1AESCBC256", configurableProvider, "Cipher.PBEWITHSHAAND256BITAES-CBC-BC", "$PBEWithSHA256AESCBC128"));
            configurableProvider.mo16803e("Cipher.PBEWITHSHA256AND256BITAES-CBC-BC", AbstractC6317a.m14168l(str, "$PBEWithSHA256AESCBC192", configurableProvider, "Cipher.PBEWITHSHA256AND192BITAES-CBC-BC", "$PBEWithSHA256AESCBC256"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHAAND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHAAND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHAAND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Cipher.PBEWITHMD5AND192BITAES-CBC-OPENSSL", AbstractC6317a.m14168l(str, "$PBEWithAESCBC", configurableProvider, "Cipher.PBEWITHMD5AND128BITAES-CBC-OPENSSL", "$PBEWithAESCBC"));
            configurableProvider.mo16803e("SecretKeyFactory.AES", AbstractC6317a.m14168l(str, "$PBEWithAESCBC", configurableProvider, "Cipher.PBEWITHMD5AND256BITAES-CBC-OPENSSL", "$KeyFactory"));
            configurableProvider.mo16802d("SecretKeyFactory", InterfaceC11575d.f44793v, str.concat("$KeyFactory"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHMD5AND192BITAES-CBC-OPENSSL", AbstractC6317a.m14168l(str, "$PBEWithMD5And128BitAESCBCOpenSSL", configurableProvider, "SecretKeyFactory.PBEWITHMD5AND128BITAES-CBC-OPENSSL", "$PBEWithMD5And192BitAESCBCOpenSSL"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHAAND128BITAES-CBC-BC", AbstractC6317a.m14168l(str, "$PBEWithMD5And256BitAESCBCOpenSSL", configurableProvider, "SecretKeyFactory.PBEWITHMD5AND256BITAES-CBC-OPENSSL", "$PBEWithSHAAnd128BitAESBC"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHAAND256BITAES-CBC-BC", AbstractC6317a.m14168l(str, "$PBEWithSHAAnd192BitAESBC", configurableProvider, "SecretKeyFactory.PBEWITHSHAAND192BITAES-CBC-BC", "$PBEWithSHAAnd256BitAESBC"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHA256AND192BITAES-CBC-BC", AbstractC6317a.m14168l(str, "$PBEWithSHA256And128BitAESBC", configurableProvider, "SecretKeyFactory.PBEWITHSHA256AND128BITAES-CBC-BC", "$PBEWithSHA256And192BitAESBC"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHA256AND256BITAES-CBC-BC", str.concat("$PBEWithSHA256And256BitAESBC"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q25, "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q26, "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q27, "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q28, "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q29, "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q30, "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q25.m18019E(), "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q26.m18019E(), "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q27.m18019E(), "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q28.m18019E(), "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q29.m18019E(), "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q30.m18019E(), "PKCS12PBE");
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "AES", str.concat("$AESGMAC"), str.concat("$KeyGen128"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "AES", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
            C8783q c8783q31 = InterfaceC11575d.f44713E;
            configurableProvider.mo16802d("Mac", c8783q31, str.concat("$AESGMAC"));
            C8783q c8783q32 = InterfaceC11575d.f44731N;
            configurableProvider.mo16802d("Mac", c8783q32, str.concat("$AESGMAC"));
            C8783q c8783q33 = InterfaceC11575d.f44747W;
            configurableProvider.mo16802d("Mac", c8783q33, str.concat("$AESGMAC"));
            configurableProvider.mo16802d("KeyGenerator", c8783q31, str.concat("$KeyGen128"));
            configurableProvider.mo16802d("KeyGenerator", c8783q32, str.concat("$KeyGen192"));
            configurableProvider.mo16802d("KeyGenerator", c8783q33, str.concat("$KeyGen256"));
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q31, "GCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.AlgorithmParameters."), c8783q32, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameters."), c8783q33, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q31, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q32, configurableProvider, "GCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q33, configurableProvider, "GCM");
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            super((C5234e) new C5259r(new C12222u(C7716a.m16260e(), 128)), true, 128);
        }
    }

    public static class OFB128 extends BaseBlockCipher {
        public OFB128() {
            super(128, new C5259r(new C12222u(C7716a.m16260e(), 128)));
        }
    }

    public static class OFB192 extends BaseBlockCipher {
        public OFB192() {
            super(192, new C5259r(new C12222u(C7716a.m16260e(), 128)));
        }
    }

    public static class OFB256 extends BaseBlockCipher {
        public OFB256() {
            super(256, new C5259r(new C12222u(C7716a.m16260e(), 128)));
        }
    }

    public static class PBEWithAESCBC extends BaseBlockCipher {
        public PBEWithAESCBC() {
            super(new C12204c(C7716a.m16260e()));
        }
    }

    public static class PBEWithMD5And128BitAESCBCOpenSSL extends PBESecretKeyFactory {
        public PBEWithMD5And128BitAESCBCOpenSSL() {
            super("PBEWithMD5And128BitAES-CBC-OpenSSL", null, true, 3, 0, 128, 128);
        }
    }

    public static class PBEWithMD5And192BitAESCBCOpenSSL extends PBESecretKeyFactory {
        public PBEWithMD5And192BitAESCBCOpenSSL() {
            super("PBEWithMD5And192BitAES-CBC-OpenSSL", null, true, 3, 0, 192, 128);
        }
    }

    public static class PBEWithMD5And256BitAESCBCOpenSSL extends PBESecretKeyFactory {
        public PBEWithMD5And256BitAESCBCOpenSSL() {
            super("PBEWithMD5And256BitAES-CBC-OpenSSL", null, true, 3, 0, 256, 128);
        }
    }

    public static class PBEWithSHA1AESCBC128 extends BaseBlockCipher {
        public PBEWithSHA1AESCBC128() {
            super(new C12204c(C7716a.m16260e()), 2, 1, 128, 16);
        }
    }

    public static class PBEWithSHA1AESCBC192 extends BaseBlockCipher {
        public PBEWithSHA1AESCBC192() {
            super(new C12204c(C7716a.m16260e()), 2, 1, 192, 16);
        }
    }

    public static class PBEWithSHA1AESCBC256 extends BaseBlockCipher {
        public PBEWithSHA1AESCBC256() {
            super(new C12204c(C7716a.m16260e()), 2, 1, 256, 16);
        }
    }

    public static class PBEWithSHA256AESCBC128 extends BaseBlockCipher {
        public PBEWithSHA256AESCBC128() {
            super(new C12204c(C7716a.m16260e()), 2, 4, 128, 16);
        }
    }

    public static class PBEWithSHA256AESCBC192 extends BaseBlockCipher {
        public PBEWithSHA256AESCBC192() {
            super(new C12204c(C7716a.m16260e()), 2, 4, 192, 16);
        }
    }

    public static class PBEWithSHA256AESCBC256 extends BaseBlockCipher {
        public PBEWithSHA256AESCBC256() {
            super(new C12204c(C7716a.m16260e()), 2, 4, 256, 16);
        }
    }

    public static class PBEWithSHA256And128BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHA256And128BitAESBC() {
            super("PBEWithSHA256And128BitAES-CBC-BC", null, true, 2, 4, 128, 128);
        }
    }

    public static class PBEWithSHA256And192BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHA256And192BitAESBC() {
            super("PBEWithSHA256And192BitAES-CBC-BC", null, true, 2, 4, 192, 128);
        }
    }

    public static class PBEWithSHA256And256BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHA256And256BitAESBC() {
            super("PBEWithSHA256And256BitAES-CBC-BC", null, true, 2, 4, 256, 128);
        }
    }

    public static class PBEWithSHAAnd128BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHAAnd128BitAESBC() {
            super("PBEWithSHA1And128BitAES-CBC-BC", null, true, 2, 1, 128, 128);
        }
    }

    public static class PBEWithSHAAnd192BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHAAnd192BitAESBC() {
            super("PBEWithSHA1And192BitAES-CBC-BC", null, true, 2, 1, 192, 128);
        }
    }

    public static class PBEWithSHAAnd256BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHAAnd256BitAESBC() {
            super("PBEWithSHA1And256BitAES-CBC-BC", null, true, 2, 1, 256, 128);
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(C7716a.m16260e()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-AES", 256, new C8474d(1));
        }
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
        public RFC3211Wrap() {
            super(new C7760y(C7716a.m16260e(), 1), 16);
        }
    }

    public static class RFC5649Wrap extends BaseWrapCipher {
        public RFC5649Wrap() {
            super(new C7760y(C7716a.m16260e(), 0), 0);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new C7718b(0), 0);
        }
    }

    public static class Wrap128 extends BaseWrapCipher {
        public Wrap128() {
            super(new C7718b(0), 0);
        }
    }

    public static class Wrap192 extends BaseWrapCipher {
        public Wrap192() {
            super(new C7718b(0), 0);
        }
    }

    public static class Wrap256 extends BaseWrapCipher {
        public Wrap256() {
            super(new C7718b(0), 0);
        }
    }

    public static class WrapPad extends BaseWrapCipher {
        public WrapPad() {
            super(new C7720c(), 0);
        }
    }

    public static class WrapPad128 extends BaseWrapCipher {
        public WrapPad128() {
            super(new C7720c(), 0);
        }
    }

    public static class WrapPad192 extends BaseWrapCipher {
        public WrapPad192() {
            super(new C7720c(), 0);
        }
    }

    public static class WrapPad256 extends BaseWrapCipher {
        public WrapPad256() {
            super(new C7720c(), 0);
        }
    }

    static {
        HashMap map = new HashMap();
        f33540a = map;
        map.put("SupportedKeyClasses", "javax.crypto.SecretKey");
        map.put("SupportedKeyFormats", "RAW");
    }
}
