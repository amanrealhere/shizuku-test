package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6484f;
import l00.C6488h;
import l00.C6490i;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import tz.InterfaceC9928a;
import x00.C11592b;
import x10.InterfaceC11602a;

/* JADX INFO: loaded from: classes2.dex */
public class GOST3411 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6484f());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6484f((C6484f) this.f33380a);
            return digest;
        }
    }

    public static class Digest2012_256 extends BCMessageDigest implements Cloneable {
        public Digest2012_256() {
            super(new C6488h());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest2012_256 digest2012_256 = (Digest2012_256) super.clone();
            digest2012_256.f33380a = new C6488h((C6488h) this.f33380a);
            return digest2012_256;
        }
    }

    public static class Digest2012_512 extends BCMessageDigest implements Cloneable {
        public Digest2012_512() {
            super(new C6490i());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest2012_512 digest2012_512 = (Digest2012_512) super.clone();
            digest2012_512.f33380a = new C6490i((C6490i) this.f33380a);
            return digest2012_512;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6484f()));
        }
    }

    public static class HashMac2012_256 extends BaseMac {
        public HashMac2012_256() {
            super((InterfaceC5227a0) new C11592b(new C6488h()));
        }
    }

    public static class HashMac2012_512 extends BaseMac {
        public HashMac2012_512() {
            super((InterfaceC5227a0) new C11592b(new C6490i()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACGOST3411", 256, new C5236f());
        }
    }

    public static class KeyGenerator2012_256 extends BaseKeyGenerator {
        public KeyGenerator2012_256() {
            super("HMACGOST3411", 256, new C5236f());
        }
    }

    public static class KeyGenerator2012_512 extends BaseKeyGenerator {
        public KeyGenerator2012_512() {
            super("HMACGOST3411", 512, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33386a = GOST3411.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33386a;
            configurableProvider.mo16803e("MessageDigest.GOST3411", str.concat("$Digest"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.GOST", "GOST3411");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.GOST-3411", "GOST3411");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.MessageDigest.");
            C8783q c8783q = InterfaceC9928a.f40633a;
            AbstractC6317a.m14179w(sb2, c8783q, configurableProvider, "GOST3411");
            DigestAlgorithmProvider.m16811b(configurableProvider, "GOST3411", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            DigestAlgorithmProvider.m16812c("GOST3411", configurableProvider, c8783q);
            configurableProvider.mo16803e("MessageDigest.GOST3411-2012-256", str.concat("$Digest2012_256"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.GOST-2012-256", "GOST3411-2012-256");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.GOST-3411-2012-256", "GOST3411-2012-256");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC11602a.f44918a, configurableProvider, "GOST3411-2012-256");
            DigestAlgorithmProvider.m16811b(configurableProvider, "GOST3411-2012-256", str.concat("$HashMac2012_256"), str.concat("$KeyGenerator2012_256"));
            DigestAlgorithmProvider.m16812c("GOST3411-2012-256", configurableProvider, InterfaceC11602a.f44920c);
            configurableProvider.mo16803e("MessageDigest.GOST3411-2012-512", str.concat("$Digest2012_512"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.GOST-2012-512", "GOST3411-2012-512");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.GOST-3411-2012-512", "GOST3411-2012-512");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC11602a.f44919b, configurableProvider, "GOST3411-2012-512");
            DigestAlgorithmProvider.m16811b(configurableProvider, "GOST3411-2012-512", str.concat("$HashMac2012_512"), str.concat("$KeyGenerator2012_512"));
            DigestAlgorithmProvider.m16812c("GOST3411-2012-512", configurableProvider, InterfaceC11602a.f44921d);
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$PBEWithMacKeyFactory", configurableProvider, "SecretKeyFactory.PBEWITHHMACGOST3411", "Alg.Alias.SecretKeyFactory."), c8783q, configurableProvider, "PBEWITHHMACGOST3411");
        }
    }

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
        public PBEWithMacKeyFactory() {
            super("PBEwithHmacGOST3411", null, false, 2, 6, 256, 0);
        }
    }
}
