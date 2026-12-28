package org.bouncycastle.jcajce.provider.digest;

import l00.C6494k;
import l00.C6496l;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public class Haraka {

    public static class Digest256 extends BCMessageDigest implements Cloneable {
        public Digest256() {
            super(new C6494k());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest256 digest256 = (Digest256) super.clone();
            digest256.f33380a = new C6494k((C6494k) this.f33380a);
            return digest256;
        }
    }

    public static class Digest512 extends BCMessageDigest implements Cloneable {
        public Digest512() {
            super(new C6496l());
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            Digest512 digest512 = (Digest512) super.clone();
            digest512.f33380a = new C6496l((C6496l) this.f33380a);
            return digest512;
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33387a = Haraka.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            configurableProvider.mo16803e("MessageDigest.HARAKA-512", AbstractC6317a.m14168l(f33387a, "$Digest256", configurableProvider, "MessageDigest.HARAKA-256", "$Digest512"));
        }
    }
}
