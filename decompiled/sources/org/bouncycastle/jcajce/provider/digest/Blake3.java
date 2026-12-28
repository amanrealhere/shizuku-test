package org.bouncycastle.jcajce.provider.digest;

import l00.C6478c;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import p257k3.AbstractC6317a;
import t10.InterfaceC9705c;

/* JADX INFO: loaded from: classes2.dex */
public class Blake3 {

    public static class Blake3_256 extends BCMessageDigest implements Cloneable {
        public Blake3_256() {
            super(new C6478c());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Blake3_256 blake3_256 = (Blake3_256) super.clone();
            blake3_256.f33380a = new C6478c((C6478c) this.f33380a);
            return blake3_256;
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33384a = Blake3.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(f33384a, "$Blake3_256", configurableProvider, "MessageDigest.BLAKE3-256", "Alg.Alias.MessageDigest."), InterfaceC9705c.f40062s, configurableProvider, "BLAKE3-256");
        }
    }
}
