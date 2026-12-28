package org.bouncycastle.jcajce.provider.keystore.bcfks;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import b50.C1061a;
import com.samsung.android.ocr.AbstractC2834b;
import d20.C3821a;
import d20.InterfaceC3822b;
import f00.C4469b;
import f00.C4483i;
import f00.InterfaceC4496o0;
import g00.InterfaceC5009m;
import h00.AbstractC5233d0;
import h00.AbstractC5254o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.SecretKeySpec;
import l00.C6483e0;
import l00.C6485f0;
import l10.C6522a;
import org.bouncycastle.jcajce.provider.keystore.util.AdaptingKeyStoreSpi;
import org.bouncycastle.jcajce.provider.util.SecurityExceptions;
import p334o2.C7783n;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8765k;
import p410qz.C8768l;
import p410qz.C8778o0;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.InterfaceC8753g;
import p474u9.AbstractC10177l0;
import p509vt.C10806c;
import p536wz.InterfaceC11575d;
import p545x9.AbstractC11780k6;
import p599yz.C12907f;
import p599yz.C12908g;
import p599yz.C12909h;
import p599yz.C12912k;
import p599yz.C12913l;
import p599yz.C12918q;
import p599yz.InterfaceC12916o;
import q00.AbstractC8471a;
import q00.C8486p;
import s10.InterfaceC9389a;
import sz.C9590b;
import sz.C9591c;
import sz.C9592d;
import sz.C9594f;
import sz.C9595g;
import sz.C9596h;
import sz.C9597i;
import sz.C9598j;
import sz.C9599k;
import sz.C9600l;
import sz.C9601m;
import sz.C9602n;
import t10.C9707e;
import t10.InterfaceC9705c;
import u10.InterfaceC9999a;
import v10.InterfaceC10639a;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
class BcFKSKeyStoreSpi extends KeyStoreSpi {

    /* JADX INFO: renamed from: L */
    public static final HashMap f33472L;

    /* JADX INFO: renamed from: M */
    public static final HashMap f33473M;

    /* JADX INFO: renamed from: Q */
    public static final BigInteger f33474Q;

    /* JADX INFO: renamed from: V1 */
    public static final BigInteger f33475V1;

    /* JADX INFO: renamed from: X */
    public static final BigInteger f33476X;

    /* JADX INFO: renamed from: Y */
    public static final BigInteger f33477Y;

    /* JADX INFO: renamed from: Z */
    public static final BigInteger f33478Z;

    /* JADX INFO: renamed from: h2 */
    public static final BigInteger f33479h2;

    /* JADX INFO: renamed from: a */
    public final InterfaceC3822b f33481a;

    /* JADX INFO: renamed from: d */
    public C4469b f33484d;

    /* JADX INFO: renamed from: e */
    public C12909h f33485e;

    /* JADX INFO: renamed from: f */
    public Date f33486f;

    /* JADX INFO: renamed from: s */
    public Date f33487s;

    /* JADX INFO: renamed from: b */
    public final HashMap f33482b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f33483c = new HashMap();

    /* JADX INFO: renamed from: H */
    public final C8783q f33480H = InterfaceC11575d.f44745U;

    public static class Def extends BcFKSKeyStoreSpi {
        public Def() {
            super(new C10806c((byte) 0, 3));
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public final int engineSize() {
            return this.f33482b.size();
        }
    }

    public static class DefCompat extends AdaptingKeyStoreSpi {
        public DefCompat() {
            super(new C10806c((byte) 0, 3), new BcFKSKeyStoreSpi(new C10806c((byte) 0, 3)));
        }
    }

    public static class DefShared extends SharedKeyStoreSpi {
        public DefShared() {
            super(new C10806c((byte) 0, 3));
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public final int engineSize() {
            return this.f33482b.size();
        }
    }

    public static class DefSharedCompat extends AdaptingKeyStoreSpi {
        public DefSharedCompat() {
            super(new C10806c((byte) 0, 3), new BcFKSKeyStoreSpi(new C10806c((byte) 0, 3)));
        }
    }

    public static class ExtKeyStoreException extends KeyStoreException {

        /* JADX INFO: renamed from: a */
        public final Exception f33489a;

        public ExtKeyStoreException(Exception exc, String str) {
            super(str);
            this.f33489a = exc;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f33489a;
        }
    }

    public static class RecoveredPBEKey implements PBEKey {

        /* JADX INFO: renamed from: a */
        public final String f33490a;

        /* JADX INFO: renamed from: b */
        public final char[] f33491b;

        /* JADX INFO: renamed from: c */
        public final byte[] f33492c;

        /* JADX INFO: renamed from: d */
        public final int f33493d;

        /* JADX INFO: renamed from: e */
        public final byte[] f33494e;

        public RecoveredPBEKey(String str, char[] cArr, byte[] bArr, int i11, byte[] bArr2) {
            this.f33490a = str;
            this.f33491b = cArr;
            this.f33492c = bArr != null ? (byte[]) bArr.clone() : null;
            this.f33493d = i11;
            this.f33494e = bArr2 != null ? (byte[]) bArr2.clone() : null;
        }

        @Override // java.security.Key
        public final String getAlgorithm() {
            return this.f33490a;
        }

        @Override // java.security.Key
        public final byte[] getEncoded() {
            byte[] bArr = this.f33494e;
            if (bArr != null) {
                return (byte[]) bArr.clone();
            }
            return null;
        }

        @Override // java.security.Key
        public final String getFormat() {
            if (this.f33494e != null) {
                return "RAW";
            }
            return null;
        }

        @Override // javax.crypto.interfaces.PBEKey
        public final int getIterationCount() {
            return this.f33493d;
        }

        @Override // javax.crypto.interfaces.PBEKey
        public final char[] getPassword() {
            return (char[]) this.f33491b.clone();
        }

        @Override // javax.crypto.interfaces.PBEKey
        public final byte[] getSalt() {
            byte[] bArr = this.f33492c;
            if (bArr != null) {
                return (byte[]) bArr.clone();
            }
            return null;
        }
    }

    public static class SharedKeyStoreSpi extends BcFKSKeyStoreSpi implements InterfaceC12916o, InterfaceC4496o0 {

        /* JADX INFO: renamed from: i2 */
        public final HashMap f33495i2;

        /* JADX INFO: renamed from: j2 */
        public final byte[] f33496j2;

