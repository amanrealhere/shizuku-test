package org.bouncycastle.jcajce.provider.symmetric;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.C5236f;
import o00.C7750r;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public final class HC256 {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "HC256 IV";
        }
    }

    public static class Base extends BaseStreamCipher {
        public Base() {
            C7750r c7750r = new C7750r(3);
            c7750r.f32451e = new int[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
            c7750r.f32452f = new int[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
            c7750r.f32453s = 0;
            c7750r.f32450d = new byte[4];
            c7750r.f32445H = 0;
            super(c7750r, 32, -1, -1);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("HC256", 256, new C5236f());
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33580a = HC256.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33580a;
            configurableProvider.mo16803e("KeyGenerator.HC256", AbstractC6317a.m14168l(str, "$Base", configurableProvider, "Cipher.HC256", "$KeyGen"));
            configurableProvider.mo16803e("AlgorithmParameters.HC256", str.concat("$AlgParams"));
        }
    }
}
