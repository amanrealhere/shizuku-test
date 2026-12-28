package org.bouncycastle.jcajce.provider.digest;

import com.samsung.android.ocr.MOCRLang;
import l00.C6476b;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import p257k3.AbstractC6317a;
import t10.InterfaceC9705c;

/* JADX INFO: loaded from: classes2.dex */
public class Blake2s {

    public static class Blake2s128 extends BCMessageDigest implements Cloneable {
        public Blake2s128() {
            super(new C6476b(128));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2s128 blake2s128 = (Blake2s128) super.clone();
            blake2s128.f33380a = new C6476b((C6476b) this.f33380a);
            return blake2s128;
        }
    }

    public static class Blake2s160 extends BCMessageDigest implements Cloneable {
        public Blake2s160() {
            super(new C6476b(MOCRLang.GURMUKHI));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2s160 blake2s160 = (Blake2s160) super.clone();
            blake2s160.f33380a = new C6476b((C6476b) this.f33380a);
            return blake2s160;
        }
    }

    public static class Blake2s224 extends BCMessageDigest implements Cloneable {
        public Blake2s224() {
            super(new C6476b(224));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2s224 blake2s224 = (Blake2s224) super.clone();
            blake2s224.f33380a = new C6476b((C6476b) this.f33380a);
            return blake2s224;
        }
    }

    public static class Blake2s256 extends BCMessageDigest implements Cloneable {
        public Blake2s256() {
            super(new C6476b(256));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2s256 blake2s256 = (Blake2s256) super.clone();
            blake2s256.f33380a = new C6476b((C6476b) this.f33380a);
            return blake2s256;
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33383a = Blake2s.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33383a;
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2s256", configurableProvider, "MessageDigest.BLAKE2S-256", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40061r, configurableProvider, "BLAKE2S-256");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2s224", configurableProvider, "MessageDigest.BLAKE2S-224", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40060q, configurableProvider, "BLAKE2S-224");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2s160", configurableProvider, "MessageDigest.BLAKE2S-160", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40059p, configurableProvider, "BLAKE2S-160");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2s128", configurableProvider, "MessageDigest.BLAKE2S-128", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40058o, configurableProvider, "BLAKE2S-128");
        }
    }
}
