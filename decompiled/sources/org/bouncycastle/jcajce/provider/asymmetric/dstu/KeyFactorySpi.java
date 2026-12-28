package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import b00.AbstractC0968c;
import b00.C0966a;
import b00.C0967b;
import b00.C0969d;
import b00.InterfaceC0970e;
import b50.AbstractC1064d;
import c10.C1384s;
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
import j20.C6003f;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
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
import p474u9.AbstractC10187m;
import p522w9.AbstractC11327u0;
import p599yz.C12918q;
import p625zz.C13228a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C5288e c5288e;
        C5005i c5005iM12419q;
        ECParameterSpec eCParameterSpecM16738i;
        C8783q c8783q = c4478f0.f22022a.f21996a;
        C8783q c8783q2 = InterfaceC0970e.f4066a;
        if (!c8783q.m18033x(c8783q2) && !c8783q.m18033x(InterfaceC0970e.f4067b)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = new BCDSTU4145PublicKey();
        AbstractC8741c abstractC8741c = c4478f0.f22023b;
        C4469b c4469b = c4478f0.f22022a;
        bCDSTU4145PublicKey.f32943a = "DSTU4145";
        try {
            byte[] bArr = ((AbstractC8786r) AbstractC8792t.m18030y(abstractC8741c.m17954C())).f36714a;
            C8783q c8783q3 = c4469b.f21996a;
            if (c8783q3.m18033x(c8783q2)) {
                BCDSTU4145PublicKey.m16668b(bArr);
            }
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c4469b.f21997b);
            if (abstractC8801wM18046D.mo18042F(0) instanceof C8768l) {
                c5005iM12419q = C5005i.m12419q(abstractC8801wM18046D);
                c5288e = new C5288e(c5005iM12419q.f23591b.f23586a, c5005iM12419q.f23592c.m12423q(), c5005iM12419q.f23593d, c5005iM12419q.f23594e, c5005iM12419q.m12420r());
            } else {
                C0969d c0969dM2508q = C0969d.m2508q(abstractC8801wM18046D);
                bCDSTU4145PublicKey.f32946d = c0969dM2508q;
                C8783q c8783q4 = c0969dM2508q.f4057a;
                if (c8783q4 != null) {
                    C1384s c1384sM2507b = AbstractC0968c.m2507b(c8783q4);
                    c5288e = new C5286c(c8783q4.m18019E(), c1384sM2507b.f5640a, c1384sM2507b.f5642c, c1384sM2507b.f5643d, c1384sM2507b.f5644e, AbstractC1064d.m2647h(c1384sM2507b.f5641b));
                } else {
                    C0967b c0967b = c0969dM2508q.f4058b;
                    byte[] bArrM2647h = AbstractC1064d.m2647h(c0967b.f4050d.f36714a);
                    if (c8783q3.m18033x(c8783q2)) {
                        BCDSTU4145PublicKey.m16668b(bArrM2647h);
                    }
                    C0966a c0966a = c0967b.f4048b;
                    C6003f c6003f = new C6003f(c0966a.f4043a, c0966a.f4044b, c0966a.f4045c, c0966a.f4046d, c0967b.f4049c.m17999D(), new BigInteger(1, bArrM2647h), null, null);
                    byte[] bArrM2647h2 = AbstractC1064d.m2647h(c0967b.f4052f.f36714a);
                    if (c8783q3.m18033x(c8783q2)) {
                        BCDSTU4145PublicKey.m16668b(bArrM2647h2);
                    }
                    c5288e = new C5288e(c6003f, AbstractC10187m.m19465a(c6003f, bArrM2647h2), c0967b.f4051e.m17999D());
                }
                c5005iM12419q = null;
            }
            AbstractC6005h abstractC6005h = c5288e.f24521a;
            EllipticCurve ellipticCurveM16731b = EC5Util.m16731b(abstractC6005h);
            if (bCDSTU4145PublicKey.f32946d != null) {
                ECPoint eCPointM16734e = EC5Util.m16734e(c5288e.f24523c);
                C8783q c8783q5 = bCDSTU4145PublicKey.f32946d.f4057a;
                if (c8783q5 != null) {
                    bCDSTU4145PublicKey.f32945c = new C5287d(c8783q5.m18019E(), ellipticCurveM16731b, eCPointM16734e, c5288e.f24524d, c5288e.f24525e);
                } else {
                    eCParameterSpecM16738i = new ECParameterSpec(ellipticCurveM16731b, eCPointM16734e, c5288e.f24524d, c5288e.f24525e.intValue());
                }
                bCDSTU4145PublicKey.f32944b = new C1402y(AbstractC10187m.m19465a(abstractC6005h, bArr), EC5Util.m16740k(null, bCDSTU4145PublicKey.f32945c));
                return bCDSTU4145PublicKey;
            }
            eCParameterSpecM16738i = EC5Util.m16738i(c5005iM12419q);
            bCDSTU4145PublicKey.f32945c = eCParameterSpecM16738i;
            bCDSTU4145PublicKey.f32944b = new C1402y(AbstractC10187m.m19465a(abstractC6005h, bArr), EC5Util.m16740k(null, bCDSTU4145PublicKey.f32945c));
            return bCDSTU4145PublicKey;
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C5288e c5288e;
        C8783q c8783q = c12918q.f47790b.f21996a;
        C8783q c8783q2 = InterfaceC0970e.f4066a;
        if (!c8783q.m18033x(c8783q2) && !c8783q.m18033x(InterfaceC0970e.f4067b)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey = new BCDSTU4145PrivateKey();
        bCDSTU4145PrivateKey.f32938a = "DSTU4145";
        bCDSTU4145PrivateKey.f32942e = new PKCS12BagAttributeCarrierImpl();
        C4469b c4469b = c12918q.f47790b;
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        C8783q c8783q3 = c4469b.f21996a;
        C5003g c5003gM12418q = C5003g.m12418q(interfaceC8753g);
        AbstractC8792t abstractC8792t = c5003gM12418q.f23585a;
        if (abstractC8792t instanceof C8783q) {
            C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
            C5005i c5005iM16746f = ECUtil.m16746f(c8783qM18012F);
            if (c5005iM16746f == null) {
                C1384s c1384sM2507b = AbstractC0968c.m2507b(c8783qM18012F);
                AbstractC6005h abstractC6005h = c1384sM2507b.f5640a;
                AbstractC1064d.m2647h(c1384sM2507b.f5641b);
                bCDSTU4145PrivateKey.f32940c = new C5287d(c8783qM18012F.m18019E(), EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c1384sM2507b.f5642c), c1384sM2507b.f5643d, c1384sM2507b.f5644e);
            } else {
                AbstractC6005h abstractC6005h2 = c5005iM16746f.f23591b.f23586a;
                c5005iM16746f.m12420r();
                bCDSTU4145PrivateKey.f32940c = new C5287d(AbstractC11327u0.m20575d(c8783qM18012F), EC5Util.m16731b(abstractC6005h2), EC5Util.m16734e(c5005iM16746f.f23592c.m12423q()), c5005iM16746f.f23593d, c5005iM16746f.f23594e);
            }
        } else if (abstractC8792t instanceof AbstractC8771m) {
            bCDSTU4145PrivateKey.f32940c = null;
        } else {
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792t);
            if (abstractC8801wM18046D.mo18042F(0) instanceof C8768l) {
                C5005i c5005iM12419q = C5005i.m12419q(c5003gM12418q.f23585a);
                AbstractC6005h abstractC6005h3 = c5005iM12419q.f23591b.f23586a;
                c5005iM12419q.m12420r();
                bCDSTU4145PrivateKey.f32940c = new ECParameterSpec(EC5Util.m16731b(abstractC6005h3), EC5Util.m16734e(c5005iM12419q.f23592c.m12423q()), c5005iM12419q.f23593d, c5005iM12419q.f23594e.intValue());
            } else {
                C0969d c0969dM2508q = C0969d.m2508q(abstractC8801wM18046D);
                C8783q c8783q4 = c0969dM2508q.f4057a;
                if (c8783q4 != null) {
                    C1384s c1384sM2507b2 = AbstractC0968c.m2507b(c8783q4);
                    c5288e = new C5286c(c8783q4.m18019E(), c1384sM2507b2.f5640a, c1384sM2507b2.f5642c, c1384sM2507b2.f5643d, c1384sM2507b2.f5644e, AbstractC1064d.m2647h(c1384sM2507b2.f5641b));
                } else {
                    C0967b c0967b = c0969dM2508q.f4058b;
                    byte[] bArrM2647h = AbstractC1064d.m2647h(c0967b.f4050d.f36714a);
                    if (c8783q3.m18033x(c8783q2)) {
                        BCDSTU4145PrivateKey.m16666b(bArrM2647h);
                    }
                    C0966a c0966a = c0967b.f4048b;
                    C6003f c6003f = new C6003f(c0966a.f4043a, c0966a.f4044b, c0966a.f4045c, c0966a.f4046d, c0967b.f4049c.m17999D(), new BigInteger(1, bArrM2647h), null, null);
                    byte[] bArrM2647h2 = AbstractC1064d.m2647h(c0967b.f4052f.f36714a);
                    if (c8783q3.m18033x(c8783q2)) {
                        BCDSTU4145PrivateKey.m16666b(bArrM2647h2);
                    }
                    c5288e = new C5288e(c6003f, AbstractC10187m.m19465a(c6003f, bArrM2647h2), c0967b.f4051e.m17999D());
                }
                bCDSTU4145PrivateKey.f32940c = new ECParameterSpec(EC5Util.m16731b(c5288e.f24521a), EC5Util.m16734e(c5288e.f24523c), c5288e.f24524d, c5288e.f24525e.intValue());
            }
        }
        AbstractC8792t abstractC8792tM22411s = c12918q.m22411s();
        if (abstractC8792tM22411s instanceof C8768l) {
            bCDSTU4145PrivateKey.f32939b = C8768l.m17994B(abstractC8792tM22411s).m17999D();
            return bCDSTU4145PrivateKey;
        }
        C13228a c13228aM22702q = C13228a.m22702q(abstractC8792tM22411s);
        bCDSTU4145PrivateKey.f32939b = c13228aM22702q.m22703r();
        bCDSTU4145PrivateKey.f32941d = c13228aM22702q.m22705t();
        return bCDSTU4145PrivateKey;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (!(keySpec instanceof C5289f)) {
            if (!(keySpec instanceof ECPrivateKeySpec)) {
                return super.engineGeneratePrivate(keySpec);
            }
            ECPrivateKeySpec eCPrivateKeySpec = (ECPrivateKeySpec) keySpec;
            BCDSTU4145PrivateKey bCDSTU4145PrivateKey = new BCDSTU4145PrivateKey();
            bCDSTU4145PrivateKey.f32938a = "DSTU4145";
            bCDSTU4145PrivateKey.f32942e = new PKCS12BagAttributeCarrierImpl();
            bCDSTU4145PrivateKey.f32939b = eCPrivateKeySpec.getS();
            bCDSTU4145PrivateKey.f32940c = eCPrivateKeySpec.getParams();
            return bCDSTU4145PrivateKey;
        }
        C5289f c5289f = (C5289f) keySpec;
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey2 = new BCDSTU4145PrivateKey();
        bCDSTU4145PrivateKey2.f32938a = "DSTU4145";
        bCDSTU4145PrivateKey2.f32942e = new PKCS12BagAttributeCarrierImpl();
        bCDSTU4145PrivateKey2.f32939b = c5289f.f24526b;
        C5288e c5288e = c5289f.f24517a;
        if (c5288e != null) {
            bCDSTU4145PrivateKey2.f32940c = EC5Util.m16736g(EC5Util.m16731b(c5288e.f24521a), c5288e);
            return bCDSTU4145PrivateKey2;
        }
        bCDSTU4145PrivateKey2.f32940c = null;
        return bCDSTU4145PrivateKey2;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof C5290g)) {
            if (!(keySpec instanceof ECPublicKeySpec)) {
                return super.engineGeneratePublic(keySpec);
            }
            ECPublicKeySpec eCPublicKeySpec = (ECPublicKeySpec) keySpec;
            BCDSTU4145PublicKey bCDSTU4145PublicKey = new BCDSTU4145PublicKey();
            bCDSTU4145PublicKey.f32943a = "DSTU4145";
            ECParameterSpec params = eCPublicKeySpec.getParams();
            bCDSTU4145PublicKey.f32945c = params;
            bCDSTU4145PublicKey.f32944b = new C1402y(EC5Util.m16733d(params, eCPublicKeySpec.getW()), EC5Util.m16740k(null, bCDSTU4145PublicKey.f32945c));
            return bCDSTU4145PublicKey;
        }
        C5290g c5290g = (C5290g) keySpec;
        ProviderConfiguration providerConfiguration = BouncyCastleProvider.f33728c;
        BCDSTU4145PublicKey bCDSTU4145PublicKey2 = new BCDSTU4145PublicKey();
        bCDSTU4145PublicKey2.f32943a = "DSTU4145";
        C5288e c5288e = c5290g.f24517a;
        AbstractC6013p abstractC6013p = c5290g.f24527b;
        if (c5288e != null) {
            EllipticCurve ellipticCurveM16731b = EC5Util.m16731b(c5288e.f24521a);
            bCDSTU4145PublicKey2.f32944b = new C1402y(abstractC6013p, ECUtil.m16745e(providerConfiguration, c5288e));
            bCDSTU4145PublicKey2.f32945c = EC5Util.m16736g(ellipticCurveM16731b, c5288e);
            return bCDSTU4145PublicKey2;
        }
        AbstractC6005h abstractC6005h = providerConfiguration.mo16807b().f24521a;
        abstractC6013p.m13806b();
        bCDSTU4145PublicKey2.f32944b = new C1402y(abstractC6005h.mo13747d(abstractC6013p.f26912b.mo13729L(), abstractC6013p.m13808e().mo13729L()), EC5Util.m16740k(providerConfiguration, null));
        bCDSTU4145PublicKey2.f32945c = null;
        return bCDSTU4145PublicKey2;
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
