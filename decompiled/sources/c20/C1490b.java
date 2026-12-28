package c20;

import b50.AbstractC1071k;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;

/* JADX INFO: renamed from: c20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1490b implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b */
    public static final C1490b f5985b;

    /* JADX INFO: renamed from: c */
    public static final C1490b f5986c;

    /* JADX INFO: renamed from: d */
    public static final C1490b f5987d;

    /* JADX INFO: renamed from: e */
    public static final C1490b f5988e;

    /* JADX INFO: renamed from: f */
    public static final C1490b f5989f;

    /* JADX INFO: renamed from: g */
    public static final C1490b f5990g;

    /* JADX INFO: renamed from: h */
    public static final C1490b f5991h;

    /* JADX INFO: renamed from: i */
    public static final C1490b f5992i;

    /* JADX INFO: renamed from: j */
    public static final C1490b f5993j;

    /* JADX INFO: renamed from: k */
    public static final C1490b f5994k;

    /* JADX INFO: renamed from: l */
    public static final C1490b f5995l;

    /* JADX INFO: renamed from: m */
    public static final C1490b f5996m;

    /* JADX INFO: renamed from: n */
    public static final C1490b f5997n;

    /* JADX INFO: renamed from: o */
    public static final C1490b f5998o;

    /* JADX INFO: renamed from: p */
    public static final C1490b f5999p;

    /* JADX INFO: renamed from: q */
    public static final C1490b f6000q;

    /* JADX INFO: renamed from: r */
    public static final HashMap f6001r;

    /* JADX INFO: renamed from: a */
    public final String f6002a;

    static {
        C1490b c1490b = new C1490b("mceliece460896");
        f5985b = c1490b;
        C1490b c1490b2 = new C1490b("mceliece460896f");
        f5986c = c1490b2;
        C1490b c1490b3 = new C1490b("mceliece460896pc");
        f5987d = c1490b3;
        C1490b c1490b4 = new C1490b("mceliece460896pcf");
        f5988e = c1490b4;
        C1490b c1490b5 = new C1490b("mceliece6688128");
        f5989f = c1490b5;
        C1490b c1490b6 = new C1490b("mceliece6688128f");
        f5990g = c1490b6;
        C1490b c1490b7 = new C1490b("mceliece6688128pc");
        f5991h = c1490b7;
        C1490b c1490b8 = new C1490b("mceliece6688128pcf");
        f5992i = c1490b8;
        C1490b c1490b9 = new C1490b("mceliece6960119");
        f5993j = c1490b9;
        C1490b c1490b10 = new C1490b("mceliece6960119f");
        f5994k = c1490b10;
        C1490b c1490b11 = new C1490b("mceliece6960119pc");
        f5995l = c1490b11;
        C1490b c1490b12 = new C1490b("mceliece6960119pcf");
        f5996m = c1490b12;
        C1490b c1490b13 = new C1490b("mceliece8192128");
        f5997n = c1490b13;
        C1490b c1490b14 = new C1490b("mceliece8192128f");
        f5998o = c1490b14;
        C1490b c1490b15 = new C1490b("mceliece8192128pc");
        f5999p = c1490b15;
        C1490b c1490b16 = new C1490b("mceliece8192128pcf");
        f6000q = c1490b16;
        HashMap map = new HashMap();
        f6001r = map;
        map.put("mceliece460896", c1490b);
        map.put("mceliece460896f", c1490b2);
        map.put("mceliece460896pc", c1490b3);
        map.put("mceliece460896pcf", c1490b4);
        map.put("mceliece6688128", c1490b5);
        map.put("mceliece6688128f", c1490b6);
        map.put("mceliece6688128pc", c1490b7);
        map.put("mceliece6688128pcf", c1490b8);
        map.put("mceliece6960119", c1490b9);
        map.put("mceliece6960119f", c1490b10);
        map.put("mceliece6960119pc", c1490b11);
        map.put("mceliece6960119pcf", c1490b12);
        map.put("mceliece8192128", c1490b13);
        map.put("mceliece8192128f", c1490b14);
        map.put("mceliece8192128pc", c1490b15);
        map.put("mceliece8192128pcf", c1490b16);
    }

    public C1490b(String str) {
        this.f6002a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C1490b m3338a(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        C1490b c1490b = (C1490b) f6001r.get(AbstractC1071k.m2677e(str));
        if (c1490b != null) {
            return c1490b;
        }
        throw new IllegalArgumentException("unknown parameter name: ".concat(str));
    }
}
