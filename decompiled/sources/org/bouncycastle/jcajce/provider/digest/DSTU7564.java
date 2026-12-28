package org.bouncycastle.jcajce.provider.digest;

import b00.InterfaceC0970e;
import h00.C5236f;
import l00.C6482e;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import p257k3.AbstractC6317a;
import x00.C11591a;

/* JADX INFO: loaded from: classes2.dex */
public class DSTU7564 {

    public static class Digest256 extends DigestDSTU7564 {
        public Digest256() {
            super(256);
        }
    }

    public static class Digest384 extends DigestDSTU7564 {
        public Digest384() {
            super(384);
        }
    }

    public static class Digest512 extends DigestDSTU7564 {
        public Digest512() {
            super(512);
        }
    }

    public static class DigestDSTU7564 extends BCMessageDigest implements Cloneable {
        public DigestDSTU7564(int i11) {
            super(new C6482e(i11));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6482e((C6482e) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class HashMac256 extends BaseMac {
        public HashMac256() {
            super(new C11591a(256));
        }
    }

    public static class HashMac384 extends BaseMac {
        public HashMac384() {
            super(new C11591a(384));
        }
    }

    public static class HashMac512 extends BaseMac {
        public HashMac512() {
            super(new C11591a(512));
        }
    }

    public static class KeyGenerator256 extends BaseKeyGenerator {
        public KeyGenerator256() {
            super("HMACDSTU7564-256", 256, new C5236f());
        }
    }

    public static class KeyGenerator384 extends BaseKeyGenerator {
        public KeyGenerator384() {
            super("HMACDSTU7564-384", 384, new C5236f());
        }
    }

    public static class KeyGenerator512 extends BaseKeyGenerator {
        public KeyGenerator512() {
            super("HMACDSTU7564-512", 512, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33385a = DSTU7564.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33385a;
            configurableProvider.mo16803e("MessageDigest.DSTU7564-384", AbstractC6317a.m14168l(str, "$Digest256", configurableProvider, "MessageDigest.DSTU7564-256", "$Digest384"));
            configurableProvider.mo16803e("MessageDigest.DSTU7564-512", str.concat("$Digest512"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC0970e.f4068c, str.concat("$Digest256"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC0970e.f4069d, str.concat("$Digest384"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC0970e.f4070e, str.concat("$Digest512"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "DSTU7564-256", str.concat("$HashMac256"), str.concat("$KeyGenerator256"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "DSTU7564-384", str.concat("$HashMac384"), str.concat("$KeyGenerator384"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "DSTU7564-512", str.concat("$HashMac512"), str.concat("$KeyGenerator512"));
            DigestAlgorithmProvider.m16812c("DSTU7564-256", configurableProvider, InterfaceC0970e.f4071f);
            DigestAlgorithmProvider.m16812c("DSTU7564-384", configurableProvider, InterfaceC0970e.f4072g);
            DigestAlgorithmProvider.m16812c("DSTU7564-512", configurableProvider, InterfaceC0970e.f4073h);
        }
    }
}
