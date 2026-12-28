package org.bouncycastle.jcajce.provider.asymmetric.compositekem;

import b50.AbstractC1064d;
import c10.C1384s;
import c10.C1395v1;
import c10.C1401x1;
import c20.C1498j;
import c20.C1499k;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.security.keystore.AttestationUtils;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.InterfaceC5009m;
import j20.InterfaceC5995a;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import o10.InterfaceC7769a;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8778o0;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.C12918q;
import p599yz.C12921t;
import p599yz.C12922u;
import p625zz.C13228a;
import u30.C10022e;
import y10.C12228a;
import y10.C12229b;
import y10.C12243p;

/* JADX INFO: loaded from: classes2.dex */
class CompositeMLKEMEngine {

    /* JADX INFO: renamed from: c */
    public static final OAEPParameterSpec f32847c = new OAEPParameterSpec(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);

    /* JADX INFO: renamed from: a */
    public final C8783q f32848a;

    /* JADX INFO: renamed from: b */
    public final SecureRandom f32849b;

    public CompositeMLKEMEngine(C8783q c8783q, SecureRandom secureRandom) {
        if (!CompositeIndex.f32839a.containsKey(c8783q)) {
            throw new IllegalArgumentException(AbstractC2834b.m8495l("Not a composite KEM OID: ", c8783q));
        }
        this.f32848a = c8783q;
        this.f32849b = secureRandom;
    }

