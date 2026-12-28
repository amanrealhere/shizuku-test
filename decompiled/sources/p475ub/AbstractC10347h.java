package p475ub;

import com.samsung.android.ocr.AbstractC2834b;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import p578y9.AbstractC12333c1;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12598qf;

/* JADX INFO: renamed from: ub.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10347h {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f41495a;

    static {
        Boolean bool = new Boolean(true);
        String str = new String();
        Character ch2 = new Character((char) 0);
        Byte b9 = new Byte((byte) 0);
        Short sh = new Short((short) 0);
        Integer num = new Integer(0);
        Float f11 = new Float(0.0f);
        Long l11 = new Long(0L);
        Double d11 = new Double(0.0d);
        BigInteger bigInteger = new BigInteger("0");
        BigDecimal bigDecimal = new BigDecimal("0");
        C10351l c10351l = new C10351l(false, 0L, null);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f41495a = concurrentHashMap;
        concurrentHashMap.put(Boolean.class, bool);
        concurrentHashMap.put(String.class, str);
        concurrentHashMap.put(Character.class, ch2);
        concurrentHashMap.put(Byte.class, b9);
        concurrentHashMap.put(Short.class, sh);
        concurrentHashMap.put(Integer.class, num);
        concurrentHashMap.put(Float.class, f11);
        concurrentHashMap.put(Long.class, l11);
        concurrentHashMap.put(Double.class, d11);
        concurrentHashMap.put(BigInteger.class, bigInteger);
        concurrentHashMap.put(BigDecimal.class, bigDecimal);
        concurrentHashMap.put(C10351l.class, c10351l);
    }

    /* JADX INFO: renamed from: a */
    public static Object m19607a(Object obj) {
        Object objM21869i;
        if (obj == null || m19610d(obj.getClass())) {
            return obj;
        }
        if (obj instanceof C10358s) {
            return ((C10358s) obj).clone();
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            objM21869i = Array.newInstance(cls.getComponentType(), Array.getLength(obj));
        } else if (obj instanceof C10342c) {
            objM21869i = ((C10342c) obj).clone();
        } else {
            if ("java.util.Arrays$ArrayList".equals(cls.getName())) {
                Object[] array = ((List) obj).toArray();
                m19608b(array, array);
                return Arrays.asList(array);
            }
            objM21869i = AbstractC12333c1.m21869i(cls);
        }
        m19608b(obj, objM21869i);
        return objM21869i;
    }

    /* JADX INFO: renamed from: b */
    public static void m19608b(Object obj, Object obj2) {
        int i11;
        Class<?> cls = obj.getClass();
        int i12 = 0;
        AbstractC12580pf.m22107d(cls == obj2.getClass());
        if (cls.isArray()) {
            AbstractC12580pf.m22107d(Array.getLength(obj) == Array.getLength(obj2));
            Iterator it = AbstractC12333c1.m21868h(obj).iterator();
            while (it.hasNext()) {
                Array.set(obj2, i12, m19607a(it.next()));
                i12++;
            }
            return;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            Collection collection = (Collection) obj;
            if (ArrayList.class.isAssignableFrom(cls)) {
                ((ArrayList) obj2).ensureCapacity(collection.size());
            }
            Collection collection2 = (Collection) obj2;
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                collection2.add(m19607a(it2.next()));
            }
            return;
        }
        boolean zIsAssignableFrom = C10358s.class.isAssignableFrom(cls);
        if (zIsAssignableFrom || !Map.class.isAssignableFrom(cls)) {
            C10345f c10345fM19605b = zIsAssignableFrom ? ((C10358s) obj).f41531b : C10345f.m19605b(cls, false);
            Iterator it3 = c10345fM19605b.f41491c.iterator();
            while (it3.hasNext()) {
                C10354o c10354oM19606a = c10345fM19605b.m19606a((String) it3.next());
                if (!Modifier.isFinal(c10354oM19606a.f41522b.getModifiers()) && (!zIsAssignableFrom || !c10354oM19606a.f41521a)) {
                    Object objM19619a = C10354o.m19619a(obj, c10354oM19606a.f41522b);
                    if (objM19619a != null) {
                        c10354oM19606a.m19623e(obj2, m19607a(objM19619a));
                    }
                }
            }
            return;
        }
        if (!C10342c.class.isAssignableFrom(cls)) {
            Map map = (Map) obj2;
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                map.put(entry.getKey(), m19607a(entry.getValue()));
            }
            return;
        }
        C10342c c10342c = (C10342c) obj2;
        C10342c c10342c2 = (C10342c) obj;
        int i13 = c10342c2.f41483a;
        while (i12 < i13) {
            Object obj3 = null;
            if (i12 >= 0 && i12 < c10342c2.f41483a && (i11 = (i12 << 1) + 1) >= 0) {
                obj3 = c10342c2.f41484b[i11];
            }
            Object objM19607a = m19607a(obj3);
            int i14 = c10342c.f41483a;
            if (i12 < 0 || i12 >= i14) {
                throw new IndexOutOfBoundsException();
            }
            int i15 = (i12 << 1) + 1;
            if (i15 >= 0) {
                Object obj4 = c10342c.f41484b[i15];
            }
            c10342c.f41484b[i15] = objM19607a;
            i12++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19609c(Object obj) {
        return obj != null && obj == f41495a.get(obj.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m19610d(Class cls) {
        boolean z9 = cls instanceof WildcardType;
        Object obj = cls;
        if (z9) {
            WildcardType wildcardType = (WildcardType) cls;
            Object[] lowerBounds = wildcardType.getLowerBounds();
            obj = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        if (obj instanceof Class) {
            Class cls2 = (Class) obj;
            if (cls2.isPrimitive() || cls2 == Character.class || cls2 == String.class || cls2 == Integer.class || cls2 == Long.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Float.class || cls2 == Double.class || cls2 == BigInteger.class || cls2 == BigDecimal.class || cls2 == C10351l.class || cls2 == Boolean.class) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static Collection m19611e(Type type) {
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            type = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
        }
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || (type instanceof GenericArrayType) || (cls != null && (cls.isArray() || cls.isAssignableFrom(ArrayList.class)))) {
            return new ArrayList();
        }
        if (cls != null) {
            if (cls.isAssignableFrom(HashSet.class)) {
                return new HashSet();
            }
            return cls.isAssignableFrom(TreeSet.class) ? new TreeSet() : (Collection) AbstractC12333c1.m21869i(cls);
        }
        throw new IllegalArgumentException("unable to create new instance of type: " + type);
    }

    /* JADX INFO: renamed from: f */
    public static Map m19612f(Class cls) {
        if (cls == null || cls.isAssignableFrom(C10342c.class)) {
            return C10342c.m19601b();
        }
        return cls.isAssignableFrom(TreeMap.class) ? new TreeMap() : (Map) AbstractC12333c1.m21869i(cls);
    }

    /* JADX INFO: renamed from: g */
    public static Object m19613g(Class cls) {
        Object objM21869i;
        ConcurrentHashMap concurrentHashMap = f41495a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        int i11 = 0;
        if (cls.isArray()) {
            Class componentType = cls;
            do {
                componentType = componentType.getComponentType();
                i11++;
            } while (componentType.isArray());
            objM21869i = Array.newInstance((Class<?>) componentType, new int[i11]);
        } else if (cls.isEnum()) {
            C10354o c10354oM19606a = C10345f.m19605b(cls, false).m19606a(null);
            Object[] objArr = {cls};
            if (c10354oM19606a == null) {
                throw new NullPointerException(AbstractC12598qf.m22132a("enum missing constant with @NullValue annotation: %s", objArr));
            }
            Field field = c10354oM19606a.f41522b;
            objM21869i = Enum.valueOf(field.getDeclaringClass(), field.getName());
        } else {
            objM21869i = AbstractC12333c1.m21869i(cls);
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objM21869i);
        return objPutIfAbsent == null ? objM21869i : objPutIfAbsent;
    }

    /* JADX INFO: renamed from: h */
    public static Serializable m19614h(String str, Type type) {
        int i11;
        int i12;
        int i13;
        int i14;
        Integer numValueOf;
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || cls != null) {
            if (cls == Void.class) {
                return null;
            }
            if (str == null || cls == null || cls.isAssignableFrom(String.class)) {
                return str;
            }
            if (cls == Character.class || cls == Character.TYPE) {
                if (str.length() == 1) {
                    return Character.valueOf(str.charAt(0));
                }
                throw new IllegalArgumentException("expected type Character/char but got " + cls);
            }
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return Boolean.valueOf(str);
            }
            if (cls == Byte.class || cls == Byte.TYPE) {
                return Byte.valueOf(str);
            }
            if (cls == Short.class || cls == Short.TYPE) {
                return Short.valueOf(str);
            }
            if (cls == Integer.class || cls == Integer.TYPE) {
                return Integer.valueOf(str);
            }
            if (cls == Long.class || cls == Long.TYPE) {
                return Long.valueOf(str);
            }
            if (cls == Float.class || cls == Float.TYPE) {
                return Float.valueOf(str);
            }
            if (cls == Double.class || cls == Double.TYPE) {
                return Double.valueOf(str);
            }
            if (cls == C10351l.class) {
                Matcher matcher = C10351l.f41509e.matcher(str);
                if (!matcher.matches()) {
                    throw new NumberFormatException("Invalid date/time format: ".concat(str));
                }
                int i15 = Integer.parseInt(matcher.group(1));
                int i16 = Integer.parseInt(matcher.group(2)) - 1;
                int i17 = Integer.parseInt(matcher.group(3));
                boolean z9 = matcher.group(4) != null;
                String strGroup = matcher.group(9);
                boolean z11 = strGroup != null;
                if (z11 && !z9) {
                    throw new NumberFormatException("Invalid date/time format, cannot specify time zone shift without specifying time: ".concat(str));
                }
                if (z9) {
                    int i18 = Integer.parseInt(matcher.group(5));
                    int i19 = Integer.parseInt(matcher.group(6));
                    int i21 = Integer.parseInt(matcher.group(7));
                    if (matcher.group(8) != null) {
                        String strSubstring = matcher.group(8).substring(1);
                        strSubstring.getClass();
                        if (strSubstring.length() < 9) {
                            StringBuilder sb2 = new StringBuilder(9);
                            sb2.append(strSubstring);
                            for (int length = strSubstring.length(); length < 9; length++) {
                                sb2.append('0');
                            }
                            strSubstring = sb2.toString();
                        }
                        i11 = Integer.parseInt(strSubstring);
                    } else {
                        i11 = 0;
                    }
                    i13 = i19;
                    i14 = i21;
                    i12 = i18;
                } else {
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar(C10351l.f41508d);
                gregorianCalendar.clear();
                gregorianCalendar.set(i15, i16, i17, i12, i13, i14);
                long timeInMillis = gregorianCalendar.getTimeInMillis();
                if (!z9 || !z11) {
                    numValueOf = null;
                } else if (Character.toUpperCase(strGroup.charAt(0)) != 'Z') {
                    int i22 = Integer.parseInt(matcher.group(12)) + (Integer.parseInt(matcher.group(11)) * 60);
                    if (matcher.group(10).charAt(0) == '-') {
                        i22 = -i22;
                    }
                    timeInMillis -= ((long) i22) * 60000;
                    numValueOf = Integer.valueOf(i22);
                } else {
                    numValueOf = 0;
                }
                return new C10351l(!z9, TimeUnit.SECONDS.toMillis(timeInMillis / 1000) + TimeUnit.NANOSECONDS.toMillis(i11), numValueOf);
            }
            if (cls == BigInteger.class) {
                return new BigInteger(str);
            }
            if (cls == BigDecimal.class) {
                return new BigDecimal(str);
            }
            if (cls.isEnum()) {
                if (!C10345f.m19605b(cls, false).f41491c.contains(str)) {
                    throw new IllegalArgumentException(AbstractC2834b.m8493j("given enum name ", str, " not part of enumeration"));
                }
                Field field = C10345f.m19605b(cls, false).m19606a(str).f41522b;
                return Enum.valueOf(field.getDeclaringClass(), field.getName());
            }
        }
        throw new IllegalArgumentException("expected primitive class, but got: " + type);
    }

    /* JADX INFO: renamed from: i */
    public static Type m19615i(List list, Type type) {
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            type = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        while (type instanceof TypeVariable) {
            Type typeM21870j = AbstractC12333c1.m21870j(list, (TypeVariable) type);
            if (typeM21870j != null) {
                type = typeM21870j;
            }
            if (type instanceof TypeVariable) {
                type = ((TypeVariable) type).getBounds()[0];
            }
        }
        return type;
    }
}
