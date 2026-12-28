package c20;

import b50.AbstractC1071k;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;

/* JADX INFO: renamed from: c20.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C1506r implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b */
    public static final C1506r f6051b;

    /* JADX INFO: renamed from: c */
    public static final C1506r f6052c;

    /* JADX INFO: renamed from: d */
    public static final C1506r f6053d;

    /* JADX INFO: renamed from: e */
    public static final HashMap f6054e;

    /* JADX INFO: renamed from: a */
    public final String f6055a;

    static {
        C1506r c1506r = new C1506r("ML-KEM-512");
        f6051b = c1506r;
        C1506r c1506r2 = new C1506r("ML-KEM-768");
        f6052c = c1506r2;
        C1506r c1506r3 = new C1506r("ML-KEM-1024");
        f6053d = c1506r3;
        HashMap map = new HashMap();
        f6054e = map;
        map.put("ml-kem-512", c1506r);
        map.put("ml-kem-768", c1506r2);
        map.put("ml-kem-1024", c1506r3);
        map.put("kyber512", c1506r);
        map.put("kyber768", c1506r2);
        map.put("kyber1024", c1506r3);
    }

    public C1506r(String str) {
        this.f6055a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C1506r m3348a(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        C1506r c1506r = (C1506r) f6054e.get(AbstractC1071k.m2677e(str));
        if (c1506r != null) {
            return c1506r;
        }
        throw new IllegalArgumentException("unknown parameter name: ".concat(str));
    }
}
