package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import androidx.datastore.preferences.protobuf.C0371k;
import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1369n;
import c10.C1372o;
import c10.C1375p;
import c10.C1378q;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import h00.C5250m;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.util.Hashtable;
import l00.C6479c0;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import q00.C8478h;
import q00.C8479i;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: f */
    public static final Hashtable f32931f = new Hashtable();

    /* JADX INFO: renamed from: g */
    public static final Object f32932g = new Object();

    /* JADX INFO: renamed from: a */
    public C1369n f32933a;

    /* JADX INFO: renamed from: b */
    public final C8478h f32934b;

    /* JADX INFO: renamed from: c */
    public int f32935c;

    /* JADX INFO: renamed from: d */
    public SecureRandom f32936d;

    /* JADX INFO: renamed from: e */
    public boolean f32937e;

    public KeyPairGeneratorSpi() {
        super("DSA");
        this.f32934b = new C8478h();
        this.f32935c = SpenSettingSelectionInfo.FIND_TYPE_TABLE;
        this.f32936d = AbstractC5254o.m12722b();
        this.f32937e = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        C8479i c8479i;
        int i11;
        if (!this.f32937e) {
            Integer numValueOf = Integer.valueOf(this.f32935c);
            Hashtable hashtable = f32931f;
            if (hashtable.containsKey(numValueOf)) {
                this.f32933a = (C1369n) hashtable.get(numValueOf);
            } else {
                synchronized (f32932g) {
                    try {
                        if (hashtable.containsKey(numValueOf)) {
                            this.f32933a = (C1369n) hashtable.get(numValueOf);
                        } else {
                            int iM16761a = PrimeCertaintyCalculator.m16761a(this.f32935c);
                            int i12 = this.f32935c;
                            if (i12 == 1024) {
                                c8479i = new C8479i();
                                if (AbstractC1068h.m2669c("org.bouncycastle.dsa.FIPS186-2for1024bits")) {
                                    i11 = this.f32935c;
                                    c8479i.m17592c(i11, iM16761a, this.f32936d);
                                } else {
                                    c8479i.m17593d(new C0371k(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, MOCRLang.GURMUKHI, iM16761a, this.f32936d));
                                }
                            } else if (i12 > 1024) {
                                C0371k c0371k = new C0371k(i12, 256, iM16761a, this.f32936d);
                                c8479i = new C8479i(new C6479c0());
                                c8479i.m17593d(c0371k);
                            } else {
                                c8479i = new C8479i();
                                i11 = this.f32935c;
                                c8479i.m17592c(i11, iM16761a, this.f32936d);
                            }
                            C1369n c1369n = new C1369n(this.f32936d, c8479i.m17591a());
                            this.f32933a = c1369n;
                            hashtable.put(numValueOf, c1369n);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f32934b.mo2525K(this.f32933a);
            this.f32937e = true;
        }
        C5250m c5250mMo2526u = this.f32934b.mo2526u();
        C1378q c1378q = (C1378q) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1375p c1375p = (C1375p) ((AbstractC1333b) c5250mMo2526u.f24429b);
        BCDSAPublicKey bCDSAPublicKey = new BCDSAPublicKey();
        bCDSAPublicKey.f32922a = c1378q.f5599c;
        C1372o c1372o = (C1372o) c1378q.f220b;
        if (c1372o != null) {
            bCDSAPublicKey.f32924c = new DSAParameterSpec(c1372o.f5585c, c1372o.f5584b, c1372o.f5583a);
        } else {
            bCDSAPublicKey.f32924c = null;
        }
        bCDSAPublicKey.f32923b = c1378q;
        BCDSAPrivateKey bCDSAPrivateKey = new BCDSAPrivateKey();
        bCDSAPrivateKey.f32921c = new PKCS12BagAttributeCarrierImpl();
        bCDSAPrivateKey.f32919a = c1375p.f5589c;
        C1372o c1372o2 = (C1372o) c1375p.f220b;
        bCDSAPrivateKey.f32920b = new DSAParameterSpec(c1372o2.f5585c, c1372o2.f5584b, c1372o2.f5583a);
        return new KeyPair(bCDSAPublicKey, bCDSAPrivateKey);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        boolean z9;
        if (i11 < 512 || i11 > 4096 || ((i11 < 1024 && i11 % 64 != 0) || (i11 >= 1024 && i11 % SpenSettingSelectionInfo.FIND_TYPE_FORMULA != 0))) {
            throw new InvalidParameterException("strength must be from 512 - 4096 and a multiple of 1024 above 1024");
        }
        DSAParameterSpec dSAParameterSpecMo16809d = BouncyCastleProvider.f33728c.mo16809d(i11);
        if (dSAParameterSpecMo16809d != null) {
            C1369n c1369n = new C1369n(secureRandom, new C1372o(dSAParameterSpecMo16809d.getP(), dSAParameterSpecMo16809d.getQ(), dSAParameterSpecMo16809d.getG()));
            this.f32933a = c1369n;
            this.f32934b.mo2525K(c1369n);
            z9 = true;
        } else {
            this.f32935c = i11;
            this.f32936d = secureRandom;
            z9 = false;
        }
        this.f32937e = z9;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DSAParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a DSAParameterSpec");
        }
        DSAParameterSpec dSAParameterSpec = (DSAParameterSpec) algorithmParameterSpec;
        C1369n c1369n = new C1369n(secureRandom, new C1372o(dSAParameterSpec.getP(), dSAParameterSpec.getQ(), dSAParameterSpec.getG()));
        this.f32933a = c1369n;
        this.f32934b.mo2525K(c1369n);
        this.f32937e = true;
    }
}
