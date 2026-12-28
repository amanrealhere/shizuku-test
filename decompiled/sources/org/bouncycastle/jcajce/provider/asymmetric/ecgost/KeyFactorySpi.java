package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import c10.C1402y;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4478f0;
import h20.C5288e;
import h20.C5289f;
import h20.C5290g;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.security.spec.KeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.C8783q;
import p599yz.C12918q;
import tz.InterfaceC9928a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C8783q c8783q = c4478f0.f22022a.f21996a;
        if (!c8783q.m18033x(InterfaceC9928a.f40644l) && !c8783q.m18033x(InterfaceC9928a.f40657y) && !c8783q.m18033x(InterfaceC9928a.f40656x)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        return new BCECGOST3410PublicKey(c4478f0);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C8783q c8783q = c12918q.f47790b.f21996a;
        if (!c8783q.m18033x(InterfaceC9928a.f40644l) && !c8783q.m18033x(InterfaceC9928a.f40657y) && !c8783q.m18033x(InterfaceC9928a.f40656x)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        return new BCECGOST3410PrivateKey(c12918q);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (!(keySpec instanceof C5289f)) {
            if (!(keySpec instanceof ECPrivateKeySpec)) {
                return super.engineGeneratePrivate(keySpec);
            }
            ECPrivateKeySpec eCPrivateKeySpec = (ECPrivateKeySpec) keySpec;
            BCECGOST3410PrivateKey bCECGOST3410PrivateKey = new BCECGOST3410PrivateKey();
            bCECGOST3410PrivateKey.f33020a = "ECGOST3410";
            bCECGOST3410PrivateKey.f33025f = new PKCS12BagAttributeCarrierImpl();
            bCECGOST3410PrivateKey.f33022c = eCPrivateKeySpec.getS();
            bCECGOST3410PrivateKey.f33023d = eCPrivateKeySpec.getParams();
            return bCECGOST3410PrivateKey;
        }
        C5289f c5289f = (C5289f) keySpec;
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey2 = new BCECGOST3410PrivateKey();
        bCECGOST3410PrivateKey2.f33020a = "ECGOST3410";
        bCECGOST3410PrivateKey2.f33025f = new PKCS12BagAttributeCarrierImpl();
        bCECGOST3410PrivateKey2.f33022c = c5289f.f24526b;
        C5288e c5288e = c5289f.f24517a;
        if (c5288e != null) {
            bCECGOST3410PrivateKey2.f33023d = EC5Util.m16736g(EC5Util.m16731b(c5288e.f24521a), c5288e);
            return bCECGOST3410PrivateKey2;
        }
        bCECGOST3410PrivateKey2.f33023d = null;
        return bCECGOST3410PrivateKey2;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof C5290g)) {
            if (!(keySpec instanceof ECPublicKeySpec)) {
                return super.engineGeneratePublic(keySpec);
            }
            ECPublicKeySpec eCPublicKeySpec = (ECPublicKeySpec) keySpec;
            BCECGOST3410PublicKey bCECGOST3410PublicKey = new BCECGOST3410PublicKey();
            bCECGOST3410PublicKey.f33026a = "ECGOST3410";
            ECParameterSpec params = eCPublicKeySpec.getParams();
            bCECGOST3410PublicKey.f33028c = params;
            bCECGOST3410PublicKey.f33027b = new C1402y(EC5Util.m16733d(params, eCPublicKeySpec.getW()), EC5Util.m16740k(null, eCPublicKeySpec.getParams()));
            return bCECGOST3410PublicKey;
        }
        C5290g c5290g = (C5290g) keySpec;
        ProviderConfiguration providerConfiguration = BouncyCastleProvider.f33728c;
        BCECGOST3410PublicKey bCECGOST3410PublicKey2 = new BCECGOST3410PublicKey();
        bCECGOST3410PublicKey2.f33026a = "ECGOST3410";
        C5288e c5288e = c5290g.f24517a;
        AbstractC6013p abstractC6013p = c5290g.f24527b;
        if (c5288e != null) {
            EllipticCurve ellipticCurveM16731b = EC5Util.m16731b(c5288e.f24521a);
            bCECGOST3410PublicKey2.f33027b = new C1402y(abstractC6013p, ECUtil.m16745e(providerConfiguration, c5288e));
            bCECGOST3410PublicKey2.f33028c = EC5Util.m16736g(ellipticCurveM16731b, c5288e);
            return bCECGOST3410PublicKey2;
        }
        AbstractC6005h abstractC6005h = providerConfiguration.mo16807b().f24521a;
        abstractC6013p.m13806b();
        bCECGOST3410PublicKey2.f33027b = new C1402y(abstractC6005h.mo13747d(abstractC6013p.f26912b.mo13729L(), abstractC6013p.m13808e().mo13729L()), EC5Util.m16740k(providerConfiguration, null));
        bCECGOST3410PublicKey2.f33028c = null;
        return bCECGOST3410PublicKey2;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        if (cls.isAssignableFrom(ECPublicKeySpec.class) && (key instanceof ECPublicKey)) {
            ECPublicKey eCPublicKey = (ECPublicKey) key;
            if (eCPublicKey.getParams() != null) {
                return new ECPublicKeySpec(eCPublicKey.getW(), eCPublicKey.getParams());
            }
            C5288e c5288eMo16807b = BouncyCastleProvider.f33728c.mo16807b();
            return new ECPublicKeySpec(eCPublicKey.getW(), EC5Util.m16736g(EC5Util.m16731b(c5288eMo16807b.f24521a), c5288eMo16807b));
        }
        if (cls.isAssignableFrom(ECPrivateKeySpec.class) && (key instanceof ECPrivateKey)) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) key;
            if (eCPrivateKey.getParams() != null) {
                return new ECPrivateKeySpec(eCPrivateKey.getS(), eCPrivateKey.getParams());
            }
            C5288e c5288eMo16807b2 = BouncyCastleProvider.f33728c.mo16807b();
            return new ECPrivateKeySpec(eCPrivateKey.getS(), EC5Util.m16736g(EC5Util.m16731b(c5288eMo16807b2.f24521a), c5288eMo16807b2));
        }
        if (cls.isAssignableFrom(C5290g.class) && (key instanceof ECPublicKey)) {
            ECPublicKey eCPublicKey2 = (ECPublicKey) key;
            if (eCPublicKey2.getParams() != null) {
                return new C5290g(EC5Util.m16733d(eCPublicKey2.getParams(), eCPublicKey2.getW()), EC5Util.m16735f(eCPublicKey2.getParams()));
            }
            return new C5290g(EC5Util.m16733d(eCPublicKey2.getParams(), eCPublicKey2.getW()), BouncyCastleProvider.f33728c.mo16807b());
        }
        if (!cls.isAssignableFrom(C5289f.class) || !(key instanceof ECPrivateKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        ECPrivateKey eCPrivateKey2 = (ECPrivateKey) key;
        if (eCPrivateKey2.getParams() != null) {
            return new C5289f(eCPrivateKey2.getS(), EC5Util.m16735f(eCPrivateKey2.getParams()));
        }
        return new C5289f(eCPrivateKey2.getS(), BouncyCastleProvider.f33728c.mo16807b());
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        throw new InvalidKeyException("key type unknown");
    }
}
