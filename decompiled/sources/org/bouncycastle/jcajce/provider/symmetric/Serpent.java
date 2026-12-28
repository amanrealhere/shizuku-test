package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5234e;
import h00.C5236f;
import h00.InterfaceC5232d;
import o00.C7727f0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p005a4.C0099k;
import p10.InterfaceC8104a;
import p257k3.AbstractC6317a;
import q00.C8474d;
import x00.C11594d;
import y00.C12204c;
import y00.C12206e;
import y00.C12214m;
import y00.C12222u;

/* JADX INFO: loaded from: classes2.dex */
public final class Serpent {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Serpent IV";
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super((InterfaceC5232d) new C12204c(new C7727f0(0)), true, 128);
        }
    }

    public static class CBC128 extends BaseBlockCipher {
        public CBC128() {
            super(128, new C12204c(new C7727f0(0)));
        }
    }

    public static class CBC192 extends BaseBlockCipher {
        public CBC192() {
            super(192, new C12204c(new C7727f0(0)));
        }
    }

    public static class CBC256 extends BaseBlockCipher {
        public CBC256() {
            super(256, new C12204c(new C7727f0(0)));
        }
    }

    public static class CFB extends BaseBlockCipher {
        public CFB() {
            super(new C5234e(new C12206e(new C7727f0(0), 128)), true, 128);
        }
    }

    public static class CFB128 extends BaseBlockCipher {
        public CFB128() {
            super(128, new C5234e(new C12206e(new C7727f0(0), 128)));
        }
    }

    public static class CFB192 extends BaseBlockCipher {
        public CFB192() {
            super(192, new C5234e(new C12206e(new C7727f0(0), 128)));
        }
    }

    public static class CFB256 extends BaseBlockCipher {
        public CFB256() {
            super(256, new C5234e(new C12206e(new C7727f0(0), 128)));
        }
    }

    public static class ECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Serpent$ECB$1 */
        public class C79471 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7727f0(0);
            }
        }

        public ECB() {
            super(new C79471());
        }
    }

    public static class ECB128 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Serpent$ECB128$1 */
        public class C79481 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7727f0(0);
            }
        }

        public ECB128() {
            super(128, new C79481());
        }
    }

    public static class ECB192 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Serpent$ECB192$1 */
        public class C79491 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7727f0(0);
            }
        }

        public ECB192() {
            super(192, new C79491());
        }
    }

    public static class ECB256 extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Serpent$ECB256$1 */
        public class C79501 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7727f0(0);
            }
        }

        public ECB256() {
            super(256, new C79501());
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Serpent", 192, new C5236f());
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33615a = Serpent.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33615a;
            configurableProvider.mo16803e("KeyGenerator.Serpent", AbstractC6317a.m14168l(str, "$ECB", configurableProvider, "Cipher.Serpent", "$KeyGen"));
            configurableProvider.mo16803e("Cipher.Tnepres", AbstractC6317a.m14168l(str, "$AlgParams", configurableProvider, "AlgorithmParameters.Serpent", "$TECB"));
            configurableProvider.mo16803e("AlgorithmParameters.Tnepres", AbstractC6317a.m14168l(str, "$TKeyGen", configurableProvider, "KeyGenerator.Tnepres", "$TAlgParams"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34274c, str.concat("$ECB128"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34278g, str.concat("$ECB192"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34282k, str.concat("$ECB256"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34275d, str.concat("$CBC128"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34279h, str.concat("$CBC192"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34283l, str.concat("$CBC256"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34277f, str.concat("$CFB128"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34281j, str.concat("$CFB192"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34285n, str.concat("$CFB256"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34276e, str.concat("$OFB128"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34280i, str.concat("$OFB192"));
            configurableProvider.mo16802d("Cipher", InterfaceC8104a.f34284m, str.concat("$OFB256"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "SERPENT", str.concat("$SerpentGMAC"), str.concat("$KeyGen"));
            SymmetricAlgorithmProvider.m16883c(configurableProvider, "TNEPRES", str.concat("$TSerpentGMAC"), str.concat("$TKeyGen"));
            SymmetricAlgorithmProvider.m16884d(configurableProvider, "SERPENT", str.concat("$Poly1305"), str.concat("$Poly1305KeyGen"));
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            super(new C5234e(new C12222u(new C7727f0(0), 128)), true, 128);
        }
    }

    public static class OFB128 extends BaseBlockCipher {
        public OFB128() {
            super(128, new C5234e(new C12222u(new C7727f0(0), 128)));
        }
    }

    public static class OFB192 extends BaseBlockCipher {
        public OFB192() {
            super(192, new C5234e(new C12222u(new C7727f0(0), 128)));
        }
    }

    public static class OFB256 extends BaseBlockCipher {
        public OFB256() {
            super(256, new C5234e(new C12222u(new C7727f0(0), 128)));
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new C11594d(new C7727f0(0)));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-Serpent", 256, new C8474d(1));
        }
    }

    public static class SerpentGMAC extends BaseMac {
        public SerpentGMAC() {
            super(new C0099k(C12214m.m21755p(new C7727f0(0))));
        }
    }

    public static class TAlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Tnepres IV";
        }
    }

    public static class TECB extends BaseBlockCipher {

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.Serpent$TECB$1 */
        public class C79511 implements BlockCipherProvider {
            @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
            public final InterfaceC5232d get() {
                return new C7727f0(1);
            }
        }

        public TECB() {
            super(new C79511());
        }
    }

    public static class TKeyGen extends BaseKeyGenerator {
        public TKeyGen() {
            super("Tnepres", 192, new C5236f());
        }
    }

    public static class TSerpentGMAC extends BaseMac {
        public TSerpentGMAC() {
            super(new C0099k(C12214m.m21755p(new C7727f0(1))));
        }
    }
}
