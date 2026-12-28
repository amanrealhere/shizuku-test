package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import c20.C1489a;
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
import l10.C6522a;
import l10.C6523b;
import o00.C7723d0;
import o00.C7759x;
import o00.C7760y;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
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
import uz.InterfaceC10491b;
import v30.C10679t;
import x00.C11594d;
import y00.C12205d;
import y00.C12214m;

/* JADX INFO: loaded from: classes2.dex */
public final class SM4 {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("SM4");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for SM4 parameter generation.");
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
                AlgorithmParameters algorithmParametersM16887a = m16887a("SM4-CCM");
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
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for SM4 parameter generation.");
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
                AlgorithmParameters algorithmParametersM16887a = m16887a("SM4-GCM");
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
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for SM4 parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "SM4 IV";
        }
    }

    public static class AlgParamsCCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6522a f33611a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33611a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33611a.f28611a), this.f33611a.f28612b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33611a.f28611a), this.f33611a.f28612b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33611a.f28611a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33611a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33611a = C6522a.m14542q(GcmSpecUtil.m16902a(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33611a = new C6522a(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "CCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33611a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33611a = C6522a.m14542q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33611a = C6522a.m14542q(bArr);
        }
    }

    public static class AlgParamsGCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6523b f33612a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33612a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33612a.f28613a), this.f33612a.f28614b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33612a.f28613a), this.f33612a.f28614b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33612a.f28613a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33612a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33612a = C6523b.m14544q(GcmSpecUtil.m16903b(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33612a = new C6523b(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "GCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33612a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33612a = C6523b.m14544q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33612a = C6523b.m14544q(bArr);
        }
    }

    public static class CCM extends BaseBlockCipher {
        public CCM() {
            super(0, C12205d.m21744k(new C7723d0(0)));
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new C10679t(new C7723d0(0)));
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.SM4$ECB$1 */
        public class C79461 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7723d0(0);
            }
        }

        public ECB() {
            super(new C79461());
        }
    }

    public static class GCM extends BaseBlockCipher {
        public GCM() {
            super(0, C12214m.m21755p(new C7723d0(0)));
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(C12214m.m21755p(new C7723d0(0))));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("SM4", 128, new C5236f());
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33613a = SM4.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33613a;
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$AlgParams", configurableProvider, "AlgorithmParameters.SM4", "Alg.Alias.AlgorithmParameters.");
            C8783q c8783q = InterfaceC10491b.f41949a;
            AbstractC6317a.m14179w(sbM14172p, c8783q, configurableProvider, "SM4");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamGen", configurableProvider, "AlgorithmParameterGenerator.SM4", "Alg.Alias.AlgorithmParameterGenerator."), c8783q, configurableProvider, "SM4");
            configurableProvider.mo16803e("Cipher.SM4-GCM", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.SM4", "$GCM"));
            C8783q c8783q2 = InterfaceC10491b.f41950b;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q2, "SM4-GCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamsGCM", configurableProvider, "AlgorithmParameters.SM4-GCM", "Alg.Alias.AlgorithmParameters."), c8783q2, configurableProvider, "SM4-GCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamGenGCM", configurableProvider, "AlgorithmParameterGenerator.SM4-GCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q2, configurableProvider, "SM4-GCM");
            configurableProvider.mo16803e("Cipher.SM4-CCM", str.concat("$CCM"));
            C8783q c8783q3 = InterfaceC10491b.f41951c;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q3, "SM4-CCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamsCCM", configurableProvider, "AlgorithmParameters.SM4-CCM", "Alg.Alias.AlgorithmParameters."), c8783q3, configurableProvider, "SM4-CCM");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamGenCCM", configurableProvider, "AlgorithmParameterGenerator.SM4-CCM", "Alg.Alias.AlgorithmParameterGenerator."), c8783q3, configurableProvider, "SM4-CCM");
            configurableProvider.mo16802d("KeyGenerator", c8783q2, AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.SM4", "$KeyGen"));
            configurableProvider.mo16802d("KeyGenerator", c8783q3, str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16882b(configurableProvider, "SM4", str.concat("$CMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "SM4", str.concat("$GMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "SM4", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
            configurableProvider.mo16803e("Cipher.SM4WRAPPAD", AbstractC6317a.m14168l(str, "$Wrap", configurableProvider, "Cipher.SM4WRAP", "$WrapPad"));
            configurableProvider.mo16802d("Cipher", InterfaceC10491b.f41952d, str.concat("$Wrap"));
            configurableProvider.mo16802d("Cipher", InterfaceC10491b.f41953e, str.concat("$WrapPad"));
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7723d0(0)));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-SM4", 256, new C8474d(1));
        }
    }

    public static class SM4WrapEngine extends C7759x {
        public SM4WrapEngine() {
            super(new C7723d0(0));
        }
    }

    public static class SM4WrapPadEngine extends C7760y {
        public SM4WrapPadEngine() {
            super(new C7723d0(0), 0);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new SM4WrapEngine(), 0);
        }
    }

    public static class WrapPad extends BaseWrapCipher {
        public WrapPad() {
            super(new SM4WrapPadEngine(), 0);
        }
    }
}
