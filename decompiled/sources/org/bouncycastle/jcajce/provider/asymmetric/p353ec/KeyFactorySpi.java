package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import c20.C1510v;
import c20.C1511w;
import com.samsung.android.ocr.AbstractC2834b;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.InterfaceC5009m;
import h20.C5288e;
import h20.C5289f;
import h20.C5290g;
import j10.AbstractC5986b;
import j10.AbstractC5987c;
import j20.AbstractC6005h;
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
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8804x;
import p410qz.C8783q;
import p410qz.C8805x0;
import p522w9.AbstractC11188mb;
import p599yz.C12918q;
import p625zz.C13228a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi implements AsymmetricKeyInfoConverter {

    /* JADX INFO: renamed from: a */
    public final String f33010a;

    /* JADX INFO: renamed from: b */
    public final ProviderConfiguration f33011b;

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyFactorySpi$EC */
    public static class C7901EC extends KeyFactorySpi {
        public C7901EC() {
            super("EC", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECDH extends KeyFactorySpi {
        public ECDH() {
            super("ECDH", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECDHC extends KeyFactorySpi {
        public ECDHC() {
            super("ECDHC", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECDSA extends KeyFactorySpi {
        public ECDSA() {
            super("ECDSA", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECGOST3410 extends KeyFactorySpi {
        public ECGOST3410() {
            super("ECGOST3410", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECGOST3410_2012 extends KeyFactorySpi {
        public ECGOST3410_2012() {
            super("ECGOST3410-2012", BouncyCastleProvider.f33728c);
        }
    }

    public static class ECMQV extends KeyFactorySpi {
        public ECMQV() {
            super("ECMQV", BouncyCastleProvider.f33728c);
        }
    }

    public KeyFactorySpi(String str, ProviderConfiguration providerConfiguration) {
        this.f33010a = str;
        this.f33011b = providerConfiguration;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        byte b9;
        C8783q c8783q = c4478f0.f22022a.f21996a;
        if (!c8783q.m18033x(InterfaceC5009m.f23604C)) {
            throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
        }
        BCECPublicKey bCECPublicKey = new BCECPublicKey();
        bCECPublicKey.f32964a = this.f33010a;
        ProviderConfiguration providerConfiguration = this.f33011b;
        bCECPublicKey.f32967d = providerConfiguration;
        C5003g c5003gM12418q = C5003g.m12418q(c4478f0.f22022a.f21997b);
        AbstractC6005h abstractC6005hM16739j = EC5Util.m16739j(providerConfiguration, c5003gM12418q);
        bCECPublicKey.f32966c = EC5Util.m16737h(c5003gM12418q, abstractC6005hM16739j);
        byte[] bArrM17954C = c4478f0.f22023b.m17954C();
        AbstractC8786r c8805x0 = new C8805x0(bArrM17954C);
        if (bArrM17954C[0] == 4 && bArrM17954C[1] == bArrM17954C.length - 2 && (((b9 = bArrM17954C[2]) == 2 || b9 == 3) && abstractC6005hM16739j.mo13767k() >= bArrM17954C.length - 3)) {
            try {
                c8805x0 = (AbstractC8786r) AbstractC8792t.m18030y(bArrM17954C);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        byte[] bArrM2647h = AbstractC1064d.m2647h(c8805x0.f36714a);
        new C8805x0(bArrM2647h);
        bCECPublicKey.f32965b = new C1402y(abstractC6005hM16739j.m13765g(bArrM2647h).m13816p(), ECUtil.m16744d(providerConfiguration, c5003gM12418q));
        return bCECPublicKey;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C8783q c8783q = c12918q.f47790b.f21996a;
        if (c8783q.m18033x(InterfaceC5009m.f23604C)) {
            return new BCECPrivateKey(this.f33010a, c12918q, this.f33011b);
        }
        throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognised"));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        boolean z9 = keySpec instanceof C5289f;
        ProviderConfiguration providerConfiguration = this.f33011b;
        String str = this.f33010a;
        if (z9) {
            C5289f c5289f = (C5289f) keySpec;
            BCECPrivateKey bCECPrivateKey = new BCECPrivateKey();
            bCECPrivateKey.f32957a = "EC";
            bCECPrivateKey.f32956L = new PKCS12BagAttributeCarrierImpl();
            bCECPrivateKey.f32957a = str;
            bCECPrivateKey.f32958b = c5289f.f24526b;
            C5288e c5288e = c5289f.f24517a;
            if (c5288e != null) {
                bCECPrivateKey.f32959c = EC5Util.m16736g(EC5Util.m16731b(c5288e.f24521a), c5288e);
            } else {
                bCECPrivateKey.f32959c = null;
            }
            bCECPrivateKey.f32960d = providerConfiguration;
            bCECPrivateKey.f32955H = BCECPrivateKey.m16672a(bCECPrivateKey);
            return bCECPrivateKey;
        }
        if (keySpec instanceof ECPrivateKeySpec) {
            ECPrivateKeySpec eCPrivateKeySpec = (ECPrivateKeySpec) keySpec;
            BCECPrivateKey bCECPrivateKey2 = new BCECPrivateKey();
            bCECPrivateKey2.f32957a = "EC";
            bCECPrivateKey2.f32956L = new PKCS12BagAttributeCarrierImpl();
            bCECPrivateKey2.f32957a = str;
            bCECPrivateKey2.f32958b = eCPrivateKeySpec.getS();
            bCECPrivateKey2.f32959c = eCPrivateKeySpec.getParams();
            bCECPrivateKey2.f32960d = providerConfiguration;
            bCECPrivateKey2.f32955H = BCECPrivateKey.m16672a(bCECPrivateKey2);
            return bCECPrivateKey2;
        }
        if (!(keySpec instanceof C1510v)) {
            return super.engineGeneratePrivate(keySpec);
        }
        C1510v c1510v = (C1510v) keySpec;
        try {
            if (!"OpenSSH".equals(c1510v.f6062a)) {
                C13228a c13228aM22702q = C13228a.m22702q(c1510v.getEncoded());
                return new BCECPrivateKey(str, new C12918q(new C4469b(InterfaceC5009m.f23604C, c13228aM22702q.m22704s(0, -1)), c13228aM22702q, (AbstractC8804x) null, (byte[]) null), providerConfiguration);
            }
            try {
                AbstractC1333b abstractC1333bM13695d = AbstractC5986b.m13695d(c1510v.getEncoded(), null);
                if (abstractC1333bM13695d instanceof C1399x) {
                    return new BCECPrivateKey(str, AbstractC5987c.m13697a((C1399x) abstractC1333bM13695d, null), providerConfiguration);
                }
                throw new InvalidKeySpecException("openssh private key is not an EC private key");
            } catch (RuntimeException e2) {
                throw ((InvalidKeySpecException) new InvalidKeySpecException("unable to decode OpenSSH private key: " + e2.getMessage()).initCause(e2));
            }
        } catch (IOException e11) {
            throw new InvalidKeySpecException("bad encoding: " + e11.getMessage());
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        try {
            boolean z9 = keySpec instanceof C5290g;
            ProviderConfiguration providerConfiguration = this.f33011b;
            String str = this.f33010a;
            if (z9) {
                return new BCECPublicKey(str, (C5290g) keySpec, providerConfiguration);
            }
            if (!(keySpec instanceof ECPublicKeySpec)) {
                if (!(keySpec instanceof C1511w)) {
                    return super.engineGeneratePublic(keySpec);
                }
                AbstractC1333b abstractC1333bM20487b = AbstractC11188mb.m20487b(((C1511w) keySpec).getEncoded());
                if (!(abstractC1333bM20487b instanceof C1402y)) {
                    throw new IllegalArgumentException("openssh key is not ec public key");
                }
                C1384s c1384s = ((C1402y) abstractC1333bM20487b).f5659b;
                return engineGeneratePublic(new C5290g(((C1402y) abstractC1333bM20487b).f5684c, new C5288e(c1384s.f5640a, c1384s.f5642c, c1384s.f5643d, c1384s.f5644e, AbstractC1064d.m2647h(c1384s.f5641b))));
            }
            ECPublicKeySpec eCPublicKeySpec = (ECPublicKeySpec) keySpec;
            BCECPublicKey bCECPublicKey = new BCECPublicKey();
            bCECPublicKey.f32964a = str;
            ECParameterSpec params = eCPublicKeySpec.getParams();
            bCECPublicKey.f32966c = params;
            bCECPublicKey.f32965b = new C1402y(EC5Util.m16733d(params, eCPublicKeySpec.getW()), EC5Util.m16740k(providerConfiguration, eCPublicKeySpec.getParams()));
            bCECPublicKey.f32967d = providerConfiguration;
            return bCECPublicKey;
        } catch (Exception e2) {
            throw new InvalidKeySpecException(AbstractC8471a.m17565z(e2, new StringBuilder("invalid KeySpec: ")), e2);
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        if ((cls.isAssignableFrom(KeySpec.class) || cls.isAssignableFrom(ECPublicKeySpec.class)) && (key instanceof ECPublicKey)) {
            ECPublicKey eCPublicKey = (ECPublicKey) key;
            if (eCPublicKey.getParams() != null) {
                return new ECPublicKeySpec(eCPublicKey.getW(), eCPublicKey.getParams());
            }
            C5288e c5288eMo16807b = BouncyCastleProvider.f33728c.mo16807b();
            return new ECPublicKeySpec(eCPublicKey.getW(), EC5Util.m16736g(EC5Util.m16731b(c5288eMo16807b.f24521a), c5288eMo16807b));
        }
        if ((cls.isAssignableFrom(KeySpec.class) || cls.isAssignableFrom(ECPrivateKeySpec.class)) && (key instanceof ECPrivateKey)) {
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
        if (cls.isAssignableFrom(C5289f.class) && (key instanceof ECPrivateKey)) {
            ECPrivateKey eCPrivateKey2 = (ECPrivateKey) key;
            if (eCPrivateKey2.getParams() != null) {
                return new C5289f(eCPrivateKey2.getS(), EC5Util.m16735f(eCPrivateKey2.getParams()));
            }
            return new C5289f(eCPrivateKey2.getS(), BouncyCastleProvider.f33728c.mo16807b());
        }
        if (cls.isAssignableFrom(C1511w.class) && (key instanceof ECPublicKey)) {
            if (!(key instanceof BCECPublicKey)) {
                throw new IllegalArgumentException("invalid key type: ".concat(key.getClass().getName()));
            }
            BCECPublicKey bCECPublicKey = (BCECPublicKey) key;
            C5288e parameters = bCECPublicKey.getParameters();
            try {
                return new C1511w(AbstractC11188mb.m20486a(new C1402y(bCECPublicKey.getQ(), new C1384s(parameters.f24521a, parameters.f24523c, parameters.f24524d, parameters.f24525e, parameters.f24522b))));
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "unable to produce encoding");
            }
        }
        if (!cls.isAssignableFrom(C1510v.class) || !(key instanceof ECPrivateKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        if (!(key instanceof BCECPrivateKey)) {
            throw new IllegalArgumentException("invalid key type: ".concat(key.getClass().getName()));
        }
        try {
            AbstractC8792t abstractC8792tM22411s = C12918q.m22409q(key.getEncoded()).m22411s();
            abstractC8792tM22411s.getClass();
            return new C1510v(abstractC8792tM22411s.getEncoded());
        } catch (IOException e11) {
            throw AbstractC1064d.m2613A(e11, "cannot encoded key");
        }
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        boolean z9 = key instanceof ECPublicKey;
        ProviderConfiguration providerConfiguration = this.f33011b;
        if (z9) {
            ECPublicKey eCPublicKey = (ECPublicKey) key;
            BCECPublicKey bCECPublicKey = new BCECPublicKey();
            bCECPublicKey.f32964a = "EC";
            bCECPublicKey.f32964a = eCPublicKey.getAlgorithm();
            ECParameterSpec params = eCPublicKey.getParams();
            bCECPublicKey.f32966c = params;
            bCECPublicKey.f32965b = new C1402y(EC5Util.m16733d(params, eCPublicKey.getW()), EC5Util.m16740k(providerConfiguration, eCPublicKey.getParams()));
            bCECPublicKey.f32967d = providerConfiguration;
            return bCECPublicKey;
        }
        if (!(key instanceof ECPrivateKey)) {
            throw new InvalidKeyException("key type unknown");
        }
        ECPrivateKey eCPrivateKey = (ECPrivateKey) key;
        BCECPrivateKey bCECPrivateKey = new BCECPrivateKey();
        bCECPrivateKey.f32957a = "EC";
        bCECPrivateKey.f32956L = new PKCS12BagAttributeCarrierImpl();
        bCECPrivateKey.f32958b = eCPrivateKey.getS();
        bCECPrivateKey.f32957a = eCPrivateKey.getAlgorithm();
        bCECPrivateKey.f32959c = eCPrivateKey.getParams();
        bCECPrivateKey.f32960d = providerConfiguration;
        bCECPrivateKey.f32955H = BCECPrivateKey.m16672a(bCECPrivateKey);
        return bCECPrivateKey;
    }
}
