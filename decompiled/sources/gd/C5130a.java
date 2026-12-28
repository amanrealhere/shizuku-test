package gd;

import bd.AbstractC1112h;
import bd.C1109e;
import bd.C1110f;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: renamed from: gd.a */
/* JADX INFO: loaded from: classes.dex */
public class C5130a<T> {
    private final int hashCode;
    private final Class<? super T> rawType;
    private final Type type;

    public C5130a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == C5130a.class) {
                Type typeM2775a = AbstractC1112h.m2775a(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    m12601b(typeM2775a);
                }
                this.type = typeM2775a;
                this.rawType = AbstractC1112h.m2781g(typeM2775a);
                this.hashCode = typeM2775a.hashCode();
                return;
            }
        } else if (genericSuperclass == C5130a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("type-token-raw"));
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12600a(Type type, ParameterizedType parameterizedType, HashMap map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class clsM2781g = AbstractC1112h.m2781g(type);
        ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<T>>[] typeParameters = clsM2781g.getTypeParameters();
            for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                Type type2 = actualTypeArguments[i11];
                TypeVariable<Class<T>> typeVariable = typeParameters[i11];
                while (type2 instanceof TypeVariable) {
                    type2 = (Type) map.get(((TypeVariable) type2).getName());
                }
                map.put(typeVariable.getName(), type2);
            }
            if (parameterizedType2.getRawType().equals(parameterizedType.getRawType())) {
                Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                Type[] actualTypeArguments3 = parameterizedType.getActualTypeArguments();
                for (int i12 = 0; i12 < actualTypeArguments2.length; i12++) {
                    Type type3 = actualTypeArguments2[i12];
                    Type type4 = actualTypeArguments3[i12];
                    if (type4.equals(type3) || ((type3 instanceof TypeVariable) && type4.equals(map.get(((TypeVariable) type3).getName())))) {
                    }
                }
                return true;
            }
        }
        for (Type type5 : clsM2781g.getGenericInterfaces()) {
            if (m12600a(type5, parameterizedType, new HashMap(map))) {
                return true;
            }
        }
        return m12600a(clsM2781g.getGenericSuperclass(), parameterizedType, new HashMap(map));
    }

    /* JADX INFO: renamed from: b */
    public static void m12601b(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("typetoken-type-variable"));
        }
        if (type instanceof GenericArrayType) {
            m12601b(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i11 = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                m12601b(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i11 < length) {
                m12601b(actualTypeArguments[i11]);
                i11++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type == null) {
                throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            }
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            m12601b(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i11 < length2) {
            m12601b(upperBounds[i11]);
            i11++;
        }
    }

    public static C5130a<?> get(Type type) {
        return new C5130a<>(type);
    }

    public static C5130a<?> getArray(Type type) {
        return new C5130a<>(new C1109e(0, type));
    }

    public static C5130a<?> getParameterized(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        boolean z9 = type instanceof Class;
        if (!z9) {
            throw new IllegalArgumentException("rawType must be of type Class, but was " + type);
        }
        Class cls = (Class) type;
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        if (typeArr.length == 0) {
            return get(cls);
        }
        if (z9) {
            Class cls2 = (Class) type;
            if (!Modifier.isStatic(cls2.getModifiers()) && cls2.getDeclaringClass() != null) {
                throw new IllegalArgumentException("Raw type " + cls.getName() + " is not supported because it requires specifying an owner type");
            }
        }
        for (int i11 = 0; i11 < length; i11++) {
            Type type2 = typeArr[i11];
            Objects.requireNonNull(type2, "Type argument must not be null");
            Class<?> clsM2781g = AbstractC1112h.m2781g(type2);
            TypeVariable<Class<T>> typeVariable = typeParameters[i11];
            for (Type type3 : typeVariable.getBounds()) {
                if (!AbstractC1112h.m2781g(type3).isAssignableFrom(clsM2781g)) {
                    throw new IllegalArgumentException("Type argument " + type2 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                }
            }
        }
        return new C5130a<>(new C1110f((Type) null, cls, typeArr));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5130a) && AbstractC1112h.m2778d(this.type, ((C5130a) obj).type);
    }

    public final Class<? super T> getRawType() {
        return this.rawType;
    }

    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    @Deprecated
    public boolean isAssignableFrom(Class<?> cls) {
        return isAssignableFrom((Type) cls);
    }

    public final String toString() {
        return AbstractC1112h.m2786l(this.type);
    }

    public static <T> C5130a<T> get(Class<T> cls) {
        return new C5130a<>(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.reflect.Type] */
    @Deprecated
    public boolean isAssignableFrom(Type type) {
        boolean zM12600a;
        if (type != 0) {
            if (!this.type.equals(type)) {
                Type type2 = this.type;
                if (type2 instanceof Class) {
                    return this.rawType.isAssignableFrom(AbstractC1112h.m2781g(type));
                }
                if (type2 instanceof ParameterizedType) {
                    return m12600a(type, (ParameterizedType) type2, new HashMap());
                }
                if (!(type2 instanceof GenericArrayType)) {
                    Class[] clsArr = {Class.class, ParameterizedType.class, GenericArrayType.class};
                    StringBuilder sb2 = new StringBuilder("Unsupported type, expected one of: ");
                    for (int i11 = 0; i11 < 3; i11++) {
                        sb2.append(clsArr[i11].getName());
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append("but got: ");
                    sb2.append(type2.getClass().getName());
                    sb2.append(", for type token: ");
                    sb2.append(type2.toString());
                    throw new IllegalArgumentException(sb2.toString());
                }
                if (this.rawType.isAssignableFrom(AbstractC1112h.m2781g(type))) {
                    Type genericComponentType = ((GenericArrayType) this.type).getGenericComponentType();
                    if (genericComponentType instanceof ParameterizedType) {
                        if (type instanceof GenericArrayType) {
                            type = ((GenericArrayType) type).getGenericComponentType();
                        } else if (type instanceof Class) {
                            type = (Class) type;
                            while (type.isArray()) {
                                type = type.getComponentType();
                            }
                        }
                        zM12600a = m12600a(type, (ParameterizedType) genericComponentType, new HashMap());
                    } else {
                        zM12600a = true;
                    }
                    if (zM12600a) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public C5130a(Type type) {
        Objects.requireNonNull(type);
        Type typeM2775a = AbstractC1112h.m2775a(type);
        this.type = typeM2775a;
        this.rawType = AbstractC1112h.m2781g(typeM2775a);
        this.hashCode = typeM2775a.hashCode();
    }

    @Deprecated
    public boolean isAssignableFrom(C5130a<?> c5130a) {
        return isAssignableFrom(c5130a.getType());
    }
}
