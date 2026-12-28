package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import c10.C1383r1;
import c10.C1388t0;
import c20.C1495g;
import c20.C1512x;
import c50.AbstractC1559c;
import com.samsung.android.ocr.AbstractC2834b;
import d20.C3821a;
import d20.InterfaceC3822b;
import f00.C4469b;
import f00.C4473d;
import f00.C4478f0;
import f00.C4479g;
import f00.C4488k0;
import f00.C4489l;
import f00.C4497p;
import f00.C4498q;
import f00.C4499r;
import f00.C4504w;
import f00.InterfaceC4496o0;
import g20.InterfaceC5041h;
import h00.AbstractC5254o;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import j10.AbstractC5985a;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.NoSuchElementException;
import java.util.Vector;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l00.C6479c0;
import l00.C6485f0;
import l00.C6515z;
import l10.C6523b;
import org.bouncycastle.jcajce.provider.keystore.util.AdaptingKeyStoreSpi;
import org.bouncycastle.jcajce.provider.util.SecurityExceptions;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.JDKPKCS12StoreParameter;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.C8737a1;
import p410qz.C8740b1;
import p410qz.C8746d1;
import p410qz.C8748e0;
import p410qz.C8754g0;
import p410qz.C8756h;
import p410qz.C8763j0;
import p410qz.C8765k;
import p410qz.C8768l;
import p410qz.C8775n0;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10279v;
import p509vt.C10806c;
import p536wz.InterfaceC11575d;
import p599yz.C12902a;
import p599yz.C12903b;
import p599yz.C12904c;
import p599yz.C12906e;
import p599yz.C12907f;
import p599yz.C12908g;
import p599yz.C12909h;
import p599yz.C12910i;
import p599yz.C12912k;
import p599yz.C12913l;
import p599yz.C12914m;
import p599yz.C12915n;
import p599yz.C12917p;
import p599yz.C12918q;
import p599yz.C12924w;
import p599yz.C12925x;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;
import q00.C8486p;
import t10.InterfaceC9705c;
import tz.C9930c;
import w10.InterfaceC10920b;
import x00.C11592b;
import y10.C12233f;
import y10.C12234g;

/* JADX INFO: loaded from: classes2.dex */
public class PKCS12KeyStoreSpi extends KeyStoreSpi implements InterfaceC12916o, InterfaceC4496o0 {

    /* JADX INFO: renamed from: Z */
    public static final Logger f33497Z = Logger.getLogger(PKCS12KeyStoreSpi.class.getName());

    /* JADX INFO: renamed from: H */
    public final CertificateFactory f33498H;

    /* JADX INFO: renamed from: L */
    public final C8783q f33499L;

    /* JADX INFO: renamed from: M */
    public final C8783q f33500M;

    /* JADX INFO: renamed from: a */
    public final C3821a f33504a = new C3821a();

    /* JADX INFO: renamed from: b */
    public IgnoresCaseHashtable f33505b = new IgnoresCaseHashtable();

    /* JADX INFO: renamed from: c */
    public IgnoresCaseHashtable f33506c = new IgnoresCaseHashtable();

    /* JADX INFO: renamed from: d */
    public IgnoresCaseHashtable f33507d = new IgnoresCaseHashtable();

    /* JADX INFO: renamed from: e */
    public Hashtable f33508e = new Hashtable();

    /* JADX INFO: renamed from: f */
    public Hashtable f33509f = new Hashtable();

    /* JADX INFO: renamed from: s */
    public final SecureRandom f33510s = AbstractC5254o.m12722b();

    /* JADX INFO: renamed from: Q */
    public C4469b f33501Q = new C4469b(InterfaceC10920b.f43526f, C8799v0.f36735b);

    /* JADX INFO: renamed from: X */
    public int f33502X = 1200000;

    /* JADX INFO: renamed from: Y */
    public int f33503Y = 20;

