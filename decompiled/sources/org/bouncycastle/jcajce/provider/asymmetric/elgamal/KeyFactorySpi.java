package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import com.samsung.android.ocr.AbstractC2834b;
import f00.C4478f0;
import g00.InterfaceC5009m;
import g20.InterfaceC5038e;
import g20.InterfaceC5039f;
import h20.C5291h;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHPrivateKeySpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.C8783q;
import p599yz.C12918q;
import p599yz.InterfaceC12916o;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C8783q c8783q = c4478f0.f22022a.f21996a;
        if (!c8783q.m18033x(InterfaceC12916o.f47758c1) && !c8783q.m18033x(InterfaceC5009m.f23640t0) && !c8783q.m18033x(InterfaceC10920b.f43529i)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        return new BCElGamalPublicKey(c4478f0);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C8783q c8783q = c12918q.f47790b.f21996a;
        if (!c8783q.m18033x(InterfaceC12916o.f47758c1) && !c8783q.m18033x(InterfaceC5009m.f23640t0) && !c8783q.m18033x(InterfaceC10920b.f43529i)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        return new BCElGamalPrivateKey(c12918q);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (!(keySpec instanceof DHPrivateKeySpec)) {
            return super.engineGeneratePrivate(keySpec);
        }
        DHPrivateKeySpec dHPrivateKeySpec = (DHPrivateKeySpec) keySpec;
        BCElGamalPrivateKey bCElGamalPrivateKey = new BCElGamalPrivateKey();
        bCElGamalPrivateKey.f33119c = new PKCS12BagAttributeCarrierImpl();
        bCElGamalPrivateKey.f33117a = dHPrivateKeySpec.getX();
        bCElGamalPrivateKey.f33118b = new C5291h(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
        return bCElGamalPrivateKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof DHPublicKeySpec)) {
            return super.engineGeneratePublic(keySpec);
        }
        DHPublicKeySpec dHPublicKeySpec = (DHPublicKeySpec) keySpec;
        BCElGamalPublicKey bCElGamalPublicKey = new BCElGamalPublicKey();
        bCElGamalPublicKey.f33120a = dHPublicKeySpec.getY();
        bCElGamalPublicKey.f33121b = new C5291h(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        return bCElGamalPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        if (cls.isAssignableFrom(DHPrivateKeySpec.class) && (key instanceof DHPrivateKey)) {
            DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
            return new DHPrivateKeySpec(dHPrivateKey.getX(), dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
        }
        if (!cls.isAssignableFrom(DHPublicKeySpec.class) || !(key instanceof DHPublicKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        DHPublicKey dHPublicKey = (DHPublicKey) key;
        return new DHPublicKeySpec(dHPublicKey.getY(), dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof DHPublicKey) {
            DHPublicKey dHPublicKey = (DHPublicKey) key;
            BCElGamalPublicKey bCElGamalPublicKey = new BCElGamalPublicKey();
            bCElGamalPublicKey.f33120a = dHPublicKey.getY();
            bCElGamalPublicKey.f33121b = new C5291h(dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
            return bCElGamalPublicKey;
        }
        if (key instanceof DHPrivateKey) {
            DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
            BCElGamalPrivateKey bCElGamalPrivateKey = new BCElGamalPrivateKey();
            bCElGamalPrivateKey.f33119c = new PKCS12BagAttributeCarrierImpl();
            bCElGamalPrivateKey.f33117a = dHPrivateKey.getX();
            bCElGamalPrivateKey.f33118b = new C5291h(dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
            return bCElGamalPrivateKey;
        }
        if (key instanceof InterfaceC5039f) {
            InterfaceC5039f interfaceC5039f = (InterfaceC5039f) key;
            BCElGamalPublicKey bCElGamalPublicKey2 = new BCElGamalPublicKey();
            bCElGamalPublicKey2.f33120a = interfaceC5039f.getY();
            bCElGamalPublicKey2.f33121b = interfaceC5039f.getParameters();
            return bCElGamalPublicKey2;
        }
        if (!(key instanceof InterfaceC5038e)) {
            throw new InvalidKeyException("key type unknown");
        }
        InterfaceC5038e interfaceC5038e = (InterfaceC5038e) key;
        BCElGamalPrivateKey bCElGamalPrivateKey2 = new BCElGamalPrivateKey();
        bCElGamalPrivateKey2.f33119c = new PKCS12BagAttributeCarrierImpl();
        bCElGamalPrivateKey2.f33117a = interfaceC5038e.getX();
        bCElGamalPrivateKey2.f33118b = interfaceC5038e.getParameters();
        return bCElGamalPrivateKey2;
    }
}
