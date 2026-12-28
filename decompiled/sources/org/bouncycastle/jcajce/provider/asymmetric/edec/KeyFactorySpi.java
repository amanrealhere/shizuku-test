package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1331a0;
import c10.C1337c0;
import c10.C1398w1;
import c10.C1404y1;
import c10.C1405z;
import c20.C1510v;
import c20.C1511w;
import c20.C1513y;
import c50.AbstractC1559c;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import f00.C4469b;
import f00.C4478f0;
import j10.AbstractC5986b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import o10.InterfaceC7769a;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8778o0;
import p410qz.C8783q;
import p522w9.AbstractC11188mb;
import p599yz.C12918q;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi implements AsymmetricKeyInfoConverter {

    /* JADX INFO: renamed from: c */
    public static final byte[] f33095c = AbstractC1559c.m3436a("3042300506032b656f033900");

    /* JADX INFO: renamed from: d */
    public static final byte[] f33096d = AbstractC1559c.m3436a("302a300506032b656e032100");

    /* JADX INFO: renamed from: e */
    public static final byte[] f33097e = AbstractC1559c.m3436a("3043300506032b6571033a00");

    /* JADX INFO: renamed from: f */
    public static final byte[] f33098f = AbstractC1559c.m3436a("302a300506032b6570032100");

    /* JADX INFO: renamed from: a */
    public final boolean f33099a;

    /* JADX INFO: renamed from: b */
    public final int f33100b;

    public static class Ed25519 extends KeyFactorySpi {
        public Ed25519() {
            super(112, false);
        }
    }

    public static class Ed448 extends KeyFactorySpi {
        public Ed448() {
            super(113, false);
        }
    }

    public static class EdDSA extends KeyFactorySpi {
        public EdDSA() {
            super(0, false);
        }
    }

    public static class X25519 extends KeyFactorySpi {
        public X25519() {
            super(MOCRLang.TELUGU, true);
        }
    }

    public static class X448 extends KeyFactorySpi {
        public X448() {
            super(111, true);
        }
    }

    public static class XDH extends KeyFactorySpi {
        public XDH() {
            super(0, true);
        }
    }

    public KeyFactorySpi(int i11, boolean z9) {
        this.f33099a = z9;
        this.f33100b = i11;
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: a */
    public final PublicKey mo330a(C4478f0 c4478f0) throws IOException {
        C8783q c8783q = c4478f0.f22022a.f21996a;
        boolean z9 = this.f33099a;
        int i11 = this.f33100b;
        if (!z9) {
            C8783q c8783q2 = InterfaceC7769a.f32527d;
            if (c8783q.m18033x(c8783q2) || c8783q.m18033x(InterfaceC7769a.f32526c)) {
                if ((i11 == 0 || i11 == 113) && c8783q.m18033x(c8783q2)) {
                    return new BCEdDSAPublicKey(c4478f0);
                }
                if ((i11 == 0 || i11 == 112) && c8783q.m18033x(InterfaceC7769a.f32526c)) {
                    return new BCEdDSAPublicKey(c4478f0);
                }
            }
        } else {
            if ((i11 == 0 || i11 == 111) && c8783q.m18033x(InterfaceC7769a.f32525b)) {
                return new BCXDHPublicKey(c4478f0);
            }
            if ((i11 == 0 || i11 == 110) && c8783q.m18033x(InterfaceC7769a.f32524a)) {
                return new BCXDHPublicKey(c4478f0);
            }
        }
        throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognized"));
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    /* JADX INFO: renamed from: b */
    public final PrivateKey mo331b(C12918q c12918q) throws IOException {
        C8783q c8783q = c12918q.f47790b.f21996a;
        boolean z9 = this.f33099a;
        int i11 = this.f33100b;
        if (!z9) {
            C8783q c8783q2 = InterfaceC7769a.f32527d;
            if (c8783q.m18033x(c8783q2) || c8783q.m18033x(InterfaceC7769a.f32526c)) {
                if ((i11 == 0 || i11 == 113) && c8783q.m18033x(c8783q2)) {
                    return new BCEdDSAPrivateKey(c12918q);
                }
                if ((i11 == 0 || i11 == 112) && c8783q.m18033x(InterfaceC7769a.f32526c)) {
                    return new BCEdDSAPrivateKey(c12918q);
                }
            }
        } else {
            if ((i11 == 0 || i11 == 111) && c8783q.m18033x(InterfaceC7769a.f32525b)) {
                return new BCXDHPrivateKey(c12918q);
            }
            if ((i11 == 0 || i11 == 110) && c8783q.m18033x(InterfaceC7769a.f32524a)) {
                return new BCXDHPrivateKey(c12918q);
            }
        }
        throw new IOException(AbstractC2834b.m8496m("algorithm identifier ", c8783q, " in key not recognized"));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof C1510v)) {
            return super.engineGeneratePrivate(keySpec);
        }
        try {
            AbstractC1333b abstractC1333bM13695d = AbstractC5986b.m13695d(((C1510v) keySpec).getEncoded(), null);
            if (abstractC1333bM13695d instanceof C1405z) {
                return new BCEdDSAPrivateKey((C1405z) abstractC1333bM13695d);
            }
            throw new InvalidKeySpecException("openssh private key not Ed25519 private key");
        } catch (RuntimeException e2) {
            throw ((InvalidKeySpecException) new InvalidKeySpecException("unable to decode OpenSSH private key: " + e2.getMessage()).initCause(e2));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        boolean z9 = keySpec instanceof X509EncodedKeySpec;
        int i11 = this.f33100b;
        if (z9) {
            byte[] encoded = ((X509EncodedKeySpec) keySpec).getEncoded();
            if (i11 == 0 || i11 == encoded[8]) {
                if (encoded[9] == 5 && encoded[10] == 0) {
                    C4478f0 c4478f0M11895q = C4478f0.m11895q(encoded);
                    C4469b c4469b = new C4469b(c4478f0M11895q.f22022a.f21996a);
                    C8778o0 c8778o0 = new C8778o0(c4478f0M11895q.f22023b.m17954C(), 0);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        C8737a1 c8737a1 = new C8737a1(c4469b, c8778o0);
                        c8737a1.f36616c = -1;
                        c8737a1.m18031t(byteArrayOutputStream, "DER");
                        encoded = byteArrayOutputStream.toByteArray();
                    } catch (IOException e2) {
                        throw new InvalidKeySpecException("attempt to reconstruct key failed: " + e2.getMessage());
                    }
                }
                switch (encoded[8]) {
                    case MOCRLang.TELUGU /* 110 */:
                        return new BCXDHPublicKey(f33096d, encoded);
                    case 111:
                        return new BCXDHPublicKey(f33095c, encoded);
                    case 112:
                        return new BCEdDSAPublicKey(f33098f, encoded);
                    case 113:
                        return new BCEdDSAPublicKey(f33097e, encoded);
                    default:
                        return super.engineGeneratePublic(keySpec);
                }
            }
        } else {
            if (keySpec instanceof C1513y) {
                byte[] encoded2 = ((C1513y) keySpec).getEncoded();
                switch (i11) {
                    case MOCRLang.TELUGU /* 110 */:
                        return new BCXDHPublicKey(new C1398w1(encoded2));
                    case 111:
                        return new BCXDHPublicKey(new C1404y1(encoded2));
                    case 112:
                        return new BCEdDSAPublicKey(new C1331a0(encoded2));
                    case 113:
                        return new BCEdDSAPublicKey(new C1337c0(encoded2));
                    default:
                        throw new InvalidKeySpecException("factory not a specific type, cannot recognise raw encoding");
                }
            }
            if (keySpec instanceof C1511w) {
                AbstractC1333b abstractC1333bM20487b = AbstractC11188mb.m20487b(((C1511w) keySpec).getEncoded());
                if (abstractC1333bM20487b instanceof C1331a0) {
                    return new BCEdDSAPublicKey(new byte[0], ((C1331a0) abstractC1333bM20487b).getEncoded());
                }
                throw new IllegalStateException("openssh public key not Ed25519 public key");
            }
        }
        return super.engineGeneratePublic(keySpec);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(C1510v.class) && (key instanceof BCEdDSAPrivateKey)) {
            try {
                return new C1510v(AbstractC5986b.m13694c(new C1405z(AbstractC8786r.m18027B(AbstractC8792t.m18030y(AbstractC8786r.m18027B(AbstractC8801w.m18046D(key.getEncoded()).mo18042F(2)).f36714a)).f36714a)));
            } catch (IOException e2) {
                throw new InvalidKeySpecException(e2.getMessage(), e2.getCause());
            }
        }
        if (cls.isAssignableFrom(C1511w.class) && (key instanceof BCEdDSAPublicKey)) {
            try {
                byte[] encoded = key.getEncoded();
                byte[] bArr = f33098f;
                if (AbstractC1064d.m2642c(bArr, encoded, bArr.length, encoded.length - 32)) {
                    return new C1511w(AbstractC11188mb.m20486a(new C1331a0(encoded, bArr.length)));
                }
                throw new InvalidKeySpecException("Invalid Ed25519 public key encoding");
            } catch (IOException e11) {
                throw new InvalidKeySpecException(e11.getMessage(), e11.getCause());
            }
        }
        if (cls.isAssignableFrom(C1513y.class)) {
            if (key instanceof BCXDHPublicKey) {
                AbstractC1333b abstractC1333b = ((BCXDHPublicKey) key).f33082a;
                return new C1513y(abstractC1333b instanceof C1404y1 ? AbstractC1064d.m2647h(((C1404y1) abstractC1333b).f5687b) : AbstractC1064d.m2647h(((C1398w1) abstractC1333b).f5672b));
            }
            if (key instanceof BCEdDSAPublicKey) {
                AbstractC1333b abstractC1333b2 = ((BCEdDSAPublicKey) key).f33076a;
                return new C1513y(abstractC1333b2 instanceof C1337c0 ? ((C1337c0) abstractC1333b2).getEncoded() : ((C1331a0) abstractC1333b2).getEncoded());
            }
        }
        return super.engineGetKeySpec(key, cls);
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        throw new InvalidKeyException("key type unknown");
    }
}
