package org.bouncycastle.jcajce.provider.asymmetric.gost;

import c10.AbstractC1333b;
import c10.C1367m0;
import c10.C1370n0;
import c10.C1373o0;
import c10.C1376p0;
import h00.AbstractC5254o;
import h00.C5250m;
import h20.C5292i;
import h20.C5294k;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p359ow.C8056e;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {

    /* JADX INFO: renamed from: a */
    public final C8056e f33162a;

    /* JADX INFO: renamed from: b */
    public C5292i f33163b;

    /* JADX INFO: renamed from: c */
    public boolean f33164c;

    public KeyPairGeneratorSpi() {
        super("GOST3410");
        this.f33162a = new C8056e((char) 0, 4);
        this.f33164c = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m16709a(C5292i c5292i, SecureRandom secureRandom) {
        C5294k c5294k = c5292i.f24530a;
        BigInteger bigInteger = c5294k.f24538a;
        C1370n0 c1370n0 = new C1370n0(bigInteger, c5294k.f24539b, c5294k.f24540c);
        C1367m0 c1367m0 = new C1367m0(bigInteger.bitLength() - 1, secureRandom);
        c1367m0.f5569c = c1370n0;
        this.f33162a.mo2525K(c1367m0);
        this.f33164c = true;
        this.f33163b = c5292i;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        if (!this.f33164c) {
            m16709a(new C5292i(InterfaceC9928a.f40648p.m18019E(), InterfaceC9928a.f40647o.m18019E(), null), AbstractC5254o.m12722b());
        }
        C5250m c5250mMo2526u = this.f33162a.mo2526u();
        C1376p0 c1376p0 = (C1376p0) ((AbstractC1333b) c5250mMo2526u.f24428a);
        C1373o0 c1373o0 = (C1373o0) ((AbstractC1333b) c5250mMo2526u.f24429b);
        C5292i c5292i = this.f33163b;
        BCGOST3410PublicKey bCGOST3410PublicKey = new BCGOST3410PublicKey();
        bCGOST3410PublicKey.f33160a = c1376p0.f5590c;
        bCGOST3410PublicKey.f33161b = c5292i;
        BCGOST3410PrivateKey bCGOST3410PrivateKey = new BCGOST3410PrivateKey();
        bCGOST3410PrivateKey.f33159c = new PKCS12BagAttributeCarrierImpl();
        bCGOST3410PrivateKey.f33157a = c1373o0.f5587c;
        bCGOST3410PrivateKey.f33158b = c5292i;
        if (c5292i != null) {
            return new KeyPair(bCGOST3410PublicKey, bCGOST3410PrivateKey);
        }
        throw new IllegalArgumentException("spec is null");
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof C5292i)) {
            throw new InvalidAlgorithmParameterException("parameter object not a GOST3410ParameterSpec");
        }
        m16709a((C5292i) algorithmParameterSpec, secureRandom);
    }
}
