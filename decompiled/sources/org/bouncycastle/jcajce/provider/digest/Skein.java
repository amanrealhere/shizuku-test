package org.bouncycastle.jcajce.provider.digest;

import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.C5236f;
import h00.InterfaceC5227a0;
import l00.C6493j0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import p004a3.AbstractC0073a;
import p20.C8114d;
import p257k3.AbstractC6317a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class Skein {

    public static class DigestSkein1024 extends BCMessageDigest implements Cloneable {
        public DigestSkein1024(int i11) {
            super(new C6493j0(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, i11));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6493j0((C6493j0) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class DigestSkein256 extends BCMessageDigest implements Cloneable {
        public DigestSkein256(int i11) {
            super(new C6493j0(256, i11));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6493j0((C6493j0) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class DigestSkein512 extends BCMessageDigest implements Cloneable {
        public DigestSkein512(int i11) {
            super(new C6493j0(512, i11));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public final Object clone() {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.f33380a = new C6493j0((C6493j0) this.f33380a);
            return bCMessageDigest;
        }
    }

    public static class Digest_1024_1024 extends DigestSkein1024 {
        public Digest_1024_1024() {
            super(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
        }
    }

    public static class Digest_1024_384 extends DigestSkein1024 {
        public Digest_1024_384() {
            super(384);
        }
    }

    public static class Digest_1024_512 extends DigestSkein1024 {
        public Digest_1024_512() {
            super(512);
        }
    }

    public static class Digest_256_128 extends DigestSkein256 {
        public Digest_256_128() {
            super(128);
        }
    }

    public static class Digest_256_160 extends DigestSkein256 {
        public Digest_256_160() {
            super(MOCRLang.GURMUKHI);
        }
    }

    public static class Digest_256_224 extends DigestSkein256 {
        public Digest_256_224() {
            super(224);
        }
    }

    public static class Digest_256_256 extends DigestSkein256 {
        public Digest_256_256() {
            super(256);
        }
    }

    public static class Digest_512_128 extends DigestSkein512 {
        public Digest_512_128() {
            super(128);
        }
    }

    public static class Digest_512_160 extends DigestSkein512 {
        public Digest_512_160() {
            super(MOCRLang.GURMUKHI);
        }
    }

    public static class Digest_512_224 extends DigestSkein512 {
        public Digest_512_224() {
            super(224);
        }
    }

    public static class Digest_512_256 extends DigestSkein512 {
        public Digest_512_256() {
            super(256);
        }
    }

    public static class Digest_512_384 extends DigestSkein512 {
        public Digest_512_384() {
            super(384);
        }
    }

    public static class Digest_512_512 extends DigestSkein512 {
        public Digest_512_512() {
            super(512);
        }
    }

    public static class HMacKeyGenerator_1024_1024 extends BaseKeyGenerator {
        public HMacKeyGenerator_1024_1024() {
            super("HMACSkein-1024-1024", SpenSettingSelectionInfo.FIND_TYPE_FORMULA, new C5236f());
        }
    }

    public static class HMacKeyGenerator_1024_384 extends BaseKeyGenerator {
        public HMacKeyGenerator_1024_384() {
            super("HMACSkein-1024-384", 384, new C5236f());
        }
    }

    public static class HMacKeyGenerator_1024_512 extends BaseKeyGenerator {
        public HMacKeyGenerator_1024_512() {
            super("HMACSkein-1024-512", 512, new C5236f());
        }
    }

    public static class HMacKeyGenerator_256_128 extends BaseKeyGenerator {
        public HMacKeyGenerator_256_128() {
            super("HMACSkein-256-128", 128, new C5236f());
        }
    }

    public static class HMacKeyGenerator_256_160 extends BaseKeyGenerator {
        public HMacKeyGenerator_256_160() {
            super("HMACSkein-256-160", MOCRLang.GURMUKHI, new C5236f());
        }
    }

    public static class HMacKeyGenerator_256_224 extends BaseKeyGenerator {
        public HMacKeyGenerator_256_224() {
            super("HMACSkein-256-224", 224, new C5236f());
        }
    }

    public static class HMacKeyGenerator_256_256 extends BaseKeyGenerator {
        public HMacKeyGenerator_256_256() {
            super("HMACSkein-256-256", 256, new C5236f());
        }
    }

    public static class HMacKeyGenerator_512_128 extends BaseKeyGenerator {
        public HMacKeyGenerator_512_128() {
            super("HMACSkein-512-128", 128, new C5236f());
        }
    }

    public static class HMacKeyGenerator_512_160 extends BaseKeyGenerator {
        public HMacKeyGenerator_512_160() {
            super("HMACSkein-512-160", MOCRLang.GURMUKHI, new C5236f());
        }
    }

    public static class HMacKeyGenerator_512_224 extends BaseKeyGenerator {
        public HMacKeyGenerator_512_224() {
            super("HMACSkein-512-224", 224, new C5236f());
        }
    }

    public static class HMacKeyGenerator_512_256 extends BaseKeyGenerator {
        public HMacKeyGenerator_512_256() {
            super("HMACSkein-512-256", 256, new C5236f());
        }
    }

    public static class HMacKeyGenerator_512_384 extends BaseKeyGenerator {
        public HMacKeyGenerator_512_384() {
            super("HMACSkein-512-384", 384, new C5236f());
        }
    }

    public static class HMacKeyGenerator_512_512 extends BaseKeyGenerator {
        public HMacKeyGenerator_512_512() {
            super("HMACSkein-512-512", 512, new C5236f());
        }
    }

    public static class HashMac_1024_1024 extends BaseMac {
        public HashMac_1024_1024() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, SpenSettingSelectionInfo.FIND_TYPE_FORMULA)));
        }
    }

    public static class HashMac_1024_384 extends BaseMac {
        public HashMac_1024_384() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 384)));
        }
    }

    public static class HashMac_1024_512 extends BaseMac {
        public HashMac_1024_512() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 512)));
        }
    }

    public static class HashMac_256_128 extends BaseMac {
        public HashMac_256_128() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(256, 128)));
        }
    }

    public static class HashMac_256_160 extends BaseMac {
        public HashMac_256_160() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(256, MOCRLang.GURMUKHI)));
        }
    }

    public static class HashMac_256_224 extends BaseMac {
        public HashMac_256_224() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(256, 224)));
        }
    }

    public static class HashMac_256_256 extends BaseMac {
        public HashMac_256_256() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(256, 256)));
        }
    }

    public static class HashMac_512_128 extends BaseMac {
        public HashMac_512_128() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(512, 128)));
        }
    }

    public static class HashMac_512_160 extends BaseMac {
        public HashMac_512_160() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(512, MOCRLang.GURMUKHI)));
        }
    }

    public static class HashMac_512_224 extends BaseMac {
        public HashMac_512_224() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(512, 224)));
        }
    }

    public static class HashMac_512_256 extends BaseMac {
        public HashMac_512_256() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(512, 256)));
        }
    }

    public static class HashMac_512_384 extends BaseMac {
        public HashMac_512_384() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(512, 384)));
        }
    }

    public static class HashMac_512_512 extends BaseMac {
        public HashMac_512_512() {
            super((InterfaceC5227a0) new C11592b(new C6493j0(512, 512)));
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {

        /* JADX INFO: renamed from: a */
        public static final String f33408a = Skein.class.getName();

        /* JADX INFO: renamed from: f */
        public static void m16817f(ConfigurableProvider configurableProvider, int i11, int i12) {
            String strM14163g = AbstractC6317a.m14163g(i11, i12, "Skein-MAC-", "-");
            StringBuilder sb2 = new StringBuilder();
            String str = f33408a;
            sb2.append(str);
            sb2.append("$SkeinMac_");
            sb2.append(i11);
            sb2.append("_");
            sb2.append(i12);
            configurableProvider.mo16803e("Mac." + strM14163g, sb2.toString());
            configurableProvider.mo16803e(AbstractC0073a.m156h(i11, i12, "/", new StringBuilder("Alg.Alias.Mac.Skein-MAC")), strM14163g);
            configurableProvider.mo16803e("KeyGenerator." + strM14163g, str + "$SkeinMacKeyGenerator_" + i11 + "_" + i12);
            configurableProvider.mo16803e("Alg.Alias.KeyGenerator.Skein-MAC" + i11 + "/" + i12, strM14163g);
        }

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String str = f33408a;
            configurableProvider.mo16803e("MessageDigest.Skein-256-160", AbstractC6317a.m14168l(str, "$Digest_256_128", configurableProvider, "MessageDigest.Skein-256-128", "$Digest_256_160"));
            configurableProvider.mo16803e("MessageDigest.Skein-256-256", AbstractC6317a.m14168l(str, "$Digest_256_224", configurableProvider, "MessageDigest.Skein-256-224", "$Digest_256_256"));
            configurableProvider.mo16803e("MessageDigest.Skein-512-160", AbstractC6317a.m14168l(str, "$Digest_512_128", configurableProvider, "MessageDigest.Skein-512-128", "$Digest_512_160"));
            configurableProvider.mo16803e("MessageDigest.Skein-512-256", AbstractC6317a.m14168l(str, "$Digest_512_224", configurableProvider, "MessageDigest.Skein-512-224", "$Digest_512_256"));
            configurableProvider.mo16803e("MessageDigest.Skein-512-512", AbstractC6317a.m14168l(str, "$Digest_512_384", configurableProvider, "MessageDigest.Skein-512-384", "$Digest_512_512"));
            configurableProvider.mo16803e("MessageDigest.Skein-1024-512", AbstractC6317a.m14168l(str, "$Digest_1024_384", configurableProvider, "MessageDigest.Skein-1024-384", "$Digest_1024_512"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-256-128", AbstractC6317a.m14168l(str, "$Digest_1024_1024", configurableProvider, "MessageDigest.Skein-1024-1024", "$HashMac_256_128"), str.concat("$HMacKeyGenerator_256_128"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-256-160", str.concat("$HashMac_256_160"), str.concat("$HMacKeyGenerator_256_160"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-256-224", str.concat("$HashMac_256_224"), str.concat("$HMacKeyGenerator_256_224"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-256-256", str.concat("$HashMac_256_256"), str.concat("$HMacKeyGenerator_256_256"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-512-128", str.concat("$HashMac_512_128"), str.concat("$HMacKeyGenerator_512_128"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-512-160", str.concat("$HashMac_512_160"), str.concat("$HMacKeyGenerator_512_160"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-512-224", str.concat("$HashMac_512_224"), str.concat("$HMacKeyGenerator_512_224"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-512-256", str.concat("$HashMac_512_256"), str.concat("$HMacKeyGenerator_512_256"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-512-384", str.concat("$HashMac_512_384"), str.concat("$HMacKeyGenerator_512_384"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-512-512", str.concat("$HashMac_512_512"), str.concat("$HMacKeyGenerator_512_512"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-1024-384", str.concat("$HashMac_1024_384"), str.concat("$HMacKeyGenerator_1024_384"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-1024-512", str.concat("$HashMac_1024_512"), str.concat("$HMacKeyGenerator_1024_512"));
            DigestAlgorithmProvider.m16811b(configurableProvider, "Skein-1024-1024", str.concat("$HashMac_1024_1024"), str.concat("$HMacKeyGenerator_1024_1024"));
            m16817f(configurableProvider, 256, 128);
            m16817f(configurableProvider, 256, MOCRLang.GURMUKHI);
            m16817f(configurableProvider, 256, 224);
            m16817f(configurableProvider, 256, 256);
            m16817f(configurableProvider, 512, 128);
            m16817f(configurableProvider, 512, MOCRLang.GURMUKHI);
            m16817f(configurableProvider, 512, 224);
            m16817f(configurableProvider, 512, 256);
            m16817f(configurableProvider, 512, 384);
            m16817f(configurableProvider, 512, 512);
            m16817f(configurableProvider, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 384);
            m16817f(configurableProvider, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 512);
            m16817f(configurableProvider, SpenSettingSelectionInfo.FIND_TYPE_FORMULA, SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
        }
    }

    public static class SkeinMacKeyGenerator_1024_1024 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_1024_1024() {
            super("Skein-MAC-1024-1024", SpenSettingSelectionInfo.FIND_TYPE_FORMULA, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_1024_384 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_1024_384() {
            super("Skein-MAC-1024-384", 384, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_1024_512 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_1024_512() {
            super("Skein-MAC-1024-512", 512, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_256_128 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_256_128() {
            super("Skein-MAC-256-128", 128, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_256_160 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_256_160() {
            super("Skein-MAC-256-160", MOCRLang.GURMUKHI, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_256_224 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_256_224() {
            super("Skein-MAC-256-224", 224, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_256_256 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_256_256() {
            super("Skein-MAC-256-256", 256, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_512_128 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_512_128() {
            super("Skein-MAC-512-128", 128, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_512_160 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_512_160() {
            super("Skein-MAC-512-160", MOCRLang.GURMUKHI, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_512_224 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_512_224() {
            super("Skein-MAC-512-224", 224, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_512_256 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_512_256() {
            super("Skein-MAC-512-256", 256, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_512_384 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_512_384() {
            super("Skein-MAC-512-384", 384, new C5236f());
        }
    }

    public static class SkeinMacKeyGenerator_512_512 extends BaseKeyGenerator {
        public SkeinMacKeyGenerator_512_512() {
            super("Skein-MAC-512-512", 512, new C5236f());
        }
    }

    public static class SkeinMac_1024_1024 extends BaseMac {
        public SkeinMac_1024_1024() {
            super(new C8114d(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, SpenSettingSelectionInfo.FIND_TYPE_FORMULA));
        }
    }

    public static class SkeinMac_1024_384 extends BaseMac {
        public SkeinMac_1024_384() {
            super(new C8114d(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 384));
        }
    }

    public static class SkeinMac_1024_512 extends BaseMac {
        public SkeinMac_1024_512() {
            super(new C8114d(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, 512));
        }
    }

    public static class SkeinMac_256_128 extends BaseMac {
        public SkeinMac_256_128() {
            super(new C8114d(256, 128));
        }
    }

    public static class SkeinMac_256_160 extends BaseMac {
        public SkeinMac_256_160() {
            super(new C8114d(256, MOCRLang.GURMUKHI));
        }
    }

    public static class SkeinMac_256_224 extends BaseMac {
        public SkeinMac_256_224() {
            super(new C8114d(256, 224));
        }
    }

    public static class SkeinMac_256_256 extends BaseMac {
        public SkeinMac_256_256() {
            super(new C8114d(256, 256));
        }
    }

    public static class SkeinMac_512_128 extends BaseMac {
        public SkeinMac_512_128() {
            super(new C8114d(512, 128));
        }
    }

    public static class SkeinMac_512_160 extends BaseMac {
        public SkeinMac_512_160() {
            super(new C8114d(512, MOCRLang.GURMUKHI));
        }
    }

    public static class SkeinMac_512_224 extends BaseMac {
        public SkeinMac_512_224() {
            super(new C8114d(512, 224));
        }
    }

    public static class SkeinMac_512_256 extends BaseMac {
        public SkeinMac_512_256() {
            super(new C8114d(512, 256));
        }
    }

    public static class SkeinMac_512_384 extends BaseMac {
        public SkeinMac_512_384() {
            super(new C8114d(512, 384));
        }
    }

    public static class SkeinMac_512_512 extends BaseMac {
        public SkeinMac_512_512() {
            super(new C8114d(512, 512));
        }
    }
}
