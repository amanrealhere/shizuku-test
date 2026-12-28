package p406qv;

import cx.EnumC3577c;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p358ov.AbstractC8034d;
import p358ov.AbstractC8046p;
import p358ov.AbstractC8047q;
import p358ov.EnumC8042l;
import p378pv.C8280h;
import p378pv.C8281i;
import p378pv.C8282j;
import p378pv.C8283k;
import p489uw.AbstractC10475h;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p489uw.C10476i;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12620s1;
import p578y9.AbstractC12692w1;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qv.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8708d {

    /* JADX INFO: renamed from: a */
    public static final String f36538a;

    /* JADX INFO: renamed from: b */
    public static final String f36539b;

    /* JADX INFO: renamed from: c */
    public static final String f36540c;

    /* JADX INFO: renamed from: d */
    public static final String f36541d;

    /* JADX INFO: renamed from: e */
    public static final C10469b f36542e;

    /* JADX INFO: renamed from: f */
    public static final C10470c f36543f;

    /* JADX INFO: renamed from: g */
    public static final C10469b f36544g;

    /* JADX INFO: renamed from: h */
    public static final HashMap f36545h;

    /* JADX INFO: renamed from: i */
    public static final HashMap f36546i;

    /* JADX INFO: renamed from: j */
    public static final HashMap f36547j;

    /* JADX INFO: renamed from: k */
    public static final HashMap f36548k;

    /* JADX INFO: renamed from: l */
    public static final HashMap f36549l;

    /* JADX INFO: renamed from: m */
    public static final HashMap f36550m;

    /* JADX INFO: renamed from: n */
    public static final List f36551n;

    static {
        StringBuilder sb2 = new StringBuilder();
        C8280h c8280h = C8280h.f34857c;
        sb2.append(c8280h.f34861a);
        sb2.append('.');
        sb2.append(c8280h.f34862b);
        f36538a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        C8281i c8281i = C8281i.f34858c;
        sb3.append(c8281i.f34861a);
        sb3.append('.');
        sb3.append(c8281i.f34862b);
        f36539b = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        C8283k c8283k = C8283k.f34860c;
        sb4.append(c8283k.f34861a);
        sb4.append('.');
        sb4.append(c8283k.f34862b);
        f36540c = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        C8282j c8282j = C8282j.f34859c;
        sb5.append(c8282j.f34861a);
        sb5.append('.');
        sb5.append(c8282j.f34862b);
        f36541d = sb5.toString();
        C10469b c10469bM22154b = AbstractC12620s1.m22154b(new C10470c("kotlin.jvm.functions.FunctionN"));
        f36542e = c10469bM22154b;
        f36543f = c10469bM22154b.m19754a();
        f36544g = C10476i.f41924u;
        m17863d(Class.class);
        f36545h = new HashMap();
        f36546i = new HashMap();
        f36547j = new HashMap();
        f36548k = new HashMap();
        f36549l = new HashMap();
        f36550m = new HashMap();
        C10469b c10469bM22154b2 = AbstractC12620s1.m22154b(AbstractC8046p.f34030B);
        C10470c c10470c = AbstractC8046p.f34038J;
        C10470c c10470c2 = c10469bM22154b2.f41880a;
        C8707c c8707c = new C8707c(m17863d(Iterable.class), c10469bM22154b2, new C10469b(c10470c2, AbstractC12692w1.m22208a(c10470c, c10470c2), false));
        C10469b c10469bM22154b3 = AbstractC12620s1.m22154b(AbstractC8046p.f34029A);
        C10470c c10470c3 = AbstractC8046p.f34037I;
        C10470c c10470c4 = c10469bM22154b3.f41880a;
        C8707c c8707c2 = new C8707c(m17863d(Iterator.class), c10469bM22154b3, new C10469b(c10470c4, AbstractC12692w1.m22208a(c10470c3, c10470c4), false));
        C10469b c10469bM22154b4 = AbstractC12620s1.m22154b(AbstractC8046p.f34031C);
        C10470c c10470c5 = AbstractC8046p.f34039K;
        C10470c c10470c6 = c10469bM22154b4.f41880a;
        C8707c c8707c3 = new C8707c(m17863d(Collection.class), c10469bM22154b4, new C10469b(c10470c6, AbstractC12692w1.m22208a(c10470c5, c10470c6), false));
        C10469b c10469bM22154b5 = AbstractC12620s1.m22154b(AbstractC8046p.f34032D);
        C10470c c10470c7 = AbstractC8046p.f34040L;
        C10470c c10470c8 = c10469bM22154b5.f41880a;
        C8707c c8707c4 = new C8707c(m17863d(List.class), c10469bM22154b5, new C10469b(c10470c8, AbstractC12692w1.m22208a(c10470c7, c10470c8), false));
        C10469b c10469bM22154b6 = AbstractC12620s1.m22154b(AbstractC8046p.f34034F);
        C10470c c10470c9 = AbstractC8046p.f34042N;
        C10470c c10470c10 = c10469bM22154b6.f41880a;
        C8707c c8707c5 = new C8707c(m17863d(Set.class), c10469bM22154b6, new C10469b(c10470c10, AbstractC12692w1.m22208a(c10470c9, c10470c10), false));
        C10469b c10469bM22154b7 = AbstractC12620s1.m22154b(AbstractC8046p.f34033E);
        C10470c c10470c11 = AbstractC8046p.f34041M;
        C10470c c10470c12 = c10469bM22154b7.f41880a;
        C8707c c8707c6 = new C8707c(m17863d(ListIterator.class), c10469bM22154b7, new C10469b(c10470c12, AbstractC12692w1.m22208a(c10470c11, c10470c12), false));
        C10470c c10470c13 = AbstractC8046p.f34035G;
        C10469b c10469bM22154b8 = AbstractC12620s1.m22154b(c10470c13);
        C10470c c10470c14 = AbstractC8046p.f34043O;
        C10470c c10470c15 = c10469bM22154b8.f41880a;
        C8707c c8707c7 = new C8707c(m17863d(Map.class), c10469bM22154b8, new C10469b(c10470c15, AbstractC12692w1.m22208a(c10470c14, c10470c15), false));
        C10469b c10469bM19756d = AbstractC12620s1.m22154b(c10470c13).m19756d(AbstractC8046p.f34036H.f41884a.m19768g());
        C10470c c10470c16 = AbstractC8046p.f34044P;
        C10470c c10470c17 = c10469bM19756d.f41880a;
        List<C8707c> listM15780j = AbstractC7333p.m15780j(c8707c, c8707c2, c8707c3, c8707c4, c8707c5, c8707c6, c8707c7, new C8707c(m17863d(Map.Entry.class), c10469bM19756d, new C10469b(c10470c17, AbstractC12692w1.m22208a(c10470c16, c10470c17), false)));
        f36551n = listM15780j;
        m17862c(Object.class, AbstractC8046p.f34055a);
        m17862c(String.class, AbstractC8046p.f34065f);
        m17862c(CharSequence.class, AbstractC8046p.f34063e);
        m17861b(Throwable.class, AbstractC8046p.f34072k);
        m17862c(Cloneable.class, AbstractC8046p.f34059c);
        m17862c(Number.class, AbstractC8046p.f34070i);
        m17861b(Comparable.class, AbstractC8046p.f34073l);
        m17862c(Enum.class, AbstractC8046p.f34071j);
        m17861b(Annotation.class, AbstractC8046p.f34080s);
        for (C8707c c8707c8 : listM15780j) {
            C10469b c10469b = c8707c8.f36535a;
            C10469b c10469b2 = c8707c8.f36536b;
            C10469b c10469b3 = c8707c8.f36537c;
            m17860a(c10469b, c10469b2);
            f36546i.put(c10469b3.m19754a().f41884a, c10469b);
            f36549l.put(c10469b3, c10469b2);
            f36550m.put(c10469b2, c10469b3);
            C10470c c10470cM19754a = c10469b2.m19754a();
            C10470c c10470cM19754a2 = c10469b3.m19754a();
            f36547j.put(c10469b3.m19754a().f41884a, c10470cM19754a);
            f36548k.put(c10470cM19754a.f41884a, c10470cM19754a2);
        }
        for (EnumC3577c enumC3577c : EnumC3577c.values()) {
            C10470c c10470cM10799g = enumC3577c.m10799g();
            AbstractC6405j.m14277e(c10470cM10799g, "getWrapperFqName(...)");
            C10469b c10469b4 = new C10469b(c10470cM10799g.m19761b(), c10470cM10799g.f41884a.m19768g());
            EnumC8042l enumC8042lM10798f = enumC3577c.m10798f();
            AbstractC6405j.m14277e(enumC8042lM10798f, "getPrimitiveType(...)");
            C10470c c10470cM19760a = AbstractC8047q.f34099l.m19760a(enumC8042lM10798f.m17106f());
            m17860a(c10469b4, new C10469b(c10470cM19760a.m19761b(), c10470cM19760a.f41884a.m19768g()));
        }
        for (C10469b c10469b5 : AbstractC8034d.f34007a) {
            C10470c c10470c18 = new C10470c("kotlin.jvm.internal." + c10469b5.m19758f().m19776b() + "CompanionObject");
            m17860a(new C10469b(c10470c18.m19761b(), c10470c18.f41884a.m19768g()), c10469b5.m19756d(AbstractC10475h.f41897b));
        }
        for (int i11 = 0; i11 < 23; i11++) {
            C10470c c10470c19 = new C10470c(AbstractC8471a.m17545f(i11, "kotlin.jvm.functions.Function"));
            m17860a(new C10469b(c10470c19.m19761b(), c10470c19.f41884a.m19768g()), new C10469b(AbstractC8047q.f34099l, C10473f.m19773e("Function" + i11)));
            f36546i.put(new C10470c(f36539b + i11).f41884a, f36544g);
        }
        for (int i12 = 0; i12 < 22; i12++) {
            C8282j c8282j2 = C8282j.f34859c;
            f36546i.put(new C10470c((c8282j2.f34861a + '.' + c8282j2.f34862b) + i12).f41884a, f36544g);
        }
        C10470c c10470c20 = new C10470c("kotlin.concurrent.atomics.AtomicInt");
        C10469b c10469bM17863d = m17863d(AtomicInteger.class);
        HashMap map = f36546i;
        map.put(c10470c20.f41884a, c10469bM17863d);
        map.put(new C10470c("kotlin.concurrent.atomics.AtomicLong").f41884a, m17863d(AtomicLong.class));
        map.put(new C10470c("kotlin.concurrent.atomics.AtomicBoolean").f41884a, m17863d(AtomicBoolean.class));
        map.put(new C10470c("kotlin.concurrent.atomics.AtomicReference").f41884a, m17863d(AtomicReference.class));
        map.put(new C10470c("kotlin.concurrent.atomics.AtomicIntArray").f41884a, m17863d(AtomicIntegerArray.class));
        map.put(new C10470c("kotlin.concurrent.atomics.AtomicLongArray").f41884a, m17863d(AtomicLongArray.class));
        map.put(new C10470c("kotlin.concurrent.atomics.AtomicArray").f41884a, m17863d(AtomicReferenceArray.class));
        map.put(AbstractC8046p.f34057b.m19770i().f41884a, m17863d(Void.class));
    }

    /* JADX INFO: renamed from: a */
    public static void m17860a(C10469b c10469b, C10469b c10469b2) {
        f36545h.put(c10469b.m19754a().f41884a, c10469b2);
        f36546i.put(c10469b2.m19754a().f41884a, c10469b);
    }

    /* JADX INFO: renamed from: b */
    public static void m17861b(Class cls, C10470c topLevelFqName) {
        C10469b c10469bM17863d = m17863d(cls);
        AbstractC6405j.m14278f(topLevelFqName, "topLevelFqName");
        m17860a(c10469bM17863d, new C10469b(topLevelFqName.m19761b(), topLevelFqName.f41884a.m19768g()));
    }

    /* JADX INFO: renamed from: c */
    public static void m17862c(Class cls, C10471d c10471d) {
        m17861b(cls, c10471d.m19770i());
    }

    /* JADX INFO: renamed from: d */
    public static C10469b m17863d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return m17863d(declaringClass).m19756d(C10473f.m19773e(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        AbstractC6405j.m14277e(canonicalName, "getCanonicalName(...)");
        C10470c c10470c = new C10470c(canonicalName);
        return new C10469b(c10470c.m19761b(), c10470c.f41884a.m19768g());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m17864e(C10471d c10471d, String str) {
        Integer numM21695p;
        String str2 = c10471d.f41887a;
        if (AbstractC12172v.m21694o(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            if (!AbstractC12165o.m21662Q(strSubstring, '0') && (numM21695p = AbstractC12172v.m21695p(strSubstring)) != null && numM21695p.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static C10469b m17865f(C10471d kotlinFqName) {
        AbstractC6405j.m14278f(kotlinFqName, "kotlinFqName");
        if (m17864e(kotlinFqName, f36538a) || m17864e(kotlinFqName, f36540c)) {
            return f36542e;
        }
        return (m17864e(kotlinFqName, f36539b) || m17864e(kotlinFqName, f36541d)) ? f36544g : (C10469b) f36546i.get(kotlinFqName);
    }
}
