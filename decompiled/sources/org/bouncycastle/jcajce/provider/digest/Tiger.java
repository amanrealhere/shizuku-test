package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6497l0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p257k3.AbstractC6317a;
import p514vz.InterfaceC10888a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class Tiger {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6497l0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6497l0((C6497l0) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6497l0()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACTIGER", 192, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33409a = Tiger.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33409a;
            configurableProvider.mo16803e("MessageDigest.Tiger", AbstractC6317a.m14168l(str, "$Digest", configurableProvider, "MessageDigest.TIGER", "$Digest"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "TIGER", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            DigestAlgorithmProvider.m16812c("TIGER", configurableProvider, InterfaceC10888a.f43397c);
            configurableProvider.mo16803e("SecretKeyFactory.PBEWITHHMACTIGER", str.concat("$PBEWithMacKeyFactory"));
        }
    }

    public static class PBEWithHashMac extends BaseMac {
        public PBEWithHashMac() {
            super(new C11592b(new C6497l0()));
        }
    }

    public static class PBEWithMacKeyFactory extends PBESecretKeyFactory {
        public PBEWithMacKeyFactory() {
            super("PBEwithHmacTiger", null, false, 2, 3, 192, 0);
        }
    }

    public static class TigerHmac extends BaseMac {
        public TigerHmac() {
            super((InterfaceC5227a0) new C11592b(new C6497l0()));
        }
    }
}
