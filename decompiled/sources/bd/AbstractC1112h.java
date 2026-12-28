package bd;

import cd.C1677r;
import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import p193hd.C5412a;
import p193hd.C5415d;
import p610zc.C13111o;
import p610zc.C13112p;
import p610zc.C13117u;
import p610zc.EnumC13121y;

/* JADX INFO: renamed from: bd.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1112h {

    /* JADX INFO: renamed from: a */
    public static final Type[] f4953a = new Type[0];

    /* JADX INFO: renamed from: a */
    public static Type m2775a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new C1109e(0, m2775a(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C1110f(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new C1109e(0, ((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new C1111g(wildcardType.getUpperBounds(), wildcardType.getLowerBounds(), 0);
    }

    /* JADX INFO: renamed from: b */
    public static void m2776b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException("Primitive type is not allowed");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2777c(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2778d(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m2778d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: e */
    public static EnumC13121y m2779e(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        return EnumC13121y.ALLOW;
    }

    /* JADX INFO: renamed from: f */
    public static Type m2780f(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i11 = 0; i11 < length; i11++) {
                Class<?> cls3 = interfaces[i11];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i11];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m2780f(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m2780f(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: g */
    public static Class m2781g(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m2781g(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m2781g(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: h */
    public static Type m2782h(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (cls2.isAssignableFrom(cls)) {
            return m2785k(type, cls, m2780f(type, cls, cls2), new HashMap());
        }
        throw new IllegalArgumentException(cls + " is not the same as or a subtype of " + cls2);
    }

    /* JADX INFO: renamed from: i */
    public static JsonElement m2783i(C5412a c5412a) {
        boolean z9;
        try {
            try {
                c5412a.mo3509g0();
                z9 = false;
                try {
                    C1677r.f6667a.getClass();
                    return C1677r.m3494d(c5412a);
                } catch (EOFException e2) {
                    e = e2;
                    if (z9) {
                        return C13112p.f48317a;
                    }
                    throw new C13117u(e);
                }
            } catch (EOFException e11) {
                e = e11;
                z9 = true;
            }
        } catch (C5415d e12) {
            throw new C13117u(e12);
        } catch (IOException e13) {
            throw new C13111o(e13);
        } catch (NumberFormatException e14) {
            throw new C13117u(e14);
        }
    }

    /* JADX INFO: renamed from: j */
    public static BigDecimal m2784j(String str) {
        m2777c(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0103  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0120  */
    /* JADX WARN: Code duplicated, block: B:77:0x0131  */
    /* JADX WARN: Code duplicated, block: B:78:0x0138  */
    /* JADX WARN: Code duplicated, block: B:93:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3, types: [bd.g] */
    /* JADX WARN: Type inference failed for: r12v4, types: [bd.g] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX INFO: renamed from: k */
    public static Type m2785k(Type type, Class cls, Type type2, HashMap map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeM2785k;
        Type[] upperBounds2;
        Type typeM2785k2;
        Type[] lowerBounds2;
        boolean zEquals;
        int length;
        Type[] typeArr;
        boolean z9;
        Type c1110f;
        Type typeM2785k3;
        Type genericComponentType;
        Type typeM2785k4;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            int i11 = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                if (typeM2785k instanceof WildcardType) {
                                    upperBounds2 = ((WildcardType) typeM2785k).getUpperBounds();
                                } else {
                                    upperBounds2 = new Type[]{typeM2785k};
                                }
                                type2 = new C1111g(upperBounds2, f4953a, 0);
                                break;
                            }
                            typeM2785k2 = m2785k(type, cls, lowerBounds[0], map);
                            if (typeM2785k2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeM2785k2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeM2785k2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeM2785k2};
                            }
                            type2 = new C1111g(new Type[]{Object.class}, lowerBounds2, 0);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type typeM2785k5 = m2785k(type, cls, ownerType, map);
                        zEquals = Objects.equals(typeM2785k5, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        typeArr = actualTypeArguments;
                        z9 = false;
                        while (i11 < length) {
                            typeM2785k3 = m2785k(type, cls, typeArr[i11], map);
                            if (Objects.equals(typeM2785k3, typeArr[i11])) {
                                if (!z9) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z9 = true;
                                }
                                typeArr[i11] = typeM2785k3;
                            }
                            i11++;
                        }
                        if (!zEquals) {
                        }
                        c1110f = new C1110f(typeM2785k5, (Class) type2.getRawType(), typeArr);
                        type2 = c1110f;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM2785k4 = m2785k(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeM2785k4)) {
                        c1110f = new C1109e(0, typeM2785k4);
                        type2 = c1110f;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeM2785k = m2785k(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    if (typeM2785k instanceof WildcardType) {
                                        upperBounds2 = ((WildcardType) typeM2785k).getUpperBounds();
                                    } else {
                                        upperBounds2 = new Type[]{typeM2785k};
                                    }
                                    type2 = new C1111g(upperBounds2, f4953a, 0);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeM2785k2 = m2785k(type, cls, lowerBounds[0], map);
                            if (typeM2785k2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeM2785k2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeM2785k2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeM2785k2};
                            }
                            type2 = new C1111g(new Type[]{Object.class}, lowerBounds2, 0);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        Type typeM2785k6 = m2785k(type, cls, ownerType2, map);
                        zEquals = Objects.equals(typeM2785k6, ownerType2);
                        Type[] actualTypeArguments2 = type2.getActualTypeArguments();
                        length = actualTypeArguments2.length;
                        typeArr = actualTypeArguments2;
                        z9 = false;
                        while (i11 < length) {
                            typeM2785k3 = m2785k(type, cls, typeArr[i11], map);
                            if (Objects.equals(typeM2785k3, typeArr[i11])) {
                                if (!z9) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z9 = true;
                                }
                                typeArr[i11] = typeM2785k3;
                            }
                            i11++;
                        }
                        if (!zEquals && !z9) {
                            break;
                        }
                        c1110f = new C1110f(typeM2785k6, (Class) type2.getRawType(), typeArr);
                        type2 = c1110f;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM2785k4 = m2785k(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeM2785k4)) {
                        break;
                    }
                    c1110f = new C1109e(0, typeM2785k4);
                    type2 = c1110f;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeM2785k7 = m2785k(type, cls, componentType, map);
                if (!Objects.equals(componentType, typeM2785k7)) {
                    c1110f = new C1109e(0, typeM2785k7);
                    type2 = c1110f;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls4 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls4 == null) {
                type2 = typeVariable;
            } else {
                Type typeM2780f = m2780f(type, cls, cls4);
                if (typeM2780f instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls4.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (true) {
                        if (i11 >= length2) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i11])) {
                            type2 = ((ParameterizedType) typeM2780f).getActualTypeArguments()[i11];
                            break;
                        }
                        i11++;
                    }
                } else {
                    type2 = typeVariable;
                }
            }
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    /* JADX INFO: renamed from: l */
    public static String m2786l(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX INFO: renamed from: m */
    public static Class m2787m(Class cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        return cls == Void.TYPE ? Void.class : cls;
    }
}
