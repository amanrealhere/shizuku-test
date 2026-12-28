package p578y9;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p475ub.C10339a0;

/* JADX INFO: renamed from: y9.c1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12333c1 {
    /* JADX INFO: renamed from: a */
    public static Type m21861a(Type type, Class cls, int i11) {
        Type typeM21870j;
        ParameterizedType parameterizedTypeM21864d = m21864d(type, cls);
        if (parameterizedTypeM21864d == null) {
            return null;
        }
        Type type2 = parameterizedTypeM21864d.getActualTypeArguments()[i11];
        return (!(type2 instanceof TypeVariable) || (typeM21870j = m21870j(Arrays.asList(type), (TypeVariable) type2)) == null) ? type2 : typeM21870j;
    }

    /* JADX INFO: renamed from: b */
    public static Type m21862b(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* JADX INFO: renamed from: c */
    public static Class m21863c(List list, Type type) {
        if (type instanceof TypeVariable) {
            type = m21870j(list, (TypeVariable) type);
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m21863c(list, m21862b(type)), 0).getClass();
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        AbstractC12315b1.m21845a(type == null, "wildcard type is not supported: %s", type);
        return Object.class;
    }

    /* JADX INFO: renamed from: d */
    public static ParameterizedType m21864d(Type type, Class cls) {
        Class cls2;
        if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
            return null;
        }
        while (type != null && type != Object.class) {
            if (type instanceof Class) {
                cls2 = (Class) type;
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class cls3 = (Class) parameterizedType.getRawType();
                if (cls3 == cls) {
                    return parameterizedType;
                }
                if (cls.isInterface()) {
                    Type[] genericInterfaces = cls3.getGenericInterfaces();
                    int length = genericInterfaces.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            Type type2 = genericInterfaces[i11];
                            if (cls.isAssignableFrom(type2 instanceof Class ? (Class) type2 : (Class) ((ParameterizedType) type2).getRawType())) {
                                type = type2;
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                cls2 = cls3;
            }
            type = cls2.getGenericSuperclass();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static IllegalArgumentException m21865e(ReflectiveOperationException reflectiveOperationException, Class cls) {
        StringBuilder sb2 = new StringBuilder("unable to create new instance of class ");
        sb2.append(cls.getName());
        ArrayList<String> arrayList = new ArrayList();
        if (cls.isArray()) {
            arrayList.add("because it is an array");
        } else if (cls.isPrimitive()) {
            arrayList.add("because it is primitive");
        } else if (cls == Void.class) {
            arrayList.add("because it is void");
        } else {
            if (Modifier.isInterface(cls.getModifiers())) {
                arrayList.add("because it is an interface");
            } else if (Modifier.isAbstract(cls.getModifiers())) {
                arrayList.add("because it is abstract");
            }
            if (cls.getEnclosingClass() != null && !Modifier.isStatic(cls.getModifiers())) {
                arrayList.add("because it is not static");
            }
            if (Modifier.isPublic(cls.getModifiers())) {
                try {
                    cls.getConstructor(null);
                } catch (NoSuchMethodException unused) {
                    arrayList.add("because it has no accessible default constructor");
                }
            } else {
                arrayList.add("possibly because it is not public");
            }
        }
        boolean z9 = false;
        for (String str : arrayList) {
            if (z9) {
                sb2.append(" and");
            } else {
                z9 = true;
            }
            sb2.append(" ");
            sb2.append(str);
        }
        return new IllegalArgumentException(sb2.toString(), reflectiveOperationException);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21866f(Type type) {
        if (type instanceof GenericArrayType) {
            return true;
        }
        return (type instanceof Class) && ((Class) type).isArray();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m21867g(Class cls, Class cls2) {
        return cls.isAssignableFrom(cls2) || cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: h */
    public static Iterable m21868h(Object obj) {
        if (obj instanceof Iterable) {
            return (Iterable) obj;
        }
        Class<?> cls = obj.getClass();
        AbstractC12315b1.m21845a(cls.isArray(), "not an array or Iterable: %s", cls);
        return !cls.getComponentType().isPrimitive() ? Arrays.asList((Object[]) obj) : new C10339a0(obj);
    }

    /* JADX INFO: renamed from: i */
    public static Object m21869i(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e2) {
            throw m21865e(e2, cls);
        } catch (InstantiationException e11) {
            throw m21865e(e11, cls);
        }
    }

    /* JADX INFO: renamed from: j */
    public static Type m21870j(List list, TypeVariable typeVariable) {
        Type typeM21870j;
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            Class cls = (Class) genericDeclaration;
            int size = list.size();
            ParameterizedType parameterizedTypeM21864d = null;
            while (parameterizedTypeM21864d == null) {
                size--;
                if (size < 0) {
                    break;
                }
                parameterizedTypeM21864d = m21864d((Type) list.get(size), cls);
            }
            if (parameterizedTypeM21864d != null) {
                TypeVariable[] typeParameters = cls.getTypeParameters();
                int i11 = 0;
                while (i11 < typeParameters.length && !typeParameters[i11].equals(typeVariable)) {
                    i11++;
                }
                Type type = parameterizedTypeM21864d.getActualTypeArguments()[i11];
                return (!(type instanceof TypeVariable) || (typeM21870j = m21870j(list, (TypeVariable) type)) == null) ? type : typeM21870j;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static Object m21871k(Collection collection, Class cls) {
        if (!cls.isPrimitive()) {
            return collection.toArray((Object[]) Array.newInstance((Class<?>) cls, collection.size()));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, collection.size());
        Iterator it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Array.set(objNewInstance, i11, it.next());
            i11++;
        }
        return objNewInstance;
    }
}
