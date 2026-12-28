package org.bouncycastle.jcajce.provider.symmetric;

import b50.AbstractC1064d;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.InterfaceC5232d;
import j10.AbstractC5985a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import l00.C6515z;
import o00.C7756u;
import o00.C7757v;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p080d1.C3705k;
import p257k3.AbstractC6317a;
import p334o2.C7783n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p513vy.C10874m;
import p599yz.C12919r;
import p599yz.InterfaceC12916o;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public final class RC2 {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {

        /* JADX INFO: renamed from: c */
        public RC2ParameterSpec f33600c = null;

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            if (this.f33600c != null) {
                try {
                    AlgorithmParameters algorithmParametersM16887a = m16887a("RC2");
                    algorithmParametersM16887a.init(this.f33600c);
                    return algorithmParametersM16887a;
                } catch (Exception e2) {
                    throw new RuntimeException(e2.getMessage());
                }
            }
            byte[] bArr = new byte[8];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a2 = m16887a("RC2");
                algorithmParametersM16887a2.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a2;
            } catch (Exception e11) {
                throw new RuntimeException(e11.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            if (!(algorithmParameterSpec instanceof RC2ParameterSpec)) {
                throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for RC2 parameter generation.");
            }
            this.f33600c = (RC2ParameterSpec) algorithmParameterSpec;
        }
    }

    public static class AlgParams extends BaseAlgorithmParameters {

        /* JADX INFO: renamed from: c */
        public static final short[] f33601c = {189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 190, 126, 45, 123, 130, 249, 64, 181, 29, 115, 248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 170, 152, 157, 165, 100, 109, 122, 212, 16, 129, 68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 185, 233, 76, 255, 67, 171};

        /* JADX INFO: renamed from: d */
        public static final short[] f33602d = {93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, 130, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, 129, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253};

        /* JADX INFO: renamed from: a */
        public byte[] f33603a;

        /* JADX INFO: renamed from: b */
        public int f33604b = 58;

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        /* JADX INFO: renamed from: b */
        public final AlgorithmParameterSpec mo16704b(Class cls) throws InvalidParameterSpecException {
            int i11;
            if ((cls == RC2ParameterSpec.class || cls == AlgorithmParameterSpec.class) && (i11 = this.f33604b) != -1) {
                return i11 < 256 ? new RC2ParameterSpec(f33602d[this.f33604b], this.f33603a) : new RC2ParameterSpec(this.f33604b, this.f33603a);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f33603a);
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to RC2 parameters object.");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return AbstractC1064d.m2647h(this.f33603a);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.f33603a = ((IvParameterSpec) algorithmParameterSpec).getIV();
                return;
            }
            if (!(algorithmParameterSpec instanceof RC2ParameterSpec)) {
                throw new InvalidParameterSpecException("IvParameterSpec or RC2ParameterSpec required to initialise a RC2 parameters algorithm parameters object");
            }
            RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
            int effectiveKeyBits = rC2ParameterSpec.getEffectiveKeyBits();
            if (effectiveKeyBits != -1) {
                int i11 = effectiveKeyBits;
                if (effectiveKeyBits < 256) {
                    i11 = f33601c[effectiveKeyBits];
                }
                this.f33604b = i11;
            }
            this.f33603a = rC2ParameterSpec.getIV();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "RC2 Parameters";
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (!BaseAlgorithmParameters.m16888a(str)) {
                if (str.equals("RAW")) {
                    return AbstractC1064d.m2647h(this.f33603a);
                }
                return null;
            }
            int i11 = this.f33604b;
            if (i11 == -1) {
                C8805x0 c8805x0 = new C8805x0(AbstractC1064d.m2647h(this.f33603a));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C8756h c8756h = new C8756h(2);
                c8756h.m17969a(c8805x0);
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
                return byteArrayOutputStream.toByteArray();
            }
            byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33603a);
            C8768l c8768lM17997K = C8768l.m17997K(i11);
            C8805x0 c8805x1 = new C8805x0(bArrM2647h);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            C8756h c8756h2 = new C8756h(2);
            if (c8768lM17997K != null) {
                c8756h2.m17969a(c8768lM17997K);
            }
            c8756h2.m17969a(c8805x1);
            C8737a1 c8737a2 = new C8737a1(c8756h2);
            c8737a2.f36616c = -1;
            c8737a2.mo17940r(new C7783n(byteArrayOutputStream2), true);
            return byteArrayOutputStream2.toByteArray();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f33603a = AbstractC1064d.m2647h(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            C12919r c12919r;
            InterfaceC8753g interfaceC8753gMo18042F;
            if (!BaseAlgorithmParameters.m16888a(str)) {
                if (!str.equals("RAW")) {
                    throw new IOException("Unknown parameters format in IV parameters object");
                }
                engineInit(bArr);
                return;
            }
            AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(bArr);
            if (abstractC8792tM18030y != null) {
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tM18030y);
                c12919r = new C12919r();
                if (abstractC8801wM18046D.size() == 1) {
                    c12919r.f47794a = null;
                    interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(0);
                } else {
                    c12919r.f47794a = (C8768l) abstractC8801wM18046D.mo18042F(0);
                    interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(1);
                }
                c12919r.f47795b = (AbstractC8786r) interfaceC8753gMo18042F;
            } else {
                c12919r = null;
            }
            C8768l c8768l = c12919r.f47794a;
            if ((c8768l == null ? null : c8768l.m17999D()) != null) {
                C8768l c8768l2 = c12919r.f47794a;
                this.f33604b = (c8768l2 != null ? c8768l2.m17999D() : null).intValue();
            }
            this.f33603a = c12919r.f47795b.f36714a;
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7756u(0, false)), true, 64);
        }
    }

    public static class CBCMAC extends BaseMac {
        public CBCMAC() {
            super(new C10874m(new C7756u(0, false)));
        }
    }

    public static class CFB8MAC extends BaseMac {
        public CFB8MAC() {
            super(new C3705k(new C7756u(0, false)));
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7756u(0, false));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("RC2", 128, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33605a = RC2.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33605a;
            configurableProvider.mo16803e("AlgorithmParameterGenerator.1.2.840.113549.3.2", AbstractC6317a.m14168l(str, "$AlgParamGen", configurableProvider, "AlgorithmParameterGenerator.RC2", "$AlgParamGen"));
            configurableProvider.mo16803e("KeyGenerator.1.2.840.113549.3.2", AbstractC6317a.m14168l(str, "$KeyGenerator", configurableProvider, "KeyGenerator.RC2", "$KeyGenerator"));
            configurableProvider.mo16803e("AlgorithmParameters.1.2.840.113549.3.2", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.RC2", "$AlgParams"));
            configurableProvider.mo16803e("Cipher.RC2WRAP", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.RC2", "$Wrap"));
            configurableProvider.mo16802d("Alg.Alias.Cipher", InterfaceC12916o.f47726K1, "RC2WRAP");
            configurableProvider.mo16802d("Cipher", InterfaceC12916o.f47774n1, str.concat("$CBC"));
            configurableProvider.mo16803e("Mac.RC2MAC", str.concat("$CBCMAC"));
            configurableProvider.mo16803e("Alg.Alias.Mac.RC2", "RC2MAC");
            configurableProvider.mo16803e("Mac.RC2MAC/CFB8", str.concat("$CFB8MAC"));
            configurableProvider.mo16803e("Alg.Alias.Mac.RC2/CFB8", "RC2MAC/CFB8");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHMD2ANDRC2-CBC", "PBEWITHMD2ANDRC2");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHMD5ANDRC2-CBC", "PBEWITHMD5ANDRC2");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDRC2-CBC", "PBEWITHSHA1ANDRC2");
            C8783q c8783q = InterfaceC12916o.f47762e1;
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q, "PBEWITHMD2ANDRC2");
            C8783q c8783q2 = InterfaceC12916o.f47766g1;
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q2, "PBEWITHMD5ANDRC2");
            C8783q c8783q3 = InterfaceC12916o.f47769i1;
            configurableProvider.mo16802d("Alg.Alias.SecretKeyFactory", c8783q3, "PBEWITHSHA1ANDRC2");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.5", "PBEWITHSHAAND128BITRC2-CBC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.6", "PBEWITHSHAAND40BITRC2-CBC");
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHMD5ANDRC2", AbstractC6317a.m14168l(str, "$PBEWithMD2KeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHMD2ANDRC2", "$PBEWithMD5KeyFactory"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHAAND128BITRC2-CBC", AbstractC6317a.m14168l(str, "$PBEWithSHA1KeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHSHA1ANDRC2", "$PBEWithSHAAnd128BitKeyFactory"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHAAND40BITRC2-CBC", str.concat("$PBEWithSHAAnd40BitKeyFactory"));
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q, "PBEWITHMD2ANDRC2");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q2, "PBEWITHMD5ANDRC2");
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q3, "PBEWITHSHA1ANDRC2");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.5", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.6", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWithSHAAnd3KeyTripleDES", "PKCS12PBE");
            configurableProvider.mo16802d("Alg.Alias.Cipher", InterfaceC12916o.f47765f2, "PBEWITHSHAAND128BITRC2-CBC");
            configurableProvider.mo16802d("Alg.Alias.Cipher", InterfaceC12916o.f47767g2, "PBEWITHSHAAND40BITRC2-CBC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND128BITRC2-CBC", "PBEWITHSHAAND128BITRC2-CBC");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND40BITRC2-CBC", "PBEWITHSHAAND40BITRC2-CBC");
            configurableProvider.mo16803e("Cipher.PBEWITHSHA1ANDRC2", str.concat("$PBEWithSHA1AndRC2"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHAANDRC2-CBC", "PBEWITHSHA1ANDRC2");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1ANDRC2-CBC", "PBEWITHSHA1ANDRC2");
            configurableProvider.mo16803e("Cipher.PBEWITHSHAAND40BITRC2-CBC", AbstractC6317a.m14168l(str, "$PBEWithSHAAnd128BitRC2", configurableProvider, "Cipher.PBEWITHSHAAND128BITRC2-CBC", "$PBEWithSHAAnd40BitRC2"));
            configurableProvider.mo16803e("Cipher.PBEWITHMD5ANDRC2", str.concat("$PBEWithMD5AndRC2"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHMD5ANDRC2-CBC", "PBEWITHMD5ANDRC2");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA1ANDRC2", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDRC2", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHA1ANDRC2-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND40BITRC2-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITRC2-CBC", "PKCS12PBE");
        }
    }

    public static class PBEWithMD2KeyFactory extends PBESecretKeyFactory {
        public PBEWithMD2KeyFactory() {
            super("PBEwithMD2andRC2", InterfaceC12916o.f47762e1, true, 0, 5, 64, 64);
        }
    }

    public static class PBEWithMD5AndRC2 extends BaseBlockCipher {
        public PBEWithMD5AndRC2() {
            super(new C12204c(new C7756u(0, false)), 0, 0, 64, 8);
        }
    }

    public static class PBEWithMD5KeyFactory extends PBESecretKeyFactory {
        public PBEWithMD5KeyFactory() {
            super("PBEwithMD5andRC2", InterfaceC12916o.f47766g1, true, 0, 0, 64, 64);
        }
    }

    public static class PBEWithSHA1AndRC2 extends BaseBlockCipher {
        public PBEWithSHA1AndRC2() {
            super(new C12204c(new C7756u(0, false)), 0, 1, 64, 8);
        }
    }

    public static class PBEWithSHA1KeyFactory extends PBESecretKeyFactory {
        public PBEWithSHA1KeyFactory() {
            super("PBEwithSHA1andRC2", InterfaceC12916o.f47769i1, true, 0, 1, 64, 64);
        }
    }

    public static class PBEWithSHAAnd128BitKeyFactory extends PBESecretKeyFactory {
        public PBEWithSHAAnd128BitKeyFactory() {
            super("PBEwithSHAand128BitRC2-CBC", InterfaceC12916o.f47765f2, true, 2, 1, 128, 64);
        }
    }

    public static class PBEWithSHAAnd128BitRC2 extends BaseBlockCipher {
        public PBEWithSHAAnd128BitRC2() {
            super(new C12204c(new C7756u(0, false)), 2, 1, 128, 8);
        }
    }

    public static class PBEWithSHAAnd40BitKeyFactory extends PBESecretKeyFactory {
        public PBEWithSHAAnd40BitKeyFactory() {
            super("PBEwithSHAand40BitRC2-CBC", InterfaceC12916o.f47767g2, true, 2, 1, 40, 64);
        }
    }

    public static class PBEWithSHAAnd40BitRC2 extends BaseBlockCipher {
        public PBEWithSHAAnd40BitRC2() {
            super(new C12204c(new C7756u(0, false)), 2, 1, 40, 8);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            C7757v c7757v = new C7757v();
            int i11 = AbstractC5985a.f26833a;
            c7757v.f32488s = new C6515z();
            c7757v.f32481H = new byte[20];
            super(c7757v, 0);
        }
    }
}