    /* JADX INFO: renamed from: c */
    public static PublicKey m16637c(PrivateKey privateKey, Provider provider) throws InvalidKeyException {
        byte[] bArrM13810h;
        C4478f0 c4478f0;
        String algorithm = privateKey.getAlgorithm();
        C12918q c12918qM22409q = C12918q.m22409q(privateKey.getEncoded());
        C4469b c4469b = c12918qM22409q.f47790b;
        AbstractC8741c abstractC8741c = c12918qM22409q.f47793e;
        if (abstractC8741c != null) {
            c4478f0 = new C4478f0(c4469b, abstractC8741c);
        } else {
            if ("X25519".equals(algorithm)) {
                bArrM13810h = AbstractC1064d.m2647h(new C1395v1(AbstractC8786r.m18027B(c12918qM22409q.m22411s()).f36714a, 0).m3061a().f5672b);
            } else if ("X448".equals(algorithm)) {
                bArrM13810h = AbstractC1064d.m2647h(new C1401x1(AbstractC8786r.m18027B(c12918qM22409q.m22411s()).f36714a, 0).m3063a().f5687b);
            } else {
                if (!"EC".equals(algorithm) && !"ECDH".equals(algorithm)) {
                    throw new InvalidKeyException("Cannot extract public key from private key");
                }
                C13228a c13228aM22702q = C13228a.m22702q(c12918qM22409q.m22411s());
                C1384s c1384sM16744d = ECUtil.m16744d(BouncyCastleProvider.f33728c, C5003g.m12418q(c4469b.f21997b));
                BigInteger bigIntegerM22703r = c13228aM22702q.m22703r();
                if (bigIntegerM22703r.compareTo(InterfaceC5995a.f26860y0) < 0 || bigIntegerM22703r.compareTo(c1384sM16744d.f5643d) >= 0) {
                    throw new IllegalArgumentException("Scalar is not in the interval [1, n - 1]");
                }
                bArrM13810h = c1384sM16744d.f5642c.m13815n(bigIntegerM22703r).m13816p().m13810h(false);
            }
            c4478f0 = new C4478f0(c4469b, bArrM13810h);
        }
        return KeyFactory.getInstance(algorithm, provider).generatePublic(new X509EncodedKeySpec(c4478f0.getEncoded()));
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m16638d(PublicKey publicKey) {
        return C4478f0.m11895q(publicKey.getEncoded()).f22023b.m17955E();
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m16639e(Provider provider, String str, PublicKey publicKey, PrivateKey privateKey) throws NoSuchAlgorithmException, InvalidKeyException {
        KeyAgreement keyAgreement = KeyAgreement.getInstance(str, provider);
        keyAgreement.init(privateKey);
        keyAgreement.doPhase(publicKey, true);
        return keyAgreement.generateSecret();
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m16640f(Provider provider, byte[] bArr, String str, C8783q c8783q, int i11, PrivateKey privateKey) {
        if (bArr.length != i11) {
            bArr = C4478f0.m11895q(bArr).f22023b.m17955E();
            if (bArr.length != i11) {
                throw new IllegalArgumentException("Invalid public key encoding");
            }
        }
        C4469b c4469b = new C4469b(c8783q);
        C8778o0 c8778o0 = new C8778o0(bArr, 0);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C8737a1 c8737a1 = new C8737a1(c4469b, c8778o0);
        c8737a1.f36616c = -1;
        c8737a1.m18031t(byteArrayOutputStream, "DER");
        return m16639e(provider, str, KeyFactory.getInstance(str, provider).generatePublic(new X509EncodedKeySpec(byteArrayOutputStream.toByteArray())), privateKey);
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m16641g(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, C8783q c8783q) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("ML-KEM shared secret must be 32 bytes");
        }
        byte[] bArr5 = (byte[]) CompositeIndex.f32841c.get(c8783q);
        if (bArr5 == null) {
            throw new IllegalArgumentException(AbstractC2834b.m8495l("Unknown Composite KEM OID: ", c8783q));
        }
        byte[] bArr6 = (byte[]) bArr5.clone();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA3-256");
            messageDigest.update(bArr);
            messageDigest.update(bArr2);
            messageDigest.update(bArr3);
            messageDigest.update(bArr4);
            messageDigest.update(bArr6);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException("SHA3-256 not available", e2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Provider m16642h(Provider provider) {
        if (provider != null) {
            return provider;
        }
        Provider provider2 = Security.getProvider("BC");
        return provider2 != null ? provider2 : new BouncyCastleProvider();
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m16643a(C12228a c12228a, byte[] bArr) throws InvalidKeyException {
        Provider provider;
        byte[] bArrM16640f;
        PublicKey publicKeyM16637c;
        byte[] bArrM16638d;
        C12922u c12922u;
        HashMap map = CompositeIndex.f32840b;
        C8783q c8783q = this.f32848a;
        int i11 = ((String) map.get(c8783q)).contains("768") ? 1088 : 1568;
        if (bArr.length < i11) {
            throw new IllegalArgumentException("Ciphertext too short for ML-KEM component");
        }
        byte[] bArr2 = new byte[i11];
        int length = bArr.length - i11;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        System.arraycopy(bArr, i11, bArr3, 0, length);
        List list = c12228a.f46404a;
        List list2 = c12228a.f46405b;
        if (list.size() != 2) {
            throw new InvalidKeyException("Composite key must have exactly 2 components");
        }
        PrivateKey privateKey = (PrivateKey) list.get(0);
        PrivateKey privateKey2 = (PrivateKey) list.get(1);
        Provider providerM16642h = m16642h((list2 == null || list2.isEmpty()) ? null : (Provider) list2.get(0));
        Provider providerM16642h2 = m16642h((list2 == null || list2.size() <= 1) ? null : (Provider) list2.get(1));
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("ML-KEM", providerM16642h);
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArr2);
            C8783q c8783q2 = InterfaceC5009m.f23643x;
            C8783q c8783q3 = InterfaceC11575d.f44751a;
            keyGenerator.init(new C1498j(privateKey, bArrM2647h, C1498j.f6026g));
            C12243p c12243p = (C12243p) keyGenerator.generateKey();
            String strM16635b = CompositeIndex.m16635b(c8783q);
            if ("RSA".equals(strM16635b)) {
                Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding", providerM16642h2);
                cipher.init(2, privateKey2, f32847c);
                bArrM16640f = cipher.doFinal(bArr3);
                if (privateKey2 instanceof RSAPrivateCrtKey) {
                    RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) privateKey2;
                    c12922u = new C12922u(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent());
                } else {
                    C12921t c12921tM22413q = C12921t.m22413q(C12918q.m22409q(privateKey2.getEncoded()).m22411s());
                    c12922u = new C12922u(c12921tM22413q.f47806b, c12921tM22413q.f47807c);
                }
                bArrM16638d = c12922u.m18007m("DER");
            } else {
                if ("ECDH".equals(strM16635b)) {
                    ECParameterSpec params = ((ECPrivateKey) privateKey2).getParams();
                    int fieldSize = (params.getCurve().getField().getFieldSize() + 7) >>> 3;
                    if (length != (fieldSize * 2) + 1 || bArr3[0] != 4) {
                        throw new IllegalArgumentException("malformed EC point in composite ciphertext");
                    }
                    byte[] bArr4 = new byte[fieldSize];
                    byte[] bArr5 = new byte[fieldSize];
                    System.arraycopy(bArr3, 1, bArr4, 0, fieldSize);
                    System.arraycopy(bArr3, fieldSize + 1, bArr5, 0, fieldSize);
                    bArrM16640f = m16639e(providerM16642h2, "ECDH", KeyFactory.getInstance("EC", providerM16642h2).generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, bArr4), new BigInteger(1, bArr5)), params)), privateKey2);
                    publicKeyM16637c = m16637c(privateKey2, providerM16642h2);
                } else {
                    if ("X25519".equals(strM16635b)) {
                        provider = providerM16642h2;
                        bArrM16640f = m16640f(provider, bArr3, "X25519", InterfaceC7769a.f32524a, 32, privateKey2);
                    } else {
                        provider = providerM16642h2;
                        if (!"X448".equals(strM16635b)) {
                            throw new NoSuchAlgorithmException("Unsupported traditional algorithm: " + strM16635b);
                        }
                        bArrM16640f = m16640f(provider, bArr3, "X448", InterfaceC7769a.f32525b, 56, privateKey2);
                    }
                    publicKeyM16637c = m16637c(privateKey2, provider);
                }
                bArrM16638d = m16638d(publicKeyM16637c);
            }
            byte[] bArrM16641g = m16641g(c12243p.f46443a.getEncoded(), bArrM16640f, bArr3, bArrM16638d, c8783q);
            AbstractC1064d.m2646g(bArrM16640f);
            return bArrM16641g;
        } catch (Throwable th2) {
            AbstractC1064d.m2646g(null);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C10022e m16644b(C12229b c12229b) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrM16638d;
        byte[] bArrM16639e;
        byte[] bArrM16638d2;
        byte[] bArrM16638d3;
        byte[] bArrM16640f;
        C8783q c8783q = this.f32848a;
        SecureRandom secureRandom = this.f32849b;
        List list = c12229b.f46407a;
        List list2 = c12229b.f46408b;
        if (list.size() != 2) {
            throw new InvalidKeyException("Composite key must have exactly 2 components");
        }
        PublicKey publicKey = (PublicKey) list.get(0);
        PublicKey publicKey2 = (PublicKey) list.get(1);
        Provider providerM16642h = m16642h((list2 == null || list2.isEmpty()) ? null : (Provider) list2.get(0));
        Provider providerM16642h2 = m16642h((list2 == null || list2.size() <= 1) ? null : (Provider) list2.get(1));
        try {
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("ML-KEM", providerM16642h);
                C8783q c8783q2 = InterfaceC5009m.f23643x;
                C8783q c8783q3 = InterfaceC11575d.f44751a;
                keyGenerator.init(new C1499k(publicKey, C1499k.f6029f), secureRandom);
                C12243p c12243p = (C12243p) keyGenerator.generateKey();
                byte[] bArrM2647h = AbstractC1064d.m2647h(c12243p.f46444b);
                String strM16635b = CompositeIndex.m16635b(c8783q);
                if ("RSA".equals(strM16635b)) {
                    Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding", providerM16642h2);
                    cipher.init(1, publicKey2, f32847c, secureRandom);
                    bArrM16639e = new byte[32];
                    secureRandom.nextBytes(bArrM16639e);
                    bArrM16638d = cipher.doFinal(bArrM16639e);
                    bArrM16638d2 = m16638d(publicKey2);
                } else if ("ECDH".equals(strM16635b)) {
                    try {
                        AbstractC8792t abstractC8792t = C5003g.m12418q(C4478f0.m11895q(publicKey2.getEncoded()).f22022a.f21997b).f23585a;
                        if (!(abstractC8792t instanceof C8783q)) {
                            throw new IllegalArgumentException("Curve is not named (implicit parameters)");
                        }
                        String strM18019E = ((C8783q) abstractC8792t).m18019E();
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("ECDH", providerM16642h2);
                        keyPairGenerator.initialize(new ECGenParameterSpec(strM18019E), secureRandom);
                        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
                        bArrM16638d = m16638d(keyPairGenerateKeyPair.getPublic());
                        byte[] bArrM16638d4 = m16638d(publicKey2);
                        bArrM16639e = m16639e(providerM16642h2, "ECDH", publicKey2, privateKey);
                        bArrM16638d2 = bArrM16638d4;
                    } catch (Exception e2) {
                        throw new IllegalArgumentException("Cannot determine curve from EC public key: " + e2.getMessage(), e2);
                    }
                } else {
                    if ("X25519".equals(strM16635b)) {
                        KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance("X25519", providerM16642h2);
                        keyPairGenerator2.initialize(ScoverState.TYPE_NFC_SMART_COVER, secureRandom);
                        KeyPair keyPairGenerateKeyPair2 = keyPairGenerator2.generateKeyPair();
                        PrivateKey privateKey2 = keyPairGenerateKeyPair2.getPrivate();
                        bArrM16638d = m16638d(keyPairGenerateKeyPair2.getPublic());
                        bArrM16638d3 = m16638d(publicKey2);
                        bArrM16640f = m16640f(providerM16642h2, bArrM16638d3, "X25519", InterfaceC7769a.f32524a, 32, privateKey2);
                    } else {
                        if (!"X448".equals(strM16635b)) {
                            throw new NoSuchAlgorithmException("Unsupported traditional algorithm: " + strM16635b);
                        }
                        KeyPairGenerator keyPairGenerator3 = KeyPairGenerator.getInstance("X448", providerM16642h2);
                        keyPairGenerator3.initialize(448, secureRandom);
                        KeyPair keyPairGenerateKeyPair3 = keyPairGenerator3.generateKeyPair();
                        PrivateKey privateKey3 = keyPairGenerateKeyPair3.getPrivate();
                        bArrM16638d = m16638d(keyPairGenerateKeyPair3.getPublic());
                        bArrM16638d3 = m16638d(publicKey2);
                        bArrM16640f = m16640f(providerM16642h2, bArrM16638d3, "X448", InterfaceC7769a.f32525b, 56, privateKey3);
                    }
                    bArrM16639e = bArrM16640f;
                    bArrM16638d2 = bArrM16638d3;
                }
                C10022e c10022e = new C10022e(m16641g(c12243p.f46443a.getEncoded(), bArrM16639e, bArrM16638d, bArrM16638d2, c8783q), AbstractC1064d.m2652m(bArrM2647h, bArrM16638d));
                AbstractC1064d.m2646g(bArrM16639e);
                return c10022e;
            } catch (Exception e11) {
                throw new InvalidKeyException("Traditional encapsulation failed: " + e11.getMessage(), e11);
            }
        } catch (Throwable th2) {
            AbstractC1064d.m2646g(null);
            throw th2;
        }
    }
}
