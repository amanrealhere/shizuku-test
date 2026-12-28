package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b50.AbstractC1062b;
import c10.AbstractC1333b;
import c10.C1351h;
import c10.C1357j;
import c10.C1360k;
import c10.C1363l;
import c20.C1492d;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import h00.C5250m;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p359ow.C8056e;
import q00.AbstractC8477g;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: f */
    public static final Hashtable f32909f = new Hashtable();

    /* JADX INFO: renamed from: g */
    public static final Object f32910g = new Object();

    /* JADX INFO: renamed from: a */
    public C1351h f32911a;

    /* JADX INFO: renamed from: b */
    public final C8056e f32912b;

    /* JADX INFO: renamed from: c */
    public int f32913c;

    /* JADX INFO: renamed from: d */
    public SecureRandom f32914d;

    /* JADX INFO: renamed from: e */
    public boolean f32915e;

    public KeyPairGeneratorSpi() {
        super("DH");
        this.f32912b = new C8056e((char) 0, 3);
        this.f32913c = SpenSettingSelectionInfo.FIND_TYPE_TABLE;
        this.f32914d = AbstractC5254o.m12722b();
        this.f32915e = false;
    }

    /* JADX INFO: renamed from: a */
    public static C1351h m16663a(SecureRandom secureRandom, DHParameterSpec dHParameterSpec) {
        if (dHParameterSpec instanceof C1492d) {
            return new C1351h(((C1492d) dHParameterSpec).m3339a(), secureRandom);
        }
        return new C1351h(new C1357j(dHParameterSpec.getL(), dHParameterSpec.getP(), dHParameterSpec.getG()), secureRandom);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        C1351h c1351hM16663a;
        if (!this.f32915e) {
            Integer numValueOf = Integer.valueOf(this.f32913c);
            Hashtable hashtable = f32909f;
            if (hashtable.containsKey(numValueOf)) {
                c1351hM16663a = (C1351h) hashtable.get(numValueOf);
            } else {
                DHParameterSpec dHParameterSpecMo16810e = BouncyCastleProvider.f33728c.mo16810e(this.f32913c);
                if (dHParameterSpecMo16810e != null) {
                    c1351hM16663a = m16663a(this.f32914d, dHParameterSpecMo16810e);
                } else {
                    synchronized (f32910g) {
                        try {
                            if (hashtable.containsKey(numValueOf)) {
                                this.f32911a = (C1351h) hashtable.get(numValueOf);
                            } else {
                                int i11 = this.f32913c;
                                int iM16761a = PrimeCertaintyCalculator.m16761a(i11);
                                SecureRandom secureRandom = this.f32914d;
                                BigInteger[] bigIntegerArrM17589a = AbstractC8477g.m17589a(i11, iM16761a, secureRandom);
                                BigInteger bigInteger = bigIntegerArrM17589a[0];
                                BigInteger bigInteger2 = bigIntegerArrM17589a[1];
                                BigInteger bigInteger3 = AbstractC1062b.f4801c;
                                C1351h c1351h = new C1351h(new C1357j(bigInteger, bigInteger3, bigInteger2, MOCRLang.GURMUKHI, 0, bigInteger3, null), secureRandom);
                                this.f32911a = c1351h;
                                hashtable.put(numValueOf, c1351h);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                this.f32912b.mo2525K(this.f32911a);
                this.f32915e = true;
            }
            this.f32911a = c1351hM16663a;
            this.f32912b.mo2525K(this.f32911a);
            this.f32915e = true;
        }
        C5250m c5250mMo2526u = this.f32912b.mo2526u();
        C1363l c1363l = (C1363l) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1360k c1360k = (C1360k) ((AbstractC1333b) c5250mMo2526u.f24429b);
        BCDHPublicKey bCDHPublicKey = new BCDHPublicKey();
        bCDHPublicKey.f32888a = c1363l.f5563c;
        bCDHPublicKey.f32890c = new C1492d(c1363l.f5531b);
        bCDHPublicKey.f32889b = c1363l;
        BCDHPrivateKey bCDHPrivateKey = new BCDHPrivateKey();
        bCDHPrivateKey.f32887d = new PKCS12BagAttributeCarrierImpl();
        bCDHPrivateKey.f32884a = c1360k.f5557c;
        bCDHPrivateKey.f32885b = new C1492d(c1360k.f5531b);
        return new KeyPair(bCDHPublicKey, bCDHPrivateKey);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        this.f32913c = i11;
        this.f32914d = secureRandom;
        this.f32915e = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec");
        }
        try {
            C1351h c1351hM16663a = m16663a(secureRandom, (DHParameterSpec) algorithmParameterSpec);
            this.f32911a = c1351hM16663a;
            this.f32912b.mo2525K(c1351hM16663a);
            this.f32915e = true;
        } catch (IllegalArgumentException e2) {
            throw new InvalidAlgorithmParameterException(e2.getMessage(), e2);
        }
    }
}
