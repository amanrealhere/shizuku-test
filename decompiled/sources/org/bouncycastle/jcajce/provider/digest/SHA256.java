package org.bouncycastle.jcajce.provider.digest;

import com.samsung.android.security.keystore.AttestationUtils;
import h00.C5236f;
import h00.InterfaceC5227a0;
import h00.InterfaceC5263v;
import l00.C6479c0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class SHA256 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6479c0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            InterfaceC5263v interfaceC5263v = this.f33380a;
            if (!(interfaceC5263v instanceof C6479c0)) {
                throw new IllegalArgumentException("receiver digest not available for input type ".concat(interfaceC5263v != null ? interfaceC5263v.getClass().getName() : "null"));
            }
            digest.f33380a = new C6479c0((C6479c0) interfaceC5263v);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6479c0()));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("HmacSHA256", null);
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSHA256", 256, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33403a = SHA256.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33403a;
            configurableProvider.mo16803e("MessageDigest.SHA-256", str.concat("$Digest"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA256", AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            StringBuilder sb2 = new StringBuilder("Alg.Alias.MessageDigest.");
            C8783q c8783q = InterfaceC11575d.f44751a;
            AbstractC6317a.m14179w(sb2, c8783q, configurableProvider, AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHHMACSHA256", str.concat("$PBEWithMacKeyFactory"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHHMACSHA-256", "PBEWITHHMACSHA256");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory." + c8783q, "PBEWITHHMACSHA256");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA256", AbstractC6317a.m14168l(str, "$HashMac", configurableProvider, "Mac.PBEWITHHMACSHA256", "$HashMac"), str.concat("$KeyGenerator"));
            C8783q c8783q2 = InterfaceC12916o.f47781u1;
            DigestAlgorithmProvider.m16812c("SHA256", configurableProvider, c8783q2);
            DigestAlgorithmProvider.m16812c("SHA256", configurableProvider, c8783q);
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$KeyFactory", configurableProvider, "SecretKeyFactory.HMACSHA256", "Alg.Alias.SecretKeyFactory."), c8783q2, configurableProvider, "HMACSHA256");
        }
    }

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
        public PBEWithMacKeyFactory() {
            super("PBEwithHmacSHA256", null, false, 2, 4, 256, 0);
        }
    }
}
