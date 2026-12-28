package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import c10.C1357j;
import c10.C1363l;
import c20.C1492d;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4478f0;
import g00.InterfaceC5009m;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.ExtendedInvalidKeySpecException;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.C8783q;
import p599yz.C12918q;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C8783q c8783q = c4478f0.f22022a.f21996a;
        if (!c8783q.m18033x(InterfaceC12916o.f47758c1) && !c8783q.m18033x(InterfaceC5009m.f23640t0)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        return new BCDHPublicKey(c4478f0);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C8783q c8783q = c12918q.f47790b.f21996a;
        if (!c8783q.m18033x(InterfaceC12916o.f47758c1) && !c8783q.m18033x(InterfaceC5009m.f23640t0)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        return new BCDHPrivateKey(c12918q);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (!(keySpec instanceof DHPrivateKeySpec)) {
            return super.engineGeneratePrivate(keySpec);
        }
        DHPrivateKeySpec dHPrivateKeySpec = (DHPrivateKeySpec) keySpec;
        BCDHPrivateKey bCDHPrivateKey = new BCDHPrivateKey();
        bCDHPrivateKey.f32887d = new PKCS12BagAttributeCarrierImpl();
        bCDHPrivateKey.f32884a = dHPrivateKeySpec.getX();
        bCDHPrivateKey.f32885b = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
        return bCDHPrivateKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws ExtendedInvalidKeySpecException {
        if (!(keySpec instanceof DHPublicKeySpec)) {
            return super.engineGeneratePublic(keySpec);
        }
        try {
            return new BCDHPublicKey((DHPublicKeySpec) keySpec);
        } catch (IllegalArgumentException e2) {
            throw new ExtendedInvalidKeySpecException(e2, e2.getMessage());
        }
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
        if (!(key instanceof DHPublicKey)) {
            if (!(key instanceof DHPrivateKey)) {
                throw new InvalidKeyException("key type unknown");
            }
            DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
            BCDHPrivateKey bCDHPrivateKey = new BCDHPrivateKey();
            bCDHPrivateKey.f32887d = new PKCS12BagAttributeCarrierImpl();
            bCDHPrivateKey.f32884a = dHPrivateKey.getX();
            bCDHPrivateKey.f32885b = dHPrivateKey.getParams();
            return bCDHPrivateKey;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) key;
        BCDHPublicKey bCDHPublicKey = new BCDHPublicKey();
        BigInteger y6 = dHPublicKey.getY();
        bCDHPublicKey.f32888a = y6;
        DHParameterSpec params = dHPublicKey.getParams();
        bCDHPublicKey.f32890c = params;
        if (params instanceof C1492d) {
            bCDHPublicKey.f32889b = new C1363l(y6, ((C1492d) params).m3339a());
            return bCDHPublicKey;
        }
        bCDHPublicKey.f32889b = new C1363l(y6, new C1357j(0, params.getP(), params.getG()));
        return bCDHPublicKey;
    }
}
