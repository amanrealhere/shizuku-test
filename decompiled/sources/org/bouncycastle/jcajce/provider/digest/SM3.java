package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6491i0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import p257k3.AbstractC6317a;
import uz.InterfaceC10491b;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class SM3 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new C6491i0());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest digest = (Digest) super.clone();
            digest.f33380a = new C6491i0((C6491i0) this.f33380a);
            return digest;
        }
    }

    public static class HashMac extends BaseMac {
        public HashMac() {
            super((InterfaceC5227a0) new C11592b(new C6491i0()));
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACSM3", 256, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33407a = SM3.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33407a;
            configurableProvider.mo16803e("MessageDigest.SM3", str.concat("$Digest"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SM3", "SM3");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.1.2.156.197.1.401", "SM3");
            AbstractC6317a.m14179w(new StringBuilder("Alg.Alias.MessageDigest."), InterfaceC10491b.f41969u, configurableProvider, "SM3");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SM3", str.concat("$HashMac"), str.concat("$KeyGenerator"));
            DigestAlgorithmProvider.m16812c("SM3", configurableProvider, InterfaceC10491b.f41970v);
        }
    }
}
