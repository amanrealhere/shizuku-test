package org.bouncycastle.jcajce.provider.digest;

import a00.InterfaceC0005c;
import com.samsung.android.ocr.MOCRLang;
import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6512w;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p257k3.AbstractC6317a;
import p514vz.InterfaceC10888a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class RIPEMD160 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6512w());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6512w((C6512w) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6512w()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACRIPEMD160", MOCRLang.GURMUKHI, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33398a = RIPEMD160.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33398a;
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Digest", configurableProvider, "MessageDigest.RIPEMD160", "Alg.Alias.MessageDigest."), InterfaceC0005c.f8a, configurableProvider, "RIPEMD160");
            DigestAlgorithmProvider.m16811b(configurableProvider, "RIPEMD160", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            DigestAlgorithmProvider.m16812c("RIPEMD160", configurableProvider, InterfaceC10888a.f43398d);
            configurableProvider.mo16803e("Mac.PBEWITHHMACRIPEMD160", AbstractC6317a.m14168l(str, "$PBEWithHmacKeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHHMACRIPEMD160", "$PBEWithHmac"));
        }
    }

    public static class PBEWithHmac extends BaseMac {
        public PBEWithHmac() {
            super(new C11592b(new C6512w()));
        }
    }

    public static class PBEWithHmacKeyFactory extends PBESecretKeyFactory {
        public PBEWithHmacKeyFactory() {
            super("PBEwithHmacRIPEMD160", null, false, 2, 2, MOCRLang.GURMUKHI, 0);
        }
    }
}
