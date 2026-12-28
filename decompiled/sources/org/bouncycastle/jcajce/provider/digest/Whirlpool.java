package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6505p0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import r10.InterfaceC8823a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class Whirlpool {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6505p0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6505p0((C6505p0) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6505p0()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACWHIRLPOOL", 512, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33410a = Whirlpool.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33410a;
            configurableProvider.mo16803e("MessageDigest.WHIRLPOOL", str.concat("$Digest"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC8823a.f36792c, str.concat("$Digest"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "WHIRLPOOL", str.concat("$HashMac"), str.concat("$KeyGenerator"));
        }
    }
}
