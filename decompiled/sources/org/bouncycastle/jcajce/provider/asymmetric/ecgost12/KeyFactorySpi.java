package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import b50.AbstractC1064d;
import c10.C1402y;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.C5005i;
import h20.C5286c;
import h20.C5287d;
import h20.C5288e;
import h20.C5289f;
import h20.C5290g;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.io.IOException;
import java.math.BigInteger;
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
import p410qz.AbstractC8741c;
import p410qz.AbstractC8771m;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10140h7;
import p522w9.AbstractC11327u0;
import p599yz.C12918q;
import p625zz.C13228a;
import tz.AbstractC9929b;
import tz.C9933f;
import x10.InterfaceC11602a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    /* JADX INFO: renamed from: c */
    public static boolean m16692c(C8783q c8783q) {
        return c8783q.m18033x(InterfaceC11602a.f44922e) || c8783q.m18033x(InterfaceC11602a.f44923f) || c8783q.m18033x(InterfaceC11602a.f44926i) || c8783q.m18033x(InterfaceC11602a.f44927j);
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C4469b c4469b = c4478f0.f22022a;
        C8783q c8783q = c4469b.f21996a;
        if (!m16692c(c8783q)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = new BCECGOST3410_2012PublicKey();
        bCECGOST3410_2012PublicKey.f33047a = "ECGOST3410-2012";
        C8783q c8783q2 = c4469b.f21996a;
        AbstractC8741c abstractC8741c = c4478f0.f22023b;
        bCECGOST3410_2012PublicKey.f33047a = "ECGOST3410-2012";
        try {
            byte[] bArr = ((AbstractC8786r) AbstractC8792t.m18030y(abstractC8741c.m17954C())).f36714a;
            int i11 = c8783q2.m18033x(InterfaceC11602a.f44923f) ? 64 : 32;
            int i12 = i11 * 2;
            byte[] bArr2 = new byte[i12 + 1];
            bArr2[0] = 4;
            for (int i13 = 1; i13 <= i11; i13++) {
                bArr2[i13] = bArr[i11 - i13];
                bArr2[i13 + i11] = bArr[i12 - i13];
            }
            C9933f c9933fM19189q = C9933f.m19189q(c4469b.f21997b);
            bCECGOST3410_2012PublicKey.f33050d = c9933fM19189q;
            C5286c c5286cM19386a = AbstractC10140h7.m19386a(AbstractC9929b.m19186e(c9933fM19189q.f40668a));
            AbstractC6005h abstractC6005h = c5286cM19386a.f24521a;
            EllipticCurve ellipticCurveM16731b = EC5Util.m16731b(abstractC6005h);
            bCECGOST3410_2012PublicKey.f33048b = new C1402y(abstractC6005h.m13765g(bArr2), ECUtil.m16745e(null, c5286cM19386a));
            bCECGOST3410_2012PublicKey.f33049c = new C5287d(AbstractC9929b.m19186e(bCECGOST3410_2012PublicKey.f33050d.f40668a), ellipticCurveM16731b, EC5Util.m16734e(c5286cM19386a.f24523c), c5286cM19386a.f24524d, c5286cM19386a.f24525e);
            return bCECGOST3410_2012PublicKey;
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C5287d c5287d;
        C8783q c8783q = c12918q.f47790b.f21996a;
        if (!m16692c(c8783q)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = new BCECGOST3410_2012PrivateKey();
        bCECGOST3410_2012PrivateKey.f33041a = "ECGOST3410-2012";
        bCECGOST3410_2012PrivateKey.f33046f = new PKCS12BagAttributeCarrierImpl();
        InterfaceC8753g interfaceC8753g = c12918q.f47790b.f21997b;
        AbstractC8792t abstractC8792tMo2505f = interfaceC8753g.mo2505f();
        if ((abstractC8792tMo2505f instanceof AbstractC8801w) && AbstractC8801w.m18046D(abstractC8792tMo2505f).size() <= 3) {
            C9933f c9933fM19189q = C9933f.m19189q(interfaceC8753g);
            bCECGOST3410_2012PrivateKey.f33042b = c9933fM19189q;
            C5286c c5286cM19386a = AbstractC10140h7.m19386a(AbstractC9929b.m19186e(c9933fM19189q.f40668a));
            bCECGOST3410_2012PrivateKey.f33044d = new C5287d(AbstractC9929b.m19186e(bCECGOST3410_2012PrivateKey.f33042b.f40668a), EC5Util.m16731b(c5286cM19386a.f24521a), EC5Util.m16734e(c5286cM19386a.f24523c), c5286cM19386a.f24524d, c5286cM19386a.f24525e);
            byte[] bArr = c12918q.m22410r().f36714a;
            if (bArr.length == 32 || bArr.length == 64) {
                bCECGOST3410_2012PrivateKey.f33043c = new BigInteger(1, AbstractC1064d.m2632T(bArr));
                return bCECGOST3410_2012PrivateKey;
            }
            AbstractC8792t abstractC8792tM22411s = c12918q.m22411s();
            if (abstractC8792tM22411s instanceof C8768l) {
                bCECGOST3410_2012PrivateKey.f33043c = C8768l.m17994B(abstractC8792tM22411s).m17998C();
                return bCECGOST3410_2012PrivateKey;
            }
            bCECGOST3410_2012PrivateKey.f33043c = new BigInteger(1, AbstractC1064d.m2632T(AbstractC8786r.m18027B(abstractC8792tM22411s).f36714a));
            return bCECGOST3410_2012PrivateKey;
        }
        AbstractC8792t abstractC8792t = C5003g.m12418q(interfaceC8753g).f23585a;
        if (abstractC8792t instanceof C8783q) {
            C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
            C5005i c5005iM16746f = ECUtil.m16746f(c8783qM18012F);
            if (c5005iM16746f == null) {
                C5005i c5005iM19185d = AbstractC9929b.m19185d(c8783qM18012F);
                AbstractC6005h abstractC6005h = c5005iM19185d.f23591b.f23586a;
                c5005iM19185d.m12420r();
                c5287d = new C5287d(AbstractC9929b.m19186e(c8783qM18012F), EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c5005iM19185d.f23592c.m12423q()), c5005iM19185d.f23593d, c5005iM19185d.f23594e);
            } else {
                AbstractC6005h abstractC6005h2 = c5005iM16746f.f23591b.f23586a;
                c5005iM16746f.m12420r();
                c5287d = new C5287d(AbstractC11327u0.m20575d(c8783qM18012F), EC5Util.m16731b(abstractC6005h2), EC5Util.m16734e(c5005iM16746f.f23592c.m12423q()), c5005iM16746f.f23593d, c5005iM16746f.f23594e);
            }
            bCECGOST3410_2012PrivateKey.f33044d = c5287d;
        } else if (abstractC8792t instanceof AbstractC8771m) {
            bCECGOST3410_2012PrivateKey.f33044d = null;
        } else {
            C5005i c5005iM12419q = C5005i.m12419q(abstractC8792t);
            AbstractC6005h abstractC6005h3 = c5005iM12419q.f23591b.f23586a;
            c5005iM12419q.m12420r();
            bCECGOST3410_2012PrivateKey.f33044d = new ECParameterSpec(EC5Util.m16731b(abstractC6005h3), EC5Util.m16734e(c5005iM12419q.f23592c.m12423q()), c5005iM12419q.f23593d, c5005iM12419q.f23594e.intValue());
        }
        AbstractC8792t abstractC8792tM22411s2 = c12918q.m22411s();
        if (abstractC8792tM22411s2 instanceof C8768l) {
            bCECGOST3410_2012PrivateKey.f33043c = C8768l.m17994B(abstractC8792tM22411s2).m17999D();
            return bCECGOST3410_2012PrivateKey;
        }
        C13228a c13228aM22702q = C13228a.m22702q(abstractC8792tM22411s2);
        bCECGOST3410_2012PrivateKey.f33043c = c13228aM22702q.m22703r();
        bCECGOST3410_2012PrivateKey.f33045e = c13228aM22702q.m22705t();
        return bCECGOST3410_2012PrivateKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (!(keySpec instanceof C5289f)) {
            if (!(keySpec instanceof ECPrivateKeySpec)) {
                return super.engineGeneratePrivate(keySpec);
            }
            ECPrivateKeySpec eCPrivateKeySpec = (ECPrivateKeySpec) keySpec;
            BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = new BCECGOST3410_2012PrivateKey();
            bCECGOST3410_2012PrivateKey.f33041a = "ECGOST3410-2012";
            bCECGOST3410_2012PrivateKey.f33046f = new PKCS12BagAttributeCarrierImpl();
            bCECGOST3410_2012PrivateKey.f33043c = eCPrivateKeySpec.getS();
            bCECGOST3410_2012PrivateKey.f33044d = eCPrivateKeySpec.getParams();
            return bCECGOST3410_2012PrivateKey;
        }
        C5289f c5289f = (C5289f) keySpec;
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey2 = new BCECGOST3410_2012PrivateKey();
        bCECGOST3410_2012PrivateKey2.f33041a = "ECGOST3410-2012";
        bCECGOST3410_2012PrivateKey2.f33046f = new PKCS12BagAttributeCarrierImpl();
        bCECGOST3410_2012PrivateKey2.f33043c = c5289f.f24526b;
        C5288e c5288e = c5289f.f24517a;
        if (c5288e != null) {
            bCECGOST3410_2012PrivateKey2.f33044d = EC5Util.m16736g(EC5Util.m16731b(c5288e.f24521a), c5288e);
            return bCECGOST3410_2012PrivateKey2;
        }
        bCECGOST3410_2012PrivateKey2.f33044d = null;
        return bCECGOST3410_2012PrivateKey2;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof C5290g)) {
            if (!(keySpec instanceof ECPublicKeySpec)) {
                return super.engineGeneratePublic(keySpec);
            }
            ECPublicKeySpec eCPublicKeySpec = (ECPublicKeySpec) keySpec;
            BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = new BCECGOST3410_2012PublicKey();
            bCECGOST3410_2012PublicKey.f33047a = "ECGOST3410-2012";
            ECParameterSpec params = eCPublicKeySpec.getParams();
            bCECGOST3410_2012PublicKey.f33049c = params;
            bCECGOST3410_2012PublicKey.f33048b = new C1402y(EC5Util.m16733d(params, eCPublicKeySpec.getW()), EC5Util.m16740k(null, eCPublicKeySpec.getParams()));
            return bCECGOST3410_2012PublicKey;
        }
        C5290g c5290g = (C5290g) keySpec;
        ProviderConfiguration providerConfiguration = BouncyCastleProvider.f33728c;
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey2 = new BCECGOST3410_2012PublicKey();
        bCECGOST3410_2012PublicKey2.f33047a = "ECGOST3410-2012";
        C5288e c5288e = c5290g.f24517a;
        AbstractC6013p abstractC6013p = c5290g.f24527b;
        if (c5288e != null) {
            EllipticCurve ellipticCurveM16731b = EC5Util.m16731b(c5288e.f24521a);
            bCECGOST3410_2012PublicKey2.f33048b = new C1402y(abstractC6013p, ECUtil.m16745e(providerConfiguration, c5288e));
            bCECGOST3410_2012PublicKey2.f33049c = EC5Util.m16736g(ellipticCurveM16731b, c5288e);
            return bCECGOST3410_2012PublicKey2;
        }
        AbstractC6005h abstractC6005h = providerConfiguration.mo16807b().f24521a;
        abstractC6013p.m13806b();
        bCECGOST3410_2012PublicKey2.f33048b = new C1402y(abstractC6005h.mo13747d(abstractC6013p.f26912b.mo13729L(), abstractC6013p.m13808e().mo13729L()), EC5Util.m16740k(providerConfiguration, null));
        bCECGOST3410_2012PublicKey2.f33049c = null;
        return bCECGOST3410_2012PublicKey2;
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
