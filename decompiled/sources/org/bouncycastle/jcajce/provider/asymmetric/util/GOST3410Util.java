package org.bouncycastle.jcajce.provider.asymmetric.util;

import c10.C1370n0;
import c10.C1373o0;
import c10.C1376p0;
import h20.C5294k;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.gost.BCGOST3410PrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.gost.BCGOST3410PublicKey;

/* JADX INFO: loaded from: classes2.dex */
public class GOST3410Util {
    /* JADX INFO: renamed from: a */
    public static C1373o0 m16752a(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof BCGOST3410PrivateKey)) {
            throw new InvalidKeyException("can't identify GOST3410 private key.");
        }
        BCGOST3410PrivateKey bCGOST3410PrivateKey = (BCGOST3410PrivateKey) privateKey;
        C5294k c5294k = bCGOST3410PrivateKey.f33158b.f24530a;
        return new C1373o0(bCGOST3410PrivateKey.f33157a, new C1370n0(c5294k.f24538a, c5294k.f24539b, c5294k.f24540c));
    }

    /* JADX INFO: renamed from: b */
    public static C1376p0 m16753b(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof BCGOST3410PublicKey)) {
            throw new InvalidKeyException("can't identify GOST3410 public key: ".concat(publicKey.getClass().getName()));
        }
        BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) publicKey;
        C5294k c5294k = bCGOST3410PublicKey.f33161b.f24530a;
        return new C1376p0(bCGOST3410PublicKey.f33160a, new C1370n0(c5294k.f24538a, c5294k.f24539b, c5294k.f24540c));
    }
}
