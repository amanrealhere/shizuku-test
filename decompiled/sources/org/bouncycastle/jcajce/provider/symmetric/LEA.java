package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import c20.C1489a;
import h00.AbstractC5254o;
import h00.C5234e;
import h00.C5236f;
import h00.C5259r;
import h00.InterfaceC5232d;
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
import o00.C7752s;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p005a4.C0099k;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import q00.C8474d;
import v30.C10679t;
import x00.C11594d;
import y00.C12204c;
import y00.C12205d;
import y00.C12206e;
import y00.C12214m;
import y00.C12222u;

/* JADX INFO: loaded from: classes2.dex */
public final class LEA {

    /* JADX INFO: renamed from: a */
    public static final HashMap f33584a;

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("LEA");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for LEA parameter generation.");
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
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for LEA parameter generation.");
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
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for LEA parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "LEA IV";
        }
    }

    public static class AlgParamsCCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6522a f33585a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33585a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33585a.f28611a), this.f33585a.f28612b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33585a.f28611a), this.f33585a.f28612b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33585a.f28611a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33585a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33585a = C6522a.m14542q(GcmSpecUtil.m16902a(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33585a = new C6522a(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "CCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33585a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33585a = C6522a.m14542q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33585a = C6522a.m14542q(bArr);
        }
    }

    public static class AlgParamsGCM extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: a */
        public C6523b f33586a;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.m16906e(cls)) {
                return GcmSpecUtil.m16905d() ? GcmSpecUtil.m16904c((C8737a1) this.f33586a.mo2505f()) : new C1489a(AbstractC1064d.m2647h(this.f33586a.f28613a), this.f33586a.f28614b * 8);
            }
            if (cls == C1489a.class) {
                return new C1489a(AbstractC1064d.m2647h(this.f33586a.f28613a), this.f33586a.f28614b * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(AbstractC1064d.m2647h(this.f33586a.f28613a));
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f33586a.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.m16907f(algorithmParameterSpec)) {
                this.f33586a = C6523b.m14544q(GcmSpecUtil.m16903b(algorithmParameterSpec));
            } else {
                if (!(algorithmParameterSpec instanceof C1489a)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C1489a c1489a = (C1489a) algorithmParameterSpec;
                this.f33586a = new C6523b(c1489a.getIV(), c1489a.f5984b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "GCM";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (BaseAlgorithmParameters.m16888a(str)) {
                return this.f33586a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33586a = C6523b.m14544q(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                throw new IOException("unknown format specified");
            }
            this.f33586a = C6523b.m14544q(bArr);
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7752s()), true, 128);
        }
    }

    public static class CBC128 extends BaseBlockCipher {
        public CBC128() {
            super(128, new C12204c(new C7752s()));
        }
    }

    public static class CBC192 extends BaseBlockCipher {
        public CBC192() {
            super(192, new C12204c(new C7752s()));
        }
    }

    public static class CBC256 extends BaseBlockCipher {
        public CBC256() {
            super(256, new C12204c(new C7752s()));
        }
    }

    public static class CCM extends BaseBlockCipher {
        public CCM() {
            super(0, C12205d.m21744k(new C7752s()));
        }
    }

    public static class CFB extends BaseBlockCipher {
        public CFB() {
            super((C5234e) new C5259r(new C12206e(new C7752s(), 128)), true, 128);
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new C10679t(new C7752s()));
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.LEA$ECB$1 */
        public class C79381 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7752s();
            }
        }

        public ECB() {
            super(new C79381());
        }
    }

    public static class ECB128 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.LEA$ECB128$1 */
        public class C79391 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7752s();
            }
        }

        public ECB128() {
            super(128, new C79391());
        }
    }

    public static class ECB192 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.LEA$ECB192$1 */
        public class C79401 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7752s();
            }
        }

        public ECB192() {
            super(192, new C79401());
        }
    }

    public static class ECB256 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.LEA$ECB256$1 */
        public class C79411 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7752s();
            }
        }

        public ECB256() {
            super(256, new C79411());
        }
    }

    public static class GCM extends BaseBlockCipher {
        public GCM() {
            super(0, C12214m.m21755p(new C7752s()));
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new C0099k(C12214m.m21755p(new C7752s())));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("LEA", null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(128);
        }

        public KeyGen(int i11) {
            super("LEA", i11, new C5236f());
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
        public static final String f33587a = LEA.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33587a;
            configurableProvider.mo16803e("AlgorithmParameters.LEA-GCM", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.LEA", "$AlgParamsGCM"));
            configurableProvider.mo16803e("AlgorithmParameterGenerator.LEA", AbstractC6317a.m14168l(str, "$AlgParamsCCM", configurableProvider, "AlgorithmParameters.LEA-CCM", "$AlgParamGen"));
            configurableProvider.mo16803e("AlgorithmParameterGenerator.LEA-CCM", AbstractC6317a.m14168l(str, "$AlgParamGenGCM", configurableProvider, "AlgorithmParameterGenerator.LEA-GCM", "$AlgParamGenCCM"));
            HashMap map = LEA.f33584a;
            configurableProvider.mo16801c("Cipher.LEA", map);
            configurableProvider.mo16803e("Cipher.LEA", str.concat("$ECB"));
            configurableProvider.mo16801c("Cipher.LEA-GCM", map);
            configurableProvider.mo16803e("Cipher.LEA-GCM", str.concat("$GCM"));
            configurableProvider.mo16801c("Cipher.LEA-CCM", map);
            configurableProvider.mo16803e("KeyGenerator.LEA", AbstractC6317a.m14168l(str, "$CCM", configurableProvider, "Cipher.LEA-CCM", "$KeyGen"));
            configurableProvider.mo16803e("KeyGenerator.LEA-CCM", AbstractC6317a.m14168l(str, "$KeyGen", configurableProvider, "KeyGenerator.LEA-GCM", "$KeyGen"));
            SymmetricAlgorithmProvider.m16882b(configurableProvider, "LEA", AbstractC6317a.m14168l(str, "$KeyFactory", configurableProvider, "SecretKeyFactory.LEA", "$CMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "LEA", str.concat("$GMAC"), str.concat("$KeyGen128"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "LEA", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            super((C5234e) new C5259r(new C12222u(new C7752s(), 128)), true, 128);
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7752s()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-LEA", 256, new C8474d(1));
        }
    }

    static {
        HashMap map = new HashMap();
        f33584a = map;
        map.put("SupportedKeyClasses", "javax.crypto.SecretKey");
        map.put("SupportedKeyFormats", "RAW");
    }
}
