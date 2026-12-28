package p192hc;

import java.util.HashMap;
import p004a3.AbstractC0073a;
import p342oc.C7873u;
import p373pc.C8218c;

/* JADX INFO: renamed from: hc.q */
/* JADX INFO: loaded from: classes.dex */
public final class C5410q {

    /* JADX INFO: renamed from: d */
    public static final C5410q f25061d;

    /* JADX INFO: renamed from: e */
    public static final C5410q f25062e;

    /* JADX INFO: renamed from: f */
    public static final C5410q f25063f;

    /* JADX INFO: renamed from: g */
    public static final C5410q f25064g;

    /* JADX INFO: renamed from: h */
    public static final C5410q f25065h;

    /* JADX INFO: renamed from: i */
    public static final C5410q f25066i;

    /* JADX INFO: renamed from: j */
    public static final C5410q f25067j;

    /* JADX INFO: renamed from: k */
    public static final C5410q f25068k;

    /* JADX INFO: renamed from: l */
    public static final C5410q f25069l;

    /* JADX INFO: renamed from: m */
    public static final C5410q f25070m;

    /* JADX INFO: renamed from: n */
    public static final HashMap f25071n;

    /* JADX INFO: renamed from: a */
    public final String f25072a;

    /* JADX INFO: renamed from: b */
    public final C8218c f25073b;

    /* JADX INFO: renamed from: c */
    public final C7873u f25074c;

    static {
        C5410q c5410q = new C5410q(C8218c.f34711s);
        f25061d = c5410q;
        C5410q c5410q2 = new C5410q(C8218c.f34691H);
        f25062e = c5410q2;
        C5410q c5410q3 = new C5410q(C8218c.f34692L);
        f25063f = c5410q3;
        C5410q c5410q4 = new C5410q(C8218c.f34693M);
        f25064g = c5410q4;
        C5410q c5410q5 = new C5410q(C8218c.f34694Q);
        f25065h = c5410q5;
        C5410q c5410q6 = new C5410q(C8218c.f34696X);
        f25066i = c5410q6;
        C5410q c5410q7 = new C5410q(C8218c.f34697Y);
        f25067j = c5410q7;
        C5410q c5410q8 = new C5410q(C8218c.f34698Z);
        f25068k = c5410q8;
        C5410q c5410q9 = new C5410q(C8218c.f34695V1);
        f25069l = c5410q9;
        f25070m = new C5410q(C8218c.f34703k2);
        new C5410q(C8218c.f34704l2);
        HashMap map = new HashMap();
        f25071n = map;
        map.put(Boolean.TYPE, c5410q);
        map.put(Byte.TYPE, c5410q2);
        map.put(Character.TYPE, c5410q3);
        map.put(Double.TYPE, c5410q4);
        map.put(Float.TYPE, c5410q5);
        map.put(Integer.TYPE, c5410q6);
        map.put(Long.TYPE, c5410q7);
        map.put(Short.TYPE, c5410q8);
        map.put(Void.TYPE, c5410q9);
    }

    public C5410q(String str, C8218c c8218c) {
        if (str == null || c8218c == null) {
            throw null;
        }
        this.f25072a = str;
        this.f25073b = c8218c;
        this.f25074c = C7873u.m16614f(c8218c);
    }

    /* JADX INFO: renamed from: a */
    public static C5410q m12931a(Class cls) {
        if (cls.isPrimitive()) {
            return (C5410q) f25071n.get(cls);
        }
        String strReplace = cls.getName().replace('.', '/');
        if (!cls.isArray()) {
            strReplace = AbstractC0073a.m155g(';', "L", strReplace);
        }
        try {
            return new C5410q(strReplace, strReplace.equals("V") ? C8218c.f34695V1 : C8218c.m17320g(strReplace));
        } catch (NullPointerException unused) {
            throw new NullPointerException("descriptor == null");
        }
    }

    /* JADX INFO: renamed from: b */
    public final C5409p m12932b(C5410q c5410q, String str, C5410q... c5410qArr) {
        return new C5409p(this, c5410q, str, new C5411r(c5410qArr));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5410q) && ((C5410q) obj).f25072a.equals(this.f25072a);
    }

    public final int hashCode() {
        return this.f25072a.hashCode();
    }

    public final String toString() {
        return this.f25072a;
    }

    public C5410q(C8218c c8218c) {
        this(c8218c.f34720a, c8218c);
    }
}
