package org.bouncycastle.jcajce.provider.symmetric;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.C5236f;
import o00.C7737k0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import v30.C10679t;

/* JADX INFO: loaded from: classes2.dex */
public final class Threefish {

    public static class AlgParams_1024 extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Threefish-1024 IV";
        }
    }

    public static class AlgParams_256 extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Threefish-256 IV";
        }
    }

    public static class AlgParams_512 extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "Threefish-512 IV";
        }
    }

    public static class CMAC_1024 extends BaseMac {
        public CMAC_1024() {
            super(new C10679t(new C7737k0(SpenSettingSelectionInfo.FIND_TYPE_FORMULA)));
        }
    }

    public static class CMAC_256 extends BaseMac {
        public CMAC_256() {
            super(new C10679t(new C7737k0(256)));
        }
    }

    public static class CMAC_512 extends BaseMac {
        public CMAC_512() {
            super(new C10679t(new C7737k0(512)));
        }
    }

    public static class ECB_1024 extends BaseBlockCipher {
        public ECB_1024() {
            super(new C7737k0(SpenSettingSelectionInfo.FIND_TYPE_FORMULA));
        }
    }

    public static class ECB_256 extends BaseBlockCipher {
        public ECB_256() {
            super(new C7737k0(256));
        }
    }

    public static class ECB_512 extends BaseBlockCipher {
        public ECB_512() {
            super(new C7737k0(512));
        }
    }

    public static class KeyGen_1024 extends BaseKeyGenerator {
        public KeyGen_1024() {
            super("Threefish-1024", SpenSettingSelectionInfo.FIND_TYPE_FORMULA, new C5236f());
        }
    }

    public static class KeyGen_256 extends BaseKeyGenerator {
        public KeyGen_256() {
            super("Threefish-256", 256, new C5236f());
        }
    }

    public static class KeyGen_512 extends BaseKeyGenerator {
        public KeyGen_512() {
            super("Threefish-512", 512, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33622a = Threefish.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33622a;
            configurableProvider.mo16803e("Mac.Threefish-512CMAC", AbstractC6317a.m14168l(str, "$CMAC_256", configurableProvider, "Mac.Threefish-256CMAC", "$CMAC_512"));
            configurableProvider.mo16803e("Cipher.Threefish-256", AbstractC6317a.m14168l(str, "$CMAC_1024", configurableProvider, "Mac.Threefish-1024CMAC", "$ECB_256"));
            configurableProvider.mo16803e("Cipher.Threefish-1024", AbstractC6317a.m14168l(str, "$ECB_512", configurableProvider, "Cipher.Threefish-512", "$ECB_1024"));
            configurableProvider.mo16803e("KeyGenerator.Threefish-512", AbstractC6317a.m14168l(str, "$KeyGen_256", configurableProvider, "KeyGenerator.Threefish-256", "$KeyGen_512"));
            configurableProvider.mo16803e("AlgorithmParameters.Threefish-256", AbstractC6317a.m14168l(str, "$KeyGen_1024", configurableProvider, "KeyGenerator.Threefish-1024", "$AlgParams_256"));
            configurableProvider.mo16803e("AlgorithmParameters.Threefish-1024", AbstractC6317a.m14168l(str, "$AlgParams_512", configurableProvider, "AlgorithmParameters.Threefish-512", "$AlgParams_1024"));
        }
    }
}
