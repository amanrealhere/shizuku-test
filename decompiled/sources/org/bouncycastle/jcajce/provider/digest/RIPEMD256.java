package org.bouncycastle.jcajce.provider.digest;

import a00.InterfaceC0005c;
import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6513x;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import p257k3.AbstractC6317a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class RIPEMD256 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6513x());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6513x((C6513x) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6513x()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACRIPEMD256", 256, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33399a = RIPEMD256.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33399a;
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$Digest", configurableProvider, "MessageDigest.RIPEMD256", "Alg.Alias.MessageDigest."), InterfaceC0005c.f10c, configurableProvider, "RIPEMD256");
            DigestAlgorithmProvider.m16811b(configurableProvider, "RIPEMD256", str.concat("$HashMac"), str.concat("$KeyGenerator"));
        }
    }
}
