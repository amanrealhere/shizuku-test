package p489uw;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p578y9.AbstractC12674v1;
import p578y9.AbstractC12710x1;

/* JADX INFO: renamed from: uw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C10476i {

    /* JADX INFO: renamed from: A */
    public static final C10469b f41903A;

    /* JADX INFO: renamed from: a */
    public static final C10470c f41904a;

    /* JADX INFO: renamed from: b */
    public static final C10470c f41905b;

    /* JADX INFO: renamed from: c */
    public static final C10470c f41906c;

    /* JADX INFO: renamed from: d */
    public static final C10470c f41907d;

    /* JADX INFO: renamed from: e */
    public static final C10470c f41908e;

    /* JADX INFO: renamed from: f */
    public static final C10470c f41909f;

    /* JADX INFO: renamed from: g */
    public static final C10470c f41910g;

    /* JADX INFO: renamed from: h */
    public static final C10470c f41911h;

    /* JADX INFO: renamed from: i */
    public static final C10469b f41912i;

    /* JADX INFO: renamed from: j */
    public static final C10469b f41913j;

    /* JADX INFO: renamed from: k */
    public static final C10469b f41914k;

    /* JADX INFO: renamed from: l */
    public static final C10469b f41915l;

    /* JADX INFO: renamed from: m */
    public static final C10469b f41916m;

    /* JADX INFO: renamed from: n */
    public static final C10469b f41917n;

    /* JADX INFO: renamed from: o */
    public static final C10469b f41918o;

    /* JADX INFO: renamed from: p */
    public static final C10469b f41919p;

    /* JADX INFO: renamed from: q */
    public static final C10469b f41920q;

    /* JADX INFO: renamed from: r */
    public static final C10469b f41921r;

    /* JADX INFO: renamed from: s */
    public static final C10469b f41922s;

    /* JADX INFO: renamed from: t */
    public static final C10469b f41923t;

    /* JADX INFO: renamed from: u */
    public static final C10469b f41924u;

    /* JADX INFO: renamed from: v */
    public static final Set f41925v;

    /* JADX INFO: renamed from: w */
    public static final Set f41926w;

    /* JADX INFO: renamed from: x */
    public static final C10469b f41927x;

    /* JADX INFO: renamed from: y */
    public static final C10469b f41928y;

    /* JADX INFO: renamed from: z */
    public static final C10469b f41929z;

    static {
        C10470c c10470c = new C10470c("kotlin");
        f41904a = c10470c;
        C10470c c10470cM19760a = c10470c.m19760a(C10473f.m19773e("reflect"));
        f41905b = c10470cM19760a;
        c10470c.m19760a(C10473f.m19773e("experimental"));
        C10470c c10470cM19760a2 = c10470c.m19760a(C10473f.m19773e("collections"));
        f41906c = c10470cM19760a2;
        c10470c.m19760a(C10473f.m19773e("sequences"));
        C10470c c10470cM19760a3 = c10470c.m19760a(C10473f.m19773e("ranges"));
        f41907d = c10470cM19760a3;
        C10470c c10470cM19760a4 = c10470c.m19760a(C10473f.m19773e("jvm"));
        c10470c.m19760a(C10473f.m19773e("js"));
        c10470c.m19760a(C10473f.m19773e("annotations")).m19760a(C10473f.m19773e("jvm"));
        c10470cM19760a4.m19760a(C10473f.m19773e("internal"));
        c10470cM19760a4.m19760a(C10473f.m19773e("functions"));
        C10470c c10470cM19760a5 = c10470c.m19760a(C10473f.m19773e("annotation"));
        f41908e = c10470cM19760a5;
        C10470c c10470cM19760a6 = c10470c.m19760a(C10473f.m19773e("internal"));
        c10470cM19760a6.m19760a(C10473f.m19773e("ir"));
        C10470c c10470cM19760a7 = c10470c.m19760a(C10473f.m19773e("coroutines"));
        f41909f = c10470cM19760a7;
        c10470cM19760a7.m19760a(C10473f.m19773e("intrinsics"));
        f41910g = c10470c.m19760a(C10473f.m19773e("enums"));
        c10470c.m19760a(C10473f.m19773e("contracts"));
        C10470c c10470cM19760a8 = c10470c.m19760a(C10473f.m19773e("concurrent")).m19760a(C10473f.m19773e("atomics"));
        f41911h = c10470cM19760a8;
        c10470c.m19760a(C10473f.m19773e("test"));
        c10470c.m19760a(C10473f.m19773e("text"));
        AbstractC7329l.m15683Q(new C10470c[]{c10470c, c10470cM19760a2, c10470cM19760a3, c10470cM19760a5});
        AbstractC7329l.m15683Q(new C10470c[]{c10470c, c10470cM19760a2, c10470cM19760a3, c10470cM19760a5, c10470cM19760a, c10470cM19760a6, c10470cM19760a7, c10470cM19760a8});
        AbstractC12710x1.m22224b("Nothing");
        f41912i = AbstractC12710x1.m22224b("Unit");
        f41913j = AbstractC12710x1.m22224b("Any");
        f41914k = AbstractC12710x1.m22224b("Enum");
        AbstractC12710x1.m22224b("Annotation");
        f41915l = AbstractC12710x1.m22224b("Array");
        C10469b c10469bM22224b = AbstractC12710x1.m22224b("Boolean");
        f41916m = c10469bM22224b;
        C10469b c10469bM22224b2 = AbstractC12710x1.m22224b("Char");
        C10469b c10469bM22224b3 = AbstractC12710x1.m22224b("Byte");
        C10469b c10469bM22224b4 = AbstractC12710x1.m22224b("Short");
        C10469b c10469bM22224b5 = AbstractC12710x1.m22224b("Int");
        f41917n = c10469bM22224b5;
        C10469b c10469bM22224b6 = AbstractC12710x1.m22224b("Long");
        f41918o = c10469bM22224b6;
        C10469b c10469bM22224b7 = AbstractC12710x1.m22224b("Float");
        C10469b c10469bM22224b8 = AbstractC12710x1.m22224b("Double");
        f41919p = AbstractC12710x1.m22229g(c10469bM22224b3);
        f41920q = AbstractC12710x1.m22229g(c10469bM22224b4);
        f41921r = AbstractC12710x1.m22229g(c10469bM22224b5);
        f41922s = AbstractC12710x1.m22229g(c10469bM22224b6);
        AbstractC12710x1.m22224b("CharSequence");
        f41923t = AbstractC12710x1.m22224b("String");
        AbstractC12710x1.m22224b("Throwable");
        AbstractC12710x1.m22224b("Cloneable");
        AbstractC12710x1.m22228f("KProperty");
        AbstractC12710x1.m22228f("KMutableProperty");
        AbstractC12710x1.m22228f("KProperty0");
        AbstractC12710x1.m22228f("KMutableProperty0");
        AbstractC12710x1.m22228f("KProperty1");
        AbstractC12710x1.m22228f("KMutableProperty1");
        AbstractC12710x1.m22228f("KProperty2");
        AbstractC12710x1.m22228f("KMutableProperty2");
        f41924u = AbstractC12710x1.m22228f("KFunction");
        AbstractC12710x1.m22228f("KClass");
        AbstractC12710x1.m22228f("KCallable");
        AbstractC12710x1.m22228f("KType");
        AbstractC12710x1.m22224b("Comparable");
        AbstractC12710x1.m22224b("Number");
        AbstractC12710x1.m22224b("Function");
        Set setM15683Q = AbstractC7329l.m15683Q(new C10469b[]{c10469bM22224b, c10469bM22224b2, c10469bM22224b3, c10469bM22224b4, c10469bM22224b5, c10469bM22224b6, c10469bM22224b7, c10469bM22224b8});
        f41925v = setM15683Q;
        AbstractC7329l.m15683Q(new C10469b[]{c10469bM22224b3, c10469bM22224b4, c10469bM22224b5, c10469bM22224b6});
        Set set = setM15683Q;
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(set, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : set) {
            linkedHashMap.put(obj, AbstractC12710x1.m22227e(((C10469b) obj).m19758f()));
        }
        AbstractC12710x1.m22226d(linkedHashMap);
        Set setM15683Q2 = AbstractC7329l.m15683Q(new C10469b[]{f41919p, f41920q, f41921r, f41922s});
        f41926w = setM15683Q2;
        Set set2 = setM15683Q2;
        int iM15647a2 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(set2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM15647a2 >= 16 ? iM15647a2 : 16);
        for (Object obj2 : set2) {
            linkedHashMap2.put(obj2, AbstractC12710x1.m22227e(((C10469b) obj2).m19758f()));
        }
        AbstractC12710x1.m22226d(linkedHashMap2);
        Set set3 = f41925v;
        Set set4 = f41926w;
        LinkedHashSet linkedHashSetM15657e = AbstractC7325h0.m15657e(set3, set4);
        C10469b c10469b = f41923t;
        AbstractC7325h0.m15658f(linkedHashSetM15657e, c10469b);
        C10470c packageFqName = f41909f;
        C10473f c10473fM19773e = C10473f.m19773e("Continuation");
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        C10470c c10470c2 = C10470c.f41883c;
        AbstractC12674v1.m22197a(c10473fM19773e).f41884a.m19765c();
        AbstractC12710x1.m22225c("Iterator");
        AbstractC12710x1.m22225c("Iterable");
        AbstractC12710x1.m22225c("Collection");
        AbstractC12710x1.m22225c("List");
        AbstractC12710x1.m22225c("ListIterator");
        AbstractC12710x1.m22225c("Set");
        C10469b c10469bM22225c = AbstractC12710x1.m22225c("Map");
        AbstractC12710x1.m22225c("AbstractMap");
        AbstractC12710x1.m22225c("MutableIterator");
        AbstractC12710x1.m22225c("CharIterator");
        AbstractC12710x1.m22225c("MutableIterable");
        AbstractC12710x1.m22225c("MutableCollection");
        f41927x = AbstractC12710x1.m22225c("MutableList");
        AbstractC12710x1.m22225c("MutableListIterator");
        f41928y = AbstractC12710x1.m22225c("MutableSet");
        C10469b c10469bM22225c2 = AbstractC12710x1.m22225c("MutableMap");
        f41929z = c10469bM22225c2;
        c10469bM22225c.m19756d(C10473f.m19773e("Entry"));
        c10469bM22225c2.m19756d(C10473f.m19773e("MutableEntry"));
        AbstractC12710x1.m22224b("Result");
        C10470c packageFqName2 = f41907d;
        C10473f c10473fM19773e2 = C10473f.m19773e("IntRange");
        AbstractC6405j.m14278f(packageFqName2, "packageFqName");
        AbstractC12674v1.m22197a(c10473fM19773e2).f41884a.m19765c();
        C10473f c10473fM19773e3 = C10473f.m19773e("LongRange");
        AbstractC6405j.m14278f(packageFqName2, "packageFqName");
        AbstractC12674v1.m22197a(c10473fM19773e3).f41884a.m19765c();
        C10473f c10473fM19773e4 = C10473f.m19773e("CharRange");
        AbstractC6405j.m14278f(packageFqName2, "packageFqName");
        AbstractC12674v1.m22197a(c10473fM19773e4).f41884a.m19765c();
        C10470c packageFqName3 = f41908e;
        C10473f c10473fM19773e5 = C10473f.m19773e("AnnotationRetention");
        AbstractC6405j.m14278f(packageFqName3, "packageFqName");
        AbstractC12674v1.m22197a(c10473fM19773e5).f41884a.m19765c();
        C10473f c10473fM19773e6 = C10473f.m19773e("AnnotationTarget");
        AbstractC6405j.m14278f(packageFqName3, "packageFqName");
        AbstractC12674v1.m22197a(c10473fM19773e6).f41884a.m19765c();
        AbstractC12710x1.m22224b("DeprecationLevel");
        f41903A = new C10469b(f41910g, C10473f.m19773e("EnumEntries"));
        C10469b c10469bM22223a = AbstractC12710x1.m22223a("AtomicBoolean");
        C10469b c10469bM22223a2 = AbstractC12710x1.m22223a("AtomicInt");
        C10469b c10469bM22223a3 = AbstractC12710x1.m22223a("AtomicLong");
        AbstractC12710x1.m22223a("AtomicReference");
        Pair pair = new Pair(f41916m, c10469bM22223a);
        C10469b c10469b2 = f41917n;
        Pair pair2 = new Pair(c10469b2, c10469bM22223a2);
        C10469b c10469b3 = f41918o;
        AbstractC7313b0.m15640g(pair, pair2, new Pair(c10469b3, c10469bM22223a3));
        AbstractC12710x1.m22223a("AtomicArray");
        AbstractC7313b0.m15640g(new Pair(c10469b2, AbstractC12710x1.m22223a("AtomicIntArray")), new Pair(c10469b3, AbstractC12710x1.m22223a("AtomicLongArray")));
        AbstractC7325h0.m15658f(AbstractC7325h0.m15658f(AbstractC7325h0.m15658f(AbstractC7325h0.m15658f(AbstractC7325h0.m15657e(set3, set4), c10469b), f41912i), f41913j), f41914k);
    }
}
