package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.AbstractC6502o;
import l00.C6481d0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import p257k3.AbstractC6317a;
import p403qr.C8626f1;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class SHA384 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6481d0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6481d0((C6481d0) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6481d0()));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("HmacSHA384", null);
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSHA384", 384, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33405a = SHA384.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33405a;
            configurableProvider.mo16803e("MessageDigest.SHA-384", str.concat("$Digest"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA384", "SHA-384");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC11575d.f44753b, configurableProvider, "SHA-384");
            configurableProvider.mo16803e("Mac.PBEWITHHMACSHA384", AbstractC6317a.m14168l(str, "$OldSHA384", configurableProvider, "Mac.OLDHMACSHA384", "$HashMac"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA384", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            C8783q c8783q = InterfaceC12916o.f47782v1;
            DigestAlgorithmProvider.m16812c("SHA384", configurableProvider, c8783q);
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$KeyFactory", configurableProvider, "SecretKeyFactory.HMACSHA384", "Alg.Alias.SecretKeyFactory."), c8783q, configurableProvider, "HMACSHA384");
        }
    }

    public static class OldSHA384 extends BaseMac {
        public OldSHA384() {
            super(new C8626f1((AbstractC6502o) new C6481d0()));
        }
    }
}
