package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6477b0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class SHA224 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6477b0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6477b0((C6477b0) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6477b0()));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("HmacSHA224", null);
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSHA224", 224, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33402a = SHA224.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33402a;
            configurableProvider.mo16803e("MessageDigest.SHA-224", str.concat("$Digest"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA224", "SHA-224");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC11575d.f44757d, configurableProvider, "SHA-224");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA224", AbstractC6317a.m14168l(str, "$HashMac", configurableProvider, "Mac.PBEWITHHMACSHA224", "$HashMac"), str.concat("$KeyGenerator"));
            C8783q c8783q = InterfaceC12916o.f47780t1;
            DigestAlgorithmProvider.m16812c("SHA224", configurableProvider, c8783q);
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$KeyFactory", configurableProvider, "SecretKeyFactory.HMACSHA224", "Alg.Alias.SecretKeyFactory."), c8783q, configurableProvider, "HMACSHA224");
        }
    }
}
