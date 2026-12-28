package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import b50.AbstractC1062b;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import c50.C1558b;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p536wz.InterfaceC11575d;
import p599yz.C12904c;
import p599yz.C12906e;
import p599yz.InterfaceC12916o;
import s10.InterfaceC9389a;
import tz.InterfaceC9928a;
import u10.InterfaceC9999a;
import v10.InterfaceC10639a;

/* JADX INFO: loaded from: classes2.dex */
class PKCS12Util {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f33531a = BigInteger.valueOf(5000000);

    /* JADX INFO: renamed from: b */
    public static final Map f33532b;

    static {
        HashMap map = new HashMap();
        map.put(new C8783q("1.2.840.113533.7.66.10"), 128);
        map.put(InterfaceC12916o.f47773m1, 192);
        map.put(InterfaceC11575d.f44797x, 128);
        map.put(InterfaceC11575d.f44717G, 192);
        map.put(InterfaceC11575d.f44735P, 256);
        map.put(InterfaceC11575d.f44707B, 128);
        map.put(InterfaceC11575d.f44725K, 192);
        map.put(InterfaceC11575d.f44743T, 256);
        map.put(InterfaceC10639a.f42508a, 128);
        map.put(InterfaceC10639a.f42509b, 192);
        map.put(InterfaceC10639a.f42510c, 256);
        map.put(InterfaceC9928a.f40637e, 256);
        f33532b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8753g m16873a(C12904c c12904c) {
        InterfaceC8753g interfaceC8753g = c12904c.f47689b;
        if (interfaceC8753g != null) {
            return interfaceC8753g;
        }
        throw new C1558b("ContentInfo content missing");
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8786r m16874b(C12906e c12906e) {
        AbstractC8786r abstractC8786r;
        AbstractC8801w abstractC8801w = c12906e.f47694a;
        if (abstractC8801w.size() == 3) {
            abstractC8786r = (AbstractC8786r) AbstractC8786r.f36712b.m2707Q0(AbstractC8808z.m18056F(abstractC8801w.mo18042F(2)), false);
        } else {
            abstractC8786r = null;
        }
        if (abstractC8786r != null) {
            return abstractC8786r;
        }
        throw new C1558b("EncryptedContentInfo content missing");
    }

    /* JADX INFO: renamed from: c */
    public static String m16875c(C8783q c8783q) {
        if (InterfaceC11575d.f44797x.m18033x(c8783q) || InterfaceC11575d.f44717G.m18033x(c8783q) || InterfaceC11575d.f44735P.m18033x(c8783q)) {
            return "AES";
        }
        if (InterfaceC12916o.f47773m1.m18033x(c8783q)) {
            return "DESede";
        }
        if (InterfaceC9389a.f38695a.m18033x(c8783q)) {
            return "SEED";
        }
        if (InterfaceC9999a.f40908b.m18033x(c8783q) || InterfaceC9999a.f40912f.m18033x(c8783q) || InterfaceC9999a.f40916j.m18033x(c8783q)) {
            return "ARIA";
        }
        if (InterfaceC10639a.f42508a.m18033x(c8783q) || InterfaceC10639a.f42509b.m18033x(c8783q) || InterfaceC10639a.f42510c.m18033x(c8783q)) {
            return "Camellia";
        }
        if (InterfaceC12916o.f47779s1.m18033x(c8783q)) {
            return "HmacSHA1";
        }
        if (InterfaceC12916o.f47780t1.m18033x(c8783q)) {
            return "HmacSHA224";
        }
        if (InterfaceC12916o.f47781u1.m18033x(c8783q)) {
            return "HmacSHA256";
        }
        if (InterfaceC12916o.f47782v1.m18033x(c8783q)) {
            return "HmacSHA384";
        }
        if (InterfaceC12916o.f47783w1.m18033x(c8783q)) {
            return "HmacSHA512";
        }
        if (InterfaceC11575d.f44775m.m18033x(c8783q)) {
            return "HmacSHA3-224";
        }
        if (InterfaceC11575d.f44777n.m18033x(c8783q)) {
            return "HmacSHA3-256";
        }
        if (InterfaceC11575d.f44779o.m18033x(c8783q)) {
            return "HmacSHA3-384";
        }
        return InterfaceC11575d.f44781p.m18033x(c8783q) ? "HmacSHA3-512" : c8783q.m18019E();
    }

    /* JADX INFO: renamed from: d */
    public static C8783q m16876d(SecretKey secretKey) {
        String algorithm = secretKey.getAlgorithm();
        if (algorithm == null) {
            return null;
        }
        C8783q c8783qM18016L = C8783q.m18016L(algorithm);
        if (c8783qM18016L != null) {
            return c8783qM18016L;
        }
        String strM2680h = AbstractC1071k.m2680h(algorithm);
        if ("AES".equals(strM2680h)) {
            byte[] encoded = secretKey.getEncoded();
            if (encoded == null) {
                return null;
            }
            int length = encoded.length;
            if (length == 16) {
                return InterfaceC11575d.f44797x;
            }
            if (length == 24) {
                return InterfaceC11575d.f44717G;
            }
            if (length != 32) {
                return null;
            }
            return InterfaceC11575d.f44735P;
        }
        if ("DESEDE".equals(strM2680h) || "TRIPLEDES".equals(strM2680h) || "3DES".equals(strM2680h)) {
            return InterfaceC12916o.f47773m1;
        }
        if ("SEED".equals(strM2680h)) {
            return InterfaceC9389a.f38695a;
        }
        if ("ARIA".equals(strM2680h)) {
            byte[] encoded2 = secretKey.getEncoded();
            if (encoded2 == null) {
                return null;
            }
            int length2 = encoded2.length;
            if (length2 == 16) {
                return InterfaceC9999a.f40908b;
            }
            if (length2 == 24) {
                return InterfaceC9999a.f40912f;
            }
            if (length2 != 32) {
                return null;
            }
            return InterfaceC9999a.f40916j;
        }
        if ("CAMELLIA".equals(strM2680h)) {
            byte[] encoded3 = secretKey.getEncoded();
            if (encoded3 == null) {
                return null;
            }
            int length3 = encoded3.length;
            if (length3 == 16) {
                return InterfaceC10639a.f42508a;
            }
            if (length3 == 24) {
                return InterfaceC10639a.f42509b;
            }
            if (length3 != 32) {
                return null;
            }
            return InterfaceC10639a.f42510c;
        }
        if ("HMACSHA1".equals(strM2680h)) {
            return InterfaceC12916o.f47779s1;
        }
        if ("HMACSHA224".equals(strM2680h)) {
            return InterfaceC12916o.f47780t1;
        }
        if ("HMACSHA256".equals(strM2680h)) {
            return InterfaceC12916o.f47781u1;
        }
        if ("HMACSHA384".equals(strM2680h)) {
            return InterfaceC12916o.f47782v1;
        }
        if ("HMACSHA512".equals(strM2680h)) {
            return InterfaceC12916o.f47783w1;
        }
        if ("HMACSHA3-224".equals(strM2680h)) {
            return InterfaceC11575d.f44775m;
        }
        if ("HMACSHA3-256".equals(strM2680h)) {
            return InterfaceC11575d.f44777n;
        }
        if ("HMACSHA3-384".equals(strM2680h)) {
            return InterfaceC11575d.f44779o;
        }
        if ("HMACSHA3-512".equals(strM2680h)) {
            return InterfaceC11575d.f44781p;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static int m16877e(BigInteger bigInteger) {
        if (bigInteger.signum() < 0) {
            throw new IllegalStateException("negative iteration count found");
        }
        if (bigInteger.bitLength() > 31) {
            throw new IllegalStateException("iteration counts >= 2^31 are not suppported");
        }
        String strM2668b = AbstractC1068h.m2668b("org.bouncycastle.pkcs12.max_it_count");
        BigInteger bigInteger2 = strM2668b != null ? new BigInteger(strM2668b) : null;
        if (bigInteger2 == null) {
            bigInteger2 = f33531a;
        }
        if (bigInteger.compareTo(bigInteger2) <= 0) {
            BigInteger bigInteger3 = AbstractC1062b.f4799a;
            return bigInteger.intValueExact();
        }
        throw new IllegalStateException("iteration count " + bigInteger + " greater than " + bigInteger2);
    }
}
