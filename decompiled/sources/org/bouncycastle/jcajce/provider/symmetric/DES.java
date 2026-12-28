package org.bouncycastle.jcajce.provider.symmetric;

import c10.AbstractC1348g;
import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.EnumC5241h0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import md.C7247b;
import o00.C7738l;
import o00.C7760y;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.PBE;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p080d1.C3705k;
import p139f5.C4581g0;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p513vy.C10874m;
import p599yz.InterfaceC12916o;
import q00.C8474d;
import v30.C10679t;
import w10.InterfaceC10920b;
import y00.C12204c;
import y10.C12231d;

/* JADX INFO: loaded from: classes2.dex */
public final class DES {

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
            super((InterfaceC5232d) new C12204c(new C7738l()), true, 64);
        }
    }

    public static class CBCMAC extends BaseMac {
        public CBCMAC() {
            super(new C10874m(new C7738l()));
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new C10679t(new C7738l()));
        }
    }

    public static class DES64 extends BaseMac {
        public DES64() {
            super(new C10874m(new C7738l(), 64, null));
        }
    }

    public static class DES64with7816d4 extends BaseMac {
        public DES64with7816d4() {
            super(new C10874m(new C7738l(), 64, new C7247b(2)));
        }
    }

    public static class DES9797Alg3 extends BaseMac {
        public DES9797Alg3() {
            super(new C4581g0(new C7738l(), 64, null));
        }
    }

    public static class DES9797Alg3with7816d4 extends BaseMac {
        public DES9797Alg3with7816d4() {
            super(new C4581g0(new C7738l(), 64, new C7247b(2)));
        }
    }

    public static class DESCFB8 extends BaseMac {
        public DESCFB8() {
            super(new C3705k(new C7738l()));
        }
    }

    public static class DESPBEKeyFactory extends BaseSecretKeyFactory {

        /* JADX INFO: renamed from: c */
        public final boolean f33558c;

        /* JADX INFO: renamed from: d */
        public final int f33559d;

        /* JADX INFO: renamed from: e */
        public final int f33560e;

        /* JADX INFO: renamed from: f */
        public final int f33561f;

        /* JADX INFO: renamed from: g */
        public final int f33562g;

        public DESPBEKeyFactory(String str, C8783q c8783q, int i11, int i12, int i13) {
            super(str, c8783q);
            this.f33558c = true;
            this.f33559d = i11;
            this.f33560e = i12;
            this.f33561f = i13;
            this.f33562g = 64;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public final SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (!(keySpec instanceof PBEKeySpec)) {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
            PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
            byte[] salt = pBEKeySpec.getSalt();
            int i11 = this.f33559d;
            if (salt == null) {
                int i12 = this.f33559d;
                if (i12 == 0 || i12 == 4) {
                    return new C12231d(pBEKeySpec.getPassword(), i11 == 0 ? EnumC5241h0.ASCII : EnumC5241h0.UTF8);
                }
                return new BCPBEKey(this.f33668a, this.f33669b, i12, this.f33560e, this.f33561f, this.f33562g, pBEKeySpec, null);
            }
            boolean z9 = this.f33558c;
            int i13 = this.f33561f;
            int i14 = this.f33560e;
            InterfaceC5238g interfaceC5238gM16911d = z9 ? PBE.Util.m16911d(pBEKeySpec, i11, i14, i13, this.f33562g) : PBE.Util.m16910c(pBEKeySpec, i11, i14, i13);
            AbstractC1348g.m3050c((interfaceC5238gM16911d instanceof C1344e1 ? (C1388t0) ((C1344e1) interfaceC5238gM16911d).f5516b : (C1388t0) interfaceC5238gM16911d).f5653a);
            return new BCPBEKey(this.f33668a, this.f33669b, this.f33559d, this.f33560e, this.f33561f, this.f33562g, pBEKeySpec, interfaceC5238gM16911d);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new C7738l());
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("DES", null);
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public final SecretKey engineGenerateSecret(KeySpec keySpec) {
            return keySpec instanceof DESKeySpec ? new SecretKeySpec(((DESKeySpec) keySpec).getKey(), "DES") : super.engineGenerateSecret(keySpec);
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
            if (!DESKeySpec.class.isAssignableFrom(cls)) {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
            try {
                return new DESKeySpec(secretKey.getEncoded());
            } catch (Exception e2) {
                throw new InvalidKeySpecException(e2.toString());
            }
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("DES", 64, new C8474d(0));
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator, javax.crypto.KeyGeneratorSpi
        public final SecretKey engineGenerateKey() {
            boolean z9 = this.f33666d;
            C5236f c5236f = this.f33665c;
            if (z9) {
                c5236f.mo12713b(new C5236f(this.f33664b, AbstractC5254o.m12722b()));
                this.f33666d = false;
            }
            return new SecretKeySpec(c5236f.mo12712a(), this.f33663a);
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33563a = DES.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33563a;
            configurableProvider.mo16803e("Cipher.DES", str.concat("$ECB"));
            C8783q c8783q = InterfaceC10920b.f43522b;
            configurableProvider.mo16802d("Cipher", c8783q, str.concat("$CBC"));
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator." + c8783q.m18019E(), "DES");
            configurableProvider.mo16803e("Alg.Alias.KeyFactory." + c8783q.m18019E(), "DES");
            configurableProvider.mo16803e("KeyGenerator.DES", AbstractC6317a.m14168l(str, "$RFC3211", configurableProvider, "Cipher.DESRFC3211WRAP", "$KeyGenerator"));
            configurableProvider.mo16803e("Mac.DESCMAC", AbstractC6317a.m14168l(str, "$KeyFactory", configurableProvider, "SecretKeyFactory.DES", "$CMAC"));
            configurableProvider.mo16803e("Mac.DESMAC", str.concat("$CBCMAC"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DES", "DESMAC");
            configurableProvider.mo16803e("Mac.DESMAC/CFB8", str.concat("$DESCFB8"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DES/CFB8", "DESMAC/CFB8");
            configurableProvider.mo16803e("Mac.DESMAC64", str.concat("$DES64"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DES64", "DESMAC64");
            configurableProvider.mo16803e("Mac.DESMAC64WITHISO7816-4PADDING", str.concat("$DES64with7816d4"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DES64WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            configurableProvider.mo16803e("Alg.Alias.Mac.DESISO9797ALG1MACWITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            configurableProvider.mo16803e("Alg.Alias.Mac.DESISO9797ALG1WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            configurableProvider.mo16803e("Mac.DESWITHISO9797", str.concat("$DES9797Alg3"));
            configurableProvider.mo16803e("Alg.Alias.Mac.DESISO9797MAC", "DESWITHISO9797");
            configurableProvider.mo16803e("Mac.ISO9797ALG3MAC", str.concat("$DES9797Alg3"));
            configurableProvider.mo16803e("Alg.Alias.Mac.ISO9797ALG3", "ISO9797ALG3MAC");
            configurableProvider.mo16803e("Mac.ISO9797ALG3WITHISO7816-4PADDING", str.concat("$DES9797Alg3with7816d4"));
            configurableProvider.mo16803e("Alg.Alias.Mac.ISO9797ALG3MACWITHISO7816-4PADDING", "ISO9797ALG3WITHISO7816-4PADDING");
            configurableProvider.mo16803e("AlgorithmParameters.DES", "org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters");
            configurableProvider.mo16802d("Alg.Alias.AlgorithmParameters", c8783q, "DES");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$AlgParamGen", configurableProvider, "AlgorithmParameterGenerator.DES", "Alg.Alias.AlgorithmParameterGenerator."), c8783q, configurableProvider, "DES");
            configurableProvider.mo16803e("Cipher.PBEWITHMD5ANDDES", AbstractC6317a.m14168l(str, "$PBEWithMD2", configurableProvider, "Cipher.PBEWITHMD2ANDDES", "$PBEWithMD5"));
            configurableProvider.mo16803e("Cipher.PBEWITHSHA1ANDDES", str.concat("$PBEWithSHA1"));
            C8783q c8783q2 = InterfaceC12916o.f47760d1;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q2, "PBEWITHMD2ANDDES");
            C8783q c8783q3 = InterfaceC12916o.f47764f1;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q3, "PBEWITHMD5ANDDES");
            C8783q c8783q4 = InterfaceC12916o.f47768h1;
            configurableProvider.mo16802d("Alg.Alias.Cipher", c8783q4, "PBEWITHSHA1ANDDES");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            configurableProvider.mo16803e("Alg.Alias.Cipher.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHMD5ANDDES", AbstractC6317a.m14168l(str, "$PBEWithMD2KeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHMD2ANDDES", "$PBEWithMD5KeyFactory"));
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHSHA1ANDDES", str.concat("$PBEWithSHA1KeyFactory"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory." + c8783q2, "PBEWITHMD2ANDDES");
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(new StringBuilder("Alg.Alias.SecretKeyFactory."), c8783q3, configurableProvider, "PBEWITHMD5ANDDES", "Alg.Alias.SecretKeyFactory."), c8783q4, configurableProvider, "PBEWITHSHA1ANDDES");
        }
    }

    public static class PBEWithMD2 extends BaseBlockCipher {
        public PBEWithMD2() {
            super(new C12204c(new C7738l()), 0, 5, 64, 8);
        }
    }

    public static class PBEWithMD2KeyFactory extends DESPBEKeyFactory {
        public PBEWithMD2KeyFactory() {
            super("PBEwithMD2andDES", InterfaceC12916o.f47760d1, 0, 5, 64);
        }
    }

    public static class PBEWithMD5 extends BaseBlockCipher {
        public PBEWithMD5() {
            super(new C12204c(new C7738l()), 0, 0, 64, 8);
        }
    }

    public static class PBEWithMD5KeyFactory extends DESPBEKeyFactory {
        public PBEWithMD5KeyFactory() {
            super("PBEwithMD5andDES", InterfaceC12916o.f47764f1, 0, 0, 64);
        }
    }

    public static class PBEWithSHA1 extends BaseBlockCipher {
        public PBEWithSHA1() {
            super(new C12204c(new C7738l()), 0, 1, 64, 8);
        }
    }

    public static class PBEWithSHA1KeyFactory extends DESPBEKeyFactory {
        public PBEWithSHA1KeyFactory() {
            super("PBEwithSHA1andDES", InterfaceC12916o.f47768h1, 0, 1, 64);
        }
    }

    public static class RFC3211 extends BaseWrapCipher {
        public RFC3211() {
            super(new C7760y(new C7738l(), 1), 8);
        }
    }
}
