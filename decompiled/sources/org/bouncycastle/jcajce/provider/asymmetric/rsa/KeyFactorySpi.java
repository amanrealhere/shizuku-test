package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1368m1;
import c10.C1371n1;
import c20.C1510v;
import c20.C1511w;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4469b;
import f00.C4478f0;
import j10.AbstractC5986b;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.ExtendedInvalidKeySpecException;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.C8783q;
import p522w9.AbstractC11188mb;
import p599yz.C12918q;
import p599yz.C12921t;
import p599yz.C12922u;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {

    /* JADX INFO: renamed from: a */
    public final C4469b f33251a;

    public static class PSS extends KeyFactorySpi {
        public PSS() {
            super(new C4469b(InterfaceC12916o.f47745V0));
        }
    }

    public KeyFactorySpi() {
        this(null);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C8783q c8783q = c4478f0.f22022a.f21996a;
        int i11 = 0;
        while (true) {
            C8783q[] c8783qArr = RSAUtil.f33280a;
            if (i11 == c8783qArr.length) {
                throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
            }
            if (c8783q.m18033x(c8783qArr[i11])) {
                BCRSAPublicKey bCRSAPublicKey = new BCRSAPublicKey();
                try {
                    C12922u c12922uM22414q = C12922u.m22414q(c4478f0.m11896r());
                    bCRSAPublicKey.f33231c = c4478f0.f22022a;
                    bCRSAPublicKey.f33229a = c12922uM22414q.f47812a;
                    bCRSAPublicKey.f33230b = c12922uM22414q.f47813b;
                    bCRSAPublicKey.f33232d = new C1368m1(false, bCRSAPublicKey.f33229a, bCRSAPublicKey.f33230b, false);
                    return bCRSAPublicKey;
                } catch (IOException unused) {
                    throw new IllegalArgumentException("invalid info structure in RSA public key");
                }
            }
            i11++;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C4469b c4469b = c12918q.f47790b;
        C8783q c8783q = c4469b.f21996a;
        int i11 = 0;
        while (true) {
            C8783q[] c8783qArr = RSAUtil.f33280a;
            if (i11 == c8783qArr.length) {
                throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
            }
            if (c8783q.m18033x(c8783qArr[i11])) {
                C12921t c12921tM22413q = C12921t.m22413q(c12918q.m22411s());
                if (c12921tM22413q.f47803L.intValue() != 0) {
                    return new BCRSAPrivateCrtKey(c4469b, C12921t.m22413q(c12918q.m22411s()));
                }
                BCRSAPrivateKey bCRSAPrivateKey = new BCRSAPrivateKey();
                C4469b c4469b2 = BCRSAPublicKey.f33228e;
                try {
                    c4469b2.getEncoded();
                } catch (IOException unused) {
                }
                bCRSAPrivateKey.f33225c = c4469b2;
                bCRSAPrivateKey.f33227e = new PKCS12BagAttributeCarrierImpl();
                bCRSAPrivateKey.f33225c = c4469b;
                try {
                    c4469b.getEncoded();
                } catch (IOException unused2) {
                }
                bCRSAPrivateKey.f33223a = c12921tM22413q.f47806b;
                bCRSAPrivateKey.f33224b = c12921tM22413q.f47808d;
                bCRSAPrivateKey.f33226d = new C1368m1(true, bCRSAPrivateKey.f33223a, bCRSAPrivateKey.f33224b, false);
                return bCRSAPrivateKey;
            }
            i11++;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                return mo331b(C12918q.m22409q(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            } catch (Exception e2) {
                try {
                    return new BCRSAPrivateCrtKey(BCRSAPublicKey.f33228e, C12921t.m22413q(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                } catch (Exception unused) {
                    throw new ExtendedInvalidKeySpecException(e2, AbstractC8471a.m17548i(e2, new StringBuilder("unable to process key spec: ")));
                }
            }
        }
        boolean z9 = keySpec instanceof RSAPrivateCrtKeySpec;
        C4469b c4469b = this.f33251a;
        if (z9) {
            if (c4469b != null) {
                RSAPrivateCrtKeySpec rSAPrivateCrtKeySpec = (RSAPrivateCrtKeySpec) keySpec;
                return new BCRSAPrivateCrtKey(c4469b, new C1371n1(rSAPrivateCrtKeySpec.getModulus(), rSAPrivateCrtKeySpec.getPublicExponent(), rSAPrivateCrtKeySpec.getPrivateExponent(), rSAPrivateCrtKeySpec.getPrimeP(), rSAPrivateCrtKeySpec.getPrimeQ(), rSAPrivateCrtKeySpec.getPrimeExponentP(), rSAPrivateCrtKeySpec.getPrimeExponentQ(), rSAPrivateCrtKeySpec.getCrtCoefficient(), false));
            }
            RSAPrivateCrtKeySpec rSAPrivateCrtKeySpec2 = (RSAPrivateCrtKeySpec) keySpec;
            BCRSAPrivateCrtKey bCRSAPrivateCrtKey = new BCRSAPrivateCrtKey(new C1371n1(rSAPrivateCrtKeySpec2.getModulus(), rSAPrivateCrtKeySpec2.getPublicExponent(), rSAPrivateCrtKeySpec2.getPrivateExponent(), rSAPrivateCrtKeySpec2.getPrimeP(), rSAPrivateCrtKeySpec2.getPrimeQ(), rSAPrivateCrtKeySpec2.getPrimeExponentP(), rSAPrivateCrtKeySpec2.getPrimeExponentQ(), rSAPrivateCrtKeySpec2.getCrtCoefficient(), false));
            bCRSAPrivateCrtKey.f33223a = rSAPrivateCrtKeySpec2.getModulus();
            bCRSAPrivateCrtKey.f33221s = rSAPrivateCrtKeySpec2.getPublicExponent();
            bCRSAPrivateCrtKey.f33224b = rSAPrivateCrtKeySpec2.getPrivateExponent();
            bCRSAPrivateCrtKey.f33216H = rSAPrivateCrtKeySpec2.getPrimeP();
            bCRSAPrivateCrtKey.f33217L = rSAPrivateCrtKeySpec2.getPrimeQ();
            bCRSAPrivateCrtKey.f33218M = rSAPrivateCrtKeySpec2.getPrimeExponentP();
            bCRSAPrivateCrtKey.f33219Q = rSAPrivateCrtKeySpec2.getPrimeExponentQ();
            bCRSAPrivateCrtKey.f33220X = rSAPrivateCrtKeySpec2.getCrtCoefficient();
            return bCRSAPrivateCrtKey;
        }
        if (keySpec instanceof RSAPrivateKeySpec) {
            if (c4469b != null) {
                RSAPrivateKeySpec rSAPrivateKeySpec = (RSAPrivateKeySpec) keySpec;
                return new BCRSAPrivateKey(c4469b, new C1368m1(true, rSAPrivateKeySpec.getModulus(), rSAPrivateKeySpec.getPrivateExponent(), false));
            }
            RSAPrivateKeySpec rSAPrivateKeySpec2 = (RSAPrivateKeySpec) keySpec;
            BCRSAPrivateKey bCRSAPrivateKey = new BCRSAPrivateKey();
            C4469b c4469b2 = BCRSAPublicKey.f33228e;
            try {
                c4469b2.getEncoded();
            } catch (IOException unused2) {
            }
            bCRSAPrivateKey.f33225c = c4469b2;
            bCRSAPrivateKey.f33227e = new PKCS12BagAttributeCarrierImpl();
            bCRSAPrivateKey.f33223a = rSAPrivateKeySpec2.getModulus();
            bCRSAPrivateKey.f33224b = rSAPrivateKeySpec2.getPrivateExponent();
            bCRSAPrivateKey.f33226d = new C1368m1(true, bCRSAPrivateKey.f33223a, bCRSAPrivateKey.f33224b, false);
            return bCRSAPrivateKey;
        }
        if (!(keySpec instanceof C1510v)) {
            throw new InvalidKeySpecException("unknown KeySpec type: ".concat(keySpec.getClass().getName()));
        }
        try {
            AbstractC1333b abstractC1333bM13695d = AbstractC5986b.m13695d(((C1510v) keySpec).getEncoded(), null);
            if (!(abstractC1333bM13695d instanceof C1371n1)) {
                throw new InvalidKeySpecException("open SSH public key is not RSA private key");
            }
            C1371n1 c1371n1 = (C1371n1) abstractC1333bM13695d;
            BCRSAPrivateCrtKey bCRSAPrivateCrtKey2 = new BCRSAPrivateCrtKey(c1371n1);
            bCRSAPrivateCrtKey2.f33221s = c1371n1.f5580e;
            bCRSAPrivateCrtKey2.f33216H = c1371n1.f5581f;
            bCRSAPrivateCrtKey2.f33217L = c1371n1.f5582s;
            bCRSAPrivateCrtKey2.f33218M = c1371n1.f5577H;
            bCRSAPrivateCrtKey2.f33219Q = c1371n1.f5578L;
            bCRSAPrivateCrtKey2.f33220X = c1371n1.f5579M;
            return bCRSAPrivateCrtKey2;
        } catch (RuntimeException e11) {
            throw ((InvalidKeySpecException) new InvalidKeySpecException("unable to decode OpenSSH private key: " + e11.getMessage()).initCause(e11));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof RSAPublicKeySpec)) {
            if (!(keySpec instanceof C1511w)) {
                return super.engineGeneratePublic(keySpec);
            }
            AbstractC1333b abstractC1333bM20487b = AbstractC11188mb.m20487b(((C1511w) keySpec).getEncoded());
            if (!(abstractC1333bM20487b instanceof C1368m1)) {
                throw new InvalidKeySpecException("Open SSH public key is not RSA public key");
            }
            return new BCRSAPublicKey(BCRSAPublicKey.f33228e, (C1368m1) abstractC1333bM20487b);
        }
        C4469b c4469b = this.f33251a;
        if (c4469b != null) {
            RSAPublicKeySpec rSAPublicKeySpec = (RSAPublicKeySpec) keySpec;
            return new BCRSAPublicKey(c4469b, new C1368m1(false, rSAPublicKeySpec.getModulus(), rSAPublicKeySpec.getPublicExponent(), false));
        }
        RSAPublicKeySpec rSAPublicKeySpec2 = (RSAPublicKeySpec) keySpec;
        BCRSAPublicKey bCRSAPublicKey = new BCRSAPublicKey();
        bCRSAPublicKey.f33231c = BCRSAPublicKey.f33228e;
        bCRSAPublicKey.f33229a = rSAPublicKeySpec2.getModulus();
        bCRSAPublicKey.f33230b = rSAPublicKeySpec2.getPublicExponent();
        bCRSAPublicKey.f33232d = new C1368m1(false, bCRSAPublicKey.f33229a, bCRSAPublicKey.f33230b, false);
        return bCRSAPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        if ((cls.isAssignableFrom(KeySpec.class) || cls.isAssignableFrom(RSAPublicKeySpec.class)) && (key instanceof RSAPublicKey)) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) key;
            return new RSAPublicKeySpec(rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent());
        }
        if ((cls.isAssignableFrom(KeySpec.class) || cls.isAssignableFrom(RSAPrivateCrtKeySpec.class)) && (key instanceof RSAPrivateCrtKey)) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) key;
            return new RSAPrivateCrtKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient());
        }
        if ((cls.isAssignableFrom(KeySpec.class) || cls.isAssignableFrom(RSAPrivateKeySpec.class)) && (key instanceof RSAPrivateKey)) {
            RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) key;
            return new RSAPrivateKeySpec(rSAPrivateKey.getModulus(), rSAPrivateKey.getPrivateExponent());
        }
        if (cls.isAssignableFrom(C1511w.class) && (key instanceof RSAPublicKey)) {
            try {
                return new C1511w(AbstractC11188mb.m20486a(new C1368m1(false, ((RSAPublicKey) key).getModulus(), ((RSAPublicKey) key).getPublicExponent(), false)));
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "unable to produce encoding");
            }
        }
        if (!cls.isAssignableFrom(C1510v.class) || !(key instanceof RSAPrivateCrtKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        try {
            return new C1510v(AbstractC5986b.m13694c(new C1371n1(((RSAPrivateCrtKey) key).getModulus(), ((RSAPrivateCrtKey) key).getPublicExponent(), ((RSAPrivateCrtKey) key).getPrivateExponent(), ((RSAPrivateCrtKey) key).getPrimeP(), ((RSAPrivateCrtKey) key).getPrimeQ(), ((RSAPrivateCrtKey) key).getPrimeExponentP(), ((RSAPrivateCrtKey) key).getPrimeExponentQ(), ((RSAPrivateCrtKey) key).getCrtCoefficient(), false)));
        } catch (IOException e11) {
            throw AbstractC1064d.m2613A(e11, "unable to produce encoding");
        }
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof RSAPublicKey) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) key;
            BCRSAPublicKey bCRSAPublicKey = new BCRSAPublicKey();
            bCRSAPublicKey.f33231c = BCRSAPublicKey.f33228e;
            bCRSAPublicKey.f33229a = rSAPublicKey.getModulus();
            bCRSAPublicKey.f33230b = rSAPublicKey.getPublicExponent();
            bCRSAPublicKey.f33232d = new C1368m1(false, bCRSAPublicKey.f33229a, bCRSAPublicKey.f33230b, false);
            return bCRSAPublicKey;
        }
        if (key instanceof RSAPrivateCrtKey) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) key;
            BCRSAPrivateCrtKey bCRSAPrivateCrtKey = new BCRSAPrivateCrtKey(new C1371n1(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient(), false));
            bCRSAPrivateCrtKey.f33223a = rSAPrivateCrtKey.getModulus();
            bCRSAPrivateCrtKey.f33221s = rSAPrivateCrtKey.getPublicExponent();
            bCRSAPrivateCrtKey.f33224b = rSAPrivateCrtKey.getPrivateExponent();
            bCRSAPrivateCrtKey.f33216H = rSAPrivateCrtKey.getPrimeP();
            bCRSAPrivateCrtKey.f33217L = rSAPrivateCrtKey.getPrimeQ();
            bCRSAPrivateCrtKey.f33218M = rSAPrivateCrtKey.getPrimeExponentP();
            bCRSAPrivateCrtKey.f33219Q = rSAPrivateCrtKey.getPrimeExponentQ();
            bCRSAPrivateCrtKey.f33220X = rSAPrivateCrtKey.getCrtCoefficient();
            return bCRSAPrivateCrtKey;
        }
        if (!(key instanceof RSAPrivateKey)) {
            throw new InvalidKeyException("key type unknown");
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) key;
        BCRSAPrivateKey bCRSAPrivateKey = new BCRSAPrivateKey();
        C4469b c4469b = BCRSAPublicKey.f33228e;
        try {
            c4469b.getEncoded();
        } catch (IOException unused) {
        }
        bCRSAPrivateKey.f33225c = c4469b;
        bCRSAPrivateKey.f33227e = new PKCS12BagAttributeCarrierImpl();
        bCRSAPrivateKey.f33223a = rSAPrivateKey.getModulus();
        bCRSAPrivateKey.f33224b = rSAPrivateKey.getPrivateExponent();
        bCRSAPrivateKey.f33226d = new C1368m1(true, bCRSAPrivateKey.f33223a, bCRSAPrivateKey.f33224b, false);
        return bCRSAPrivateKey;
    }

    public KeyFactorySpi(C4469b c4469b) {
        this.f33251a = c4469b;
    }
}