        public SharedKeyStoreSpi(InterfaceC3822b interfaceC3822b) {
            super(interfaceC3822b);
            try {
                byte[] bArr = new byte[32];
                this.f33496j2 = bArr;
                interfaceC3822b.mo11175s().nextBytes(bArr);
                this.f33495i2 = new HashMap();
            } catch (GeneralSecurityException e2) {
                throw new IllegalArgumentException("can't create random - " + e2.toString());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineDeleteEntry(String str) throws KeyStoreException {
            throw new KeyStoreException("delete operation not supported in shared mode");
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public Key engineGetKey(String str, char[] cArr) throws UnrecoverableKeyException {
            byte[] bArrM2652m;
            try {
                if (cArr != null) {
                    bArrM2652m = AbstractC1064d.m2652m(AbstractC1071k.m2679g(cArr), AbstractC1071k.m2679g(str.toCharArray()));
                } else {
                    byte[] bArr = this.f33496j2;
                    String str2 = AbstractC1071k.f4808a;
                    bArrM2652m = AbstractC1064d.m2652m(bArr, AbstractC1071k.m2679g(str.toCharArray()));
                }
                byte[] bArrM21088d = AbstractC11780k6.m21088d(16384, 8, 1, 32, bArrM2652m, this.f33496j2);
                HashMap map = this.f33495i2;
                if (map.containsKey(str) && !AbstractC1064d.m2657r((byte[]) map.get(str), bArrM21088d)) {
                    throw new UnrecoverableKeyException(AbstractC2834b.m8493j("unable to recover key (", str, ")"));
                }
                Key keyEngineGetKey = super.engineGetKey(str, cArr);
                if (keyEngineGetKey != null && !map.containsKey(str)) {
                    map.put(str, bArrM21088d);
                }
                return keyEngineGetKey;
            } catch (InvalidKeyException e2) {
                StringBuilder sbM8501r = AbstractC2834b.m8501r("unable to recover key (", str, "): ");
                sbM8501r.append(e2.getMessage());
                throw SecurityExceptions.m16931b(e2, sbM8501r.toString());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }
    }

    public static class Std extends BcFKSKeyStoreSpi {
        public Std() {
            super(new C3821a());
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public final int engineSize() {
            return this.f33482b.size();
        }
    }

    public static class StdCompat extends AdaptingKeyStoreSpi {
        public StdCompat() {
            super(new C10806c((byte) 0, 3), new BcFKSKeyStoreSpi(new C3821a()));
        }
    }

    public static class StdShared extends SharedKeyStoreSpi {
        public StdShared() {
            super(new C3821a());
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public final int engineSize() {
            return this.f33482b.size();
        }
    }

    public static class StdSharedCompat extends AdaptingKeyStoreSpi {
        public StdSharedCompat() {
            super(new C3821a(), new BcFKSKeyStoreSpi(new C3821a()));
        }
    }

    static {
        HashMap map = new HashMap();
        f33472L = map;
        HashMap map2 = new HashMap();
        f33473M = map2;
        C8783q c8783q = InterfaceC10920b.f43525e;
        map.put("DESEDE", c8783q);
        map.put("TRIPLEDES", c8783q);
        map.put("TDEA", c8783q);
        map.put("HMACSHA1", InterfaceC12916o.f47779s1);
        map.put("HMACSHA224", InterfaceC12916o.f47780t1);
        map.put("HMACSHA256", InterfaceC12916o.f47781u1);
        map.put("HMACSHA384", InterfaceC12916o.f47782v1);
        map.put("HMACSHA512", InterfaceC12916o.f47783w1);
        C8783q c8783q2 = InterfaceC12916o.f47784x1;
        map.put("HMACSHA512/224", c8783q2);
        C8783q c8783q3 = InterfaceC12916o.f47785y1;
        map.put("HMACSHA512/256", c8783q3);
        map.put("HMACSHA512(224)", c8783q2);
        map.put("HMACSHA512(256)", c8783q3);
        map.put("HMACSHA3-224", InterfaceC11575d.f44775m);
        map.put("HMACSHA3-256", InterfaceC11575d.f44777n);
        map.put("HMACSHA3-384", InterfaceC11575d.f44779o);
        map.put("HMACSHA3-512", InterfaceC11575d.f44781p);
        map.put("KMAC128", InterfaceC11575d.f44789t);
        map.put("KMAC256", InterfaceC11575d.f44791u);
        map.put("SEED", InterfaceC9389a.f38695a);
        map.put("CAMELLIA.128", InterfaceC10639a.f42508a);
        map.put("CAMELLIA.192", InterfaceC10639a.f42509b);
        map.put("CAMELLIA.256", InterfaceC10639a.f42510c);
        map.put("ARIA.128", InterfaceC9999a.f40908b);
        map.put("ARIA.192", InterfaceC9999a.f40912f);
        map.put("ARIA.256", InterfaceC9999a.f40916j);
        map2.put(InterfaceC12916o.f47729N0, "RSA");
        map2.put(InterfaceC5009m.f23604C, "EC");
        map2.put(InterfaceC10920b.f43529i, "DH");
        map2.put(InterfaceC12916o.f47758c1, "DH");
        map2.put(InterfaceC5009m.f23635o0, "DSA");
        f33474Q = BigInteger.valueOf(0L);
        f33476X = BigInteger.valueOf(1L);
        f33477Y = BigInteger.valueOf(2L);
        f33478Z = BigInteger.valueOf(3L);
        f33475V1 = BigInteger.valueOf(4L);
        f33479h2 = BigInteger.valueOf(5L);
    }

    public BcFKSKeyStoreSpi(InterfaceC3822b interfaceC3822b) {
        this.f33481a = interfaceC3822b;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m16833e(C12909h c12909h, String str, char[] cArr, int i11) throws IOException {
        byte[] bArrM12684a = AbstractC5233d0.m12684a(cArr);
        byte[] bArrM12684a2 = AbstractC5233d0.m12684a(str.toCharArray());
        C8783q c8783q = InterfaceC9705c.f40063t;
        C4469b c4469b = c12909h.f47698a;
        if (c8783q.m18033x(c4469b.f21996a)) {
            C9707e c9707eM18991q = C9707e.m18991q(c4469b.f21997b);
            BigInteger bigInteger = c9707eM18991q.f40072b;
            BigInteger bigInteger2 = c9707eM18991q.f40073c;
            if (bigInteger == null || bigInteger2 == null || bigInteger.signum() <= 0 || bigInteger2.signum() <= 0 || bigInteger.bitLength() > 31 || bigInteger2.bitLength() > 31) {
                throw new IOException("BCFKS KeyStore: invalid scrypt parameters");
            }
            long jLongValue = bigInteger2.longValue();
            if (jLongValue > 1024) {
                throw new IOException(AbstractC10177l0.m19438d(jLongValue, "BCFKS KeyStore: scrypt block size (", ") greater than 1024"));
            }
            long jM2667a = AbstractC1068h.m2667a(1073741824, "org.bouncycastle.bcfks.max_scrypt_memory");
            if (bigInteger.longValue() > jM2667a / (jLongValue * 128)) {
                throw new IOException(AbstractC10177l0.m19438d(jM2667a, "BCFKS KeyStore: scrypt cost parameters require more than ", " bytes"));
            }
            BigInteger bigInteger3 = c9707eM18991q.f40075e;
            if (bigInteger3 != null) {
                i11 = bigInteger3.intValue();
            } else if (i11 == -1) {
                throw new IOException("no keyLength found in ScryptParams");
            }
            return AbstractC11780k6.m21088d(c9707eM18991q.f40072b.intValue(), bigInteger2.intValue(), bigInteger2.intValue(), i11, AbstractC1064d.m2652m(bArrM12684a, bArrM12684a2), AbstractC1064d.m2647h(c9707eM18991q.f40071a));
        }
        if (!c4469b.f21996a.m18033x(InterfaceC12916o.f47770j1)) {
            throw new IOException("BCFKS KeyStore: unrecognized MAC PBKD.");
        }
        C12913l c12913lM22402q = C12913l.m22402q(c4469b.f21997b);
        if (c12913lM22402q.m22403r() != null) {
            i11 = c12913lM22402q.m22403r().intValue();
        } else if (i11 == -1) {
            throw new IOException("no keyLength found in PBKDF2Params");
        }
        BigInteger bigIntegerM17999D = c12913lM22402q.f47709b.m17999D();
        if (bigIntegerM17999D.signum() < 0 || bigIntegerM17999D.bitLength() > 31) {
            throw new IOException("BCFKS KeyStore: invalid iteration count");
        }
        long jM2667a2 = AbstractC1068h.m2667a(5000000, "org.bouncycastle.bcfks.max_it_count");
        if (bigIntegerM17999D.longValue() > jM2667a2) {
            throw new IOException("BCFKS KeyStore: iteration count (" + bigIntegerM17999D + ") greater than " + jM2667a2);
        }
        int iIntValue = bigIntegerM17999D.intValue();
        if (c12913lM22402q.m22404s().f21996a.m18033x(InterfaceC12916o.f47783w1)) {
            C8486p c8486p = new C8486p(new C6485f0());
            c8486p.m12704u(iIntValue, AbstractC1064d.m2652m(bArrM12684a, bArrM12684a2), c12913lM22402q.m22405t());
            return c8486p.mo12688e(i11 * 8).f5653a;
        }
        if (c12913lM22402q.m22404s().f21996a.m18033x(InterfaceC11575d.f44781p)) {
            C8486p c8486p2 = new C8486p(new C6483e0(512));
            c8486p2.m12704u(iIntValue, AbstractC1064d.m2652m(bArrM12684a, bArrM12684a2), c12913lM22402q.m22405t());
            return c8486p2.mo12688e(i11 * 8).f5653a;
        }
        throw new IOException("BCFKS KeyStore: unrecognized MAC PBKD PRF: " + c12913lM22402q.m22404s().f21996a);
    }

    /* JADX INFO: renamed from: f */
    public static C12909h m16834f(int i11, C8783q c8783q) {
        byte[] bArr = new byte[64];
        AbstractC5254o.m12722b().nextBytes(bArr);
        C8783q c8783q2 = InterfaceC12916o.f47770j1;
        if (c8783q2.m18033x(c8783q)) {
            return new C12909h(c8783q2, new C12913l(bArr, 51200, i11, new C4469b(InterfaceC12916o.f47783w1, C8799v0.f36735b)));
        }
        throw new IllegalStateException(AbstractC2834b.m8495l("unknown derivation algorithm: ", c8783q));
    }

    /* JADX INFO: renamed from: g */
    public static C12909h m16835g(C12909h c12909h, int i11) {
        C8783q c8783q = InterfaceC9705c.f40063t;
        C4469b c4469b = c12909h.f47698a;
        if (c8783q.m18033x(c4469b.f21996a)) {
            C9707e c9707eM18991q = C9707e.m18991q(c4469b.f21997b);
            byte[] bArr = new byte[AbstractC1064d.m2647h(c9707eM18991q.f40071a).length];
            AbstractC5254o.m12722b().nextBytes(bArr);
            return new C12909h(c8783q, new C9707e(bArr, c9707eM18991q.f40072b, c9707eM18991q.f40073c, c9707eM18991q.f40074d, BigInteger.valueOf(i11)));
        }
        C12913l c12913lM22402q = C12913l.m22402q(c4469b.f21997b);
        byte[] bArr2 = new byte[c12913lM22402q.m22405t().length];
        AbstractC5254o.m12722b().nextBytes(bArr2);
        return new C12909h(InterfaceC12916o.f47770j1, new C12913l(bArr2, c12913lM22402q.f47709b.m17999D().intValue(), i11, c12913lM22402q.m22404s()));
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m16836a(byte[] bArr, C4469b c4469b, C12909h c12909h, char[] cArr) throws IOException {
        String strM18019E = c4469b.f21996a.m18019E();
        Mac macMo11174q = this.f33481a.mo11174q(strM18019E);
        try {
            if (cArr == null) {
                cArr = new char[0];
            }
            macMo11174q.init(new SecretKeySpec(m16833e(c12909h, "INTEGRITY_CHECK", cArr, -1), strM18019E));
            return macMo11174q.doFinal(bArr);
        } catch (InvalidKeyException e2) {
            throw AbstractC1064d.m2620H(e2, "Cannot set up MAC calculation: " + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final Cipher m16837b(String str, byte[] bArr) throws InvalidKeyException {
        Cipher cipherMo11173k = this.f33481a.mo11173k(str);
        cipherMo11173k.init(1, new SecretKeySpec(bArr, "AES"));
        return cipherMo11173k;
    }

    /* JADX INFO: renamed from: c */
    public final Certificate m16838c(Object obj) {
        InterfaceC3822b interfaceC3822b = this.f33481a;
        if (interfaceC3822b != null) {
            try {
                return interfaceC3822b.mo11176v("X.509").generateCertificate(new ByteArrayInputStream(C4483i.m11900q(obj).getEncoded()));
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(C4483i.m11900q(obj).getEncoded()));
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m16839d(String str, C4469b c4469b, char[] cArr, byte[] bArr) throws IOException {
        Cipher cipherMo11173k;
        AlgorithmParameters algorithmParametersMo11177x;
        if (!c4469b.f21996a.m18033x(InterfaceC12916o.f47771k1)) {
            throw new IOException("BCFKS KeyStore cannot recognize protection algorithm.");
        }
        C12912k c12912kM22401q = C12912k.m22401q(c4469b.f21997b);
        try {
            C4469b c4469b2 = c12912kM22401q.f47706b.f47697a;
            boolean zM18033x = c4469b2.f21996a.m18033x(InterfaceC11575d.f44745U);
            InterfaceC3822b interfaceC3822b = this.f33481a;
            if (zM18033x) {
                cipherMo11173k = interfaceC3822b.mo11173k("AES/CCM/NoPadding");
                algorithmParametersMo11177x = interfaceC3822b.mo11177x("CCM");
                algorithmParametersMo11177x.init(C6522a.m14542q(c4469b2.f21997b).getEncoded());
            } else {
                if (!c4469b2.f21996a.m18033x(InterfaceC11575d.f44746V)) {
                    throw new IOException("BCFKS KeyStore cannot recognize protection encryption algorithm.");
                }
                cipherMo11173k = interfaceC3822b.mo11173k("AESKWP");
                algorithmParametersMo11177x = null;
            }
            C12909h c12909h = c12912kM22401q.f47705a;
            if (cArr == null) {
                cArr = new char[0];
            }
            cipherMo11173k.init(2, new SecretKeySpec(m16833e(c12909h, str, cArr, 32), "AES"), algorithmParametersMo11177x);
            return cipherMo11173k.doFinal(bArr);
        } catch (IOException e2) {
            throw e2;
        } catch (Exception e11) {
            throw AbstractC1064d.m2620H(e11, e11.toString());
        }
    }

    @Override // java.security.KeyStoreSpi
    public Enumeration engineAliases() {
        final Iterator it = new HashSet(this.f33482b.keySet()).iterator();
        return new Enumeration() { // from class: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.1
            @Override // java.util.Enumeration
            public final boolean hasMoreElements() {
                return it.hasNext();
            }

            @Override // java.util.Enumeration
            public final Object nextElement() {
                return it.next();
            }
        };
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        if (str != null) {
            return this.f33482b.containsKey(str);
        }
        throw new NullPointerException("alias value is null");
    }

    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) {
        HashMap map = this.f33482b;
        if (((C9594f) map.get(str)) == null) {
            return;
        }
        this.f33483c.remove(str);
        map.remove(str);
        this.f33487s = new Date();
    }

    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        C9594f c9594f = (C9594f) this.f33482b.get(str);
        if (c9594f == null) {
            return null;
        }
        BigInteger bigInteger = c9594f.f39642a;
        if (!bigInteger.equals(f33476X) && !bigInteger.equals(f33478Z)) {
            if (bigInteger.equals(f33474Q)) {
                return m16838c(c9594f.m18723q());
            }
            return null;
        }
        C4483i[] c4483iArr = C9591c.m18722q(c9594f.m18723q()).f39636b;
        C4483i[] c4483iArr2 = new C4483i[c4483iArr.length];
        System.arraycopy(c4483iArr, 0, c4483iArr2, 0, c4483iArr.length);
        return m16838c(c4483iArr2[0]);
    }

    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        if (certificate != null) {
            try {
                byte[] encoded = certificate.getEncoded();
                HashMap map = this.f33482b;
                for (String str : map.keySet()) {
                    C9594f c9594f = (C9594f) map.get(str);
                    BigInteger bigInteger = c9594f.f39642a;
                    if (bigInteger.equals(f33474Q)) {
                        if (Arrays.equals(c9594f.m18723q(), encoded)) {
                            return str;
                        }
                    } else if (bigInteger.equals(f33476X) || bigInteger.equals(f33478Z)) {
                        try {
                            C4483i[] c4483iArr = C9591c.m18722q(c9594f.m18723q()).f39636b;
                            C4483i[] c4483iArr2 = new C4483i[c4483iArr.length];
                            System.arraycopy(c4483iArr, 0, c4483iArr2, 0, c4483iArr.length);
                            if (Arrays.equals(c4483iArr2[0].f22031a.getEncoded(), encoded)) {
                                return str;
                            }
                        } catch (IOException unused) {
                            continue;
                        }
                    }
                }
            } catch (CertificateEncodingException unused2) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        C9594f c9594f = (C9594f) this.f33482b.get(str);
        if (c9594f == null) {
            return null;
        }
        BigInteger bigInteger = c9594f.f39642a;
        if (!bigInteger.equals(f33476X) && !bigInteger.equals(f33478Z)) {
            return null;
        }
        C4483i[] c4483iArr = C9591c.m18722q(c9594f.m18723q()).f39636b;
        int length = c4483iArr.length;
        C4483i[] c4483iArr2 = new C4483i[length];
        System.arraycopy(c4483iArr, 0, c4483iArr2, 0, c4483iArr.length);
        X509Certificate[] x509CertificateArr = new X509Certificate[length];
        for (int i11 = 0; i11 != length; i11++) {
            x509CertificateArr[i11] = m16838c(c4483iArr2[i11]);
        }
        return x509CertificateArr;
    }

    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        C9594f c9594f = (C9594f) this.f33482b.get(str);
        if (c9594f == null) {
            return null;
        }
        try {
            return c9594f.f39645d.m17981E();
        } catch (ParseException unused) {
            return new Date();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) throws UnrecoverableKeyException {
        char[] cArr2;
        C9594f c9594f = (C9594f) this.f33482b.get(str);
        C9601m c9601m = null;
        if (c9594f == null) {
            return null;
        }
        BigInteger bigInteger = c9594f.f39642a;
        boolean zEquals = bigInteger.equals(f33476X);
        InterfaceC3822b interfaceC3822b = this.f33481a;
        if (zEquals || bigInteger.equals(f33478Z)) {
            HashMap map = this.f33483c;
            PrivateKey privateKey = (PrivateKey) map.get(str);
            if (privateKey != null) {
                return privateKey;
            }
            C12907f c12907fM22400q = C12907f.m22400q(C9591c.m18722q(c9594f.m18723q()).f39635a);
            try {
                C12918q c12918qM22409q = C12918q.m22409q(m16839d("PRIVATE_KEY_ENCRYPTION", c12907fM22400q.f47695a, cArr, AbstractC1064d.m2647h(c12907fM22400q.f47696b.f36714a)));
                C8783q c8783q = c12918qM22409q.f47790b.f21996a;
                String strM18019E = (String) f33473M.get(c8783q);
                if (strM18019E == null) {
                    strM18019E = c8783q.m18019E();
                }
                PrivateKey privateKeyGeneratePrivate = interfaceC3822b.mo11170A(strM18019E).generatePrivate(new PKCS8EncodedKeySpec(c12918qM22409q.getEncoded()));
                map.put(str, privateKeyGeneratePrivate);
                return privateKeyGeneratePrivate;
            } catch (Exception e2) {
                StringBuilder sbM8501r = AbstractC2834b.m8501r("BCFKS KeyStore unable to recover private key (", str, "): ");
                sbM8501r.append(e2.getMessage());
                throw SecurityExceptions.m16931b(e2, sbM8501r.toString());
            }
        }
        if (bigInteger.equals(f33477Y) || bigInteger.equals(f33475V1)) {
            byte[] bArrM18723q = c9594f.m18723q();
            C9592d c9592d = bArrM18723q instanceof C9592d ? (C9592d) bArrM18723q : bArrM18723q != 0 ? new C9592d(AbstractC8801w.m18046D(bArrM18723q)) : null;
            try {
                byte[] bArrM16839d = m16839d("SECRET_KEY_ENCRYPTION", c9592d.f39637a, cArr, AbstractC1064d.m2647h(c9592d.f39638b.f36714a));
                if (bArrM16839d instanceof C9601m) {
                    c9601m = (C9601m) bArrM16839d;
                } else if (bArrM16839d != 0) {
                    c9601m = new C9601m(AbstractC8801w.m18046D(bArrM16839d));
                }
                return interfaceC3822b.mo11178y(c9601m.f39667a.m18019E()).generateSecret(new SecretKeySpec(AbstractC1064d.m2647h(c9601m.f39668b.f36714a), c9601m.f39667a.m18019E()));
            } catch (Exception e11) {
                StringBuilder sbM8501r2 = AbstractC2834b.m8501r("BCFKS KeyStore unable to recover secret key (", str, "): ");
                sbM8501r2.append(e11.getMessage());
                throw SecurityExceptions.m16931b(e11, sbM8501r2.toString());
            }
        }
        if (!bigInteger.equals(f33479h2)) {
            throw new UnrecoverableKeyException(AbstractC2834b.m8493j("BCFKS KeyStore unable to recover secret key (", str, "): type not recognized"));
        }
        byte[] bArrM18723q2 = c9594f.m18723q();
        C9592d c9592d2 = bArrM18723q2 instanceof C9592d ? (C9592d) bArrM18723q2 : bArrM18723q2 != 0 ? new C9592d(AbstractC8801w.m18046D(bArrM18723q2)) : null;
        try {
            byte[] bArrM16839d2 = m16839d("SECRET_KEY_ENCRYPTION", c9592d2.f39637a, cArr, AbstractC1064d.m2647h(c9592d2.f39638b.f36714a));
            C9599k c9599k = bArrM16839d2 instanceof C9599k ? (C9599k) bArrM16839d2 : bArrM16839d2 != 0 ? new C9599k(AbstractC8801w.m18046D(bArrM16839d2)) : null;
            String strM2674b = AbstractC1071k.m2674b(c9599k.f39659a.f36639a);
            byte[] bArrM2647h = AbstractC1064d.m2647h(c9599k.f39660b.f36714a);
            int iIntValueExact = 0;
            if (bArrM2647h == null || bArrM2647h.length == 0) {
                cArr2 = new char[0];
            } else {
                int length = bArrM2647h.length / 2;
                cArr2 = new char[length];
                for (int i11 = 0; i11 != length; i11++) {
                    int i12 = i11 * 2;
                    cArr2[i11] = (char) ((bArrM2647h[i12 + 1] & 255) | ((bArrM2647h[i12] & 255) << 8));
                }
            }
            char[] cArr3 = cArr2;
            AbstractC8786r abstractC8786r = c9599k.f39661c;
            byte[] bArrM2647h2 = abstractC8786r != null ? AbstractC1064d.m2647h(abstractC8786r.f36714a) : null;
            C8768l c8768l = c9599k.f39662d;
            if (c8768l != null) {
                BigInteger bigIntegerM17999D = c8768l.m17999D();
                BigInteger bigInteger2 = AbstractC1062b.f4799a;
                iIntValueExact = bigIntegerM17999D.intValueExact();
            }
            int i13 = iIntValueExact;
            AbstractC8786r abstractC8786r2 = c9599k.f39663e;
            return new RecoveredPBEKey(strM2674b, cArr3, bArrM2647h2, i13, abstractC8786r2 != null ? AbstractC1064d.m2647h(abstractC8786r2.f36714a) : null);
        } catch (Exception e12) {
            StringBuilder sbM8501r3 = AbstractC2834b.m8501r("BCFKS KeyStore unable to recover PBE key (", str, "): ");
            sbM8501r3.append(e12.getMessage());
            throw SecurityExceptions.m16931b(e12, sbM8501r3.toString());
        }
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        C9594f c9594f = (C9594f) this.f33482b.get(str);
        if (c9594f != null) {
            return c9594f.f39642a.equals(f33474Q);
        }
        return false;
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        C9594f c9594f = (C9594f) this.f33482b.get(str);
        if (c9594f == null) {
            return false;
        }
        BigInteger bigInteger = c9594f.f39642a;
        return bigInteger.equals(f33476X) || bigInteger.equals(f33477Y) || bigInteger.equals(f33478Z) || bigInteger.equals(f33475V1);
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        C4469b c4469b;
        C9597i c9597iM18724q;
        HashMap map = this.f33482b;
        map.clear();
        this.f33483c.clear();
        this.f33486f = null;
        this.f33487s = null;
        this.f33484d = null;
        if (inputStream == null) {
            Date date = new Date();
            this.f33486f = date;
            this.f33487s = date;
            this.f33484d = new C4469b(InterfaceC12916o.f47783w1, C8799v0.f36735b);
            this.f33485e = m16834f(64, InterfaceC12916o.f47770j1);
            return;
        }
        try {
            AbstractC8792t abstractC8792tM17990e = new C8765k(inputStream).m17990e();
            C9596h c9596h = abstractC8792tM17990e != null ? new C9596h(AbstractC8801w.m18046D(abstractC8792tM17990e)) : null;
            C9598j c9598j = c9596h.f39650b;
            AbstractC8774n abstractC8774n = c9596h.f39649a;
            int i11 = c9598j.f39657a;
            AbstractC8774n abstractC8774n2 = c9598j.f39658b;
            if (i11 == 0) {
                C9600l c9600l = abstractC8774n2 instanceof C9600l ? (C9600l) abstractC8774n2 : abstractC8774n2 != null ? new C9600l(AbstractC8801w.m18046D(abstractC8774n2)) : null;
                c4469b = c9600l.f39664a;
                C12909h c12909h = c9600l.f39665b;
                this.f33484d = c4469b;
                this.f33485e = c12909h;
                try {
                    if (!AbstractC1064d.m2657r(m16836a(abstractC8774n.mo2505f().getEncoded(), c9600l.f39664a, c12909h, cArr), AbstractC1064d.m2647h(c9600l.f39666c.f36714a))) {
                        throw new IOException("BCFKS KeyStore corrupted: MAC calculation failed");
                    }
                } catch (NoSuchProviderException e2) {
                    throw AbstractC1064d.m2620H(e2, e2.getMessage());
                }
            } else {
                if (i11 != 1) {
                    throw new IOException("BCFKS KeyStore unable to recognize integrity check.");
                }
                C9602n c9602n = abstractC8774n2 instanceof C9602n ? (C9602n) abstractC8774n2 : abstractC8774n2 != null ? new C9602n(AbstractC8801w.m18046D(abstractC8774n2)) : null;
                c4469b = c9602n.f39669a;
                try {
                    AbstractC8801w abstractC8801w = c9602n.f39670b;
                    if (abstractC8801w != null) {
                        int size = abstractC8801w.size();
                        C4483i[] c4483iArr = new C4483i[size];
                        for (int i12 = 0; i12 != size; i12++) {
                            c4483iArr[i12] = C4483i.m11900q(abstractC8801w.mo18042F(i12));
                        }
                    }
                    m16840h(abstractC8774n, c9602n);
                } catch (GeneralSecurityException e11) {
                    throw AbstractC1064d.m2620H(e11, "error verifying signature: " + e11.getMessage());
                }
            }
            if (abstractC8774n instanceof C9590b) {
                C9590b c9590b = (C9590b) abstractC8774n;
                c9597iM18724q = C9597i.m18724q(m16839d("STORE_ENCRYPTION", c9590b.f39633a, cArr, c9590b.f39634b.f36714a));
            } else {
                c9597iM18724q = C9597i.m18724q(abstractC8774n);
            }
            try {
                this.f33486f = c9597iM18724q.f39653c.m17981E();
                this.f33487s = c9597iM18724q.f39654d.m17981E();
                if (!c9597iM18724q.f39652b.equals(c4469b)) {
                    throw new IOException("BCFKS KeyStore storeData integrity algorithm does not match store integrity algorithm.");
                }
                Iterator it = c9597iM18724q.f39655e.iterator();
                while (true) {
                    C1061a c1061a = (C1061a) it;
                    if (!c1061a.hasNext()) {
                        return;
                    }
                    Object next = c1061a.next();
                    C9594f c9594f = next instanceof C9594f ? (C9594f) next : next != null ? new C9594f(AbstractC8801w.m18046D(next)) : null;
                    map.put(c9594f.f39643b, c9594f);
                }
            } catch (ParseException e12) {
                throw AbstractC1064d.m2620H(e12, "BCFKS KeyStore unable to parse store data information.");
            }
        } catch (Exception e13) {
            throw AbstractC1064d.m2620H(e13, e13.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        Date date;
        Date dateM17981E;
        HashMap map = this.f33482b;
        C9594f c9594f = (C9594f) map.get(str);
        Date date2 = new Date();
        if (c9594f == null) {
            date = date2;
        } else {
            if (!c9594f.f39642a.equals(f33474Q)) {
                throw new KeyStoreException(AbstractC2834b.m8492i("BCFKS KeyStore already has a key entry with alias ", str));
            }
            try {
                dateM17981E = c9594f.f39644c.m17981E();
            } catch (ParseException unused) {
                dateM17981E = date2;
            }
            date = dateM17981E;
        }
        try {
            map.put(str, new C9594f(f33474Q, str, date, date2, certificate.getEncoded()));
            this.f33487s = date2;
        } catch (CertificateEncodingException e2) {
            throw new ExtKeyStoreException(e2, "BCFKS KeyStore unable to handle certificate: " + e2.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        Date dateM17981E;
        C9601m c9601m;
        C9592d c9592d;
        byte[] bArr;
        C9592d c9592d2;
        C12907f c12907f;
        Date date = new Date();
        HashMap map = this.f33482b;
        C9594f c9594f = (C9594f) map.get(str);
        if (c9594f != null) {
            try {
                dateM17981E = c9594f.f39644c.m17981E();
            } catch (ParseException unused) {
                dateM17981E = date;
            }
        } else {
            dateM17981E = date;
        }
        this.f33483c.remove(str);
        if (!(key instanceof PrivateKey)) {
            Date date2 = dateM17981E;
            if (key instanceof PBEKey) {
                if (certificateArr != null) {
                    throw new KeyStoreException("BCFKS KeyStore cannot store certificate chain with PBE key.");
                }
                try {
                    PBEKey pBEKey = (PBEKey) key;
                    String algorithm = pBEKey.getAlgorithm();
                    char[] password = pBEKey.getPassword();
                    if (password == null) {
                        bArr = new byte[0];
                    } else {
                        byte[] bArr2 = new byte[password.length * 2];
                        for (int i11 = 0; i11 != password.length; i11++) {
                            int i12 = i11 * 2;
                            char c11 = password[i11];
                            bArr2[i12] = (byte) (c11 >>> '\b');
                            bArr2[i12 + 1] = (byte) c11;
                        }
                        bArr = bArr2;
                    }
                    C9599k c9599k = new C9599k(pBEKey.getIterationCount(), algorithm, bArr, pBEKey.getSalt(), pBEKey.getEncoded());
                    C12909h c12909hM16834f = m16834f(32, InterfaceC12916o.f47770j1);
                    byte[] bArrM16833e = m16833e(c12909hM16834f, "SECRET_KEY_ENCRYPTION", cArr != null ? cArr : new char[0], 32);
                    C8783q c8783q = this.f33480H;
                    C8783q c8783q2 = InterfaceC11575d.f44745U;
                    if (c8783q.m18033x(c8783q2)) {
                        Cipher cipherM16837b = m16837b("AES/CCM/NoPadding", bArrM16833e);
                        c9592d2 = new C9592d(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16834f, new C12908g(c8783q2, C6522a.m14542q(cipherM16837b.getParameters().getEncoded())))), cipherM16837b.doFinal(c9599k.getEncoded()));
                    } else {
                        c9592d2 = new C9592d(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16834f, new C12908g(InterfaceC11575d.f44746V))), m16837b("AESKWP", bArrM16833e).doFinal(c9599k.getEncoded()));
                    }
                    map.put(str, new C9594f(f33479h2, str, date2, date, c9592d2.getEncoded()));
                } catch (Exception e2) {
                    throw new ExtKeyStoreException(e2, AbstractC8471a.m17548i(e2, new StringBuilder("BCFKS KeyStore exception storing PBE key: ")));
                }
            } else {
                if (!(key instanceof SecretKey)) {
                    throw new KeyStoreException("BCFKS KeyStore unable to recognize key.");
                }
                if (certificateArr != null) {
                    throw new KeyStoreException("BCFKS KeyStore cannot store certificate chain with secret key.");
                }
                try {
                    byte[] encoded = key.getEncoded();
                    C12909h c12909hM16834f2 = m16834f(32, InterfaceC12916o.f47770j1);
                    byte[] bArrM16833e2 = m16833e(c12909hM16834f2, "SECRET_KEY_ENCRYPTION", cArr != null ? cArr : new char[0], 32);
                    String strM2680h = AbstractC1071k.m2680h(key.getAlgorithm());
                    if (strM2680h.indexOf("AES") > -1) {
                        c9601m = new C9601m(InterfaceC11575d.f44793v, encoded);
                    } else {
                        HashMap map2 = f33472L;
                        C8783q c8783q3 = (C8783q) map2.get(strM2680h);
                        if (c8783q3 != null) {
                            c9601m = new C9601m(c8783q3, encoded);
                        } else {
                            C8783q c8783q4 = (C8783q) map2.get(strM2680h + "." + (encoded.length * 8));
                            if (c8783q4 == null) {
                                throw new KeyStoreException("BCFKS KeyStore cannot recognize secret key (" + strM2680h + ") for storage.");
                            }
                            c9601m = new C9601m(c8783q4, encoded);
                        }
                    }
                    C8783q c8783q5 = this.f33480H;
                    C8783q c8783q6 = InterfaceC11575d.f44745U;
                    if (c8783q5.m18033x(c8783q6)) {
                        Cipher cipherM16837b2 = m16837b("AES/CCM/NoPadding", bArrM16833e2);
                        c9592d = new C9592d(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16834f2, new C12908g(c8783q6, C6522a.m14542q(cipherM16837b2.getParameters().getEncoded())))), cipherM16837b2.doFinal(c9601m.getEncoded()));
                    } else {
                        c9592d = new C9592d(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16834f2, new C12908g(InterfaceC11575d.f44746V))), m16837b("AESKWP", bArrM16833e2).doFinal(c9601m.getEncoded()));
                    }
                    map.put(str, new C9594f(f33477Y, str, date2, date, c9592d.getEncoded()));
                } catch (Exception e11) {
                    throw new ExtKeyStoreException(e11, AbstractC8471a.m17548i(e11, new StringBuilder("BCFKS KeyStore exception storing private key: ")));
                }
            }
        } else {
            if (certificateArr == null) {
                throw new KeyStoreException("BCFKS KeyStore requires a certificate chain for private key storage.");
            }
            try {
                byte[] encoded2 = key.getEncoded();
                C12909h c12909hM16834f3 = m16834f(32, InterfaceC12916o.f47770j1);
                byte[] bArrM16833e3 = m16833e(c12909hM16834f3, "PRIVATE_KEY_ENCRYPTION", cArr != null ? cArr : new char[0], 32);
                C8783q c8783q7 = this.f33480H;
                C8783q c8783q8 = InterfaceC11575d.f44745U;
                if (c8783q7.m18033x(c8783q8)) {
                    Cipher cipherM16837b3 = m16837b("AES/CCM/NoPadding", bArrM16833e3);
                    c12907f = new C12907f(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16834f3, new C12908g(c8783q8, C6522a.m14542q(cipherM16837b3.getParameters().getEncoded())))), cipherM16837b3.doFinal(encoded2));
                } else {
                    c12907f = new C12907f(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16834f3, new C12908g(InterfaceC11575d.f44746V))), m16837b("AESKWP", bArrM16833e3).doFinal(encoded2));
                }
                C4483i[] c4483iArr = new C4483i[certificateArr.length];
                for (int i13 = 0; i13 != certificateArr.length; i13++) {
                    c4483iArr[i13] = C4483i.m11900q(certificateArr[i13].getEncoded());
                }
                C4483i[] c4483iArr2 = new C4483i[c4483iArr.length];
                System.arraycopy(c4483iArr, 0, c4483iArr2, 0, c4483iArr.length);
                BigInteger bigInteger = f33476X;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C8737a1 c8737a1 = new C8737a1(c12907f, new C8737a1(c4483iArr2));
                c8737a1.f36616c = -1;
                c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
                map.put(str, new C9594f(bigInteger, str, dateM17981E, date, byteArrayOutputStream.toByteArray()));
            } catch (Exception e12) {
                throw new ExtKeyStoreException(e12, AbstractC8471a.m17548i(e12, new StringBuilder("BCFKS KeyStore exception storing private key: ")));
            }
        }
        this.f33487s = date;
    }

    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        return this.f33482b.size();
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException {
        C9590b c9590b;
        C12909h c12909h;
        BigInteger bigIntegerM22403r;
        if (this.f33486f == null) {
            throw new IOException("KeyStore not initialized");
        }
        C4469b c4469b = this.f33484d;
        HashMap map = this.f33482b;
        C9594f[] c9594fArr = (C9594f[]) map.values().toArray(new C9594f[map.size()]);
        C12909h c12909hM16835g = m16835g(this.f33485e, 32);
        byte[] bArrM16833e = m16833e(c12909hM16835g, "STORE_ENCRYPTION", cArr != null ? cArr : new char[0], 32);
        C9597i c9597i = new C9597i(c4469b, this.f33486f, this.f33487s, new C9595g(c9594fArr));
        try {
            C8783q c8783q = this.f33480H;
            C8783q c8783q2 = InterfaceC11575d.f44745U;
            if (c8783q.m18033x(c8783q2)) {
                Cipher cipherM16837b = m16837b("AES/CCM/NoPadding", bArrM16833e);
                c9590b = new C9590b(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16835g, new C12908g(c8783q2, C6522a.m14542q(cipherM16837b.getParameters().getEncoded())))), cipherM16837b.doFinal(c9597i.getEncoded()));
            } else {
                c9590b = new C9590b(new C4469b(InterfaceC12916o.f47771k1, new C12912k(c12909hM16835g, new C12908g(InterfaceC11575d.f44746V))), m16837b("AESKWP", bArrM16833e).doFinal(c9597i.getEncoded()));
            }
            if (InterfaceC9705c.f40063t.m18033x(this.f33485e.f47698a.f21996a)) {
                C9707e c9707eM18991q = C9707e.m18991q(this.f33485e.f47698a.f21997b);
                c12909h = this.f33485e;
                bigIntegerM22403r = c9707eM18991q.f40075e;
            } else {
                C12913l c12913lM22402q = C12913l.m22402q(this.f33485e.f47698a.f21997b);
                c12909h = this.f33485e;
                bigIntegerM22403r = c12913lM22402q.m22403r();
            }
            this.f33485e = m16835g(c12909h, bigIntegerM22403r.intValue());
            try {
                C9598j c9598j = new C9598j(new C9600l(this.f33484d, this.f33485e, m16836a(c9590b.getEncoded(), this.f33484d, this.f33485e, cArr)));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C8737a1 c8737a1 = new C8737a1(c9590b, c9598j);
                c8737a1.f36616c = -1;
                c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
                outputStream.write(byteArrayOutputStream.toByteArray());
                outputStream.flush();
            } catch (NoSuchProviderException e2) {
                throw AbstractC1064d.m2620H(e2, "cannot calculate mac: " + e2.getMessage());
            }
        } catch (InvalidKeyException e11) {
            throw AbstractC1064d.m2620H(e11, e11.toString());
        } catch (NoSuchProviderException e12) {
            throw AbstractC1064d.m2620H(e12, e12.toString());
        } catch (BadPaddingException e13) {
            throw AbstractC1064d.m2620H(e13, e13.toString());
        } catch (IllegalBlockSizeException e14) {
            throw AbstractC1064d.m2620H(e14, e14.toString());
        } catch (NoSuchPaddingException e15) {
            throw new NoSuchAlgorithmException(e15.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m16840h(InterfaceC8753g interfaceC8753g, C9602n c9602n) throws SignatureException, InvalidKeyException, IOException {
        Signature signatureMo11171a = this.f33481a.mo11171a(c9602n.f39669a.f21996a.m18019E());
        signatureMo11171a.initVerify((PublicKey) null);
        signatureMo11171a.update(interfaceC8753g.mo2505f().m18007m("DER"));
        AbstractC8741c abstractC8741c = c9602n.f39671c;
        if (!signatureMo11171a.verify(new C8778o0(abstractC8741c.m17954C(), abstractC8741c.mo17958k()).m17955E())) {
            throw new IOException("BCFKS KeyStore corrupted: signature calculation failed");
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) {
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'parameter' arg cannot be null");
        }
        throw new IllegalArgumentException("no support for 'parameter' of type ".concat(loadStoreParameter.getClass().getName()));
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws ExtKeyStoreException {
        Date dateM17981E;
        Date date;
        Date date2 = new Date();
        HashMap map = this.f33482b;
        C9594f c9594f = (C9594f) map.get(str);
        if (c9594f != null) {
            try {
                dateM17981E = c9594f.f39644c.m17981E();
            } catch (ParseException unused) {
                dateM17981E = date2;
            }
            date = dateM17981E;
        } else {
            date = date2;
        }
        if (certificateArr != null) {
            try {
                C12907f c12907fM22400q = C12907f.m22400q(bArr);
                try {
                    this.f33483c.remove(str);
                    BigInteger bigInteger = f33478Z;
                    C4483i[] c4483iArr = new C4483i[certificateArr.length];
                    for (int i11 = 0; i11 != certificateArr.length; i11++) {
                        c4483iArr[i11] = C4483i.m11900q(certificateArr[i11].getEncoded());
                    }
                    C4483i[] c4483iArr2 = new C4483i[c4483iArr.length];
                    System.arraycopy(c4483iArr, 0, c4483iArr2, 0, c4483iArr.length);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    C8737a1 c8737a1 = new C8737a1(c12907fM22400q, new C8737a1(c4483iArr2));
                    c8737a1.f36616c = -1;
                    c8737a1.mo17940r(new C7783n(byteArrayOutputStream), true);
                    map.put(str, new C9594f(bigInteger, str, date, date2, byteArrayOutputStream.toByteArray()));
                } catch (Exception e2) {
                    throw new ExtKeyStoreException(e2, AbstractC8471a.m17548i(e2, new StringBuilder("BCFKS KeyStore exception storing protected private key: ")));
                }
            } catch (Exception e11) {
                throw new ExtKeyStoreException(e11, "BCFKS KeyStore private key encoding must be an EncryptedPrivateKeyInfo.");
            }
        } else {
            try {
                map.put(str, new C9594f(f33475V1, str, date, date2, bArr));
            } catch (Exception e12) {
                throw new ExtKeyStoreException(e12, AbstractC8471a.m17548i(e12, new StringBuilder("BCFKS KeyStore exception storing protected private key: ")));
            }
        }
        this.f33487s = date2;
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException {
        if (loadStoreParameter != null) {
            throw new IllegalArgumentException("no support for 'parameter' of type ".concat(loadStoreParameter.getClass().getName()));
        }
        engineLoad(null, null);
    }
}
