package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import c10.AbstractC1333b;
import c10.C1365l1;
import c10.C1368m1;
import c10.C1371n1;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import f00.C4469b;
import h00.AbstractC5254o;
import h00.C5250m;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import p410qz.C8799v0;
import p599yz.InterfaceC12916o;
import q00.C8488r;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: c */
    public static final C4469b f33252c = new C4469b(InterfaceC12916o.f47729N0, C8799v0.f36735b);

    /* JADX INFO: renamed from: d */
    public static final C4469b f33253d = new C4469b(InterfaceC12916o.f47745V0);

    /* JADX INFO: renamed from: e */
    public static final BigInteger f33254e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a */
    public final C8488r f33255a;

    /* JADX INFO: renamed from: b */
    public final C4469b f33256b;

    public static class PSS extends KeyPairGeneratorSpi {
        public PSS() {
            super("RSASSA-PSS", KeyPairGeneratorSpi.f33253d);
        }
    }

    public KeyPairGeneratorSpi() {
        this("RSA", f33252c);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        C5250m c5250mMo2526u = this.f33255a.mo2526u();
        C1368m1 c1368m1 = (C1368m1) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1371n1 c1371n1 = (C1371n1) ((AbstractC1333b) c5250mMo2526u.f24429b);
        C4469b c4469b = this.f33256b;
        return new KeyPair(new BCRSAPublicKey(c4469b, c1368m1), new BCRSAPrivateCrtKey(c4469b, c1371n1));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        this.f33255a.mo2525K(new C1365l1(f33254e, secureRandom, i11, PrimeCertaintyCalculator.m16761a(i11)));
    }

    public KeyPairGeneratorSpi(String str, C4469b c4469b) {
        super(str);
        this.f33256b = c4469b;
        C8488r c8488r = new C8488r();
        this.f33255a = c8488r;
        c8488r.mo2525K(new C1365l1(f33254e, AbstractC5254o.m12722b(), SpenSettingSelectionInfo.FIND_TYPE_TABLE, PrimeCertaintyCalculator.m16761a(SpenSettingSelectionInfo.FIND_TYPE_TABLE)));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof RSAKeyGenParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a RSAKeyGenParameterSpec");
        }
        RSAKeyGenParameterSpec rSAKeyGenParameterSpec = (RSAKeyGenParameterSpec) algorithmParameterSpec;
        this.f33255a.mo2525K(new C1365l1(rSAKeyGenParameterSpec.getPublicExponent(), secureRandom, rSAKeyGenParameterSpec.getKeysize(), PrimeCertaintyCalculator.m16761a(SpenSettingSelectionInfo.FIND_TYPE_TABLE)));
    }
}
