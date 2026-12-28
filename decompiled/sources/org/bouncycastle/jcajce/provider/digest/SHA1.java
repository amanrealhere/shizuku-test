package org.bouncycastle.jcajce.provider.digest;

import com.samsung.android.ocr.MOCRLang;
import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6475a0;
import l00.C6515z;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p514vz.InterfaceC10888a;
import p599yz.InterfaceC12916o;
import w10.InterfaceC10920b;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class SHA1 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6515z());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6515z((C6515z) this.f33380a);
            return digest;
        }
    }

    public static class DigestInterleave extends BCMessageDigest implements Cloneable {
        public DigestInterleave() {
            super(new C6475a0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            DigestInterleave digestInterleave = (DigestInterleave) super.clone();
            digestInterleave.f33380a = new C6475a0((C6475a0) this.f33380a);
            return digestInterleave;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6515z()));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("HmacSHA1", null);
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSHA1", MOCRLang.GURMUKHI, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33401a = SHA1.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33401a;
            configurableProvider.mo16803e("MessageDigest.SHA-1", str.concat("$Digest"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA1", "SHA-1");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA", "SHA-1");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.MessageDigest.");
            C8783q c8783q = InterfaceC10920b.f43526f;
            AbstractC6317a.m14179w(sb2, c8783q, configurableProvider, "SHA-1");
            configurableProvider.mo16803e("MessageDigest.SHA1-INTERLEAVE", str.concat("$DigestInterleave"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA-1-INTERLEAVE", "SHA1-INTERLEAVE");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA1", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            C8783q c8783q2 = InterfaceC12916o.f47779s1;
            DigestAlgorithmProvider.m16812c("SHA1", configurableProvider, c8783q2);
            DigestAlgorithmProvider.m16812c("SHA1", configurableProvider, InterfaceC10888a.f43396b);
            configurableProvider.mo16803e("Mac.PBEWITHHMACSHA1", AbstractC6317a.m14168l(str, "$SHA1Mac", configurableProvider, "Mac.PBEWITHHMACSHA", "$SHA1Mac"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.PBEWITHHMACSHA", "PBEWITHHMACSHA1");
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory." + c8783q, "PBEWITHHMACSHA1");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.Mac."), c8783q, configurableProvider, "PBEWITHHMACSHA");
            configurableProvider.mo16803e("SecretKeyFactory.HMACSHA1", AbstractC6317a.m14168l(str, "$PBEWithMacKeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHHMACSHA1", "$KeyFactory"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory." + c8783q2, "HMACSHA1");
        }
    }

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
        public PBEWithMacKeyFactory() {
            super("PBEwithHmacSHA1", null, false, 2, 1, MOCRLang.GURMUKHI, 0);
        }
    }

    public static class SHA1Mac extends BaseMac {
        public SHA1Mac() {
            super((InterfaceC5227a0) new C11592b(new C6515z()));
        }
    }
}
