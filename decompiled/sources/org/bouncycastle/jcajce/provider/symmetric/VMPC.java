package org.bouncycastle.jcajce.provider.symmetric;

import h00.C5236f;
import o00.C7741m0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p257k3.AbstractC6317a;
import x00.C11597g;

/* JADX INFO: loaded from: classes2.dex */
public final class VMPC {

    public static class Base extends BaseStreamCipher {
        public Base() {
            super(new C7741m0(), 16, -1, -1);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("VMPC", 128, new C5236f());
        }
    }

    public static class Mac extends BaseMac {
        public Mac() {
            C11597g c11597g = new C11597g();
            c11597g.f44902b = (byte) 0;
            c11597g.f44903c = null;
            c11597g.f44904d = (byte) 0;
            super(c11597g);
        }
    }

    public static class Mappings extends AlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33624a = VMPC.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33624a;
            configurableProvider.mo16803e("KeyGenerator.VMPC", AbstractC6317a.m14168l(str, "$Base", configurableProvider, "Cipher.VMPC", "$KeyGen"));
            configurableProvider.mo16803e("Mac.VMPCMAC", str.concat("$Mac"));
            configurableProvider.mo16803e("Alg.Alias.Mac.VMPC", "VMPCMAC");
            configurableProvider.mo16803e("Alg.Alias.Mac.VMPC-MAC", "VMPCMAC");
        }
    }
}
