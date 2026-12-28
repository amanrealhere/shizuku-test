package c20;

import b50.AbstractC1071k;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;

/* JADX INFO: renamed from: c20.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1494f implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b */
    public static final C1494f f6011b;

    /* JADX INFO: renamed from: c */
    public static final C1494f f6012c;

    /* JADX INFO: renamed from: d */
    public static final C1494f f6013d;

    /* JADX INFO: renamed from: e */
    public static final C1494f f6014e;

    /* JADX INFO: renamed from: f */
    public static final C1494f f6015f;

    /* JADX INFO: renamed from: g */
    public static final C1494f f6016g;

    /* JADX INFO: renamed from: h */
    public static final C1494f f6017h;

    /* JADX INFO: renamed from: i */
    public static final C1494f f6018i;

    /* JADX INFO: renamed from: j */
    public static final HashMap f6019j;

    /* JADX INFO: renamed from: a */
    public final String f6020a;

    static {
        C1494f c1494f = new C1494f("frodokem976shake");
        f6011b = c1494f;
        C1494f c1494f2 = new C1494f("frodokem1344shake");
        f6012c = c1494f2;
        C1494f c1494f3 = new C1494f("efrodokem976shake");
        f6013d = c1494f3;
        C1494f c1494f4 = new C1494f("efrodokem1344shake");
        f6014e = c1494f4;
        C1494f c1494f5 = new C1494f("frodokem976aes");
        f6015f = c1494f5;
        C1494f c1494f6 = new C1494f("frodokem1344aes");
        f6016g = c1494f6;
        C1494f c1494f7 = new C1494f("efrodokem976aes");
        f6017h = c1494f7;
        C1494f c1494f8 = new C1494f("efrodokem1344aes");
        f6018i = c1494f8;
        HashMap map = new HashMap();
        f6019j = map;
        map.put("frodokem976shake", c1494f);
        map.put("frodokem1344shake", c1494f2);
        map.put("efrodokem976shake", c1494f3);
        map.put("efrodokem1344shake", c1494f4);
        map.put("frodokem976aes", c1494f5);
        map.put("frodokem1344aes", c1494f6);
        map.put("efrodokem976aes", c1494f7);
        map.put("efrodokem1344aes", c1494f8);
    }

    public C1494f(String str) {
        this.f6020a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C1494f m3340a(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        C1494f c1494f = (C1494f) f6019j.get(AbstractC1071k.m2677e(str));
        if (c1494f != null) {
            return c1494f;
        }
        throw new IllegalArgumentException("unknown parameter name: ".concat(str));
    }
}
