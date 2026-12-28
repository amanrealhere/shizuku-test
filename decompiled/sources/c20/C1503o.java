package c20;

import b50.AbstractC1071k;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;

/* JADX INFO: renamed from: c20.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C1503o implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b */
    public static final C1503o f6037b;

    /* JADX INFO: renamed from: c */
    public static final C1503o f6038c;

    /* JADX INFO: renamed from: d */
    public static final C1503o f6039d;

    /* JADX INFO: renamed from: e */
    public static final C1503o f6040e;

    /* JADX INFO: renamed from: f */
    public static final C1503o f6041f;

    /* JADX INFO: renamed from: g */
    public static final C1503o f6042g;

    /* JADX INFO: renamed from: h */
    public static final HashMap f6043h;

    /* JADX INFO: renamed from: a */
    public final String f6044a;

    static {
        C1503o c1503o = new C1503o("ML-DSA-44");
        f6037b = c1503o;
        C1503o c1503o2 = new C1503o("ML-DSA-65");
        f6038c = c1503o2;
        C1503o c1503o3 = new C1503o("ML-DSA-87");
        f6039d = c1503o3;
        C1503o c1503o4 = new C1503o("ML-DSA-44-WITH-SHA512");
        f6040e = c1503o4;
        C1503o c1503o5 = new C1503o("ML-DSA-65-WITH-SHA512");
        f6041f = c1503o5;
        C1503o c1503o6 = new C1503o("ML-DSA-87-WITH-SHA512");
        f6042g = c1503o6;
        HashMap map = new HashMap();
        f6043h = map;
        map.put("ml-dsa-44", c1503o);
        map.put("ml-dsa-65", c1503o2);
        map.put("ml-dsa-87", c1503o3);
        map.put("ml-dsa-44-with-sha512", c1503o4);
        map.put("ml-dsa-65-with-sha512", c1503o5);
        map.put("ml-dsa-87-with-sha512", c1503o6);
    }

    public C1503o(String str) {
        this.f6044a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C1503o m3347a(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        C1503o c1503o = (C1503o) f6043h.get(AbstractC1071k.m2677e(str));
        if (c1503o != null) {
            return c1503o;
        }
        throw new IllegalArgumentException("unknown parameter name: ".concat(str));
    }
}
