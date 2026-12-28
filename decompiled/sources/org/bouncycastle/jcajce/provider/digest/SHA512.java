package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.AbstractC6502o;
import l00.C6485f0;
import l00.C6487g0;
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
public class SHA512 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6485f0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6485f0((C6485f0) this.f33380a);
            return digest;
        }
    }

    public static class DigestT extends BCMessageDigest implements Cloneable {
        public DigestT(int i11) {
            super(new C6487g0(i11, 0));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            DigestT digestT = (DigestT) super.clone();
            digestT.f33380a = new C6487g0((C6487g0) this.f33380a);
            return digestT;
        }
    }

    public static class DigestT224 extends DigestT {
        public DigestT224() {
            super(224);
        }
    }

    public static class DigestT256 extends DigestT {
        public DigestT256() {
            super(256);
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6485f0()));
        }
    }

    public static class HashMacT224 extends BaseMac {
        public HashMacT224() {
            super((InterfaceC5227a0) new C11592b(new C6487g0(224, 0)));
        }
    }

    public static class HashMacT256 extends BaseMac {
        public HashMacT256() {
            super((InterfaceC5227a0) new C11592b(new C6487g0(256, 0)));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("HmacSHA512", null);
        }
    }

    public static class KeyFactory224 extends BaseSecretKeyFactory {
        public KeyFactory224() {
            super("HmacSHA512/224", null);
        }
    }

    public static class KeyFactory256 extends BaseSecretKeyFactory {
        public KeyFactory256() {
            super("HmacSHA512/256", null);
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSHA512", 512, new C5236f());
        }
    }

    public static class KeyGeneratorT224 extends BaseKeyGenerator {
        public KeyGeneratorT224() {
            super("HMACSHA512/224", 224, new C5236f());
        }
    }

    public static class KeyGeneratorT256 extends BaseKeyGenerator {
        public KeyGeneratorT256() {
            super("HMACSHA512/256", 256, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33406a = SHA512.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33406a;
            configurableProvider.mo16803e("MessageDigest.SHA-512", str.concat("$Digest"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA512", "SHA-512");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC11575d.f44755c, configurableProvider, "SHA-512");
            configurableProvider.mo16803e("MessageDigest.SHA-512/224", str.concat("$DigestT224"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA512/224", "SHA-512/224");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA512224", "SHA-512/224");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA-512(224)", "SHA-512/224");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA512(224)", "SHA-512/224");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC11575d.f44759e, configurableProvider, "SHA-512/224");
            configurableProvider.mo16803e("MessageDigest.SHA-512/256", str.concat("$DigestT256"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA512/256", "SHA-512/256");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA512256", "SHA-512/256");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA-512(256)", "SHA-512/256");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHA512(256)", "SHA-512/256");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC11575d.f44761f, configurableProvider, "SHA-512/256");
            configurableProvider.mo16803e("Mac.PBEWITHHMACSHA512", AbstractC6317a.m14168l(str, "$OldSHA512", configurableProvider, "Mac.OLDHMACSHA512", "$HashMac"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA512", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            C8783q c8783q = InterfaceC12916o.f47783w1;
            DigestAlgorithmProvider.m16812c("SHA512", configurableProvider, c8783q);
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA512/224", str.concat("$HashMacT224"), str.concat("$KeyGeneratorT224"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA512/256", str.concat("$HashMacT256"), str.concat("$KeyGeneratorT256"));
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$KeyFactory", configurableProvider, "SecretKeyFactory.HMACSHA512", "Alg.Alias.SecretKeyFactory."), c8783q, configurableProvider, "HMACSHA512");
            configurableProvider.mo16803e("SecretKeyFactory.HMACSHA512/224", str.concat("$KeyFactory224"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.HMACSHA512(224)", "HMACSHA512/224");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.SecretKeyFactory."), InterfaceC12916o.f47784x1, configurableProvider, "HMACSHA512/224");
            configurableProvider.mo16803e("SecretKeyFactory.HMACSHA512/256", str.concat("$KeyFactory256"));
            configurableProvider.mo16803e("Alg.Alias.SecretKeyFactory.HMACSHA512(256)", "HMACSHA512/256");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.SecretKeyFactory."), InterfaceC12916o.f47785y1, configurableProvider, "HMACSHA512/256");
        }
    }

    public static class OldSHA512 extends BaseMac {
        public OldSHA512() {
            super(new C8626f1((AbstractC6502o) new C6485f0()));
        }
    }
}
