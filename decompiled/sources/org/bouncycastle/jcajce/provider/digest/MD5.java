package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6507r;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import p257k3.AbstractC6317a;
import p514vz.InterfaceC10888a;
import p599yz.InterfaceC12916o;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class MD5 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6507r());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6507r((C6507r) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6507r()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACMD5", 128, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33396a = MD5.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33396a;
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Digest", configurableProvider, "MessageDigest.MD5", "Alg.Alias.MessageDigest."), InterfaceC12916o.f47778r1, configurableProvider, "MD5");
            DigestAlgorithmProvider.m16811b(configurableProvider, "MD5", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            DigestAlgorithmProvider.m16812c("MD5", configurableProvider, InterfaceC10888a.f43395a);
        }
    }
}
