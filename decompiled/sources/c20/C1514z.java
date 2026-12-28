package c20;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;

/* JADX INFO: renamed from: c20.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C1514z implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b */
    public static final C1514z f6066b;

    /* JADX INFO: renamed from: c */
    public static final C1514z f6067c;

    /* JADX INFO: renamed from: d */
    public static final C1514z f6068d;

    /* JADX INFO: renamed from: e */
    public static final C1514z f6069e;

    /* JADX INFO: renamed from: f */
    public static final C1514z f6070f;

    /* JADX INFO: renamed from: g */
    public static final C1514z f6071g;

    /* JADX INFO: renamed from: h */
    public static final C1514z f6072h;

    /* JADX INFO: renamed from: i */
    public static final C1514z f6073i;

    /* JADX INFO: renamed from: j */
    public static final C1514z f6074j;

    /* JADX INFO: renamed from: k */
    public static final C1514z f6075k;

    /* JADX INFO: renamed from: l */
    public static final C1514z f6076l;

    /* JADX INFO: renamed from: m */
    public static final C1514z f6077m;

    /* JADX INFO: renamed from: n */
    public static final C1514z f6078n;

    /* JADX INFO: renamed from: o */
    public static final C1514z f6079o;

    /* JADX INFO: renamed from: p */
    public static final C1514z f6080p;

    /* JADX INFO: renamed from: q */
    public static final C1514z f6081q;

    /* JADX INFO: renamed from: r */
    public static final C1514z f6082r;

    /* JADX INFO: renamed from: s */
    public static final C1514z f6083s;

    /* JADX INFO: renamed from: t */
    public static final C1514z f6084t;

    /* JADX INFO: renamed from: u */
    public static final C1514z f6085u;

    /* JADX INFO: renamed from: v */
    public static final C1514z f6086v;

    /* JADX INFO: renamed from: w */
    public static final C1514z f6087w;

    /* JADX INFO: renamed from: x */
    public static final C1514z f6088x;

    /* JADX INFO: renamed from: y */
    public static final C1514z f6089y;

    /* JADX INFO: renamed from: a */
    public final String f6090a;

    static {
        C1514z c1514z = new C1514z("SLH-DSA-SHA2-128F");
        f6066b = c1514z;
        C1514z c1514z2 = new C1514z("SLH-DSA-SHA2-128S");
        f6067c = c1514z2;
        C1514z c1514z3 = new C1514z("SLH-DSA-SHA2-192F");
        f6068d = c1514z3;
        C1514z c1514z4 = new C1514z("SLH-DSA-SHA2-192S");
        f6069e = c1514z4;
        C1514z c1514z5 = new C1514z("SLH-DSA-SHA2-256F");
        f6070f = c1514z5;
        C1514z c1514z6 = new C1514z("SLH-DSA-SHA2-256S");
        f6071g = c1514z6;
        C1514z c1514z7 = new C1514z("SLH-DSA-SHAKE-128F");
        f6072h = c1514z7;
        C1514z c1514z8 = new C1514z("SLH-DSA-SHAKE-128S");
        f6073i = c1514z8;
        C1514z c1514z9 = new C1514z("SLH-DSA-SHAKE-192F");
        f6074j = c1514z9;
        C1514z c1514z10 = new C1514z("SLH-DSA-SHAKE-192S");
        f6075k = c1514z10;
        C1514z c1514z11 = new C1514z("SLH-DSA-SHAKE-256F");
        f6076l = c1514z11;
        C1514z c1514z12 = new C1514z("SLH-DSA-SHAKE-256S");
        f6077m = c1514z12;
        C1514z c1514z13 = new C1514z("SLH-DSA-SHA2-128F-WITH-SHA256");
        f6078n = c1514z13;
        C1514z c1514z14 = new C1514z("SLH-DSA-SHA2-128S-WITH-SHA256");
        f6079o = c1514z14;
        C1514z c1514z15 = new C1514z("SLH-DSA-SHA2-192F-WITH-SHA512");
        f6080p = c1514z15;
        C1514z c1514z16 = new C1514z("SLH-DSA-SHA2-192S-WITH-SHA512");
        f6081q = c1514z16;
        C1514z c1514z17 = new C1514z("SLH-DSA-SHA2-256F-WITH-SHA512");
        f6082r = c1514z17;
        C1514z c1514z18 = new C1514z("SLH-DSA-SHA2-256S-WITH-SHA512");
        f6083s = c1514z18;
        C1514z c1514z19 = new C1514z("SLH-DSA-SHAKE-128F-WITH-SHAKE128");
        f6084t = c1514z19;
        C1514z c1514z20 = new C1514z("SLH-DSA-SHAKE-128S-WITH-SHAKE128");
        f6085u = c1514z20;
        C1514z c1514z21 = new C1514z("SLH-DSA-SHAKE-192F-WITH-SHAKE256");
        f6086v = c1514z21;
        C1514z c1514z22 = new C1514z("SLH-DSA-SHAKE-192S-WITH-SHAKE256");
        f6087w = c1514z22;
        C1514z c1514z23 = new C1514z("SLH-DSA-SHAKE-256F-WITH-SHAKE256");
        f6088x = c1514z23;
        C1514z c1514z24 = new C1514z("SLH-DSA-SHAKE-256S-WITH-SHAKE256");
        f6089y = c1514z24;
        HashMap map = new HashMap();
        map.put("slh-dsa-sha2-128f", c1514z);
        map.put("slh-dsa-sha2-128s", c1514z2);
        map.put("slh-dsa-sha2-192f", c1514z3);
        map.put("slh-dsa-sha2-192s", c1514z4);
        map.put("slh-dsa-sha2-256f", c1514z5);
        map.put("slh-dsa-sha2-256s", c1514z6);
        map.put("sha2-128f", c1514z);
        map.put("sha2-128s", c1514z2);
        map.put("sha2-192f", c1514z3);
        map.put("sha2-192s", c1514z4);
        map.put("sha2-256f", c1514z5);
        map.put("sha2-256s", c1514z6);
        map.put("slh-dsa-shake-128f", c1514z7);
        map.put("slh-dsa-shake-128s", c1514z8);
        map.put("slh-dsa-shake-192f", c1514z9);
        map.put("slh-dsa-shake-192s", c1514z10);
        map.put("slh-dsa-shake-256f", c1514z11);
        map.put("slh-dsa-shake-256s", c1514z12);
        map.put("shake-128f", c1514z7);
        map.put("shake-128s", c1514z8);
        map.put("shake-192f", c1514z9);
        map.put("shake-192s", c1514z10);
        map.put("shake-256f", c1514z11);
        map.put("shake-256s", c1514z12);
        map.put("slh-dsa-sha2-128f-with-sha256", c1514z13);
        map.put("slh-dsa-sha2-128s-with-sha256", c1514z14);
        map.put("slh-dsa-sha2-192f-with-sha512", c1514z15);
        map.put("slh-dsa-sha2-192s-with-sha512", c1514z16);
        map.put("slh-dsa-sha2-256f-with-sha512", c1514z17);
        map.put("slh-dsa-sha2-256s-with-sha512", c1514z18);
        map.put("sha2-128f-with-sha256", c1514z13);
        map.put("sha2-128s-with-sha256", c1514z14);
        map.put("sha2-192f-with-sha512", c1514z15);
        map.put("sha2-192s-with-sha512", c1514z16);
        map.put("sha2-256f-with-sha512", c1514z17);
        map.put("sha2-256s-with-sha512", c1514z18);
        map.put("slh-dsa-shake-128f-with-shake128", c1514z19);
        map.put("slh-dsa-shake-128s-with-shake128", c1514z20);
        map.put("slh-dsa-shake-192f-with-shake256", c1514z21);
        map.put("slh-dsa-shake-192s-with-shake256", c1514z22);
        map.put("slh-dsa-shake-256f-with-shake256", c1514z23);
        map.put("slh-dsa-shake-256s-with-shake256", c1514z24);
        map.put("shake-128f-with-shake128", c1514z19);
        map.put("shake-128s-with-shake128", c1514z20);
        map.put("shake-192f-with-shake256", c1514z21);
        map.put("shake-192s-with-shake256", c1514z22);
        map.put("shake-256f-with-shake256", c1514z23);
        map.put("shake-256s-with-shake256", c1514z24);
    }

    public C1514z(String str) {
        this.f6090a = str;
    }
}
