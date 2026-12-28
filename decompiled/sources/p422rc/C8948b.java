package p422rc;

import a10.C0009b;
import aq.C0726b0;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import lc.C6695b;
import lc.C6697c;
import lc.C6699d;
import lc.C6703f;
import lc.C6707h;
import lc.C6711j;
import nc.AbstractC7524d;
import nc.AbstractC7526f;
import nc.AbstractC7535o;
import nc.C7521a;
import nc.C7522b;
import nc.C7527g;
import nc.C7529i;
import nc.C7531k;
import nc.C7532l;
import nc.C7534n;
import nc.C7536p;
import nc.C7537q;
import nc.C7538r;
import p004a3.C0076d;
import p088d9.C3977g;
import p137f3.C4544j;
import p143f9.C4679l;
import p192hc.AbstractC5394a;
import p192hc.C5395b;
import p192hc.C5403j;
import p192hc.C5404k;
import p192hc.C5405l;
import p192hc.C5406m;
import p192hc.C5407n;
import p192hc.C5408o;
import p192hc.C5409p;
import p192hc.C5410q;
import p192hc.C5411r;
import p192hc.EnumC5402i;
import p240jc.AbstractC6130g;
import p240jc.AbstractC6133j;
import p240jc.C6128e;
import p240jc.C6143t;
import p240jc.C6145v;
import p306m8.C7238b;
import p342oc.AbstractC7874v;
import p342oc.C7860h;
import p342oc.C7870r;
import p342oc.C7872t;
import p342oc.C7873u;
import p373pc.C8216a;
import p373pc.C8217b;
import p373pc.C8218c;
import p392qc.C8566g;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11235p1;
import p545x9.AbstractC11816n6;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: rc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8948b {

    /* JADX INFO: renamed from: g */
    public static final Map f37240g = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: h */
    public static final HashMap f37241h;

    /* JADX INFO: renamed from: i */
    public static final HashMap f37242i;

    /* JADX INFO: renamed from: j */
    public static final HashMap f37243j;

    /* JADX INFO: renamed from: a */
    public final Class f37244a;

    /* JADX INFO: renamed from: c */
    public InvocationHandler f37246c;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f37245b = C8948b.class.getClassLoader();

    /* JADX INFO: renamed from: d */
    public Class[] f37247d = new Class[0];

    /* JADX INFO: renamed from: e */
    public Object[] f37248e = new Object[0];

    /* JADX INFO: renamed from: f */
    public final HashSet f37249f = new HashSet();

    static {
        HashMap map = new HashMap();
        f37241h = map;
        Class cls = Boolean.TYPE;
        map.put(cls, Boolean.class);
        Class cls2 = Integer.TYPE;
        Class<Integer> cls3 = Integer.class;
        map.put(cls2, cls3);
        Class cls4 = Byte.TYPE;
        Class<Byte> cls5 = Byte.class;
        map.put(cls4, cls5);
        Class cls6 = Long.TYPE;
        map.put(cls6, Long.class);
        Class cls7 = Short.TYPE;
        map.put(cls7, Short.class);
        Class cls8 = Float.TYPE;
        map.put(cls8, Float.class);
        Class cls9 = Double.TYPE;
        map.put(cls9, Double.class);
        Class cls10 = Character.TYPE;
        Class<Character> cls11 = Character.class;
        map.put(cls10, cls11);
        f37242i = new HashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterator it2 = it;
            C5410q c5410qM12931a = C5410q.m12931a((Class) entry.getKey());
            Class<Character> cls12 = cls11;
            C5410q c5410qM12931a2 = C5410q.m12931a((Class) entry.getValue());
            f37242i.put(c5410qM12931a, c5410qM12931a2.m12932b(c5410qM12931a2, "valueOf", c5410qM12931a));
            cls3 = cls3;
            cls11 = cls12;
            it = it2;
            cls5 = cls5;
        }
        HashMap map2 = new HashMap();
        map2.put(cls, C5410q.m12931a(Boolean.class).m12932b(C5410q.f25061d, "booleanValue", new C5410q[0]));
        map2.put(cls2, C5410q.m12931a(cls3).m12932b(C5410q.f25066i, "intValue", new C5410q[0]));
        map2.put(cls4, C5410q.m12931a(cls5).m12932b(C5410q.f25062e, "byteValue", new C5410q[0]));
        map2.put(cls6, C5410q.m12931a(Long.class).m12932b(C5410q.f25067j, "longValue", new C5410q[0]));
        map2.put(cls7, C5410q.m12931a(Short.class).m12932b(C5410q.f25068k, "shortValue", new C5410q[0]));
        map2.put(cls8, C5410q.m12931a(Float.class).m12932b(C5410q.f25065h, "floatValue", new C5410q[0]));
        map2.put(cls9, C5410q.m12931a(Double.class).m12932b(C5410q.f25064g, "doubleValue", new C5410q[0]));
        map2.put(cls10, C5410q.m12931a(cls11).m12932b(C5410q.f25063f, "charValue", new C5410q[0]));
        f37243j = map2;
    }

    public C8948b(Class cls) {
        this.f37244a = cls;
    }

    /* JADX INFO: renamed from: b */
    public static void m18249b(HashSet hashSet, HashSet hashSet2, Class cls) {
        for (Method method : cls.getDeclaredMethods()) {
            if ((method.getModifiers() & 16) != 0) {
                C8947a c8947a = new C8947a(method);
                hashSet2.add(c8947a);
                hashSet.remove(c8947a);
            } else if ((method.getModifiers() & 8) == 0 && (!method.getName().equals("finalize") || method.getParameterTypes().length != 0)) {
                C8947a c8947a2 = new C8947a(method);
                if (!hashSet2.contains(c8947a2)) {
                    hashSet.add(c8947a2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m18250c(Method method) {
        return "super$" + method.getName() + "$" + method.getReturnType().getName().replace('.', '_').replace('[', '_').replace(';', '_');
    }

    /* JADX INFO: renamed from: a */
    public final Object m18251a() throws IOException {
        File file;
        File file2;
        Class cls;
        C6695b c6695b;
        C4679l c4679l;
        C0076d c0076d;
        C6143t c6143t;
        C5404k c5404k;
        C7521a c7521aM16050h;
        boolean z9;
        C8566g c8566g;
        int i11;
        String str;
        C7534n c7534n;
        C7534n c7534n2;
        C7534n c7534n3;
        C7534n c7534n4;
        C5409p c5409p;
        C5395b c5395b;
        C7534n c7534n5;
        C8948b c8948b = this;
        if (!(c8948b.f37246c != null)) {
            throw new IllegalArgumentException("handler == null");
        }
        if (!(c8948b.f37247d.length == c8948b.f37248e.length)) {
            throw new IllegalArgumentException("constructorArgValues.length != constructorArgTypes.length");
        }
        Map map = f37240g;
        Class cls2 = c8948b.f37244a;
        Class<?> clsLoadClass = (Class) map.get(cls2);
        ClassLoader classLoader = c8948b.f37245b;
        HashSet hashSet = c8948b.f37249f;
        if (clsLoadClass != null && clsLoadClass.getClassLoader().getParent() == classLoader && hashSet.equals(new CopyOnWriteArraySet(Arrays.asList(clsLoadClass.getInterfaces())))) {
            cls = cls2;
        } else {
            C0009b c0009b = new C0009b(16);
            String strConcat = cls2.getSimpleName().concat("_Proxy");
            String strM8493j = AbstractC2834b.m8493j("L", strConcat, ";");
            try {
                C5410q c5410q = new C5410q(strM8493j, strM8493j.equals("V") ? C8218c.f34695V1 : C8218c.m17320g(strM8493j));
                C5410q c5410qM12931a = C5410q.m12931a(cls2);
                Class<InvocationHandler> cls3 = InvocationHandler.class;
                C5410q c5410qM12931a2 = C5410q.m12931a(cls3);
                Class<Method[]> cls4 = Method[].class;
                C5410q c5410qM12931a3 = C5410q.m12931a(cls4);
                c0009b.m52w(new C5406m(c5410q, c5410qM12931a2, "$__handler"), 2);
                String str2 = "$__methodArray";
                c0009b.m52w(new C5406m(c5410q, c5410qM12931a3, "$__methodArray"), 10);
                Constructor<?>[] declaredConstructors = cls2.getDeclaredConstructors();
                int length = declaredConstructors.length;
                int i12 = 0;
                while (true) {
                    String str3 = "static methods cannot access 'this'";
                    if (i12 < length) {
                        Constructor<?> constructor = declaredConstructors[i12];
                        int i13 = length;
                        HashSet hashSet2 = hashSet;
                        if (constructor.getModifiers() != 16) {
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            int length2 = parameterTypes.length;
                            C5410q[] c5410qArr = new C5410q[length2];
                            for (int i14 = 0; i14 < parameterTypes.length; i14++) {
                                c5410qArr[i14] = C5410q.m12931a(parameterTypes[i14]);
                            }
                            C5395b c5395bM51v = c0009b.m51v(new C5409p(c5410q, C5410q.f25069l, "<init>", new C5411r(c5410qArr)));
                            C5408o c5408o = (C5408o) c5395bM51v.f25020h;
                            if (c5408o == null) {
                                throw new IllegalStateException("static methods cannot access 'this'");
                            }
                            C5395b.m12915d(c5408o, c5410q);
                            C5408o[] c5408oArr = new C5408o[length2];
                            int i15 = 0;
                            while (i15 < length2) {
                                C5408o[] c5408oArr2 = c5408oArr;
                                c5408oArr2[i15] = c5395bM51v.m12919e(i15, c5410qArr[i15]);
                                i15++;
                                c5408oArr = c5408oArr2;
                            }
                            C5408o[] c5408oArr3 = c5408oArr;
                            c5410qM12931a.getClass();
                            C5409p c5409p2 = new C5409p(c5410qM12931a, C5410q.f25069l, "<init>", new C5411r(c5410qArr));
                            C8216a c8216aM17313c = C8216a.m17313c(c5409p2.m12930a(true));
                            C7534n c7534n6 = AbstractC7535o.f31525a;
                            c5395bM51v.m12921g(new C7534n(52, c8216aM17313c.m17316b(), C8217b.f34656M), c5409p2, null, c5408o, c5408oArr3);
                            c5395bM51v.m12927m();
                        }
                        i12++;
                        length = i13;
                        hashSet = hashSet2;
                        cls3 = cls3;
                        cls4 = cls4;
                    } else {
                        HashSet hashSet3 = hashSet;
                        Class<InvocationHandler> cls5 = cls3;
                        Class<Method[]> cls6 = cls4;
                        HashSet hashSet4 = new HashSet();
                        HashSet hashSet5 = new HashSet();
                        for (Class superclass = cls2; superclass != null; superclass = superclass.getSuperclass()) {
                            m18249b(hashSet4, hashSet5, superclass);
                        }
                        Class superclass2 = cls2;
                        while (superclass2 != null) {
                            Class<?>[] interfaces = superclass2.getInterfaces();
                            int length3 = interfaces.length;
                            int i16 = 0;
                            while (i16 < length3) {
                                m18249b(hashSet4, hashSet5, interfaces[i16]);
                                i16++;
                                superclass2 = superclass2;
                            }
                            superclass2 = superclass2.getSuperclass();
                        }
                        Iterator it = hashSet3.iterator();
                        while (it.hasNext()) {
                            m18249b(hashSet4, hashSet5, (Class) it.next());
                        }
                        int size = hashSet4.size();
                        Method[] methodArr = new Method[size];
                        Iterator it2 = hashSet4.iterator();
                        int i17 = 0;
                        while (it2.hasNext()) {
                            methodArr[i17] = ((C8947a) it2.next()).f37239d;
                            i17++;
                        }
                        C5410q c5410qM12931a4 = C5410q.m12931a(cls5);
                        C5410q c5410qM12931a5 = C5410q.m12931a(cls6);
                        c5410qM12931a4.getClass();
                        C7870r c7870r = new C7870r(new C7872t("$__handler"), new C7872t(c5410qM12931a4.f25072a));
                        C7873u c7873u = c5410q.f25074c;
                        C7860h c7860h = new C7860h(c7873u, c7870r);
                        c5410qM12931a5.getClass();
                        C7860h c7860h2 = new C7860h(c7873u, new C7870r(new C7872t("$__methodArray"), new C7872t(c5410qM12931a5.f25072a)));
                        C5410q c5410qM12931a6 = C5410q.m12931a(Method.class);
                        C5410q c5410qM12931a7 = C5410q.m12931a(Object[].class);
                        C5410q c5410q2 = C5410q.f25070m;
                        C5409p c5409pM12932b = c5410qM12931a4.m12932b(c5410q2, "invoke", c5410q2, c5410qM12931a6, c5410qM12931a7);
                        int i18 = 0;
                        while (i18 < size) {
                            Method method = methodArr[i18];
                            String name = method.getName();
                            int i19 = size;
                            Class<?>[] parameterTypes2 = method.getParameterTypes();
                            int i21 = i18;
                            int length4 = parameterTypes2.length;
                            Method[] methodArr2 = methodArr;
                            C5410q[] c5410qArr2 = new C5410q[length4];
                            String str4 = str2;
                            for (int i22 = 0; i22 < length4; i22++) {
                                c5410qArr2[i22] = C5410q.m12931a(parameterTypes2[i22]);
                            }
                            Class<?> returnType = method.getReturnType();
                            ClassLoader classLoader2 = classLoader;
                            C5410q c5410qM12931a8 = C5410q.m12931a(returnType);
                            String str5 = strConcat;
                            C5409p c5409pM12932b2 = c5410qM12931a.m12932b(c5410qM12931a8, name, c5410qArr2);
                            C5395b c5395bM51v2 = c0009b.m51v(c5410q.m12932b(c5410qM12931a8, name, c5410qArr2));
                            C5410q c5410q3 = c5410qM12931a;
                            C5408o c5408o2 = (C5408o) c5395bM51v2.f25020h;
                            if (c5408o2 == null) {
                                throw new IllegalStateException(str3);
                            }
                            C5395b.m12915d(c5408o2, c5410q);
                            String str6 = str3;
                            C8217b c8217b = (C8217b) c5395bM51v2.f25022j;
                            C0009b c0009b2 = c0009b;
                            C7536p c7536p = (C7536p) c5395bM51v2.f25021i;
                            C5408o c5408oM12925k = c5395bM51v2.m12925k(c5410qM12931a4);
                            C5410q c5410q4 = c5410q;
                            C5410q c5410q5 = c5408oM12925k.f25053b;
                            C5410q c5410q6 = C5410q.f25070m;
                            C5408o c5408oM12925k2 = c5395bM51v2.m12925k(c5410q6);
                            C5409p c5409p3 = c5409pM12932b;
                            C5410q c5410q7 = C5410q.f25066i;
                            C5408o c5408oM12925k3 = c5395bM51v2.m12925k(c5410q7);
                            C5408o c5408oM12925k4 = c5395bM51v2.m12925k(c5410qM12931a7);
                            C5410q c5410q8 = c5410qM12931a7;
                            C5410q c5410q9 = c5408oM12925k4.f25053b;
                            int i23 = length4;
                            C5408o c5408oM12925k5 = c5395bM51v2.m12925k(c5410q7);
                            C5408o c5408oM12925k6 = c5395bM51v2.m12925k(c5410q6);
                            C5408o c5408oM12925k7 = c5395bM51v2.m12925k(c5410qM12931a8);
                            C5408o c5408oM12925k8 = c5395bM51v2.m12925k(c5410qM12931a5);
                            C5410q c5410q10 = c5410qM12931a5;
                            C5408o c5408oM12925k9 = c5395bM51v2.m12925k(c5410qM12931a6);
                            C5408o c5408oM12925k10 = c5395bM51v2.m12925k(c5410q7);
                            C5410q c5410q11 = c5410qM12931a6;
                            Class cls7 = (Class) f37241h.get(returnType);
                            C5408o c5408oM12925k11 = cls7 != null ? c5395bM51v2.m12925k(C5410q.m12931a(cls7)) : null;
                            int length5 = parameterTypes2.length;
                            C5408o[] c5408oArr4 = new C5408o[length5];
                            C5408o c5408oM12925k12 = c5395bM51v2.m12925k(c5410qM12931a8);
                            C5408o c5408oM12925k13 = c5395bM51v2.m12925k(c5410qM12931a4);
                            C5410q c5410q12 = c5410qM12931a4;
                            c5395bM51v2.m12923i(c5408oM12925k10, Integer.valueOf(i21));
                            C8218c c8218c = c5408oM12925k8.f25053b.f25073b;
                            C7534n c7534n7 = AbstractC7535o.f31525a;
                            switch (c8218c.f34721b) {
                                case 1:
                                    c7534n = AbstractC7535o.f31532b2;
                                    break;
                                case 2:
                                    c7534n = AbstractC7535o.f31536c2;
                                    break;
                                case 3:
                                    c7534n = AbstractC7535o.f31540d2;
                                    break;
                                case 4:
                                    c7534n = AbstractC7535o.f31524Z1;
                                    break;
                                case 5:
                                    c7534n = AbstractC7535o.f31521Y1;
                                    break;
                                case 6:
                                    c7534n = AbstractC7535o.f31515W1;
                                    break;
                                case 7:
                                    c7534n = AbstractC7535o.f31518X1;
                                    break;
                                case 8:
                                    c7534n = AbstractC7535o.f31544e2;
                                    break;
                                case 9:
                                    c7534n = AbstractC7535o.f31528a2;
                                    break;
                                default:
                                    AbstractC7535o.m16069b(c8218c);
                                    throw null;
                            }
                            c5395bM51v2.m12916a(new C7537q(c7534n, (C7536p) c5395bM51v2.f25021i, C7532l.f31437c, (C8217b) c5395bM51v2.f25022j, c7860h2), null);
                            c5395bM51v2.m12924j(c5408oM12925k8, true);
                            C8218c c8218c2 = c5408oM12925k9.f25053b.f25073b;
                            switch (c8218c2.f34721b) {
                                case 1:
                                    c7534n2 = AbstractC7535o.f31585p1;
                                    break;
                                case 2:
                                    c7534n2 = AbstractC7535o.f31588q1;
                                    break;
                                case 3:
                                    c7534n2 = AbstractC7535o.f31591r1;
                                    break;
                                case 4:
                                    c7534n2 = AbstractC7535o.f31579n1;
                                    break;
                                case 5:
                                    c7534n2 = AbstractC7535o.f31575m1;
                                    break;
                                case 6:
                                    c7534n2 = AbstractC7535o.f31567k1;
                                    break;
                                case 7:
                                    c7534n2 = AbstractC7535o.f31571l1;
                                    break;
                                case 8:
                                    c7534n2 = AbstractC7535o.f31594s1;
                                    break;
                                case 9:
                                    c7534n2 = AbstractC7535o.f31582o1;
                                    break;
                                default:
                                    AbstractC7535o.m16069b(c8218c2);
                                    throw null;
                            }
                            c5395bM51v2.m12916a(new C7538r(c7534n2, c7536p, C7532l.m16062i(c5408oM12925k8.m12929a(), c5408oM12925k10.m12929a()), c8217b), null);
                            c5395bM51v2.m12924j(c5408oM12925k9, true);
                            c5395bM51v2.m12923i(c5408oM12925k5, Integer.valueOf(i23));
                            C8218c c8218c3 = c5410q9.f25073b;
                            c8218c3.getClass();
                            switch (c8218c3.m17325f().f34721b) {
                                case 1:
                                    c7534n3 = AbstractC7535o.f31470H1;
                                    break;
                                case 2:
                                    c7534n3 = AbstractC7535o.f31473I1;
                                    break;
                                case 3:
                                    c7534n3 = AbstractC7535o.f31476J1;
                                    break;
                                case 4:
                                    c7534n3 = AbstractC7535o.f31467G1;
                                    break;
                                case 5:
                                    c7534n3 = AbstractC7535o.f31464F1;
                                    break;
                                case 6:
                                    c7534n3 = AbstractC7535o.f31458D1;
                                    break;
                                case 7:
                                    c7534n3 = AbstractC7535o.f31461E1;
                                    break;
                                case 8:
                                    c7534n3 = AbstractC7535o.f31479K1;
                                    break;
                                case 9:
                                    c7534n3 = new C7534n(41, c8218c3, C8217b.f34663d, AbstractC7524d.f31422d, 6, false, "new-array-object");
                                    break;
                                default:
                                    AbstractC7535o.m16069b(c8218c3);
                                    throw null;
                            }
                            c5395bM51v2.m12916a(new C7537q(c7534n3, (C7536p) c5395bM51v2.f25021i, C7532l.m16061h(c5408oM12925k5.m12929a()), (C8217b) c5395bM51v2.f25022j, c5410q9.f25074c), null);
                            c5395bM51v2.m12924j(c5408oM12925k4, true);
                            C8218c c8218c4 = c5410q5.f25073b;
                            switch (c8218c4.f34721b) {
                                case 1:
                                    c7534n4 = AbstractC7535o.f31503S1;
                                    break;
                                case 2:
                                    c7534n4 = AbstractC7535o.f31506T1;
                                    break;
                                case 3:
                                    c7534n4 = AbstractC7535o.f31509U1;
                                    break;
                                case 4:
                                    c7534n4 = AbstractC7535o.f31497Q1;
                                    break;
                                case 5:
                                    c7534n4 = AbstractC7535o.f31494P1;
                                    break;
                                case 6:
                                    c7534n4 = AbstractC7535o.f31488N1;
                                    break;
                                case 7:
                                    c7534n4 = AbstractC7535o.f31491O1;
                                    break;
                                case 8:
                                    c7534n4 = AbstractC7535o.f31512V1;
                                    break;
                                case 9:
                                    c7534n4 = AbstractC7535o.f31500R1;
                                    break;
                                default:
                                    AbstractC7535o.m16069b(c8218c4);
                                    throw null;
                            }
                            c5395bM51v2.m12916a(new C7537q(c7534n4, (C7536p) c5395bM51v2.f25021i, C7532l.m16061h(c5408o2.m12929a()), (C8217b) c5395bM51v2.f25022j, c7860h), null);
                            c5395bM51v2.m12924j(c5408oM12925k, true);
                            c5395bM51v2.m12923i(c5408oM12925k13, null);
                            C5407n c5407n = new C5407n();
                            EnumC5402i enumC5402i = EnumC5402i.f25023EQ;
                            c5395bM51v2.m12917b(c5407n);
                            c5395bM51v2.m12916a(new C7529i(enumC5402i.mo12928a(C8217b.m17318h(c5408oM12925k13.f25053b.f25073b, c5410q5.f25073b)), c7536p, null, C7532l.m16062i(c5408oM12925k13.m12929a(), c5408oM12925k.m12929a())), c5407n);
                            int i24 = 0;
                            while (true) {
                                int i25 = i23;
                                if (i24 < i25) {
                                    C5408o c5408o3 = c5408oM12925k3;
                                    c5395bM51v2.m12923i(c5408o3, Integer.valueOf(i24));
                                    C5408o c5408oM12919e = c5395bM51v2.m12919e(i24, c5410qArr2[i24]);
                                    C5409p c5409p4 = (C5409p) f37242i.get(c5408oM12919e.f25053b);
                                    if (c5409p4 == null) {
                                        c5395b = c5395bM51v2;
                                    } else {
                                        C5408o[] c5408oArr5 = {c5408oM12919e};
                                        C8216a c8216aM17313c2 = C8216a.m17313c(c5409p4.m12930a(true));
                                        C7534n c7534n8 = AbstractC7535o.f31525a;
                                        C5395b c5395b2 = c5395bM51v2;
                                        c5395b2.m12921g(new C7534n(49, c8216aM17313c2.m17316b(), C8217b.f34656M), c5409p4, c5408oM12925k6, null, c5408oArr5);
                                        c5395b = c5395b2;
                                        c5408oM12919e = c5408oM12925k6;
                                    }
                                    C8218c c8218c5 = c5408oM12919e.f25053b.f25073b;
                                    C7534n c7534n9 = AbstractC7535o.f31525a;
                                    switch (c8218c5.f34721b) {
                                        case 1:
                                            c7534n5 = AbstractC7535o.f31612y1;
                                            break;
                                        case 2:
                                            c7534n5 = AbstractC7535o.f31615z1;
                                            break;
                                        case 3:
                                            c7534n5 = AbstractC7535o.f31449A1;
                                            break;
                                        case 4:
                                            c7534n5 = AbstractC7535o.f31606w1;
                                            break;
                                        case 5:
                                            c7534n5 = AbstractC7535o.f31603v1;
                                            break;
                                        case 6:
                                            c7534n5 = AbstractC7535o.f31597t1;
                                            break;
                                        case 7:
                                            c7534n5 = AbstractC7535o.f31600u1;
                                            break;
                                        case 8:
                                            c7534n5 = AbstractC7535o.f31452B1;
                                            break;
                                        case 9:
                                            c7534n5 = AbstractC7535o.f31609x1;
                                            break;
                                        default:
                                            AbstractC7535o.m16069b(c8218c5);
                                            throw null;
                                    }
                                    C7531k c7531kM12929a = c5408oM12919e.m12929a();
                                    C7531k c7531kM12929a2 = c5408oM12925k4.m12929a();
                                    C7531k c7531kM12929a3 = c5408o3.m12929a();
                                    i23 = i25;
                                    c5408oM12925k3 = c5408o3;
                                    C7532l c7532l = new C7532l(3);
                                    c7532l.m17673e(0, c7531kM12929a);
                                    c7532l.m17673e(1, c7531kM12929a2);
                                    c7532l.m17673e(2, c7531kM12929a3);
                                    c5395b.m12916a(new C7538r(c7534n5, c7536p, c7532l, c8217b), null);
                                    c5395bM51v2 = c5395b;
                                    i24++;
                                }
                            }
                            C5395b c5395b3 = c5395bM51v2;
                            C5408o[] c5408oArr6 = {c5408o2, c5408oM12925k9, c5408oM12925k4};
                            C8216a c8216aM17313c3 = C8216a.m17313c(c5409p3.m12930a(true));
                            C7534n c7534n10 = AbstractC7535o.f31525a;
                            C8217b c8217bM17316b = c8216aM17313c3.m17316b();
                            C8217b c8217b2 = C8217b.f34656M;
                            c5395b3.m12921g(new C7534n(53, c8217bM17316b, c8217b2), c5409p3, c5408oM12925k2, c5408oM12925k, c5408oArr6);
                            HashMap map2 = f37243j;
                            boolean zContainsKey = map2.containsKey(returnType);
                            Class cls8 = Void.TYPE;
                            if (zContainsKey) {
                                C5408o c5408o4 = c5408oM12925k11;
                                c5395b3.m12918c(c5408o4, c5408oM12925k2);
                                C5409p c5409p5 = (C5409p) map2.get(returnType);
                                c5395b3.m12921g(new C7534n(50, C8216a.m17313c(c5409p5.m12930a(true)).m17316b(), c8217b2), c5409p5, c5408oM12925k7, c5408o4, new C5408o[0]);
                                c5395b3.m12926l(c5408oM12925k7);
                            } else if (cls8.equals(returnType)) {
                                c5395b3.m12927m();
                            } else {
                                c5395b3.m12918c(c5408oM12925k7, c5408oM12925k2);
                                c5395b3.m12926l(c5408oM12925k7);
                            }
                            c5395b3.m12917b(c5407n);
                            if (c5407n.f25047c) {
                                throw new IllegalStateException("already marked");
                            }
                            c5407n.f25047c = true;
                            if (((C5407n) c5395b3.f25019g) != null) {
                                c5395b3.m12917b(c5407n);
                                c5395b3.m12916a(new C7529i(AbstractC7535o.f31589r, c7536p, null, C7532l.f31437c), c5407n);
                            }
                            c5395b3.f25019g = c5407n;
                            for (int i26 = 0; i26 < length5; i26++) {
                                c5408oArr4[i26] = c5395b3.m12919e(i26, c5410qArr2[i26]);
                            }
                            if (cls8.equals(returnType)) {
                                c5409p = c5409pM12932b2;
                                c5395b3.m12922h(c5409p, null, c5408o2, c5408oArr4);
                                c5395b3.m12927m();
                            } else {
                                c5409p = c5409pM12932b2;
                                c5395b3.m12922h(c5409p, c5408oM12925k12, c5408o2, c5408oArr4);
                                c5395b3.m12926l(c5408oM12925k12);
                            }
                            C5395b c5395bM51v3 = c0009b2.m51v(c5410q4.m12932b(c5410qM12931a8, m18250c(method), c5410qArr2));
                            C5408o c5408o5 = (C5408o) c5395bM51v3.f25020h;
                            if (c5408o5 == null) {
                                throw new IllegalStateException(str6);
                            }
                            C5395b.m12915d(c5408o5, c5410q4);
                            int length6 = parameterTypes2.length;
                            C5408o[] c5408oArr7 = new C5408o[length6];
                            for (int i27 = 0; i27 < length6; i27++) {
                                c5408oArr7[i27] = c5395bM51v3.m12919e(i27, c5410qArr2[i27]);
                            }
                            if (cls8.equals(returnType)) {
                                c5395bM51v3.m12922h(c5409p, null, c5408o5, c5408oArr7);
                                c5395bM51v3.m12927m();
                            } else {
                                C5408o c5408oM12925k14 = c5395bM51v3.m12925k(c5410qM12931a8);
                                c5395bM51v3.m12922h(c5409p, c5408oM12925k14, c5408o5, c5408oArr7);
                                c5395bM51v3.m12926l(c5408oM12925k14);
                            }
                            i18 = i21 + 1;
                            c5410q = c5410q4;
                            c5409pM12932b = c5409p3;
                            c0009b = c0009b2;
                            size = i19;
                            methodArr = methodArr2;
                            str2 = str4;
                            classLoader = classLoader2;
                            strConcat = str5;
                            c5410qM12931a = c5410q3;
                            str3 = str6;
                            c5410qM12931a7 = c5410q8;
                            c5410qM12931a5 = c5410q10;
                            c5410qM12931a6 = c5410q11;
                            c5410qM12931a4 = c5410q12;
                        }
                        C0009b c0009b3 = c0009b;
                        ClassLoader classLoader3 = classLoader;
                        Method[] methodArr3 = methodArr;
                        C5410q c5410q13 = c5410qM12931a;
                        C5410q c5410q14 = c5410q;
                        String str7 = str2;
                        String str8 = strConcat;
                        String strM19441g = AbstractC10177l0.m19441g(str8, ".generated");
                        C5410q[] c5410qArr3 = new C5410q[hashSet3.size()];
                        Iterator it3 = hashSet3.iterator();
                        int i28 = 0;
                        while (it3.hasNext()) {
                            c5410qArr3[i28] = C5410q.m12931a((Class) it3.next());
                            i28++;
                        }
                        C5405l c5405lM55z = c0009b3.m55z(c5410q14);
                        if (c5405lM55z.f25035b) {
                            throw new IllegalStateException("already declared: " + c5410q14);
                        }
                        c5405lM55z.f25035b = true;
                        c5405lM55z.f25036c = 1;
                        c5405lM55z.f25037d = c5410q13;
                        c5405lM55z.f25038e = strM19441g;
                        c5405lM55z.f25039f = new C5411r(c5410qArr3);
                        Class<String> cls9 = String.class;
                        String property = System.getProperty("dexmaker.dexcache");
                        if (property != null) {
                            file2 = new File(property);
                        } else {
                            try {
                                ClassLoader classLoader4 = AbstractC5394a.class.getClassLoader();
                                Class<?> cls10 = Class.forName("dalvik.system.PathClassLoader");
                                cls10.cast(classLoader4);
                                File[] fileArrM12914c = AbstractC5394a.m12914c(AbstractC5394a.m12913b(classLoader4, cls10));
                                file = fileArrM12914c.length > 0 ? fileArrM12914c[0] : null;
                            } catch (ClassCastException | ClassNotFoundException unused) {
                            }
                            if (file == null) {
                                throw new IllegalArgumentException("dexcache == null (and no default could be found; consider setting the 'dexmaker.dexcache' system property)");
                            }
                            file2 = file;
                        }
                        C6703f c6703f = new C6703f(new C3977g(false));
                        Iterator it4 = ((LinkedHashMap) c0009b3.f33b).values().iterator();
                        while (it4.hasNext()) {
                            C5405l c5405l = (C5405l) it4.next();
                            LinkedHashMap linkedHashMap = c5405l.f25041h;
                            LinkedHashMap linkedHashMap2 = c5405l.f25040g;
                            C5410q c5410q15 = c5405l.f25034a;
                            if (!c5405l.f25035b) {
                                throw new IllegalStateException("Undeclared type " + c5410q15 + " declares members: " + linkedHashMap2.keySet() + " " + linkedHashMap.keySet());
                            }
                            C3977g c3977g = new C3977g(6);
                            C6697c c6697c = new C6697c(c5410q15.f25074c, c5405l.f25036c, c5405l.f25037d.f25074c, c5405l.f25039f.f25076b, new C7872t(c5405l.f25038e));
                            Iterator it5 = linkedHashMap.values().iterator();
                            while (true) {
                                boolean zHasNext = it5.hasNext();
                                c6695b = c6697c.f29257s;
                                if (zHasNext) {
                                    C5404k c5404k2 = (C5404k) it5.next();
                                    C5395b c5395b4 = c5404k2.f25033c;
                                    int i29 = c5404k2.f25032b;
                                    ArrayList arrayList = c5395b4.f25013a;
                                    if (!c5395b4.f25015c) {
                                        c5395b4.m12920f();
                                    }
                                    Iterator it6 = arrayList.iterator();
                                    Iterator it7 = it4;
                                    int i31 = 0;
                                    while (it6.hasNext()) {
                                        Iterator it8 = it5;
                                        C5407n c5407n2 = (C5407n) it6.next();
                                        LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                        if (c5407n2.f25045a.isEmpty()) {
                                            it6.remove();
                                            str = str8;
                                        } else {
                                            for (int i32 = 0; i32 < c5407n2.f25048d.size(); i32++) {
                                                while (((C5407n) c5407n2.f25048d.get(i32)).f25045a.isEmpty()) {
                                                    List list = c5407n2.f25048d;
                                                    list.set(i32, ((C5407n) list.get(i32)).f25049e);
                                                    str8 = str8;
                                                }
                                            }
                                            str = str8;
                                            while (true) {
                                                C5407n c5407n3 = c5407n2.f25049e;
                                                if (c5407n3 != null && c5407n3.f25045a.isEmpty()) {
                                                    c5407n2.f25049e = c5407n2.f25049e.f25049e;
                                                }
                                            }
                                            while (true) {
                                                C5407n c5407n4 = c5407n2.f25050f;
                                                if (c5407n4 != null && c5407n4.f25045a.isEmpty()) {
                                                    c5407n2.f25050f = c5407n2.f25050f.f25049e;
                                                }
                                            }
                                            c5407n2.f25051g = i31;
                                            i31++;
                                        }
                                        linkedHashMap2 = linkedHashMap3;
                                        it5 = it8;
                                        it6 = it6;
                                        str8 = str;
                                    }
                                    String str9 = str8;
                                    Iterator it9 = it5;
                                    LinkedHashMap linkedHashMap4 = linkedHashMap2;
                                    C7522b c7522b = new C7522b(arrayList.size());
                                    int i33 = 0;
                                    while (i33 < arrayList.size()) {
                                        C5407n c5407n5 = (C5407n) arrayList.get(i33);
                                        ArrayList arrayList2 = c5407n5.f25045a;
                                        ArrayList arrayList3 = arrayList;
                                        C7527g c7527g = new C7527g(arrayList2.size());
                                        Class<String> cls11 = cls9;
                                        for (int i34 = 0; i34 < arrayList2.size(); i34++) {
                                            c7527g.m17673e(i34, (AbstractC7526f) arrayList2.get(i34));
                                        }
                                        c7527g.f36196a = false;
                                        C8566g c8566g2 = new C8566g(4);
                                        Iterator it10 = c5407n5.f25048d.iterator();
                                        while (it10.hasNext()) {
                                            c8566g2.m17675d(((C5407n) it10.next()).f25051g);
                                        }
                                        C5407n c5407n6 = c5407n5.f25049e;
                                        if (c5407n6 != null) {
                                            i11 = c5407n6.f25051g;
                                            c8566g2.m17675d(i11);
                                        } else {
                                            i11 = -1;
                                        }
                                        C5407n c5407n7 = c5407n5.f25050f;
                                        if (c5407n7 != null) {
                                            c8566g2.m17675d(c5407n7.f25051g);
                                        }
                                        c8566g2.f36196a = false;
                                        c7522b.m16051i(i33, new C7521a(c5407n5.f25051g, c7527g, c8566g2, i11));
                                        c7522b.f31417d = -1;
                                        i33++;
                                        arrayList = arrayList3;
                                        cls9 = cls11;
                                    }
                                    Class<String> cls12 = cls9;
                                    C7238b c7238b = new C7238b(c7522b);
                                    Iterator it11 = c5395b4.f25014b.iterator();
                                    int iM17324e = 0;
                                    while (it11.hasNext()) {
                                        iM17324e += ((C5408o) it11.next()).f25053b.f25073b.m17324e();
                                    }
                                    C6143t c6143t2 = new C6143t(c7238b, iM17324e, c3977g);
                                    C7522b c7522b2 = (C7522b) c7238b.f30697b;
                                    Object[] objArr = c7522b2.f36185b;
                                    int length7 = objArr.length;
                                    int iM16049g = (c7522b2.m16049g() + 31) >> 5;
                                    int[] iArr = new int[iM16049g];
                                    int[] iArr2 = new int[iM16049g];
                                    int i35 = 0;
                                    while (i35 < length7) {
                                        C3977g c3977g2 = c3977g;
                                        int i36 = ((C7521a) c7522b2.m17672d(i35)).f31412a;
                                        int i37 = i36 >> 5;
                                        iArr[i37] = iArr[i37] | (1 << (i36 & 31));
                                        i35++;
                                        c3977g = c3977g2;
                                    }
                                    C3977g c3977g3 = c3977g;
                                    int[] iArr3 = new int[length7];
                                    File file3 = file2;
                                    C6697c c6697c2 = c6697c;
                                    int i38 = 0;
                                    int i39 = -1;
                                    int i41 = 0;
                                    while (i38 != i39) {
                                        while (true) {
                                            if (((C8566g) c7238b.f30699d) == null) {
                                                int iM16049g2 = c7522b2.m16049g();
                                                C8566g[] c8566gArr = new C8566g[iM16049g2];
                                                C8566g c8566g3 = new C8566g(10);
                                                int length8 = objArr.length;
                                                int i42 = 0;
                                                while (i42 < length8) {
                                                    int i43 = i42;
                                                    C7521a c7521a = (C7521a) c7522b2.m17672d(i42);
                                                    int i44 = length8;
                                                    int i45 = c7521a.f31412a;
                                                    C8566g c8566g4 = c7521a.f31414c;
                                                    C5404k c5404k3 = c5404k2;
                                                    int i46 = c8566g4.f36194c;
                                                    if (i46 == 0) {
                                                        c8566g3.m17675d(i45);
                                                    } else {
                                                        int i47 = 0;
                                                        while (i47 < i46) {
                                                            int iM17676e = c8566g4.m17676e(i47);
                                                            C8566g c8566g5 = c8566gArr[iM17676e];
                                                            int i48 = i47;
                                                            if (c8566g5 == null) {
                                                                c8566g = new C8566g(10);
                                                                c8566gArr[iM17676e] = c8566g;
                                                            } else {
                                                                c8566g = c8566g5;
                                                            }
                                                            c8566g.m17675d(i45);
                                                            i47 = i48 + 1;
                                                            c8566g4 = c8566g4;
                                                        }
                                                    }
                                                    i42 = i43 + 1;
                                                    length8 = i44;
                                                    c5404k2 = c5404k3;
                                                    c6143t2 = c6143t2;
                                                }
                                                c6143t = c6143t2;
                                                c5404k = c5404k2;
                                                int i49 = 0;
                                                while (i49 < iM16049g2) {
                                                    C8566g c8566g6 = c8566gArr[i49];
                                                    if (c8566g6 != null) {
                                                        c8566g6.m17678c();
                                                        if (c8566g6.f36195d) {
                                                            z9 = false;
                                                        } else {
                                                            z9 = false;
                                                            Arrays.sort(c8566g6.f36193b, 0, c8566g6.f36194c);
                                                            c8566g6.f36195d = true;
                                                        }
                                                        c8566g6.f36196a = z9;
                                                    } else {
                                                        i49 = i49;
                                                    }
                                                    i49++;
                                                }
                                                c8566g3.m17678c();
                                                if (!c8566g3.f36195d) {
                                                    Arrays.sort(c8566g3.f36193b, 0, c8566g3.f36194c);
                                                    c8566g3.f36195d = true;
                                                }
                                                c8566g3.f36196a = false;
                                                if (c8566gArr[0] == null) {
                                                    c8566gArr[0] = C8566g.f36192e;
                                                }
                                                c7238b.f30698c = c8566gArr;
                                                c7238b.f30699d = c8566g3;
                                            } else {
                                                c6143t = c6143t2;
                                                c5404k = c5404k2;
                                            }
                                            C8566g c8566g7 = ((C8566g[]) c7238b.f30698c)[i38];
                                            if (c8566g7 == null) {
                                                throw new RuntimeException("no such block: ".concat(AbstractC11828o6.m21129b(i38)));
                                            }
                                            int i51 = c8566g7.f36194c;
                                            int i52 = 0;
                                            while (true) {
                                                if (i52 < i51) {
                                                    int iM17676e2 = c8566g7.m17676e(i52);
                                                    if (!AbstractC11816n6.m21117a(iM17676e2, iArr2)) {
                                                        if (AbstractC11816n6.m21117a(iM17676e2, iArr) && c7522b2.m16050h(iM17676e2).f31415d == i38) {
                                                            int i53 = iM17676e2 >> 5;
                                                            iArr2[i53] = (1 << (iM17676e2 & 31)) | iArr2[i53];
                                                            i38 = iM17676e2;
                                                            c6703f = c6703f;
                                                            c6695b = c6695b;
                                                            i29 = i29;
                                                            objArr = objArr;
                                                            c5404k2 = c5404k;
                                                            c6143t2 = c6143t;
                                                        } else {
                                                            i52++;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        int i54 = -1;
                                        while (true) {
                                            if (i38 != i54) {
                                                int i55 = i38 >> 5;
                                                int i56 = iArr[i55];
                                                int i57 = ~(1 << (i38 & 31));
                                                iArr[i55] = i56 & i57;
                                                iArr2[i55] = i57 & iArr2[i55];
                                                iArr3[i41] = i38;
                                                i41++;
                                                C7521a c7521aM16050h2 = c7522b2.m16050h(i38);
                                                C8566g c8566g8 = c7521aM16050h2.f31414c;
                                                int i58 = c7521aM16050h2.f31415d;
                                                int i59 = c8566g8.f36194c;
                                                if (i59 == 0) {
                                                    i39 = -1;
                                                    c7521aM16050h = null;
                                                } else if (i59 != 1) {
                                                    i39 = -1;
                                                    c7521aM16050h = i58 != -1 ? c7522b2.m16050h(i58) : c7522b2.m16050h(c8566g8.m17676e(0));
                                                } else {
                                                    i39 = -1;
                                                    c7521aM16050h = c7522b2.m16050h(c8566g8.m17676e(0));
                                                }
                                                if (c7521aM16050h != null) {
                                                    i38 = c7521aM16050h.f31412a;
                                                    if (!AbstractC11816n6.m21117a(i38, iArr)) {
                                                        if (i58 == i38 || i58 < 0 || !AbstractC11816n6.m21117a(i58, iArr)) {
                                                            int i60 = c8566g8.f36194c;
                                                            int i61 = 0;
                                                            while (true) {
                                                                if (i61 >= i60) {
                                                                    i38 = i39;
                                                                    break;
                                                                }
                                                                int iM17676e3 = c8566g8.m17676e(i61);
                                                                if (AbstractC11816n6.m21117a(iM17676e3, iArr)) {
                                                                    i38 = iM17676e3;
                                                                    break;
                                                                }
                                                                i61++;
                                                            }
                                                        } else {
                                                            i38 = i58;
                                                        }
                                                    }
                                                    i54 = i39;
                                                }
                                            } else {
                                                i39 = i54;
                                            }
                                        }
                                        int i62 = 0;
                                        while (true) {
                                            if (i62 >= iM16049g) {
                                                i38 = i39;
                                                break;
                                            }
                                            int i63 = iArr[i62];
                                            if (i63 != 0) {
                                                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i63);
                                                if (iNumberOfTrailingZeros == 32) {
                                                    iNumberOfTrailingZeros = i39;
                                                }
                                                if (iNumberOfTrailingZeros >= 0) {
                                                    i38 = (i62 << 5) + iNumberOfTrailingZeros;
                                                    break;
                                                }
                                            }
                                            i62++;
                                        }
                                        c6703f = c6703f;
                                        c6695b = c6695b;
                                        i29 = i29;
                                        objArr = objArr;
                                        c5404k2 = c5404k;
                                        c6143t2 = c6143t;
                                    }
                                    C6143t c6143t3 = c6143t2;
                                    C6703f c6703f2 = c6703f;
                                    C5404k c5404k4 = c5404k2;
                                    C6695b c6695b2 = c6695b;
                                    int i64 = i29;
                                    if (i41 != length7) {
                                        throw new RuntimeException("shouldn't happen");
                                    }
                                    c6143t3.f27433f = iArr3;
                                    int i65 = 0;
                                    while (true) {
                                        c4679l = c6143t3.f27430c;
                                        c0076d = c6143t3.f27429b;
                                        if (i65 < length7) {
                                            int i66 = i65 + 1;
                                            int i67 = i66 == length7 ? i39 : iArr3[i66];
                                            C7521a c7521aM16050h3 = c7522b2.m16050h(iArr3[i65]);
                                            int i68 = c7521aM16050h3.f31412a;
                                            C6128e[] c6128eArr = (C6128e[]) c0076d.f178b;
                                            C6128e c6128e = c6128eArr[i68];
                                            C4544j c4544j = (C4544j) c4679l.f22897b;
                                            C4544j c4544j2 = (C4544j) c4679l.f22897b;
                                            c4544j.m11973a(c6128e);
                                            C6128e c6128e2 = ((C6128e[]) c0076d.f179c)[i68];
                                            C0726b0 c0726b0 = c6143t3.f27431d;
                                            c0726b0.f3520c = c7521aM16050h3;
                                            c0726b0.f3521d = c6128e2;
                                            C7527g c7527g2 = c7521aM16050h3.f31413b;
                                            int length9 = c7527g2.f36185b.length;
                                            int i69 = 0;
                                            while (i69 < length9) {
                                                ((AbstractC7526f) c7527g2.m17672d(i69)).mo16053c(c0726b0);
                                                i69++;
                                                c7522b2 = c7522b2;
                                            }
                                            C7522b c7522b3 = c7522b2;
                                            c4544j2.m11973a(((C6128e[]) c0076d.f180d)[i68]);
                                            int i70 = c7521aM16050h3.f31415d;
                                            AbstractC7526f abstractC7526fM16055g = c7527g2.m16055g();
                                            if (i70 >= 0 && i70 != i67) {
                                                if (abstractC7526fM16055g.f31427a.f31444e == 4) {
                                                    C8566g c8566g9 = c7521aM16050h3.f31414c;
                                                    if (c8566g9.f36194c != 2) {
                                                        throw new UnsupportedOperationException("block doesn't have exactly two successors");
                                                    }
                                                    int iM17676e4 = c8566g9.m17676e(0);
                                                    if (iM17676e4 == i70) {
                                                        iM17676e4 = c8566g9.m17676e(1);
                                                    }
                                                    if (iM17676e4 == i67) {
                                                        C6128e c6128e3 = c6128eArr[i70];
                                                        int size2 = c4544j2.f22298b.size() - 2;
                                                        try {
                                                            c4544j2.f22298b.set(size2, ((C6145v) c4544j2.f22298b.get(size2)).m13923n(c6128e3));
                                                        } catch (ClassCastException unused2) {
                                                            throw new IllegalArgumentException("non-reversible instruction");
                                                        } catch (IndexOutOfBoundsException unused3) {
                                                            throw new IllegalArgumentException("too few instructions");
                                                        }
                                                    }
                                                }
                                                c4544j2.m11973a(new C6145v(AbstractC6133j.f27283I, abstractC7526fM16055g.f31428b, C7532l.f31437c, c6128eArr[i70]));
                                            }
                                            i65 = i66;
                                            c7522b2 = c7522b3;
                                            i39 = -1;
                                        }
                                    }
                                    C0076d c0076d2 = new C0076d(c7238b, c6143t3.f27433f, c0076d);
                                    C4544j c4544j3 = (C4544j) c4679l.f22897b;
                                    ArrayList arrayList4 = (ArrayList) c4679l.f22898c;
                                    if (arrayList4 == null) {
                                        throw new UnsupportedOperationException("already processed");
                                    }
                                    int size3 = arrayList4.size();
                                    for (int i71 = 0; i71 < size3; i71++) {
                                        c4544j3.m11973a((AbstractC6130g) ((ArrayList) c4679l.f22898c).get(i71));
                                    }
                                    c4679l.f22898c = null;
                                    C6711j c6711j = new C6711j(c5404k4.f25031a.f25060e, i64, new C0726b0(c4544j3, c0076d2), C8217b.f34662c);
                                    if ((65546 & i64) != 0) {
                                        c6695b2.f29241L.add(c6711j);
                                    } else {
                                        c6695b2.f29242M.add(c6711j);
                                    }
                                    it4 = it7;
                                    linkedHashMap2 = linkedHashMap4;
                                    it5 = it9;
                                    file2 = file3;
                                    cls9 = cls12;
                                    c3977g = c3977g3;
                                    c6697c = c6697c2;
                                    c6703f = c6703f2;
                                    str8 = str9;
                                }
                            }
                            Class<String> cls13 = cls9;
                            String str10 = str8;
                            Iterator it12 = it4;
                            File file4 = file2;
                            C6703f c6703f3 = c6703f;
                            C6697c c6697c3 = c6697c;
                            for (C5403j c5403j : linkedHashMap2.values()) {
                                C5406m c5406m = c5403j.f25029a;
                                int i72 = c5403j.f25030b;
                                C6707h c6707h = new C6707h(c5406m.f25044c, i72);
                                if ((i72 & 8) != 0) {
                                    AbstractC7874v abstractC7874vM20522a = AbstractC11235p1.m20522a(null);
                                    if (c6695b.f29243Q != null) {
                                        throw new UnsupportedOperationException("static fields already sorted");
                                    }
                                    c6695b.f29246f.add(c6707h);
                                    c6695b.f29247s.put(c6707h, abstractC7874vM20522a);
                                } else {
                                    c6695b.f29240H.add(c6707h);
                                }
                            }
                            C6699d c6699d = c6703f3.f29282j;
                            TreeMap treeMap = c6699d.f29263f;
                            try {
                                C8218c c8218c6 = c6697c3.f29252b.f32748a;
                                c6699d.m14844g();
                                if (treeMap.get(c8218c6) != null) {
                                    throw new IllegalArgumentException("already added: " + c8218c6);
                                }
                                treeMap.put(c8218c6, c6697c3);
                                c6703f = c6703f3;
                                it4 = it12;
                                file2 = file4;
                                cls9 = cls13;
                                str8 = str10;
                            } catch (NullPointerException unused4) {
                                throw new NullPointerException("clazz == null");
                            }
                        }
                        Class<String> cls14 = cls9;
                        String str11 = str8;
                        File file5 = file2;
                        try {
                            byte[] bArrM14850b = c6703f.m14850b();
                            File fileCreateTempFile = File.createTempFile("Generated", ".jar", file5);
                            fileCreateTempFile.deleteOnExit();
                            JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(fileCreateTempFile));
                            jarOutputStream.putNextEntry(new JarEntry("classes.dex"));
                            jarOutputStream.write(bArrM14850b);
                            jarOutputStream.closeEntry();
                            jarOutputStream.close();
                            try {
                                try {
                                    clsLoadClass = ((ClassLoader) Class.forName("dalvik.system.DexClassLoader").getConstructor(cls14, cls14, cls14, ClassLoader.class).newInstance(fileCreateTempFile.getPath(), file5.getAbsolutePath(), null, classLoader3)).loadClass(str11);
                                    try {
                                        Field declaredField = clsLoadClass.getDeclaredField(str7);
                                        declaredField.setAccessible(true);
                                        declaredField.set(null, methodArr3);
                                        cls = cls2;
                                        map.put(cls, clsLoadClass);
                                        c8948b = this;
                                    } catch (IllegalAccessException e2) {
                                        throw new AssertionError(e2);
                                    } catch (NoSuchFieldException e11) {
                                        throw new AssertionError(e11);
                                    }
                                } catch (ClassNotFoundException e12) {
                                    throw new AssertionError(e12);
                                } catch (IllegalAccessError e13) {
                                    throw new UnsupportedOperationException("cannot proxy inaccessible class " + cls2, e13);
                                }
                            } catch (ClassNotFoundException e14) {
                                throw new UnsupportedOperationException("load() requires a Dalvik VM", e14);
                            } catch (IllegalAccessException unused5) {
                                throw new AssertionError();
                            } catch (InstantiationException unused6) {
                                throw new AssertionError();
                            } catch (NoSuchMethodException unused7) {
                                throw new AssertionError();
                            } catch (InvocationTargetException e15) {
                                throw new RuntimeException(e15.getCause());
                            }
                        } catch (IOException e16) {
                            throw new RuntimeException(e16);
                        }
                    }
                }
            } catch (NullPointerException unused8) {
                throw new NullPointerException("descriptor == null");
            }
        }
        try {
            try {
                Object objNewInstance = clsLoadClass.getConstructor(c8948b.f37247d).newInstance(c8948b.f37248e);
                InvocationHandler invocationHandler = c8948b.f37246c;
                try {
                    Field declaredField2 = objNewInstance.getClass().getDeclaredField("$__handler");
                    declaredField2.setAccessible(true);
                    declaredField2.set(objNewInstance, invocationHandler);
                    return objNewInstance;
                } catch (IllegalAccessException e17) {
                    throw new AssertionError(e17);
                } catch (NoSuchFieldException e18) {
                    throw new IllegalArgumentException("Not a valid proxy instance", e18);
                }
            } catch (IllegalAccessException e19) {
                throw new AssertionError(e19);
            } catch (InstantiationException e21) {
                throw new AssertionError(e21);
            } catch (InvocationTargetException e22) {
                Throwable cause = e22.getCause();
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new UndeclaredThrowableException(cause);
            }
        } catch (NoSuchMethodException unused9) {
            throw new IllegalArgumentException("No constructor for " + cls.getName() + " with parameter types " + Arrays.toString(c8948b.f37247d));
        }
    }
}