    public static class BCPKCS12KeyStore extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStore() {
            super(new C3821a(), new PKCS12KeyStoreSpi(new C3821a(), InterfaceC12916o.f47761d2, InterfaceC12916o.f47767g2));
        }
    }

    public static class BCPKCS12KeyStore3DES extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStore3DES() {
            C3821a c3821a = new C3821a();
            C3821a c3821a2 = new C3821a();
            C8783q c8783q = InterfaceC12916o.f47761d2;
            super(c3821a, new PKCS12KeyStoreSpi(c3821a2, c8783q, c8783q));
        }
    }

    public static class BCPKCS12KeyStoreAES256 extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStoreAES256() {
            super(new C3821a(), new PKCS12KeyStoreSpi(new C3821a(), InterfaceC11575d.f44735P, InterfaceC11575d.f44797x));
        }
    }

    public static class BCPKCS12KeyStoreAES256GCM extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStoreAES256GCM() {
            super(new C3821a(), new PKCS12KeyStoreSpi(new C3821a(), InterfaceC11575d.f44743T, InterfaceC11575d.f44707B));
        }
    }

    public class CertId {

        /* JADX INFO: renamed from: a */
        public byte[] f33511a;

        public CertId(PublicKey publicKey) {
            this.f33511a = AbstractC1064d.m2647h((byte[]) PKCS12KeyStoreSpi.m16843d(publicKey).f22025b);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof CertId) {
                return Arrays.equals(this.f33511a, ((CertId) obj).f33511a);
            }
            return false;
        }

        public final int hashCode() {
            return AbstractC1064d.m2664y(this.f33511a);
        }
    }

    public static class DefPKCS12KeyStore extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStore() {
            super(new C10806c((byte) 0, 3), new PKCS12KeyStoreSpi(new C10806c((byte) 0, 3), InterfaceC12916o.f47761d2, InterfaceC12916o.f47767g2));
        }
    }

    public static class DefPKCS12KeyStore3DES extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStore3DES() {
            C10806c c10806c = new C10806c((byte) 0, 3);
            C10806c c10806c2 = new C10806c((byte) 0, 3);
            C8783q c8783q = InterfaceC12916o.f47761d2;
            super(c10806c, new PKCS12KeyStoreSpi(c10806c2, c8783q, c8783q));
        }
    }

    public static class DefPKCS12KeyStoreAES256 extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStoreAES256() {
            super(new C3821a(), new PKCS12KeyStoreSpi(new C3821a(), InterfaceC11575d.f44735P, InterfaceC11575d.f44797x));
        }
    }

    public static class DefPKCS12KeyStoreAES256GCM extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStoreAES256GCM() {
            super(new C3821a(), new PKCS12KeyStoreSpi(new C3821a(), InterfaceC11575d.f44743T, InterfaceC11575d.f44707B));
        }
    }

    public static class IgnoresCaseHashtable {

        /* JADX INFO: renamed from: a */
        public final Hashtable f33512a = new Hashtable();

        /* JADX INFO: renamed from: b */
        public final Hashtable f33513b = new Hashtable();

        /* JADX INFO: renamed from: a */
        public final Object m16853a(String str) {
            String str2 = (String) this.f33513b.get(str == null ? null : AbstractC1071k.m2677e(str));
            if (str2 == null) {
                return null;
            }
            return this.f33512a.get(str2);
        }

        /* JADX INFO: renamed from: b */
        public final Enumeration m16854b() {
            return new Hashtable(this.f33512a).keys();
        }

        /* JADX INFO: renamed from: c */
        public final void m16855c(Object obj, String str) {
            String strM2677e = str == null ? null : AbstractC1071k.m2677e(str);
            Hashtable hashtable = this.f33513b;
            String str2 = (String) hashtable.get(strM2677e);
            Hashtable hashtable2 = this.f33512a;
            if (str2 != null) {
                hashtable2.remove(str2);
            }
            hashtable.put(strM2677e, str);
            hashtable2.put(str, obj);
        }

        /* JADX INFO: renamed from: d */
        public final Object m16856d(String str) {
            String str2 = (String) this.f33513b.remove(str == null ? null : AbstractC1071k.m2677e(str));
            if (str2 == null) {
                return null;
            }
            return this.f33512a.remove(str2);
        }
    }

    public PKCS12KeyStoreSpi(InterfaceC3822b interfaceC3822b, C8783q c8783q, C8783q c8783q2) {
        this.f33499L = c8783q;
        this.f33500M = c8783q2;
        try {
            this.f33498H = interfaceC3822b.mo11176v("X.509");
        } catch (Exception e2) {
            throw new IllegalArgumentException(AbstractC8471a.m17548i(e2, new StringBuilder("can't create cert factory - ")));
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m16841a(C3821a c3821a, C4469b c4469b, byte[] bArr, int i11, char[] cArr, boolean z9, byte[] bArr2) throws IOException {
        C8783q c8783q = c4469b.f21996a;
        if (InterfaceC12916o.f47772l1.m18033x(c8783q)) {
            C12914m c12914mM22406q = C12914m.m22406q(c4469b.f21997b);
            if (c12914mM22406q == null) {
                throw new IOException("If the DigestAlgorithmIdentifier is id-PBMAC1, then the parameters field must contain valid PBMAC1-params parameters.");
            }
            C4469b c4469b2 = c12914mM22406q.f47712a;
            if (InterfaceC12916o.f47770j1.m18033x(c4469b2.f21996a)) {
                C12913l c12913lM22402q = C12913l.m22402q(c4469b2.f21997b);
                if (c12913lM22402q.m22403r() == null) {
                    throw new IOException("Key length must be present when using PBMAC1.");
                }
                C11592b c11592b = new C11592b((InterfaceC5264w) m16844h(c12914mM22406q.f47713b.f21996a));
                C8486p c8486p = new C8486p(m16844h(c12913lM22402q.m22404s().f21996a));
                c8486p.m12704u(PKCS12Util.m16877e(c12913lM22402q.f47709b.m17999D()), AbstractC1071k.m2679g(cArr), c12913lM22402q.m22405t());
                BigInteger bigIntegerM22403r = c12913lM22402q.m22403r();
                BigInteger bigInteger = AbstractC1062b.f4799a;
                C1388t0 c1388t0Mo12688e = c8486p.mo12688e(bigIntegerM22403r.intValueExact() * 8);
                AbstractC1064d.m2646g((byte[]) c8486p.f24413b);
                c11592b.mo307a(c1388t0Mo12688e);
                c11592b.mo311e(0, bArr2.length, bArr2);
                byte[] bArr3 = new byte[c11592b.f44851b];
                c11592b.mo309c(0, bArr3);
                return bArr3;
            }
        }
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i11);
        C12233f c12233f = new C12233f(cArr, z9);
        char[] cArr2 = c12233f.f46417a;
        try {
            Mac mac = Mac.getInstance(c8783q.m18019E(), (Provider) c3821a.f21320b);
            mac.init(c12233f, pBEParameterSpec);
            mac.update(bArr2);
            return mac.doFinal();
        } finally {
            Arrays.fill(cArr2, (char) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static C12924w m16842c(String str, Certificate certificate, boolean z9) {
        boolean z11;
        C8805x0 c8805x0 = new C8805x0(certificate.getEncoded());
        C8756h c8756h = new C8756h();
        boolean z12 = certificate instanceof InterfaceC5041h;
        C8783q c8783q = InterfaceC12916o.f47721F1;
        if (z12) {
            InterfaceC5041h interfaceC5041h = (InterfaceC5041h) certificate;
            C8775n0 c8775n0 = (C8775n0) interfaceC5041h.mo12515c(c8783q);
            if (z9 && ((c8775n0 == null || !c8775n0.mo10909h().equals(str)) && str != null)) {
                interfaceC5041h.mo12516d(c8783q, new C8775n0(str));
            }
            Enumeration enumerationMo12517e = interfaceC5041h.mo12517e();
            z11 = false;
            while (enumerationMo12517e.hasMoreElements()) {
                C8783q c8783q2 = (C8783q) enumerationMo12517e.nextElement();
                if (!c8783q2.m18033x(InterfaceC12916o.f47722G1) && !c8783q2.m18033x(InterfaceC9705c.f40066w)) {
                    C8756h c8756h2 = new C8756h();
                    c8756h2.m17969a(c8783q2);
                    c8756h2.m17969a(new C8740b1(interfaceC5041h.mo12515c(c8783q2)));
                    C8737a1 c8737a1 = new C8737a1(c8756h2);
                    c8737a1.f36616c = -1;
                    c8756h.m17969a(c8737a1);
                    z11 = true;
                }
            }
        } else {
            z11 = false;
        }
        if (!z11) {
            C8756h c8756h3 = new C8756h();
            c8756h3.m17969a(c8783q);
            C8740b1 c8740b1 = new C8740b1(new C8775n0(str));
            c8740b1.f36622d = -1;
            c8756h3.m17969a(c8740b1);
            C8737a1 c8737a2 = new C8737a1(c8756h3);
            c8737a2.f36616c = -1;
            c8756h.m17969a(c8737a2);
        }
        if (certificate instanceof X509Certificate) {
            AbstractC8786r abstractC8786rM11918r = C4499r.m11918r(C4488k0.m11904q(((X509Certificate) certificate).getTBSCertificate()).f22054Q, C4498q.f22111k2);
            C8737a1 c8737a3 = new C8737a1(InterfaceC9705c.f40066w, abstractC8786rM11918r != null ? new C8740b1(C4497p.m11915q(abstractC8786rM11918r.f36714a).m11916r()) : new C8740b1(C4504w.f22137b));
            c8737a3.f36616c = -1;
            c8756h.m17969a(c8737a3);
        }
        C8737a1 c8737a4 = new C8737a1(InterfaceC12916o.f47723H1, new C8746d1(true, 0, c8805x0));
        c8737a4.f36616c = -1;
        C8740b1 c8740b2 = new C8740b1(c8756h, true);
        c8740b2.f36622d = -1;
        return new C12924w(InterfaceC12916o.f47751Y1, c8737a4, c8740b2);
    }

    /* JADX INFO: renamed from: d */
    public static C4479g m16843d(PublicKey publicKey) {
        try {
            C4478f0 c4478f0M11895q = C4478f0.m11895q(publicKey.getEncoded());
            int i11 = AbstractC5985a.f26833a;
            C6515z c6515z = new C6515z();
            byte[] bArr = new byte[20];
            byte[] bArrM17954C = c4478f0M11895q.f22023b.m17954C();
            c6515z.mo11227e(0, bArrM17954C.length, bArrM17954C);
            c6515z.mo11225c(0, bArr);
            return new C4479g(bArr);
        } catch (Exception e2) {
            throw AbstractC1064d.m2614B(e2, "error creating key");
        }
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC5263v m16844h(C8783q c8783q) {
        if (InterfaceC12916o.f47781u1.m18033x(c8783q)) {
            return new C6479c0();
        }
        if (InterfaceC12916o.f47783w1.m18033x(c8783q)) {
            return new C6485f0();
        }
        throw new IllegalArgumentException(AbstractC2834b.m8495l("unknown prf id ", c8783q));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m16845i(C8783q c8783q) {
        return c8783q.m18033x(InterfaceC11575d.f44735P) || c8783q.m18033x(InterfaceC11575d.f44743T) || c8783q.m18033x(InterfaceC11575d.f44797x) || c8783q.m18033x(InterfaceC11575d.f44707B);
    }

    /* JADX INFO: renamed from: b */
    public final Cipher m16846b(int i11, char[] cArr, C4469b c4469b) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C12912k c12912kM22401q = C12912k.m22401q(c4469b.f21997b);
        C12913l c12913lM22402q = C12913l.m22402q(c12912kM22401q.f47705a.f47698a.f21997b);
        C12908g c12908g = c12912kM22401q.f47706b;
        C4469b c4469bM11870q = C4469b.m11870q(c12908g);
        String strM18019E = c12912kM22401q.f47705a.f47698a.f21996a.m18019E();
        C3821a c3821a = this.f33504a;
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(strM18019E, (Provider) c3821a.f21320b);
        byte[] bArrM22405t = c12913lM22402q.m22405t();
        int iM16877e = PKCS12Util.m16877e(c12913lM22402q.f47709b.m17999D());
        Integer num = (Integer) PKCS12Util.f33532b.get(c4469bM11870q.f21996a);
        int iIntValue = num == null ? -1 : num.intValue();
        C4469b c4469b2 = c12913lM22402q.f47711d;
        SecretKey secretKeyGenerateSecret = secretKeyFactory.generateSecret((c4469b2 == null || c4469b2.equals(C12913l.f47707e)) ? new PBEKeySpec(cArr, bArrM22405t, iM16877e, iIntValue) : new C1512x(cArr, bArrM22405t, iM16877e, iIntValue, c12913lM22402q.m22404s()));
        Cipher cipher = Cipher.getInstance(c12908g.f47697a.f21996a.m18019E(), (Provider) c3821a.f21320b);
        InterfaceC8753g interfaceC8753g = c12908g.f47697a.f21997b;
        if (interfaceC8753g instanceof AbstractC8786r) {
            cipher.init(i11, secretKeyGenerateSecret, new IvParameterSpec(AbstractC8786r.m18027B(interfaceC8753g).f36714a));
            return cipher;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
        if (abstractC8801wM18046D.mo18042F(1) instanceof C8783q) {
            C9930c c9930cM19188q = C9930c.m19188q(interfaceC8753g);
            cipher.init(i11, secretKeyGenerateSecret, new C1495g(c9930cM19188q.f40662b, AbstractC1064d.m2647h(c9930cM19188q.f40661a.f36714a)));
            return cipher;
        }
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(c4469bM11870q.f21996a.m18019E(), (Provider) c3821a.f21320b);
        try {
            algorithmParameters.init(abstractC8801wM18046D.getEncoded());
            cipher.init(i11, secretKeyGenerateSecret, algorithmParameters);
            return cipher;
        } catch (IOException e2) {
            throw new InvalidKeySpecException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m16847e(boolean z9, C4469b c4469b, char[] cArr, boolean z11, byte[] bArr) throws IOException {
        C8783q c8783q = c4469b.f21996a;
        int i11 = z9 ? 1 : 2;
        if (!c8783q.m18021I(InterfaceC12916o.f47755a2)) {
            if (!c8783q.m18033x(InterfaceC12916o.f47771k1)) {
                throw new IOException(AbstractC2834b.m8495l("unknown PBE algorithm: ", c8783q));
            }
            try {
                return m16846b(i11, cArr, c4469b).doFinal(bArr);
            } catch (Exception e2) {
                throw AbstractC1064d.m2620H(e2, "exception decrypting data - " + e2.toString());
            }
        }
        C12915n c12915nM22407q = C12915n.m22407q(c4469b.f21997b);
        C12233f c12233f = new C12233f(cArr, z11);
        char[] cArr2 = c12233f.f46417a;
        try {
            try {
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(c12915nM22407q.f47715b.f36714a, PKCS12Util.m16877e(c12915nM22407q.f47714a.m17999D()));
                Cipher cipher = Cipher.getInstance(c8783q.m18019E(), (Provider) this.f33504a.f21320b);
                cipher.init(i11, c12233f, pBEParameterSpec);
                byte[] bArrDoFinal = cipher.doFinal(bArr);
                Arrays.fill(cArr2, (char) 0);
                return bArrDoFinal;
            } catch (Exception e11) {
                throw AbstractC1064d.m2620H(e11, "exception decrypting data - " + e11.toString());
            }
        } catch (Throwable th2) {
            Arrays.fill(cArr2, (char) 0);
            throw th2;
        }
    }

    @Override // java.security.KeyStoreSpi
    public final Enumeration engineAliases() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationM16854b = this.f33507d.m16854b();
        while (enumerationM16854b.hasMoreElements()) {
            hashtable.put(enumerationM16854b.nextElement(), "cert");
        }
        Enumeration enumerationM16854b2 = this.f33505b.m16854b();
        while (enumerationM16854b2.hasMoreElements()) {
            String str = (String) enumerationM16854b2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.keys();
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineContainsAlias(String str) {
        return (this.f33507d.m16853a(str) == null && this.f33505b.m16853a(str) == null) ? false : true;
    }

    @Override // java.security.KeyStoreSpi
    public final void engineDeleteEntry(String str) {
        String str2;
        Certificate certificate;
        Certificate certificate2 = (Certificate) this.f33507d.m16856d(str);
        if (certificate2 != null) {
            this.f33508e.remove(new CertId(certificate2.getPublicKey()));
        }
        if (((Key) this.f33505b.m16856d(str)) == null || (str2 = (String) this.f33506c.m16856d(str)) == null || (certificate = (Certificate) this.f33509f.remove(str2)) == null) {
            return;
        }
        this.f33508e.remove(new CertId(certificate.getPublicKey()));
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate engineGetCertificate(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificate.");
        }
        Certificate certificate = (Certificate) this.f33507d.m16853a(str);
        if (certificate != null) {
            return certificate;
        }
        String str2 = (String) this.f33506c.m16853a(str);
        Hashtable hashtable = this.f33509f;
        return (Certificate) (str2 != null ? hashtable.get(str2) : hashtable.get(str));
    }

    @Override // java.security.KeyStoreSpi
    public final String engineGetCertificateAlias(Certificate certificate) {
        Enumeration enumerationElements = this.f33507d.f33512a.elements();
        Enumeration enumerationM16854b = this.f33507d.m16854b();
        while (enumerationElements.hasMoreElements()) {
            Certificate certificate2 = (Certificate) enumerationElements.nextElement();
            String str = (String) enumerationM16854b.nextElement();
            if (certificate2.equals(certificate)) {
                return str;
            }
        }
        Enumeration enumerationElements2 = this.f33509f.elements();
        Enumeration enumerationKeys = this.f33509f.keys();
        while (enumerationElements2.hasMoreElements()) {
            Certificate certificate3 = (Certificate) enumerationElements2.nextElement();
            String str2 = (String) enumerationKeys.nextElement();
            if (certificate3.equals(certificate)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // java.security.KeyStoreSpi
    public final Certificate[] engineGetCertificateChain(String str) {
        Certificate certificateEngineGetCertificate;
        Certificate certificate;
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificateChain.");
        }
        if (!engineIsKeyEntry(str) || (certificateEngineGetCertificate = engineGetCertificate(str)) == null) {
            return null;
        }
        Vector vector = new Vector();
        while (certificateEngineGetCertificate != null) {
            X509Certificate x509Certificate = (X509Certificate) certificateEngineGetCertificate;
            byte[] extensionValue = x509Certificate.getExtensionValue(C4498q.f22109i2.m18019E());
            if (extensionValue == null) {
                certificate = null;
            } else {
                AbstractC8786r abstractC8786r = C4473d.m11890q(AbstractC8786r.m18027B(extensionValue).f36714a).f22013a;
                byte[] bArr = abstractC8786r != null ? abstractC8786r.f36714a : null;
                if (bArr != null) {
                    Hashtable hashtable = this.f33508e;
                    CertId certId = new CertId();
                    certId.f33511a = bArr;
                    certificate = (Certificate) hashtable.get(certId);
                } else {
                    certificate = null;
                }
            }
            if (certificate == null) {
                Principal issuerDN = x509Certificate.getIssuerDN();
                if (!issuerDN.equals(x509Certificate.getSubjectDN())) {
                    Enumeration enumerationKeys = this.f33508e.keys();
                    while (enumerationKeys.hasMoreElements()) {
                        X509Certificate x509Certificate2 = (X509Certificate) this.f33508e.get(enumerationKeys.nextElement());
                        if (x509Certificate2.getSubjectDN().equals(issuerDN)) {
                            try {
                                x509Certificate.verify(x509Certificate2.getPublicKey());
                                certificate = x509Certificate2;
                                break;
                            } catch (Exception unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            if (!vector.contains(certificateEngineGetCertificate)) {
                vector.addElement(certificateEngineGetCertificate);
                if (certificate != certificateEngineGetCertificate) {
                    certificateEngineGetCertificate = certificate;
                }
            }
            certificateEngineGetCertificate = null;
        }
        int size = vector.size();
        Certificate[] certificateArr = new Certificate[size];
        for (int i11 = 0; i11 != size; i11++) {
            certificateArr[i11] = (Certificate) vector.elementAt(i11);
        }
        return certificateArr;
    }

    @Override // java.security.KeyStoreSpi
    public final Date engineGetCreationDate(String str) {
        if (str == null) {
            throw new NullPointerException("alias == null");
        }
        if (this.f33505b.m16853a(str) == null && this.f33507d.m16853a(str) == null) {
            return null;
        }
        return new Date();
    }

    @Override // java.security.KeyStoreSpi
    public final Key engineGetKey(String str, char[] cArr) {
        if (str != null) {
            return (Key) this.f33505b.m16853a(str);
        }
        throw new IllegalArgumentException("null alias passed to getKey.");
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsCertificateEntry(String str) {
        return this.f33507d.m16853a(str) != null && this.f33505b.m16853a(str) == null;
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsKeyEntry(String str) {
        return this.f33505b.m16853a(str) != null;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0367 A[Catch: RuntimeException -> 0x043f, TryCatch #4 {RuntimeException -> 0x043f, blocks: (B:37:0x00db, B:39:0x00e3, B:41:0x00fe, B:44:0x0114, B:45:0x0129, B:47:0x012f, B:49:0x0141, B:61:0x0189, B:50:0x014c, B:52:0x0152, B:54:0x0158, B:56:0x015e, B:57:0x0162, B:59:0x0168, B:60:0x016c, B:85:0x026e, B:63:0x019c, B:65:0x01ac, B:66:0x01db, B:68:0x01e1, B:70:0x01f3, B:82:0x0238, B:71:0x01f7, B:73:0x01fd, B:75:0x0205, B:77:0x020b, B:78:0x020f, B:80:0x0215, B:81:0x0219, B:84:0x023f, B:89:0x027f, B:90:0x0295, B:92:0x029b, B:95:0x02c2, B:97:0x02c7, B:98:0x02cc, B:100:0x02cf, B:102:0x02d2, B:104:0x02f1, B:107:0x02fc, B:109:0x0305, B:111:0x030b, B:113:0x0324, B:118:0x0334, B:128:0x035f, B:130:0x0367, B:131:0x036f, B:133:0x0375, B:121:0x0342, B:122:0x0349, B:123:0x034a, B:125:0x0354, B:126:0x0358, B:136:0x0382, B:137:0x0387, B:141:0x0391, B:143:0x03a1, B:145:0x03a9, B:152:0x03f7, B:148:0x03da, B:151:0x03f2, B:156:0x0409, B:157:0x0421, B:154:0x03ff, B:155:0x0408, B:162:0x042a, B:164:0x042d, B:167:0x0436, B:168:0x043d, B:94:0x02b1), top: B:184:0x00db, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x036f A[Catch: RuntimeException -> 0x043f, TryCatch #4 {RuntimeException -> 0x043f, blocks: (B:37:0x00db, B:39:0x00e3, B:41:0x00fe, B:44:0x0114, B:45:0x0129, B:47:0x012f, B:49:0x0141, B:61:0x0189, B:50:0x014c, B:52:0x0152, B:54:0x0158, B:56:0x015e, B:57:0x0162, B:59:0x0168, B:60:0x016c, B:85:0x026e, B:63:0x019c, B:65:0x01ac, B:66:0x01db, B:68:0x01e1, B:70:0x01f3, B:82:0x0238, B:71:0x01f7, B:73:0x01fd, B:75:0x0205, B:77:0x020b, B:78:0x020f, B:80:0x0215, B:81:0x0219, B:84:0x023f, B:89:0x027f, B:90:0x0295, B:92:0x029b, B:95:0x02c2, B:97:0x02c7, B:98:0x02cc, B:100:0x02cf, B:102:0x02d2, B:104:0x02f1, B:107:0x02fc, B:109:0x0305, B:111:0x030b, B:113:0x0324, B:118:0x0334, B:128:0x035f, B:130:0x0367, B:131:0x036f, B:133:0x0375, B:121:0x0342, B:122:0x0349, B:123:0x034a, B:125:0x0354, B:126:0x0358, B:136:0x0382, B:137:0x0387, B:141:0x0391, B:143:0x03a1, B:145:0x03a9, B:152:0x03f7, B:148:0x03da, B:151:0x03f2, B:156:0x0409, B:157:0x0421, B:154:0x03ff, B:155:0x0408, B:162:0x042a, B:164:0x042d, B:167:0x0436, B:168:0x043d, B:94:0x02b1), top: B:184:0x00db, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0375 A[Catch: RuntimeException -> 0x043f, TryCatch #4 {RuntimeException -> 0x043f, blocks: (B:37:0x00db, B:39:0x00e3, B:41:0x00fe, B:44:0x0114, B:45:0x0129, B:47:0x012f, B:49:0x0141, B:61:0x0189, B:50:0x014c, B:52:0x0152, B:54:0x0158, B:56:0x015e, B:57:0x0162, B:59:0x0168, B:60:0x016c, B:85:0x026e, B:63:0x019c, B:65:0x01ac, B:66:0x01db, B:68:0x01e1, B:70:0x01f3, B:82:0x0238, B:71:0x01f7, B:73:0x01fd, B:75:0x0205, B:77:0x020b, B:78:0x020f, B:80:0x0215, B:81:0x0219, B:84:0x023f, B:89:0x027f, B:90:0x0295, B:92:0x029b, B:95:0x02c2, B:97:0x02c7, B:98:0x02cc, B:100:0x02cf, B:102:0x02d2, B:104:0x02f1, B:107:0x02fc, B:109:0x0305, B:111:0x030b, B:113:0x0324, B:118:0x0334, B:128:0x035f, B:130:0x0367, B:131:0x036f, B:133:0x0375, B:121:0x0342, B:122:0x0349, B:123:0x034a, B:125:0x0354, B:126:0x0358, B:136:0x0382, B:137:0x0387, B:141:0x0391, B:143:0x03a1, B:145:0x03a9, B:152:0x03f7, B:148:0x03da, B:151:0x03f2, B:156:0x0409, B:157:0x0421, B:154:0x03ff, B:155:0x0408, B:162:0x042a, B:164:0x042d, B:167:0x0436, B:168:0x043d, B:94:0x02b1), top: B:184:0x00db, inners: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.security.KeyStoreSpi
    public final void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        char[] cArr2;
        boolean z9;
        boolean z11;
        boolean z12;
        boolean zM16852l;
        String strMo10909h;
        boolean z13;
        int i11;
        boolean z14;
        boolean z15;
        PKCS12KeyStoreSpi pKCS12KeyStoreSpi = this;
        C8783q c8783q = InterfaceC12916o.f47786z1;
        C3821a c3821a = pKCS12KeyStoreSpi.f33504a;
        if (inputStream == null) {
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        bufferedInputStream.mark(10);
        int i12 = bufferedInputStream.read();
        if (i12 < 0) {
            throw new EOFException("no data in keystore stream");
        }
        if (i12 != 48) {
            throw new IOException("stream does not represent a PKCS12 key store");
        }
        bufferedInputStream.reset();
        try {
            C12917p c12917pM22408q = C12917p.m22408q(new C8765k(bufferedInputStream).m17990e());
            C12904c c12904c = c12917pM22408q.f47787a;
            Vector vector = new Vector();
            C12910i c12910i = c12917pM22408q.f47788b;
            if (c12910i == null) {
                cArr2 = cArr;
                z9 = false;
                z11 = true;
            } else {
                if (cArr == null) {
                    throw new NullPointerException("no password supplied when one expected");
                }
                try {
                    C4489l c4489l = c12910i.f47700a;
                    pKCS12KeyStoreSpi.f33501Q = c4489l.f22063b;
                    byte[] bArrM2647h = AbstractC1064d.m2647h(c12910i.f47701b);
                    pKCS12KeyStoreSpi.f33502X = PKCS12Util.m16877e(c12910i.f47702c);
                    pKCS12KeyStoreSpi.f33503Y = bArrM2647h.length;
                    byte[] bArr = AbstractC8786r.m18027B(PKCS12Util.m16873a(c12904c)).f36714a;
                    cArr2 = cArr;
                    byte[] bArrM16841a = m16841a(c3821a, pKCS12KeyStoreSpi.f33501Q, bArrM2647h, pKCS12KeyStoreSpi.f33502X, cArr2, false, bArr);
                    byte[] bArrM2647h2 = AbstractC1064d.m2647h(c4489l.f22062a);
                    if (AbstractC1064d.m2657r(bArrM16841a, bArrM2647h2)) {
                        z15 = false;
                    } else {
                        if (cArr2.length > 0) {
                            throw AbstractC1064d.m2620H(new UnrecoverableKeyException("PKCS12 key store mac invalid"), "PKCS12 key store mac invalid - wrong password or corrupted file");
                        }
                        if (!AbstractC1064d.m2657r(m16841a(c3821a, pKCS12KeyStoreSpi.f33501Q, bArrM2647h, pKCS12KeyStoreSpi.f33502X, cArr2, true, bArr), bArrM2647h2)) {
                            throw AbstractC1064d.m2620H(new UnrecoverableKeyException("PKCS12 key store mac invalid"), "PKCS12 key store mac invalid - wrong password or corrupted file");
                        }
                        z15 = true;
                    }
                    z9 = z15;
                    z11 = false;
                } catch (IOException e2) {
                    throw e2;
                } catch (Exception e11) {
                    throw AbstractC1064d.m2620H(e11, "error constructing MAC: " + e11.toString());
                }
            }
            pKCS12KeyStoreSpi.f33505b = new IgnoresCaseHashtable();
            pKCS12KeyStoreSpi.f33506c = new IgnoresCaseHashtable();
            try {
                if (c12904c.f47688a.m18033x(c8783q)) {
                    C12904c[] c12904cArr = C12902a.m22394q(AbstractC8786r.m18027B(PKCS12Util.m16873a(c12904c)).f36714a).f47684a;
                    int length = c12904cArr.length;
                    C12904c[] c12904cArr2 = new C12904c[length];
                    System.arraycopy(c12904cArr, 0, c12904cArr2, 0, length);
                    int i13 = 0;
                    zM16852l = false;
                    z12 = true;
                    while (i13 != length) {
                        boolean zM18033x = c12904cArr2[i13].f47688a.m18033x(c8783q);
                        C8783q c8783q2 = InterfaceC12916o.f47753Z1;
                        C8783q c8783q3 = InterfaceC12916o.f47747W1;
                        C8783q c8783q4 = InterfaceC12916o.f47751Y1;
                        boolean z16 = z12;
                        C8783q c8783q5 = InterfaceC12916o.f47749X1;
                        Logger logger = f33497Z;
                        if (zM18033x) {
                            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(AbstractC8786r.m18027B(PKCS12Util.m16873a(c12904cArr2[i13])).f36714a);
                            z14 = z11;
                            boolean zM16852l2 = zM16852l;
                            int i14 = 0;
                            while (i14 != abstractC8801wM18046D.size()) {
                                C12924w c12924wM22416q = C12924w.m22416q(abstractC8801wM18046D.mo18042F(i14));
                                AbstractC8801w abstractC8801w = abstractC8801wM18046D;
                                C8783q c8783q6 = c12924wM22416q.f47822a;
                                if (c8783q6.m18033x(c8783q5)) {
                                    zM16852l2 = pKCS12KeyStoreSpi.m16852l(c12924wM22416q, cArr2, z9);
                                    z16 = false;
                                } else if (c8783q6.m18033x(c8783q4)) {
                                    vector.addElement(c12924wM22416q);
                                } else if (c8783q6.m18033x(c8783q3)) {
                                    pKCS12KeyStoreSpi.m16850j(c12924wM22416q);
                                } else if (c8783q6.m18033x(c8783q2)) {
                                    pKCS12KeyStoreSpi.m16851k(c12924wM22416q, cArr2, z9);
                                } else {
                                    logger.info("extra in data " + c8783q6);
                                    logger.fine(AbstractC10279v.m19546b(c12924wM22416q));
                                }
                                i14++;
                                pKCS12KeyStoreSpi = this;
                                abstractC8801wM18046D = abstractC8801w;
                                c8783q5 = c8783q5;
                            }
                            pKCS12KeyStoreSpi = this;
                            z12 = z16;
                            zM16852l = zM16852l2;
                        } else {
                            z14 = z11;
                            if (c12904cArr2[i13].f47688a.m18033x(InterfaceC12916o.f47717B1)) {
                                C12906e c12906eM22399q = C12906e.m22399q(PKCS12Util.m16873a(c12904cArr2[i13]));
                                C4469b c4469bM11870q = C4469b.m11870q(c12906eM22399q.f47694a.mo18042F(1));
                                byte[] bArr2 = PKCS12Util.m16874b(c12906eM22399q).f36714a;
                                char[] cArr3 = cArr2;
                                pKCS12KeyStoreSpi = this;
                                cArr2 = cArr3;
                                AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(pKCS12KeyStoreSpi.m16847e(false, c4469bM11870q, cArr3, z9, bArr2));
                                int i15 = 0;
                                while (i15 != abstractC8801wM18046D2.size()) {
                                    C12924w c12924wM22416q2 = C12924w.m22416q(abstractC8801wM18046D2.mo18042F(i15));
                                    AbstractC8801w abstractC8801w2 = abstractC8801wM18046D2;
                                    C8783q c8783q7 = c12924wM22416q2.f47822a;
                                    if (c8783q7.m18033x(c8783q4)) {
                                        vector.addElement(c12924wM22416q2);
                                    } else if (c8783q7.m18033x(c8783q5)) {
                                        zM16852l = pKCS12KeyStoreSpi.m16852l(c12924wM22416q2, cArr2, z9);
                                    } else if (c8783q7.m18033x(c8783q3)) {
                                        pKCS12KeyStoreSpi.m16850j(c12924wM22416q2);
                                    } else {
                                        if (c8783q7.m18033x(c8783q2)) {
                                            pKCS12KeyStoreSpi.m16851k(c12924wM22416q2, cArr2, z9);
                                        } else {
                                            logger.info("extra in encrypted data " + c8783q7);
                                            logger.fine(AbstractC10279v.m19546b(c12924wM22416q2));
                                        }
                                        i15++;
                                        abstractC8801wM18046D2 = abstractC8801w2;
                                    }
                                    i15++;
                                    abstractC8801wM18046D2 = abstractC8801w2;
                                }
                                z12 = false;
                            } else {
                                pKCS12KeyStoreSpi = this;
                                logger.info("extra " + c12904cArr2[i13].f47688a.m18019E());
                                logger.fine(AbstractC10279v.m19546b(PKCS12Util.m16873a(c12904cArr2[i13])));
                                z12 = z16;
                            }
                        }
                        i13++;
                        length = length;
                        z11 = z14;
                    }
                } else {
                    z12 = true;
                    zM16852l = false;
                }
                boolean z17 = z11;
                pKCS12KeyStoreSpi.f33507d = new IgnoresCaseHashtable();
                pKCS12KeyStoreSpi.f33508e = new Hashtable();
                pKCS12KeyStoreSpi.f33509f = new Hashtable();
                int i16 = 0;
                while (i16 != vector.size()) {
                    C12924w c12924w = (C12924w) vector.elementAt(i16);
                    C12903b c12903bM22395q = C12903b.m22395q(c12924w.f47823b);
                    if (!c12903bM22395q.f47686a.m18033x(InterfaceC12916o.f47723H1)) {
                        throw new RuntimeException("Unsupported certificate type: " + c12903bM22395q.f47686a);
                    }
                    try {
                        Certificate certificateGenerateCertificate = pKCS12KeyStoreSpi.f33498H.generateCertificate(new ByteArrayInputStream(((AbstractC8786r) c12903bM22395q.f47687b).f36714a));
                        AbstractC8804x abstractC8804x = c12924w.f47824c;
                        AbstractC8786r abstractC8786r = null;
                        if (abstractC8804x != null) {
                            InterfaceC8753g[] interfaceC8753gArr = abstractC8804x.f36745a;
                            AbstractC8786r abstractC8786r2 = null;
                            strMo10909h = null;
                            int i17 = 0;
                            while (i17 < interfaceC8753gArr.length) {
                                if (i17 >= interfaceC8753gArr.length) {
                                    throw new NoSuchElementException();
                                }
                                i17++;
                                AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(interfaceC8753gArr[i17]);
                                C8783q c8783qM18012F = C8783q.m18012F(abstractC8801wM18046D3.mo18042F(0));
                                AbstractC8804x abstractC8804xM18051C = AbstractC8804x.m18051C(abstractC8801wM18046D3.mo18042F(1));
                                InterfaceC8753g[] interfaceC8753gArr2 = abstractC8804xM18051C.f36745a;
                                if (interfaceC8753gArr2.length > 0) {
                                    AbstractC8792t abstractC8792t = (AbstractC8792t) interfaceC8753gArr2[0];
                                    boolean z18 = certificateGenerateCertificate instanceof InterfaceC5041h;
                                    C8783q c8783q8 = InterfaceC12916o.f47722G1;
                                    if (z18) {
                                        InterfaceC5041h interfaceC5041h = (InterfaceC5041h) certificateGenerateCertificate;
                                        InterfaceC8753g interfaceC8753gMo12515c = interfaceC5041h.mo12515c(c8783qM18012F);
                                        if (interfaceC8753gMo12515c != null) {
                                            if (c8783qM18012F.m18033x(c8783q8)) {
                                                byte[] bArr3 = ((AbstractC8786r) abstractC8792t).f36714a;
                                                C1383r1 c1383r1 = AbstractC1559c.f6369a;
                                                z13 = z12;
                                                String strM3440e = AbstractC1559c.m3440e(0, bArr3.length, bArr3);
                                                if (pKCS12KeyStoreSpi.f33505b.f33513b.containsKey(strM3440e) || pKCS12KeyStoreSpi.f33506c.f33513b.containsKey(strM3440e)) {
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (!interfaceC8753gMo12515c.mo2505f().m18033x(abstractC8792t)) {
                                                throw new IOException("attempt to add existing attribute with different value");
                                            }
                                        } else {
                                            z13 = z12;
                                            i11 = i16;
                                            if (abstractC8804xM18051C.f36745a.length > 1) {
                                                interfaceC5041h.mo12516d(c8783qM18012F, abstractC8804xM18051C);
                                            } else {
                                                interfaceC5041h.mo12516d(c8783qM18012F, abstractC8792t);
                                            }
                                            if (c8783qM18012F.m18033x(InterfaceC12916o.f47721F1)) {
                                                strMo10909h = ((C8775n0) abstractC8792t).mo10909h();
                                            } else if (c8783qM18012F.m18033x(c8783q8)) {
                                                abstractC8786r2 = (AbstractC8786r) abstractC8792t;
                                            }
                                        }
                                        z12 = z13;
                                    } else {
                                        z13 = z12;
                                    }
                                    i11 = i16;
                                    if (c8783qM18012F.m18033x(InterfaceC12916o.f47721F1)) {
                                        strMo10909h = ((C8775n0) abstractC8792t).mo10909h();
                                    } else if (c8783qM18012F.m18033x(c8783q8)) {
                                        abstractC8786r2 = (AbstractC8786r) abstractC8792t;
                                    }
                                } else {
                                    z13 = z12;
                                    i11 = i16;
                                }
                                i16 = i11;
                                z12 = z13;
                            }
                            abstractC8786r = abstractC8786r2;
                        } else {
                            strMo10909h = null;
                        }
                        boolean z19 = z12;
                        int i18 = i16;
                        pKCS12KeyStoreSpi.f33508e.put(new CertId(certificateGenerateCertificate.getPublicKey()), certificateGenerateCertificate);
                        if (!zM16852l) {
                            if (abstractC8786r != null) {
                                byte[] bArr4 = abstractC8786r.f36714a;
                                C1383r1 c1383r2 = AbstractC1559c.f6369a;
                                pKCS12KeyStoreSpi.f33509f.put(new String(AbstractC1559c.m3439d(0, bArr4.length, bArr4)), certificateGenerateCertificate);
                            }
                            if (strMo10909h != null) {
                                pKCS12KeyStoreSpi.f33507d.m16855c(certificateGenerateCertificate, strMo10909h);
                            }
                        } else if (pKCS12KeyStoreSpi.f33509f.isEmpty()) {
                            byte[] bArrM2647h3 = AbstractC1064d.m2647h((byte[]) m16843d(certificateGenerateCertificate.getPublicKey()).f22025b);
                            C1383r1 c1383r3 = AbstractC1559c.f6369a;
                            String str = new String(AbstractC1559c.m3439d(0, bArrM2647h3.length, bArrM2647h3));
                            pKCS12KeyStoreSpi.f33509f.put(str, certificateGenerateCertificate);
                            IgnoresCaseHashtable ignoresCaseHashtable = pKCS12KeyStoreSpi.f33505b;
                            ignoresCaseHashtable.m16855c(ignoresCaseHashtable.m16856d("unmarked"), str);
                        }
                        i16 = i18 + 1;
                        z12 = z19;
                    } catch (Exception e12) {
                        throw new RuntimeException(e12.toString());
                    }
                }
                boolean z21 = z12;
                if (z17 && z21 && cArr2 != null && cArr2.length != 0 && !AbstractC1068h.m2669c("org.bouncycastle.pkcs12.ignore_useless_passwd")) {
                    throw new IOException("password supplied for keystore that does not require one");
                }
            } catch (RuntimeException e13) {
                throw AbstractC1064d.m2620H(e13, "error parsing PKCS12 data: " + e13.getMessage());
            }
        } catch (Exception e14) {
            throw AbstractC1064d.m2620H(e14, e14.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineProbe(InputStream inputStream) {
        return false;
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        if (this.f33505b.m16853a(str) != null) {
            throw new KeyStoreException(AbstractC2834b.m8493j("There is a key entry with the name ", str, "."));
        }
        this.f33507d.m16855c(certificate, str);
        this.f33508e.put(new CertId(certificate.getPublicKey()), certificate);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        if (!(key instanceof PrivateKey)) {
            if (!(key instanceof SecretKey)) {
                throw new KeyStoreException("PKCS12 does not support non-PrivateKey/non-SecretKey entries");
            }
            SecretKey secretKey = (SecretKey) key;
            if (PKCS12Util.m16876d(secretKey) == null) {
                throw new KeyStoreException("PKCS12 secretBag entries require an algorithm with a registered OID; algorithm " + secretKey.getAlgorithm() + " is not supported in this form - use BCFKS");
            }
        } else if (certificateArr == null) {
            throw new KeyStoreException("no certificate chain for private key");
        }
        if (this.f33505b.m16853a(str) != null) {
            engineDeleteEntry(str);
        }
        this.f33505b.m16855c(key, str);
        if (certificateArr != null) {
            this.f33507d.m16855c(certificateArr[0], str);
            for (int i11 = 0; i11 != certificateArr.length; i11++) {
                this.f33508e.put(new CertId(certificateArr[i11].getPublicKey()), certificateArr[i11]);
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public final int engineSize() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationM16854b = this.f33507d.m16854b();
        while (enumerationM16854b.hasMoreElements()) {
            hashtable.put(enumerationM16854b.nextElement(), "cert");
        }
        Enumeration enumerationM16854b2 = this.f33505b.m16854b();
        while (enumerationM16854b2.hasMoreElements()) {
            String str = (String) enumerationM16854b2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.size();
    }

    @Override // java.security.KeyStoreSpi
    public final void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        m16848f(outputStream, cArr, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, java.security.cert.Certificate] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Hashtable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Hashtable] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, java.security.cert.Certificate] */
    /* JADX INFO: renamed from: f */
    public final void m16848f(OutputStream outputStream, char[] cArr, boolean z9) throws IOException {
        C8783q c8783q;
        C8783q c8783q2;
        C8799v0 c8799v0;
        C8783q c8783q3;
        C3821a c3821a;
        SecureRandom secureRandom;
        C8783q c8783q4;
        C8783q c8783q5;
        C4469b c4469b;
        C8783q c8783q6;
        C8783q c8783q7;
        C12910i c12910i;
        Enumeration enumeration;
        boolean z11;
        byte[] bArrWrap;
        C4469b c4469b2;
        C8783q c8783q8;
        boolean z12;
        int i11;
        InterfaceC8753g interfaceC8753gMo12515c;
        InterfaceC8753g interfaceC8753gMo12515c2;
        InterfaceC8753g interfaceC8753gMo12515c3;
        C8783q c8783q9 = InterfaceC12916o.f47721F1;
        if (!z9) {
            Enumeration enumerationM16854b = this.f33505b.m16854b();
            while (enumerationM16854b.hasMoreElements()) {
                String str = (String) enumerationM16854b.nextElement();
                PrivateKey privateKey = (PrivateKey) this.f33505b.m16853a(str);
                if ((privateKey instanceof InterfaceC5041h) && (interfaceC8753gMo12515c3 = ((InterfaceC5041h) privateKey).mo12515c(c8783q9)) != null && !str.equals(interfaceC8753gMo12515c3.toString())) {
                    this.f33505b.m16855c(privateKey, interfaceC8753gMo12515c3.toString());
                    this.f33505b.m16856d(str);
                }
            }
            Enumeration enumerationM16854b2 = this.f33507d.m16854b();
            while (enumerationM16854b2.hasMoreElements()) {
                String str2 = (String) enumerationM16854b2.nextElement();
                Object obj = (Certificate) this.f33507d.m16853a(str2);
                if ((obj instanceof InterfaceC5041h) && (interfaceC8753gMo12515c2 = ((InterfaceC5041h) obj).mo12515c(c8783q9)) != null && !str2.equals(interfaceC8753gMo12515c2.toString())) {
                    this.f33507d.m16855c(obj, interfaceC8753gMo12515c2.toString());
                    this.f33507d.m16856d(str2);
                }
            }
            Enumeration enumerationKeys = this.f33509f.keys();
            while (enumerationKeys.hasMoreElements()) {
                String str3 = (String) enumerationKeys.nextElement();
                Object obj2 = (Certificate) this.f33509f.get(str3);
                if ((obj2 instanceof InterfaceC5041h) && (interfaceC8753gMo12515c = ((InterfaceC5041h) obj2).mo12515c(c8783q9)) != null && !str3.equals(interfaceC8753gMo12515c.toString())) {
                    this.f33509f.put(interfaceC8753gMo12515c.toString(), obj2);
                    this.f33509f.remove(str3);
                }
            }
        }
        int size = this.f33505b.f33512a.size();
        String str4 = "BER";
        C8783q c8783q10 = InterfaceC12916o.f47786z1;
        String str5 = "Error encoding certificate: ";
        if (size == 0) {
            if (cArr == null) {
                Enumeration enumerationM16854b3 = this.f33507d.m16854b();
                C8756h c8756h = new C8756h();
                while (enumerationM16854b3.hasMoreElements()) {
                    try {
                        String str6 = (String) enumerationM16854b3.nextElement();
                        c8756h.m17969a(m16842c(str6, (Certificate) this.f33507d.m16853a(str6), z9));
                    } catch (CertificateEncodingException e2) {
                        throw AbstractC1064d.m2620H(e2, "Error encoding certificate: " + e2.toString());
                    }
                }
                C12904c c12904c = new C12904c(c8783q10, new C8748e0(new C8754g0(new C12904c(c8783q10, new C8748e0(new C8754g0(c8756h).getEncoded(), null))).getEncoded(), null));
                C8756h c8756h2 = new C8756h(3);
                c8756h2.m17969a(C8768l.f36676s);
                c8756h2.m17969a(c12904c);
                new C8754g0(c8756h2).m18031t(outputStream, "BER");
                return;
            }
        } else if (cArr == null) {
            throw new NullPointerException("no password supplied for PKCS#12 KeyStore");
        }
        C8756h c8756h3 = new C8756h();
        Enumeration enumerationM16854b4 = this.f33505b.m16854b();
        while (true) {
            boolean zHasMoreElements = enumerationM16854b4.hasMoreElements();
            c8783q = InterfaceC12916o.f47770j1;
            c8783q2 = InterfaceC12916o.f47771k1;
            c8799v0 = C8799v0.f36735b;
            c8783q3 = InterfaceC12916o.f47781u1;
            c3821a = this.f33504a;
            enumerationM16854b4 = enumerationM16854b4;
            secureRandom = this.f33510s;
            c8783q4 = InterfaceC12916o.f47722G1;
            c8783q5 = this.f33499L;
            str4 = str4;
            if (!zHasMoreElements) {
                break;
            }
            String str7 = (String) enumerationM16854b4.nextElement();
            c8783q10 = c8783q10;
            Key key = (Key) this.f33505b.m16853a(str7);
            if (key instanceof PrivateKey) {
                byte[] bArr = new byte[20];
                secureRandom.nextBytes(bArr);
                PrivateKey privateKey2 = (PrivateKey) key;
                if (m16845i(c8783q5)) {
                    C12913l c12913l = new C12913l(bArr, 600000, (c8783q5.m18033x(InterfaceC11575d.f44735P) || c8783q5.m18033x(InterfaceC11575d.f44743T)) ? 32 : 16, new C4469b(c8783q3, c8799v0));
                    C12908g c12908g = new C12908g(c8783q5, m16849g(c8783q5));
                    c4469b2 = new C4469b(c8783q2, new C12912k(new C12909h(c8783q, c12913l), c12908g));
                    byte[] bArrM22405t = c12913l.m22405t();
                    int iM16877e = PKCS12Util.m16877e(c12913l.f47709b.m17999D());
                    BigInteger bigIntegerM22403r = c12913l.m22403r();
                    BigInteger bigInteger = AbstractC1062b.f4799a;
                    PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArrM22405t, iM16877e, bigIntegerM22403r.intValueExact() * 8);
                    try {
                        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2withHMacSHA256", (Provider) c3821a.f21320b);
                        C4469b c4469b3 = c12908g.f47697a;
                        Cipher cipher = Cipher.getInstance(c4469b3.f21996a.m18019E(), (Provider) c3821a.f21320b);
                        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(c4469b3.f21996a.m18019E(), (Provider) c3821a.f21320b);
                        algorithmParameters.init(c4469b3.f21997b.mo2505f().getEncoded());
                        cipher.init(3, secretKeyFactory.generateSecret(pBEKeySpec), algorithmParameters);
                        bArrWrap = cipher.wrap(privateKey2);
                    } catch (Exception e11) {
                        throw AbstractC1064d.m2620H(e11, "exception encrypting data - " + e11.toString());
                    }
                } else {
                    C8805x0 c8805x0 = new C8805x0(bArr);
                    C8768l c8768lM17997K = C8768l.m17997K(600000);
                    String strM18019E = c8783q5.m18019E();
                    PBEKeySpec pBEKeySpec2 = new PBEKeySpec(cArr);
                    try {
                        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance(strM18019E, (Provider) c3821a.f21320b);
                        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, PKCS12Util.m16877e(c8768lM17997K.m17999D()));
                        Cipher cipher2 = Cipher.getInstance(strM18019E, (Provider) c3821a.f21320b);
                        cipher2.init(3, secretKeyFactory2.generateSecret(pBEKeySpec2), pBEParameterSpec);
                        bArrWrap = cipher2.wrap(privateKey2);
                        C8737a1 c8737a1 = new C8737a1(c8805x0, c8768lM17997K);
                        c8737a1.f36616c = -1;
                        c4469b2 = new C4469b(c8783q5, c8737a1);
                    } catch (Exception e12) {
                        throw AbstractC1064d.m2620H(e12, "exception encrypting data - " + e12.toString());
                    }
                }
                C8805x0 c8805x1 = new C8805x0(AbstractC1064d.m2647h(bArrWrap));
                C8756h c8756h4 = new C8756h();
                if (privateKey2 instanceof InterfaceC5041h) {
                    InterfaceC5041h interfaceC5041h = (InterfaceC5041h) privateKey2;
                    C8775n0 c8775n0 = (C8775n0) interfaceC5041h.mo12515c(c8783q9);
                    if (z9 && (c8775n0 == null || !c8775n0.mo10909h().equals(str7))) {
                        interfaceC5041h.mo12516d(c8783q9, new C8775n0(str7));
                    }
                    c8783q8 = c8783q4;
                    if (interfaceC5041h.mo12515c(c8783q8) == null) {
                        interfaceC5041h.mo12516d(c8783q8, m16843d(engineGetCertificate(str7).getPublicKey()));
                    }
                    Enumeration enumerationMo12517e = interfaceC5041h.mo12517e();
                    z12 = false;
                    while (enumerationMo12517e.hasMoreElements()) {
                        C8783q c8783q11 = (C8783q) enumerationMo12517e.nextElement();
                        C8756h c8756h5 = new C8756h();
                        c8756h5.m17969a(c8783q11);
                        c8756h5.m17969a(new C8740b1(interfaceC5041h.mo12515c(c8783q11)));
                        C8737a1 c8737a2 = new C8737a1(c8756h5);
                        c8737a2.f36616c = -1;
                        c8756h4.m17969a(c8737a2);
                        z12 = true;
                    }
                } else {
                    c8783q8 = c8783q4;
                    z12 = false;
                }
                if (z12) {
                    i11 = -1;
                } else {
                    C8756h c8756h6 = new C8756h();
                    Certificate certificateEngineGetCertificate = engineGetCertificate(str7);
                    c8756h6.m17969a(c8783q8);
                    C8740b1 c8740b1 = new C8740b1(m16843d(certificateEngineGetCertificate.getPublicKey()));
                    i11 = -1;
                    c8740b1.f36622d = -1;
                    c8756h6.m17969a(c8740b1);
                    C8737a1 c8737a3 = new C8737a1(c8756h6);
                    c8737a3.f36616c = -1;
                    c8756h4.m17969a(c8737a3);
                    C8756h c8756h7 = new C8756h();
                    c8756h7.m17969a(c8783q9);
                    C8740b1 c8740b2 = new C8740b1(new C8775n0(str7));
                    c8740b2.f36622d = -1;
                    c8756h7.m17969a(c8740b2);
                    C8737a1 c8737a4 = new C8737a1(c8756h7);
                    c8737a4.f36616c = -1;
                    c8756h4.m17969a(c8737a4);
                }
                C8737a1 c8737a5 = new C8737a1(c4469b2, c8805x1);
                c8737a5.f36616c = i11;
                C8740b1 c8740b3 = new C8740b1(c8756h4, true);
                c8740b3.f36622d = i11;
                C8756h c8756h8 = c8756h3;
                c8756h8.m17969a(new C12924w(InterfaceC12916o.f47749X1, c8737a5, c8740b3));
                c8756h3 = c8756h8;
                str5 = str5;
            }
        }
        String str8 = str5;
        C8783q c8783q12 = c8783q10;
        C8737a1 c8737a6 = new C8737a1(c8756h3);
        c8737a6.f36616c = -1;
        C8748e0 c8748e0 = new C8748e0(c8737a6.m18007m("DER"), null);
        byte[] bArr2 = new byte[20];
        secureRandom.nextBytes(bArr2);
        C8756h c8756h9 = new C8756h();
        C8783q c8783q13 = this.f33500M;
        if (m16845i(c8783q13)) {
            c4469b = new C4469b(c8783q2, new C12912k(new C12909h(c8783q, new C12913l(bArr2, 600000, (c8783q13.m18033x(InterfaceC11575d.f44735P) || c8783q13.m18033x(InterfaceC11575d.f44743T)) ? 32 : 16, new C4469b(c8783q3, c8799v0))), new C12908g(c8783q13, m16849g(c8783q13))));
        } else {
            C8737a1 c8737a7 = new C8737a1(new C8805x0(bArr2), C8768l.m17997K(600000));
            c8737a7.f36616c = -1;
            c4469b = new C4469b(c8783q13, c8737a7);
        }
        ?? hashtable = new Hashtable();
        Enumeration enumerationM16854b5 = this.f33505b.m16854b();
        while (true) {
            boolean zHasMoreElements2 = enumerationM16854b5.hasMoreElements();
            c8783q6 = InterfaceC12916o.f47751Y1;
            c8783q7 = InterfaceC12916o.f47723H1;
            if (!zHasMoreElements2) {
                break;
            }
            try {
                String str9 = (String) enumerationM16854b5.nextElement();
                if (!(this.f33505b.m16853a(str9) instanceof SecretKey)) {
                    ?? EngineGetCertificate = engineGetCertificate(str9);
                    C8805x0 c8805x2 = new C8805x0(EngineGetCertificate.getEncoded());
                    C8756h c8756h10 = new C8756h();
                    C4469b c4469b4 = c4469b;
                    if (EngineGetCertificate instanceof InterfaceC5041h) {
                        InterfaceC5041h interfaceC5041h2 = (InterfaceC5041h) EngineGetCertificate;
                        C8775n0 c8775n1 = (C8775n0) interfaceC5041h2.mo12515c(c8783q9);
                        if (z9) {
                            if (c8775n1 != null) {
                                enumeration = enumerationM16854b5;
                                if (!c8775n1.mo10909h().equals(str9)) {
                                }
                            } else {
                                enumeration = enumerationM16854b5;
                            }
                            interfaceC5041h2.mo12516d(c8783q9, new C8775n0(str9));
                        } else {
                            enumeration = enumerationM16854b5;
                        }
                        if (interfaceC5041h2.mo12515c(c8783q4) == null) {
                            interfaceC5041h2.mo12516d(c8783q4, m16843d(EngineGetCertificate.getPublicKey()));
                        }
                        Enumeration enumerationMo12517e2 = interfaceC5041h2.mo12517e();
                        z11 = false;
                        while (enumerationMo12517e2.hasMoreElements()) {
                            Enumeration enumeration2 = enumerationMo12517e2;
                            C8783q c8783q14 = (C8783q) enumerationMo12517e2.nextElement();
                            SecureRandom secureRandom2 = secureRandom;
                            C8756h c8756h11 = new C8756h();
                            c8756h11.m17969a(c8783q14);
                            c8756h11.m17969a(new C8740b1(interfaceC5041h2.mo12515c(c8783q14)));
                            C8737a1 c8737a8 = new C8737a1(c8756h11);
                            c8737a8.f36616c = -1;
                            c8756h10.m17969a(c8737a8);
                            enumerationMo12517e2 = enumeration2;
                            secureRandom = secureRandom2;
                            c8748e0 = c8748e0;
                            z11 = true;
                        }
                    } else {
                        enumeration = enumerationM16854b5;
                        z11 = false;
                    }
                    C8748e0 c8748e1 = c8748e0;
                    SecureRandom secureRandom3 = secureRandom;
                    if (!z11) {
                        C8756h c8756h12 = new C8756h();
                        c8756h12.m17969a(c8783q4);
                        C8740b1 c8740b4 = new C8740b1(m16843d(EngineGetCertificate.getPublicKey()));
                        c8740b4.f36622d = -1;
                        c8756h12.m17969a(c8740b4);
                        C8737a1 c8737a9 = new C8737a1(c8756h12);
                        c8737a9.f36616c = -1;
                        c8756h10.m17969a(c8737a9);
                        C8756h c8756h13 = new C8756h();
                        c8756h13.m17969a(c8783q9);
                        C8740b1 c8740b5 = new C8740b1(new C8775n0(str9));
                        c8740b5.f36622d = -1;
                        c8756h13.m17969a(c8740b5);
                        C8737a1 c8737a10 = new C8737a1(c8756h13);
                        c8737a10.f36616c = -1;
                        c8756h10.m17969a(c8737a10);
                    }
                    C8737a1 c8737a11 = new C8737a1(c8783q7, new C8746d1(true, 0, c8805x2));
                    c8737a11.f36616c = -1;
                    C8740b1 c8740b6 = new C8740b1(c8756h10, true);
                    c8740b6.f36622d = -1;
                    c8756h9.m17969a(new C12924w(c8783q6, c8737a11, c8740b6));
                    hashtable.put(EngineGetCertificate, EngineGetCertificate);
                    c4469b = c4469b4;
                    enumerationM16854b5 = enumeration;
                    secureRandom = secureRandom3;
                    c8748e0 = c8748e1;
                }
            } catch (CertificateEncodingException e13) {
                throw AbstractC1064d.m2620H(e13, str8 + e13.toString());
            }
        }
        C4469b c4469b5 = c4469b;
        C8748e0 c8748e2 = c8748e0;
        SecureRandom secureRandom4 = secureRandom;
        Enumeration enumerationM16854b6 = this.f33507d.m16854b();
        while (enumerationM16854b6.hasMoreElements()) {
            try {
                String str10 = (String) enumerationM16854b6.nextElement();
                Certificate certificate = (Certificate) this.f33507d.m16853a(str10);
                if (this.f33505b.m16853a(str10) == null) {
                    c8756h9.m17969a(m16842c(str10, certificate, z9));
                    hashtable.put(certificate, certificate);
                }
            } catch (CertificateEncodingException e14) {
                throw AbstractC1064d.m2620H(e14, str8 + e14.toString());
            }
        }
        ?? hashSet = new HashSet();
        Enumeration enumerationM16854b7 = this.f33505b.m16854b();
        while (enumerationM16854b7.hasMoreElements()) {
            Certificate[] certificateArrEngineGetCertificateChain = engineGetCertificateChain((String) enumerationM16854b7.nextElement());
            if (certificateArrEngineGetCertificateChain != null) {
                for (int i12 = 0; i12 != certificateArrEngineGetCertificateChain.length; i12++) {
                    hashSet.add(certificateArrEngineGetCertificateChain[i12]);
                }
            }
        }
        Enumeration enumerationM16854b8 = this.f33507d.m16854b();
        while (enumerationM16854b8.hasMoreElements()) {
            hashSet.add(engineGetCertificate((String) enumerationM16854b8.nextElement()));
        }
        Enumeration enumerationKeys2 = this.f33508e.keys();
        while (enumerationKeys2.hasMoreElements()) {
            try {
                ?? r11 = (Certificate) this.f33508e.get((CertId) enumerationKeys2.nextElement());
                if (hashSet.contains(r11) && hashtable.get(r11) == null) {
                    C8805x0 c8805x3 = new C8805x0(r11.getEncoded());
                    C8756h c8756h14 = new C8756h();
                    if (r11 instanceof InterfaceC5041h) {
                        InterfaceC5041h interfaceC5041h3 = (InterfaceC5041h) r11;
                        Enumeration enumerationMo12517e3 = interfaceC5041h3.mo12517e();
                        while (enumerationMo12517e3.hasMoreElements()) {
                            C8783q c8783q15 = (C8783q) enumerationMo12517e3.nextElement();
                            if (!c8783q15.m18033x(c8783q4)) {
                                ?? r19 = hashtable;
                                C8756h c8756h15 = new C8756h();
                                c8756h15.m17969a(c8783q15);
                                ?? r31 = hashSet;
                                c8756h15.m17969a(new C8740b1(interfaceC5041h3.mo12515c(c8783q15)));
                                C8737a1 c8737a12 = new C8737a1(c8756h15);
                                c8737a12.f36616c = -1;
                                c8756h14.m17969a(c8737a12);
                                hashSet = r31;
                                hashtable = r19;
                            }
                        }
                    }
                    ?? r110 = hashtable;
                    ?? r32 = hashSet;
                    C8737a1 c8737a13 = new C8737a1(c8783q7, new C8746d1(true, 0, c8805x3));
                    c8737a13.f36616c = -1;
                    C8740b1 c8740b7 = new C8740b1(c8756h14, true);
                    c8740b7.f36622d = -1;
                    c8756h9.m17969a(new C12924w(c8783q6, c8737a13, c8740b7));
                    hashSet = r32;
                    hashtable = r110;
                }
            } catch (CertificateEncodingException e15) {
                throw AbstractC1064d.m2620H(e15, str8 + e15.toString());
            }
        }
        Enumeration enumerationM16854b9 = this.f33505b.m16854b();
        while (enumerationM16854b9.hasMoreElements()) {
            String str11 = (String) enumerationM16854b9.nextElement();
            Object objM16853a = this.f33505b.m16853a(str11);
            if (objM16853a instanceof SecretKey) {
                SecretKey secretKey = (SecretKey) objM16853a;
                C8783q c8783qM16876d = PKCS12Util.m16876d(secretKey);
                if (c8783qM16876d == null) {
                    throw new IOException("PKCS12 secretBag entries require an algorithm with a registered OID; algorithm " + secretKey.getAlgorithm() + " is not supported in this form");
                }
                C8805x0 c8805x4 = new C8805x0(secretKey.getEncoded());
                C8756h c8756h16 = new C8756h();
                C8756h c8756h17 = new C8756h();
                c8756h17.m17969a(c8783q9);
                C8740b1 c8740b8 = new C8740b1(new C8775n0(str11));
                c8740b8.f36622d = -1;
                c8756h17.m17969a(c8740b8);
                C8737a1 c8737a14 = new C8737a1(c8756h17);
                c8737a14.f36616c = -1;
                c8756h16.m17969a(c8737a14);
                C8737a1 c8737a15 = new C8737a1(c8783qM16876d, new C8746d1(true, 0, c8805x4));
                c8737a15.f36616c = -1;
                C8740b1 c8740b9 = new C8740b1(c8756h16, true);
                c8740b9.f36622d = -1;
                c8756h9.m17969a(new C12924w(InterfaceC12916o.f47753Z1, c8737a15, c8740b9));
            }
        }
        C8737a1 c8737a16 = new C8737a1(c8756h9);
        c8737a16.f36616c = -1;
        C8748e0 c8748e3 = new C8748e0(m16847e(true, c4469b5, cArr, false, c8737a16.m18007m("DER")), null);
        C8756h c8756h18 = new C8756h(3);
        c8756h18.m17969a(c8783q12);
        c8756h18.m17969a(c4469b5.mo2505f());
        c8756h18.m17969a(new C8763j0(2, 128, 0, c8748e3));
        C12904c[] c12904cArr = {new C12904c(c8783q12, c8748e2), new C12904c(InterfaceC12916o.f47717B1, new C8754g0(C8768l.f36674e, new C8754g0(c8756h18)))};
        int length = c12904cArr.length;
        C12904c[] c12904cArr2 = new C12904c[length];
        System.arraycopy(c12904cArr, 0, c12904cArr2, 0, length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new C8754g0(c12904cArr2).m18031t(byteArrayOutputStream, str4);
        C12904c c12904c2 = new C12904c(c8783q12, new C8748e0(byteArrayOutputStream.toByteArray(), null));
        byte[] bArr3 = new byte[this.f33503Y];
        secureRandom4.nextBytes(bArr3);
        byte[] bArr4 = AbstractC8786r.m18027B(PKCS12Util.m16873a(c12904c2)).f36714a;
        if (c8783q5.m18033x(InterfaceC11575d.f44743T)) {
            c12910i = null;
        } else {
            try {
                c12910i = new C12910i(new C4489l(this.f33501Q, m16841a(c3821a, this.f33501Q, bArr3, this.f33502X, cArr, false, bArr4)), bArr3, this.f33502X);
            } catch (Exception e16) {
                throw AbstractC1064d.m2620H(e16, "error constructing MAC: " + e16.toString());
            }
        }
        C8756h c8756h19 = new C8756h(3);
        c8756h19.m17969a(C8768l.f36676s);
        c8756h19.m17969a(c12904c2);
        if (c12910i != null) {
            c8756h19.m17969a(c12910i);
        }
        new C8754g0(c8756h19).m18031t(outputStream, str4);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC8792t m16849g(C8783q c8783q) {
        boolean zM18033x = c8783q.m18033x(InterfaceC11575d.f44797x);
        SecureRandom secureRandom = this.f33510s;
        if (zM18033x || c8783q.m18033x(InterfaceC11575d.f44735P)) {
            byte[] bArr = new byte[16];
            secureRandom.nextBytes(bArr);
            return new C8805x0(bArr);
        }
        if (!c8783q.m18033x(InterfaceC11575d.f44707B) && !c8783q.m18033x(InterfaceC11575d.f44743T)) {
            throw new IllegalStateException("unknown encryption OID in getAlgParams()");
        }
        byte[] bArr2 = new byte[12];
        secureRandom.nextBytes(bArr2);
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArr2);
        C6523b.m14545r(16);
        C8756h c8756h = new C8756h(2);
        c8756h.m17969a(new C8805x0(bArrM2647h));
        c8756h.m17969a(C8768l.m17997K(16));
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: j */
    public final void m16850j(C12924w c12924w) throws IOException {
        String str;
        PrivateKey privateKeyM16934n = BouncyCastleProvider.m16934n(C12918q.m22409q(c12924w.f47823b));
        AbstractC8786r abstractC8786r = null;
        String strMo10909h = null;
        if (privateKeyM16934n instanceof InterfaceC5041h) {
            InterfaceC5041h interfaceC5041h = (InterfaceC5041h) privateKeyM16934n;
            AbstractC8804x abstractC8804x = c12924w.f47824c;
            if (abstractC8804x != null) {
                InterfaceC8753g[] interfaceC8753gArr = abstractC8804x.f36745a;
                int i11 = 0;
                AbstractC8786r abstractC8786r2 = null;
                while (i11 < interfaceC8753gArr.length) {
                    if (i11 >= interfaceC8753gArr.length) {
                        throw new NoSuchElementException();
                    }
                    int i12 = i11 + 1;
                    AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753gArr[i11]);
                    C8783q c8783qM18012F = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
                    InterfaceC8753g[] interfaceC8753gArr2 = AbstractC8804x.m18051C(abstractC8801wM18046D.mo18042F(1)).f36745a;
                    if (interfaceC8753gArr2.length > 0) {
                        AbstractC8792t abstractC8792t = (AbstractC8792t) interfaceC8753gArr2[0];
                        InterfaceC8753g interfaceC8753gMo12515c = interfaceC5041h.mo12515c(c8783qM18012F);
                        if (interfaceC8753gMo12515c == null) {
                            interfaceC5041h.mo12516d(c8783qM18012F, abstractC8792t);
                        } else if (!interfaceC8753gMo12515c.mo2505f().m18033x(abstractC8792t)) {
                            throw new IOException("attempt to add existing attribute with different value");
                        }
                        if (c8783qM18012F.m18033x(InterfaceC12916o.f47721F1)) {
                            strMo10909h = ((C8775n0) abstractC8792t).mo10909h();
                            this.f33505b.m16855c(privateKeyM16934n, strMo10909h);
                        } else if (c8783qM18012F.m18033x(InterfaceC12916o.f47722G1)) {
                            abstractC8786r2 = (AbstractC8786r) abstractC8792t;
                        }
                    }
                    i11 = i12;
                }
                str = strMo10909h;
                abstractC8786r = abstractC8786r2;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (abstractC8786r == null) {
            this.f33505b.m16855c(privateKeyM16934n, "unmarked");
            return;
        }
        byte[] bArr = abstractC8786r.f36714a;
        C1383r1 c1383r1 = AbstractC1559c.f6369a;
        String str2 = new String(AbstractC1559c.m3439d(0, bArr.length, bArr));
        if (str == null) {
            this.f33505b.m16855c(privateKeyM16934n, str2);
        } else {
            this.f33506c.m16855c(str2, str);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m16851k(C12924w c12924w, char[] cArr, boolean z9) throws IOException {
        PKCS12KeyStoreSpi pKCS12KeyStoreSpi;
        SecretKeySpec secretKeySpec;
        C12925x c12925xM22417q = C12925x.m22417q(c12924w.f47823b);
        C8783q c8783q = c12925xM22417q.f47825a;
        AbstractC8774n abstractC8774n = c12925xM22417q.f47826b;
        if (!InterfaceC12916o.f47749X1.m18033x(c8783q)) {
            pKCS12KeyStoreSpi = this;
            secretKeySpec = new SecretKeySpec(AbstractC8786r.m18027B(abstractC8774n).f36714a, PKCS12Util.m16875c(c8783q));
        } else {
            if (!AbstractC1068h.m2669c("org.bouncycastle.pkcs12.allow_sun_secret_keys")) {
                throw new IOException(AbstractC2834b.m8495l("unrecognised PKCS12 secretBag algorithm: ", c8783q));
            }
            C12907f c12907fM22400q = C12907f.m22400q(AbstractC8786r.m18027B(abstractC8774n).f36714a);
            byte[] bArrM16847e = m16847e(false, c12907fM22400q.f47695a, cArr, z9, AbstractC1064d.m2647h(c12907fM22400q.f47696b.f36714a));
            pKCS12KeyStoreSpi = this;
            C12918q c12918qM22409q = C12918q.m22409q(bArrM16847e);
            secretKeySpec = new SecretKeySpec(c12918qM22409q.m22410r().f36714a, PKCS12Util.m16875c(c12918qM22409q.f47790b.f21996a));
        }
        AbstractC8804x abstractC8804x = c12924w.f47824c;
        String strMo10909h = null;
        if (abstractC8804x != null) {
            InterfaceC8753g[] interfaceC8753gArr = abstractC8804x.f36745a;
            int i11 = 0;
            while (i11 < interfaceC8753gArr.length) {
                if (i11 >= interfaceC8753gArr.length) {
                    throw new NoSuchElementException();
                }
                int i12 = i11 + 1;
                AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753gArr[i11]);
                C8783q c8783qM18012F = C8783q.m18012F(abstractC8801wM18046D.mo18042F(0));
                AbstractC8804x abstractC8804xM18051C = AbstractC8804x.m18051C(abstractC8801wM18046D.mo18042F(1));
                if (abstractC8804xM18051C.f36745a.length > 0 && c8783qM18012F.m18033x(InterfaceC12916o.f47721F1)) {
                    strMo10909h = ((C8775n0) abstractC8804xM18051C.f36745a[0]).mo10909h();
                    pKCS12KeyStoreSpi.f33505b.m16855c(secretKeySpec, strMo10909h);
                }
                i11 = i12;
            }
        }
        if (strMo10909h == null) {
            pKCS12KeyStoreSpi.f33505b.m16855c(secretKeySpec, "unmarked");
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m16852l(C12924w c12924w, char[] cArr, boolean z9) throws IOException {
        Key keyUnwrap;
        String strMo10909h;
        AbstractC8792t abstractC8792t;
        C12907f c12907fM22400q = C12907f.m22400q(c12924w.f47823b);
        C4469b c4469b = c12907fM22400q.f47695a;
        byte[] bArrM2647h = AbstractC1064d.m2647h(c12907fM22400q.f47696b.f36714a);
        C8783q c8783q = c4469b.f21996a;
        try {
            if (c8783q.m18021I(InterfaceC12916o.f47755a2)) {
                C12915n c12915nM22407q = C12915n.m22407q(c4469b.f21997b);
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(c12915nM22407q.f47715b.f36714a, PKCS12Util.m16877e(c12915nM22407q.f47714a.m17999D()));
                Cipher cipher = Cipher.getInstance(c8783q.m18019E(), (Provider) this.f33504a.f21320b);
                cipher.init(4, new C12233f(cArr, z9), pBEParameterSpec);
                keyUnwrap = cipher.unwrap(bArrM2647h, "", 2);
            } else {
                if (!c8783q.m18033x(InterfaceC12916o.f47771k1)) {
                    throw new IOException(AbstractC2834b.m8495l("exception unwrapping private key - cannot recognise: ", c8783q));
                }
                keyUnwrap = m16846b(4, cArr, c4469b).unwrap(bArrM2647h, "", 2);
            }
            PrivateKey privateKey = (PrivateKey) keyUnwrap;
            AbstractC8804x abstractC8804x = c12924w.f47824c;
            AbstractC8786r abstractC8786r = null;
            if (abstractC8804x != null) {
                InterfaceC8753g[] interfaceC8753gArr = abstractC8804x.f36745a;
                strMo10909h = null;
                AbstractC8786r abstractC8786r2 = null;
                int i11 = 0;
                while (i11 < interfaceC8753gArr.length) {
                    if (i11 >= interfaceC8753gArr.length) {
                        throw new NoSuchElementException();
                    }
                    int i12 = i11 + 1;
                    AbstractC8801w abstractC8801w = (AbstractC8801w) interfaceC8753gArr[i11];
                    C8783q c8783q2 = (C8783q) abstractC8801w.mo18042F(0);
                    InterfaceC8753g[] interfaceC8753gArr2 = ((AbstractC8804x) abstractC8801w.mo18042F(1)).f36745a;
                    if (interfaceC8753gArr2.length > 0) {
                        abstractC8792t = (AbstractC8792t) interfaceC8753gArr2[0];
                        if (privateKey instanceof InterfaceC5041h) {
                            InterfaceC5041h interfaceC5041h = (InterfaceC5041h) privateKey;
                            InterfaceC8753g interfaceC8753gMo12515c = interfaceC5041h.mo12515c(c8783q2);
                            if (interfaceC8753gMo12515c == null) {
                                interfaceC5041h.mo12516d(c8783q2, abstractC8792t);
                            } else if (!interfaceC8753gMo12515c.mo2505f().m18033x(abstractC8792t)) {
                                throw new IOException("attempt to add existing attribute with different value");
                            }
                        }
                    } else {
                        abstractC8792t = null;
                    }
                    if (c8783q2.m18033x(InterfaceC12916o.f47721F1)) {
                        strMo10909h = ((C8775n0) abstractC8792t).mo10909h();
                        this.f33505b.m16855c(privateKey, strMo10909h);
                    } else if (c8783q2.m18033x(InterfaceC12916o.f47722G1)) {
                        abstractC8786r2 = (AbstractC8786r) abstractC8792t;
                    }
                    i11 = i12;
                }
                abstractC8786r = abstractC8786r2;
            } else {
                strMo10909h = null;
            }
            if (abstractC8786r == null) {
                this.f33505b.m16855c(privateKey, "unmarked");
                return true;
            }
            byte[] bArr = abstractC8786r.f36714a;
            C1383r1 c1383r1 = AbstractC1559c.f6369a;
            String str = new String(AbstractC1559c.m3439d(0, bArr.length, bArr));
            if (strMo10909h == null) {
                this.f33505b.m16855c(privateKey, str);
                return false;
            }
            this.f33506c.m16855c(str, strMo10909h);
            return false;
        } catch (InvalidKeyException e2) {
            throw AbstractC1064d.m2620H(SecurityExceptions.m16931b(e2, e2.toString()), "exception unwrapping private key:" + e2.getMessage());
        } catch (Exception e11) {
            throw AbstractC1064d.m2620H(e11, "exception unwrapping private key: " + e11.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) {
        throw new RuntimeException("operation not supported");
    }

    @Override // java.security.KeyStoreSpi
    public final void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException {
        char[] password;
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'param' arg cannot be null");
        }
        boolean z9 = loadStoreParameter instanceof C12234g;
        if (!z9 && !(loadStoreParameter instanceof JDKPKCS12StoreParameter)) {
            throw new IllegalArgumentException("No support for 'param' of type ".concat(loadStoreParameter.getClass().getName()));
        }
        if (z9) {
        } else {
            loadStoreParameter.getProtectionParameter();
            C8783q c8783q = InterfaceC10920b.f43521a;
        }
        KeyStore.ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
        if (protectionParameter == null) {
            password = null;
        } else {
            if (!(protectionParameter instanceof KeyStore.PasswordProtection)) {
                throw new IllegalArgumentException("No support for protection parameter of type ".concat(protectionParameter.getClass().getName()));
            }
            password = ((KeyStore.PasswordProtection) protectionParameter).getPassword();
        }
        m16848f(null, password, false);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException {
        if (loadStoreParameter != null) {
            throw new IllegalArgumentException("no support for 'param' of type ".concat(loadStoreParameter.getClass().getName()));
        }
        engineLoad(null, null);
    }
}
