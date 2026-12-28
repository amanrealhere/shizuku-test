package org.bouncycastle.jcajce.provider.digest;

import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6483e0;
import l00.C6489h0;
import l00.C6499m0;
import l00.C6510u;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import q00.AbstractC8471a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class SHA3 {

    public static class Digest224 extends DigestSHA3 {
        public Digest224() {
            super(224);
        }
    }

    public static class Digest256 extends DigestSHA3 {
        public Digest256() {
            super(256);
        }
    }

    public static class Digest384 extends DigestSHA3 {
        public Digest384() {
            super(384);
        }
    }

    public static class Digest512 extends DigestSHA3 {
        public Digest512() {
            super(512);
        }
    }

    public static class DigestParallelHash extends BCMessageDigest implements Cloneable {
        public DigestParallelHash(int i11, int i12) {
            super(new C6510u(i11, i12));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6510u((C6510u) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class DigestParallelHash128_256 extends DigestParallelHash {
        public DigestParallelHash128_256() {
            super(128, 256);
        }
    }

    public static class DigestParallelHash256_512 extends DigestParallelHash {
        public DigestParallelHash256_512() {
            super(256, 512);
        }
    }

    public static class DigestSHA3 extends BCMessageDigest implements Cloneable {
        public DigestSHA3(int i11) {
            super(new C6483e0(i11));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6483e0((C6483e0) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class DigestSHAKE extends BCMessageDigest implements Cloneable {
        public DigestSHAKE(int i11) {
            super(new C6489h0(i11));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6489h0((C6489h0) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class DigestShake128_256 extends DigestSHAKE {
        public DigestShake128_256() {
            super(128);
        }
    }

    public static class DigestShake256_512 extends DigestSHAKE {
        public DigestShake256_512() {
            super(256);
        }
    }

    public static class DigestTupleHash extends BCMessageDigest implements Cloneable {
        public DigestTupleHash(int i11, int i12) {
            super(new C6499m0(i11, i12));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6499m0((C6499m0) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class DigestTupleHash128_256 extends DigestTupleHash {
        public DigestTupleHash128_256() {
            super(128, 256);
        }
    }

    public static class DigestTupleHash256_512 extends DigestTupleHash {
        public DigestTupleHash256_512() {
            super(256, 512);
        }
    }

    public static class HashMac224 extends HashMacSHA3 {
        public HashMac224() {
            super(224);
        }
    }

    public static class HashMac256 extends HashMacSHA3 {
        public HashMac256() {
            super(256);
        }
    }

    public static class HashMac384 extends HashMacSHA3 {
        public HashMac384() {
            super(384);
        }
    }

    public static class HashMac512 extends HashMacSHA3 {
        public HashMac512() {
            super(512);
        }
    }

    public static class HashMacSHA3 extends BaseMac {
        public HashMacSHA3(int i11) {
            super((InterfaceC5227a0) new C11592b(new C6483e0(i11)));
        }
    }

    public static class KeyFactory224 extends KeyFactorySHA3 {
        public KeyFactory224() {
            super(224, InterfaceC11575d.f44775m);
        }
    }

    public static class KeyFactory256 extends KeyFactorySHA3 {
        public KeyFactory256() {
            super(256, InterfaceC11575d.f44777n);
        }
    }

    public static class KeyFactory384 extends KeyFactorySHA3 {
        public KeyFactory384() {
            super(384, InterfaceC11575d.f44779o);
        }
    }

    public static class KeyFactory512 extends KeyFactorySHA3 {
        public KeyFactory512() {
            super(512, InterfaceC11575d.f44781p);
        }
    }

    public static class KeyFactoryKMAC extends BaseSecretKeyFactory {
        public KeyFactoryKMAC(int i11, C8783q c8783q) {
            super(AbstractC8471a.m17545f(i11, "KMAC"), c8783q);
        }
    }

    public static class KeyFactoryKMAC128 extends KeyFactoryKMAC {
        public KeyFactoryKMAC128() {
            super(128, InterfaceC11575d.f44785r);
        }
    }

    public static class KeyFactoryKMAC256 extends KeyFactoryKMAC {
        public KeyFactoryKMAC256() {
            super(256, InterfaceC11575d.f44787s);
        }
    }

    public static class KeyFactorySHA3 extends BaseSecretKeyFactory {
        public KeyFactorySHA3(int i11, C8783q c8783q) {
            super(AbstractC8471a.m17545f(i11, "HmacSHA3-"), c8783q);
        }
    }

    public static class KeyGenerator224 extends KeyGeneratorSHA3 {
        public KeyGenerator224() {
            super(224);
        }
    }

    public static class KeyGenerator256 extends KeyGeneratorSHA3 {
        public KeyGenerator256() {
            super(256);
        }
    }

    public static class KeyGenerator384 extends KeyGeneratorSHA3 {
        public KeyGenerator384() {
            super(384);
        }
    }

    public static class KeyGenerator512 extends KeyGeneratorSHA3 {
        public KeyGenerator512() {
            super(512);
        }
    }

    public static class KeyGeneratorSHA3 extends BaseKeyGenerator {
        public KeyGeneratorSHA3(int i11) {
            super(AbstractC8471a.m17545f(i11, "HMACSHA3-"), i11, new C5236f());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33404a = SHA3.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33404a;
            configurableProvider.mo16803e("MessageDigest.SHA3-256", AbstractC6317a.m14168l(str, "$Digest224", configurableProvider, "MessageDigest.SHA3-224", "$Digest256"));
            configurableProvider.mo16803e("MessageDigest.SHA3-512", AbstractC6317a.m14168l(str, "$Digest384", configurableProvider, "MessageDigest.SHA3-384", "$Digest512"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC11575d.f44763g, str.concat("$Digest224"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC11575d.f44765h, str.concat("$Digest256"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC11575d.f44767i, str.concat("$Digest384"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC11575d.f44769j, str.concat("$Digest512"));
            configurableProvider.mo16803e("MessageDigest.SHAKE128-256", AbstractC6317a.m14168l(str, "$DigestShake256_512", configurableProvider, "MessageDigest.SHAKE256-512", "$DigestShake128_256"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC11575d.f44773l, str.concat("$DigestShake256_512"));
            configurableProvider.mo16802d("MessageDigest", InterfaceC11575d.f44771k, str.concat("$DigestShake128_256"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHAKE256", "SHAKE256-512");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.SHAKE128", "SHAKE128-256");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA3-224", str.concat("$HashMac224"), str.concat("$KeyGenerator224"));
            C8783q c8783q = InterfaceC11575d.f44775m;
            DigestAlgorithmProvider.m16812c("SHA3-224", configurableProvider, c8783q);
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$KeyFactory224", configurableProvider, "SecretKeyFactory.HMACSHA3-224", "Alg.Alias.SecretKeyFactory."), c8783q, configurableProvider, "HMACSHA3-224");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA3-256", str.concat("$HashMac256"), str.concat("$KeyGenerator256"));
            C8783q c8783q2 = InterfaceC11575d.f44777n;
            DigestAlgorithmProvider.m16812c("SHA3-256", configurableProvider, c8783q2);
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$KeyFactory256", configurableProvider, "SecretKeyFactory.HMACSHA3-256", "Alg.Alias.SecretKeyFactory."), c8783q2, configurableProvider, "HMACSHA3-256");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA3-384", str.concat("$HashMac384"), str.concat("$KeyGenerator384"));
            C8783q c8783q3 = InterfaceC11575d.f44779o;
            DigestAlgorithmProvider.m16812c("SHA3-384", configurableProvider, c8783q3);
            AbstractC6317a.m14179w(AbstractC6317a.m14172p(str, "$KeyFactory384", configurableProvider, "SecretKeyFactory.HMACSHA3-384", "Alg.Alias.SecretKeyFactory."), c8783q3, configurableProvider, "HMACSHA3-384");
            DigestAlgorithmProvider.m16811b(configurableProvider, "SHA3-512", str.concat("$HashMac512"), str.concat("$KeyGenerator512"));
            C8783q c8783q4 = InterfaceC11575d.f44781p;
            DigestAlgorithmProvider.m16812c("SHA3-512", configurableProvider, c8783q4);
            StringBuilder sbM14172p = AbstractC6317a.m14172p(str, "$KeyFactory512", configurableProvider, "SecretKeyFactory.HMACSHA3-512", "Alg.Alias.SecretKeyFactory.");
            sbM14172p.append(c8783q4);
            configurableProvider.mo16803e(sbM14172p.toString(), "HMACSHA3-512");
            String name = KMacSpi.class.getName();
            DigestAlgorithmProvider.m16813d(configurableProvider, "128", name.concat("$KMac128"), str.concat("$KeyGenerator256"));
            C8783q c8783q5 = InterfaceC11575d.f44785r;
            DigestAlgorithmProvider.m16814e("128", configurableProvider, c8783q5);
            C8783q c8783q6 = InterfaceC11575d.f44789t;
            DigestAlgorithmProvider.m16814e("128", configurableProvider, c8783q6);
            StringBuilder sbM14173q = AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$KeyFactoryKMAC128", configurableProvider, "SecretKeyFactory.KMAC128", "Alg.Alias.SecretKeyFactory."), c8783q6, configurableProvider, "KMAC128", "Alg.Alias.SecretKeyFactory."), c8783q5, configurableProvider, "KMAC128", "AlgorithmParameters.");
            sbM14173q.append(c8783q5);
            configurableProvider.mo16803e(sbM14173q.toString(), KMACAlgorithmParameters.class.getName().concat("$KMac128"));
            configurableProvider.mo16803e("AlgorithmParameters." + c8783q6, KMACAlgorithmParameters.class.getName().concat("$KMac128"));
            DigestAlgorithmProvider.m16813d(configurableProvider, "256", name.concat("$KMac256"), str.concat("$KeyGenerator512"));
            C8783q c8783q7 = InterfaceC11575d.f44787s;
            DigestAlgorithmProvider.m16814e("256", configurableProvider, c8783q7);
            C8783q c8783q8 = InterfaceC11575d.f44791u;
            DigestAlgorithmProvider.m16814e("256", configurableProvider, c8783q8);
            StringBuilder sbM14173q2 = AbstractC6317a.m14173q(AbstractC6317a.m14173q(AbstractC6317a.m14172p(str, "$KeyFactoryKMAC256", configurableProvider, "SecretKeyFactory.KMAC256", "Alg.Alias.SecretKeyFactory."), c8783q8, configurableProvider, "KMAC256", "Alg.Alias.SecretKeyFactory."), c8783q7, configurableProvider, "KMAC256", "AlgorithmParameters.");
            sbM14173q2.append(c8783q7);
            configurableProvider.mo16803e(sbM14173q2.toString(), KMACAlgorithmParameters.class.getName().concat("$KMac256"));
            configurableProvider.mo16803e("AlgorithmParameters." + c8783q8, KMACAlgorithmParameters.class.getName().concat("$KMac256"));
            configurableProvider.mo16803e("MessageDigest.TUPLEHASH128-256", AbstractC6317a.m14168l(str, "$DigestTupleHash256_512", configurableProvider, "MessageDigest.TUPLEHASH256-512", "$DigestTupleHash128_256"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.TUPLEHASH256", "TUPLEHASH256-512");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.TUPLEHASH128", "TUPLEHASH128-256");
            configurableProvider.mo16803e("MessageDigest.PARALLELHASH128-256", AbstractC6317a.m14168l(str, "$DigestParallelHash256_512", configurableProvider, "MessageDigest.PARALLELHASH256-512", "$DigestParallelHash128_256"));
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.PARALLELHASH256", "PARALLELHASH256-512");
            configurableProvider.mo16803e("Alg.Alias.MessageDigest.PARALLELHASH128", "PARALLELHASH128-256");
        }
    }
}
