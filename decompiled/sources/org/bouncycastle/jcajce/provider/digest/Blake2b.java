package org.bouncycastle.jcajce.provider.digest;

import com.samsung.android.ocr.MOCRLang;
import l00.C6474a;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import p257k3.AbstractC6317a;
import t10.InterfaceC9705c;

/* JADX INFO: loaded from: classes2.dex */
public class Blake2b {

    public static class Blake2b160 extends BCMessageDigest implements Cloneable {
        public Blake2b160() {
            super(new C6474a(MOCRLang.GURMUKHI));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2b160 blake2b160 = (Blake2b160) super.clone();
            blake2b160.f33380a = new C6474a((C6474a) this.f33380a);
            return blake2b160;
        }
    }

    public static class Blake2b256 extends BCMessageDigest implements Cloneable {
        public Blake2b256() {
            super(new C6474a(256));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2b256 blake2b256 = (Blake2b256) super.clone();
            blake2b256.f33380a = new C6474a((C6474a) this.f33380a);
            return blake2b256;
        }
    }

    public static class Blake2b384 extends BCMessageDigest implements Cloneable {
        public Blake2b384() {
            super(new C6474a(384));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2b384 blake2b384 = (Blake2b384) super.clone();
            blake2b384.f33380a = new C6474a((C6474a) this.f33380a);
            return blake2b384;
        }
    }

    public static class Blake2b512 extends BCMessageDigest implements Cloneable {
        public Blake2b512() {
            super(new C6474a(512));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake2b512 blake2b512 = (Blake2b512) super.clone();
            blake2b512.f33380a = new C6474a((C6474a) this.f33380a);
            return blake2b512;
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33382a = Blake2b.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33382a;
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2b512", configurableProvider, "MessageDigest.BLAKE2B-512", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40057n, configurableProvider, "BLAKE2B-512");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2b384", configurableProvider, "MessageDigest.BLAKE2B-384", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40056m, configurableProvider, "BLAKE2B-384");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2b256", configurableProvider, "MessageDigest.BLAKE2B-256", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40055l, configurableProvider, "BLAKE2B-256");
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Blake2b160", configurableProvider, "MessageDigest.BLAKE2B-160", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40054k, configurableProvider, "BLAKE2B-160");
        }
    }
}
