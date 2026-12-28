package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6500n;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import p257k3.AbstractC6317a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class Keccak {

    public static class Digest224 extends DigestKeccak {
        public Digest224() {
            super(224);
        }
    }

    public static class Digest256 extends DigestKeccak {
        public Digest256() {
            super(256);
        }
    }

    public static class Digest288 extends DigestKeccak {
        public Digest288() {
            super(288);
        }
    }

    public static class Digest384 extends DigestKeccak {
        public Digest384() {
            super(384);
        }
    }

    public static class Digest512 extends DigestKeccak {
        public Digest512() {
            super(512);
        }
    }

    public static class DigestKeccak extends BCMessageDigest implements Cloneable {
        public DigestKeccak(int i11) {
            super(new C6500n(i11));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6500n((C6500n) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class HashMac224 extends BaseMac {
        public HashMac224() {
            super((InterfaceC5227a0) new C11592b(new C6500n(224)));
        }
    }

    public static class HashMac256 extends BaseMac {
        public HashMac256() {
            super((InterfaceC5227a0) new C11592b(new C6500n(256)));
        }
    }

    public static class HashMac288 extends BaseMac {
        public HashMac288() {
            super((InterfaceC5227a0) new C11592b(new C6500n(288)));
        }
    }

    public static class HashMac384 extends BaseMac {
        public HashMac384() {
            super((InterfaceC5227a0) new C11592b(new C6500n(384)));
        }
    }

    public static class HashMac512 extends BaseMac {
        public HashMac512() {
            super((InterfaceC5227a0) new C11592b(new C6500n(512)));
        }
    }

    public static class KeyGenerator224 extends BaseKeyGenerator {
        public KeyGenerator224() {
            super("HMACKECCAK224", 224, new C5236f());
        }
    }

    public static class KeyGenerator256 extends BaseKeyGenerator {
        public KeyGenerator256() {
            super("HMACKECCAK256", 256, new C5236f());
        }
    }

    public static class KeyGenerator288 extends BaseKeyGenerator {
        public KeyGenerator288() {
            super("HMACKECCAK288", 288, new C5236f());
        }
    }

    public static class KeyGenerator384 extends BaseKeyGenerator {
        public KeyGenerator384() {
            super("HMACKECCAK384", 384, new C5236f());
        }
    }

    public static class KeyGenerator512 extends BaseKeyGenerator {
        public KeyGenerator512() {
            super("HMACKECCAK512", 512, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33393a = Keccak.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33393a;
            configurableProvider.mo16803e("MessageDigest.KECCAK-288", AbstractC6317a.m14168l(str, "$Digest224", configurableProvider, "MessageDigest.KECCAK-224", "$Digest288"));
            configurableProvider.mo16803e("MessageDigest.KECCAK-384", AbstractC6317a.m14168l(str, "$Digest256", configurableProvider, "MessageDigest.KECCAK-256", "$Digest384"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "KECCAK224", AbstractC6317a.m14168l(str, "$Digest512", configurableProvider, "MessageDigest.KECCAK-512", "$HashMac224"), str.concat("$KeyGenerator224"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "KECCAK256", str.concat("$HashMac256"), str.concat("$KeyGenerator256"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "KECCAK288", str.concat("$HashMac288"), str.concat("$KeyGenerator288"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "KECCAK384", str.concat("$HashMac384"), str.concat("$KeyGenerator384"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "KECCAK512", str.concat("$HashMac512"), str.concat("$KeyGenerator512"));
        }
    }
}
