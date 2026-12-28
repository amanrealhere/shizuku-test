package r50;

import androidx.fragment.app.C0436e0;
import bd.C1109e;
import bd.C1110f;
import bd.C1111g;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import p005a4.RunnableC0089a;
import p021ay.AbstractC0899k0;
import p021ay.C0904m;
import p20.C8114d;
import p461tq.InterfaceC9846l;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: renamed from: r50.s0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8887s0 {

    /* JADX INFO: renamed from: a */
    public static final Type[] f37037a = new Type[0];

    /* JADX INFO: renamed from: b */
    public static boolean f37038b = true;

    /* JADX INFO: renamed from: c */
    public static Constructor f37039c;

    /* JADX INFO: renamed from: b */
    public static final Object m18155b(InterfaceC8856d interfaceC8856d, Continuation continuation) {
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        c0904m.m2461s(new C8884r(interfaceC8856d, 0));
        interfaceC8856d.mo18138l(new C8114d(4, c0904m));
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m18156c(InterfaceC8856d interfaceC8856d, Continuation continuation) {
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        c0904m.m2461s(new C8884r(interfaceC8856d, 1));
        interfaceC8856d.mo18138l(new C8886s(c0904m));
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    /* JADX INFO: renamed from: d */
    public static void m18157d(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m18158e(Type type, Type type2) {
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
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m18158e(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: f */
    public static Type m18159f(Type type, Class cls, Class cls2) {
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
                    return m18159f(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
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
                    return m18159f(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: g */
    public static Type m18160g(int i11, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i11 >= 0 && i11 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i11];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index ", " not in range [0,");
        sbM19444j.append(actualTypeArguments.length);
        sbM19444j.append(") for ");
        sbM19444j.append(parameterizedType);
        throw new IllegalArgumentException(sbM19444j.toString());
    }

    /* JADX INFO: renamed from: h */
    public static Class m18161h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m18161h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m18161h(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    /* JADX INFO: renamed from: i */
    public static Type m18162i(Type type, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return m18169p(type, cls, m18159f(type, cls, Map.class));
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m18163j(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m18163j(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return m18163j(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: k */
    public static Object m18164k(Object obj, Method method, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = f37039c;
        if (declaredConstructor == null) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            f37039c = declaredConstructor;
        }
        return ((MethodHandles.Lookup) declaredConstructor.newInstance(InterfaceC9846l.class, -1)).unreflectSpecial(method, InterfaceC9846l.class).bindTo(obj).invokeWithArguments(objArr);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m18165l(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static IllegalArgumentException m18166m(Method method, Exception exc, String str, Object... objArr) {
        StringBuilder sbM8500q = AbstractC2834b.m8500q(String.format(str, objArr), "\n    for method ");
        sbM8500q.append(method.getDeclaringClass().getSimpleName());
        sbM8500q.append(".");
        sbM8500q.append(method.getName());
        return new IllegalArgumentException(sbM8500q.toString(), exc);
    }

    /* JADX INFO: renamed from: n */
    public static IllegalArgumentException m18167n(Method method, int i11, String str, Object... objArr) {
        return m18166m(method, null, str + " (" + AbstractC8867i0.f36959b.mo18131c(method, i11) + ")", objArr);
    }

    /* JADX INFO: renamed from: o */
    public static IllegalArgumentException m18168o(Method method, Exception exc, int i11, String str, Object... objArr) {
        return m18166m(method, exc, str + " (" + AbstractC8867i0.f36959b.mo18131c(method, i11) + ")", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX INFO: renamed from: p */
    public static Type m18169p(Type type, Class cls, Type type2) {
        Type type3;
        Type type4 = type2;
        while (true) {
            int i11 = 0;
            if (!(type4 instanceof TypeVariable)) {
                if (type4 instanceof Class) {
                    Class cls2 = (Class) type4;
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        Type typeM18169p = m18169p(type, cls, componentType);
                        return componentType == typeM18169p ? cls2 : new C1109e(1, typeM18169p);
                    }
                }
                if (type4 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type4;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type typeM18169p2 = m18169p(type, cls, genericComponentType);
                    return genericComponentType == typeM18169p2 ? genericArrayType : new C1109e(1, typeM18169p2);
                }
                if (type4 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type4;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type typeM18169p3 = m18169p(type, cls, ownerType);
                    boolean z9 = typeM18169p3 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments.length;
                    while (i11 < length) {
                        Type typeM18169p4 = m18169p(type, cls, actualTypeArguments[i11]);
                        if (typeM18169p4 != actualTypeArguments[i11]) {
                            if (!z9) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z9 = true;
                            }
                            actualTypeArguments[i11] = typeM18169p4;
                        }
                        i11++;
                    }
                    return z9 ? new C1110f(typeM18169p3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                boolean z11 = type4 instanceof WildcardType;
                Type type5 = type4;
                if (z11) {
                    WildcardType wildcardType = (WildcardType) type4;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type typeM18169p5 = m18169p(type, cls, lowerBounds[0]);
                        type5 = wildcardType;
                        if (typeM18169p5 != lowerBounds[0]) {
                            return new C1111g(new Type[]{Object.class}, new Type[]{typeM18169p5}, 1);
                        }
                    } else {
                        type5 = wildcardType;
                        if (upperBounds.length == 1) {
                            Type typeM18169p6 = m18169p(type, cls, upperBounds[0]);
                            type5 = wildcardType;
                            if (typeM18169p6 != upperBounds[0]) {
                                return new C1111g(new Type[]{typeM18169p6}, f37037a, 1);
                            }
                        }
                    }
                }
                return type5;
            }
            TypeVariable typeVariable = (TypeVariable) type4;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls3 == null) {
                type3 = typeVariable;
            } else {
                Type typeM18159f = m18159f(type, cls, cls3);
                if (typeM18159f instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls3.getTypeParameters();
                    while (true) {
                        if (i11 >= typeParameters.length) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i11])) {
                            type3 = ((ParameterizedType) typeM18159f).getActualTypeArguments()[i11];
                            break;
                        }
                        i11++;
                    }
                } else {
                    type3 = typeVariable;
                }
            }
            if (type3 == typeVariable) {
                return type3;
            }
            type4 = type3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public static final EnumC9174a m18170q(Throwable th2, Continuation continuation) {
        C8888t c8888t;
        if (continuation instanceof C8888t) {
            c8888t = (C8888t) continuation;
            int i11 = c8888t.f37041f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8888t.f37041f = i11 - Integer.MIN_VALUE;
            } else {
                c8888t = new C8888t(continuation);
            }
        } else {
            c8888t = new C8888t(continuation);
        }
        Object obj = c8888t.f37040e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c8888t.f37041f;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            throw new C0436e0(6);
        }
        AbstractC11267qe.m20542b(obj);
        c8888t.f37041f = 1;
        AbstractC0899k0.f3948a.mo2478D(c8888t.getContext(), new RunnableC0089a(26, c8888t, th2));
        return enumC9174a;
    }

    /* JADX INFO: renamed from: r */
    public static void m18171r(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m18172s(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18134a(C8873l0 c8873l0, Object obj);
}
