package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import b50.AbstractC1062b;
import c10.AbstractC1333b;
import c10.C1340d0;
import c10.C1346f0;
import c10.C1349g0;
import c10.C1352h0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import h00.C5250m;
import h20.C5291h;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p359ow.C8055d;
import q00.AbstractC8477g;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public C1340d0 f33126a;

    /* JADX INFO: renamed from: b */
    public final C8055d f33127b;

    /* JADX INFO: renamed from: c */
    public int f33128c;

    /* JADX INFO: renamed from: d */
    public final int f33129d;

    /* JADX INFO: renamed from: e */
    public SecureRandom f33130e;

    /* JADX INFO: renamed from: f */
    public boolean f33131f;

    public KeyPairGeneratorSpi() {
        super("ElGamal");
        this.f33127b = new C8055d();
        this.f33128c = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        this.f33129d = 20;
        this.f33130e = AbstractC5254o.m12722b();
        this.f33131f = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        boolean z9 = this.f33131f;
        C8055d c8055d = this.f33127b;
        if (!z9) {
            DHParameterSpec dHParameterSpecMo16810e = BouncyCastleProvider.f33728c.mo16810e(this.f33128c);
            if (dHParameterSpecMo16810e != null) {
                this.f33126a = new C1340d0(this.f33130e, new C1346f0(dHParameterSpecMo16810e.getL(), dHParameterSpecMo16810e.getP(), dHParameterSpecMo16810e.getG()));
            } else {
                int i11 = this.f33128c;
                SecureRandom secureRandom = this.f33130e;
                this.f33126a = new C1340d0(secureRandom, new C1346f0(0, AbstractC8477g.m17589a(i11, this.f33129d, secureRandom)[0], AbstractC1062b.f4801c));
            }
            c8055d.mo2525K(this.f33126a);
            this.f33131f = true;
        }
        C5250m c5250mMo2526u = c8055d.mo2526u();
        C1352h0 c1352h0 = (C1352h0) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1349g0 c1349g0 = (C1349g0) ((AbstractC1333b) c5250mMo2526u.f24429b);
        BCElGamalPublicKey bCElGamalPublicKey = new BCElGamalPublicKey();
        bCElGamalPublicKey.f33120a = c1352h0.f5528c;
        C1346f0 c1346f0 = c1352h0.f5514b;
        bCElGamalPublicKey.f33121b = new C5291h(c1346f0.f5519b, c1346f0.f5518a);
        BCElGamalPrivateKey bCElGamalPrivateKey = new BCElGamalPrivateKey();
        bCElGamalPrivateKey.f33119c = new PKCS12BagAttributeCarrierImpl();
        bCElGamalPrivateKey.f33117a = c1349g0.f5524c;
        C1346f0 c1346f1 = c1349g0.f5514b;
        bCElGamalPrivateKey.f33118b = new C5291h(c1346f1.f5519b, c1346f1.f5518a);
        return new KeyPair(bCElGamalPublicKey, bCElGamalPrivateKey);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        this.f33128c = i11;
        this.f33130e = secureRandom;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        C1340d0 c1340d0;
        boolean z9 = algorithmParameterSpec instanceof C5291h;
        if (!z9 && !(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec or an ElGamalParameterSpec");
        }
        if (z9) {
            C5291h c5291h = (C5291h) algorithmParameterSpec;
            c1340d0 = new C1340d0(secureRandom, new C1346f0(0, c5291h.f24528a, c5291h.f24529b));
        } else {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
            c1340d0 = new C1340d0(secureRandom, new C1346f0(dHParameterSpec.getL(), dHParameterSpec.getP(), dHParameterSpec.getG()));
        }
        this.f33126a = c1340d0;
        this.f33127b.mo2525K(this.f33126a);
        this.f33131f = true;
    }
}
