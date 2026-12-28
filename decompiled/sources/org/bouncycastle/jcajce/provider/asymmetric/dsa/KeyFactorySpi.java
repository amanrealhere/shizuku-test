package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1372o;
import c10.C1375p;
import c10.C1378q;
import c20.C1510v;
import c20.C1511w;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4478f0;
import f00.C4487k;
import j10.AbstractC5986b;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.C8768l;
import p410qz.C8783q;
import p522w9.AbstractC11188mb;
import p599yz.C12918q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C8783q c8783q = c4478f0.f22022a.f21996a;
        int i11 = 0;
        while (true) {
            C8783q[] c8783qArr = DSAUtil.f32929a;
            if (i11 == c8783qArr.length) {
                throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
            }
            if (c8783q.m18033x(c8783qArr[i11])) {
                return new BCDSAPublicKey(c4478f0);
            }
            i11++;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C8783q c8783q = c12918q.f47790b.f21996a;
        int i11 = 0;
        while (true) {
            C8783q[] c8783qArr = DSAUtil.f32929a;
            if (i11 == c8783qArr.length) {
                throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
            }
            if (c8783q.m18033x(c8783qArr[i11])) {
                BCDSAPrivateKey bCDSAPrivateKey = new BCDSAPrivateKey();
                bCDSAPrivateKey.f32921c = new PKCS12BagAttributeCarrierImpl();
                C4487k c4487kM11903q = C4487k.m11903q(c12918q.f47790b.f21997b);
                bCDSAPrivateKey.f32919a = ((C8768l) c12918q.m22411s()).m17999D();
                bCDSAPrivateKey.f32920b = new DSAParameterSpec(c4487kM11903q.f22048a.m17998C(), c4487kM11903q.f22049b.m17998C(), c4487kM11903q.f22050c.m17998C());
                return bCDSAPrivateKey;
            }
            i11++;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof DSAPrivateKeySpec) {
            DSAPrivateKeySpec dSAPrivateKeySpec = (DSAPrivateKeySpec) keySpec;
            BCDSAPrivateKey bCDSAPrivateKey = new BCDSAPrivateKey();
            bCDSAPrivateKey.f32921c = new PKCS12BagAttributeCarrierImpl();
            bCDSAPrivateKey.f32919a = dSAPrivateKeySpec.getX();
            bCDSAPrivateKey.f32920b = new DSAParameterSpec(dSAPrivateKeySpec.getP(), dSAPrivateKeySpec.getQ(), dSAPrivateKeySpec.getG());
            return bCDSAPrivateKey;
        }
        if (!(keySpec instanceof C1510v)) {
            return super.engineGeneratePrivate(keySpec);
        }
        try {
            AbstractC1333b abstractC1333bM13695d = AbstractC5986b.m13695d(((C1510v) keySpec).getEncoded(), null);
            if (!(abstractC1333bM13695d instanceof C1375p)) {
                throw new InvalidKeySpecException("openssh private key is not dsa private key");
            }
            C1375p c1375p = (C1375p) abstractC1333bM13695d;
            BigInteger bigInteger = c1375p.f5589c;
            C1372o c1372o = (C1372o) c1375p.f220b;
            return engineGeneratePrivate(new DSAPrivateKeySpec(bigInteger, c1372o.f5585c, c1372o.f5584b, c1372o.f5583a));
        } catch (RuntimeException e2) {
            throw ((InvalidKeySpecException) new InvalidKeySpecException("unable to decode OpenSSH private key: " + e2.getMessage()).initCause(e2));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof DSAPublicKeySpec)) {
            if (!(keySpec instanceof C1511w)) {
                return super.engineGeneratePublic(keySpec);
            }
            AbstractC1333b abstractC1333bM20487b = AbstractC11188mb.m20487b(((C1511w) keySpec).getEncoded());
            if (!(abstractC1333bM20487b instanceof C1378q)) {
                throw new IllegalArgumentException("openssh public key is not dsa public key");
            }
            C1378q c1378q = (C1378q) abstractC1333bM20487b;
            BigInteger bigInteger = c1378q.f5599c;
            C1372o c1372o = (C1372o) c1378q.f220b;
            return engineGeneratePublic(new DSAPublicKeySpec(bigInteger, c1372o.f5585c, c1372o.f5584b, c1372o.f5583a));
        }
        try {
            DSAPublicKeySpec dSAPublicKeySpec = (DSAPublicKeySpec) keySpec;
            BCDSAPublicKey bCDSAPublicKey = new BCDSAPublicKey();
            BigInteger y6 = dSAPublicKeySpec.getY();
            bCDSAPublicKey.f32922a = y6;
            DSAParameterSpec dSAParameterSpec = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
            bCDSAPublicKey.f32924c = dSAParameterSpec;
            bCDSAPublicKey.f32923b = new C1378q(y6, DSAUtil.m16665b(dSAParameterSpec));
            return bCDSAPublicKey;
        } catch (Exception e2) {
            throw new InvalidKeySpecException(AbstractC8471a.m17565z(e2, new StringBuilder("invalid KeySpec: "))) { // from class: org.bouncycastle.jcajce.provider.asymmetric.dsa.KeyFactorySpi.1
                @Override // java.lang.Throwable
                public final Throwable getCause() {
                    return e2;
                }
            };
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        if (cls.isAssignableFrom(DSAPublicKeySpec.class) && (key instanceof DSAPublicKey)) {
            DSAPublicKey dSAPublicKey = (DSAPublicKey) key;
            return new DSAPublicKeySpec(dSAPublicKey.getY(), dSAPublicKey.getParams().getP(), dSAPublicKey.getParams().getQ(), dSAPublicKey.getParams().getG());
        }
        if (cls.isAssignableFrom(DSAPrivateKeySpec.class) && (key instanceof DSAPrivateKey)) {
            DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) key;
            return new DSAPrivateKeySpec(dSAPrivateKey.getX(), dSAPrivateKey.getParams().getP(), dSAPrivateKey.getParams().getQ(), dSAPrivateKey.getParams().getG());
        }
        if (cls.isAssignableFrom(C1511w.class) && (key instanceof DSAPublicKey)) {
            DSAPublicKey dSAPublicKey2 = (DSAPublicKey) key;
            try {
                return new C1511w(AbstractC11188mb.m20486a(new C1378q(dSAPublicKey2.getY(), new C1372o(dSAPublicKey2.getParams().getP(), dSAPublicKey2.getParams().getQ(), dSAPublicKey2.getParams().getG()))));
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "unable to produce encoding");
            }
        }
        if (!cls.isAssignableFrom(C1510v.class) || !(key instanceof DSAPrivateKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        DSAPrivateKey dSAPrivateKey2 = (DSAPrivateKey) key;
        try {
            return new C1510v(AbstractC5986b.m13694c(new C1375p(dSAPrivateKey2.getX(), new C1372o(dSAPrivateKey2.getParams().getP(), dSAPrivateKey2.getParams().getQ(), dSAPrivateKey2.getParams().getG()))));
        } catch (IOException e11) {
            throw AbstractC1064d.m2613A(e11, "unable to produce encoding");
        }
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof DSAPublicKey) {
            return new BCDSAPublicKey((DSAPublicKey) key);
        }
        if (!(key instanceof DSAPrivateKey)) {
            throw new InvalidKeyException("key type unknown");
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) key;
        BCDSAPrivateKey bCDSAPrivateKey = new BCDSAPrivateKey();
        bCDSAPrivateKey.f32921c = new PKCS12BagAttributeCarrierImpl();
        bCDSAPrivateKey.f32919a = dSAPrivateKey.getX();
        bCDSAPrivateKey.f32920b = dSAPrivateKey.getParams();
        return bCDSAPrivateKey;
    }
}
