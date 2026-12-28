package org.bouncycastle.jcajce.provider.symmetric;

import h00.AbstractC5254o;
import h00.C5236f;
import h00.InterfaceC5232d;
import j10.AbstractC5985a;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l00.C6515z;
import md.C7247b;
import o00.C7724e;
import o00.C7740m;
import o00.C7760y;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p080d1.C3705k;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p513vy.C10874m;
import p599yz.InterfaceC12916o;
import q00.C8475e;
import v30.C10679t;
import w10.InterfaceC10920b;
import y00.C12204c;

/* JADX INFO: loaded from: classes2.dex */
public final class DESede {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[8];
            if (this.f33642b == null) {
                this.f33642b = AbstractC5254o.m12722b();
            }
            this.f33642b.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersM16887a = m16887a("DES");
                algorithmParametersM16887a.init(new IvParameterSpec(bArr));
                return algorithmParametersM16887a;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DES parameter generation.");
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7740m()), true, 64);
        }
    }

    public static class CBCMAC extends BaseMac {
        public CBCMAC() {
            super(new C10874m(new C7740m()));
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new C10679t(new C7740m()));
        }
    }

    public static class DESede64 extends BaseMac {
        public DESede64() {
            super(new C10874m(new C7740m(), 64, null));
        }
    }

    public static class DESede64with7816d4 extends BaseMac {
        public DESede64with7816d4() {
            super(new C10874m(new C7740m(), 64, new C7247b(2)));
        }
    }

    public static class DESedeCFB8 extends BaseMac {
        public DESedeCFB8() {
            super(new C3705k(new C7740m()));
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7740m());
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("DESede", null);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public final SecretKey engineGenerateSecret(KeySpec keySpec) {
            return keySpec instanceof DESedeKeySpec ? new SecretKeySpec(((DESedeKeySpec) keySpec).getKey(), "DESede") : super.engineGenerateSecret(keySpec);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public final KeySpec engineGetKeySpec(SecretKey secretKey, Class cls) throws InvalidKeySpecException {
            if (cls == null) {
                throw new InvalidKeySpecException("keySpec parameter is null");
            }
            if (secretKey == null) {
                throw new InvalidKeySpecException("key parameter is null");
            }
            if (SecretKeySpec.class.isAssignableFrom(cls)) {
                return new SecretKeySpec(secretKey.getEncoded(), this.f33668a);
            }
            if (!DESedeKeySpec.class.isAssignableFrom(cls)) {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
            byte[] encoded = secretKey.getEncoded();
            try {
                if (encoded.length != 16) {
                    return new DESedeKeySpec(encoded);
                }
                byte[] bArr = new byte[24];
                System.arraycopy(encoded, 0, bArr, 0, 16);
                System.arraycopy(encoded, 0, bArr, 16, 8);
                return new DESedeKeySpec(bArr);
            } catch (Exception e2) {
                throw new InvalidKeySpecException(e2.toString());
            }
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {

        /* JADX INFO: renamed from: e */
        public boolean f33564e;

        public KeyGenerator() {
            super("DESede", 192, new C8475e(0));
            this.f33564e = false;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator, javax.crypto.KeyGeneratorSpi
        public final SecretKey engineGenerateKey() {
            boolean z9 = this.f33666d;
            C5236f c5236f = this.f33665c;
            if (z9) {
                c5236f.mo12713b(new C5236f(this.f33664b, AbstractC5254o.m12722b()));
                this.f33666d = false;
            }
            boolean z11 = this.f33564e;
            String str = this.f33663a;
            if (z11) {
                return new SecretKeySpec(c5236f.mo12712a(), str);
            }
            byte[] bArrMo12712a = c5236f.mo12712a();
            System.arraycopy(bArrMo12712a, 0, bArrMo12712a, 16, 8);
            return new SecretKeySpec(bArrMo12712a, str);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator, javax.crypto.KeyGeneratorSpi
        public final void engineInit(int i11, SecureRandom secureRandom) {
            super.engineInit(i11, secureRandom);
            this.f33564e = true;
        }
    }

    public static class KeyGenerator3 extends BaseKeyGenerator {
        public KeyGenerator3() {
            super("DESede3", 192, new C8475e(0));
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33565a = DESede.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33565a;
            configurableProvider.mo16803e("Cipher.DESEDE", str.concat("$ECB"));
            C8783q c8783q = InterfaceC12916o.f47773m1;
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC"));
            configurableProvider.mo16803e("Cipher.DESEDEWRAP", str.concat("$Wrap"));
            configurableProvider.mo16802d("Cipher", InterfaceC12916o.f47725J1, str.concat("$Wrap"));
            configurableProvider.mo16803e("Cipher.DESEDERFC3211WRAP", str.concat("$RFC3211"));
            configurableProvider.mo16803e("Alg.Alias.Cipher.DESEDERFC3217WRAP", "DESEDEWRAP");
            configurableProvider.mo16803e("Alg.Alias.Cipher.TDEA", "DESEDE");
            configurableProvider.mo16803e("Alg.Alias.Cipher.TDEAWRAP", "DESEDEWRAP");
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.TDEA", "DESEDE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.TDEA", "DESEDE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameterGenerator.TDEA", "DESEDE");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.TDEA", "DESEDE");
            if (configurableProvider.mo16799a("SHA-1")) {
                configurableProvider.mo16803e("Cipher.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", AbstractC6317a.m14168l(str, "$PBEWithSHAAndDES3Key", configurableProvider, "Cipher.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", "$PBEWithSHAAndDES2Key"));
                configurableProvider.mo16802d("Alg.Alias.Cipher", InterfaceC12916o.f47761d2, "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider.mo16802d("Alg.Alias.Cipher", InterfaceC12916o.f47763e2, "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1ANDDESEDE", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND3-KEYTRIPLEDES-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND2-KEYTRIPLEDES-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHAAND3-KEYDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHAAND2-KEYDESEDE-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND3-KEYDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1AND2-KEYDESEDE-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1ANDDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            }
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$KeyGenerator", configurableProvider, "KeyGenerator.DESEDE", "KeyGenerator.");
            sbM14172p.append(c8783q);
            configurableProvider.mo16803e("KeyGenerator.DESEDEWRAP", AbstractC6317a.m14168l(str, "$KeyGenerator3", configurableProvider, sbM14172p.toString(), "$KeyGenerator"));
            configurableProvider.mo16803e("SecretKeyFactory.DESEDE", str.concat("$KeyFactory"));
            configurableProvider.mo16802d("SecretKeyFactory", InterfaceC10920b.f43525e, str.concat("$KeyFactory"));
            configurableProvider.mo16803e("Mac.DESEDEMAC", AbstractC6317a.m14168l(str, "$CMAC", configurableProvider, "Mac.DESEDECMAC", "$CBCMAC"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DESEDE", "DESEDEMAC");
            configurableProvider.mo16803e("Mac.DESEDEMAC/CFB8", str.concat("$DESedeCFB8"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DESEDE/CFB8", "DESEDEMAC/CFB8");
            configurableProvider.mo16803e("Mac.DESEDEMAC64", str.concat("$DESede64"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DESEDE64", "DESEDEMAC64");
            configurableProvider.mo16803e("Mac.DESEDEMAC64WITHISO7816-4PADDING", str.concat("$DESede64with7816d4"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DESEDE64WITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            configurableProvider.mo16803e("Alg.Alias.Mac.DESEDEISO9797ALG1MACWITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            configurableProvider.mo16803e("Alg.Alias.Mac.DESEDEISO9797ALG1WITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            configurableProvider.mo16803e("AlgorithmParameters.DESEDE", "org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters." + c8783q, "DESEDE");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamGen", configurableProvider, "AlgorithmParameterGenerator.DESEDE", "Alg.Alias.AlgorithmParameterGenerator."), c8783q, configurableProvider, "DESEDE");
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", AbstractC6317a.m14168l(str, "$PBEWithSHAAndDES3KeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", "$PBEWithSHAAndDES2KeyFactory"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDDESEDE", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND3-KEYTRIPLEDES", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND2-KEYTRIPLEDES", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDDES3KEY-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDDES2KEY-CBC", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBE", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.3", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.4", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWithSHAAnd3KeyTripleDES", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.3", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.4", "PKCS12PBE");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWithSHAAnd3KeyTripleDES", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
        }
    }

    public static class PBEWithSHAAndDES2Key extends BaseBlockCipher {
        public PBEWithSHAAndDES2Key() {
            super(new C12204c(new C7740m()), 2, 1, 128, 8);
        }
    }

    public static class PBEWithSHAAndDES2KeyFactory extends DES.DESPBEKeyFactory {
        public PBEWithSHAAndDES2KeyFactory() {
            super("PBEwithSHAandDES2Key-CBC", InterfaceC12916o.f47763e2, 2, 1, 128);
        }
    }

    public static class PBEWithSHAAndDES3Key extends BaseBlockCipher {
        public PBEWithSHAAndDES3Key() {
            super(new C12204c(new C7740m()), 2, 1, 192, 8);
        }
    }

    public static class PBEWithSHAAndDES3KeyFactory extends DES.DESPBEKeyFactory {
        public PBEWithSHAAndDES3KeyFactory() {
            super("PBEwithSHAandDES3Key-CBC", InterfaceC12916o.f47761d2, 2, 1, 192);
        }
    }

    public static class RFC3211 extends BaseWrapCipher {
        public RFC3211() {
            super(new C7760y(new C7740m(), 1), 8);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            C7724e c7724e = new C7724e((byte) 0, 1);
            int i11 = AbstractC5985a.f26833a;
            c7724e.f32285s = new C6515z();
            c7724e.f32278H = new byte[20];
            super(c7724e, 0);
        }
    }
}
