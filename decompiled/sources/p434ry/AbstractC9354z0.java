package p434ry;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import p004a3.AbstractC0073a;
import p224iv.InterfaceC5836d;
import p224iv.InterfaceC5857u;
import p224iv.InterfaceC5858v;
import p330ny.C7697b;
import p330ny.C7699d;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7698c;
import p330ny.InterfaceC7702g;
import p545x9.AbstractC11768j6;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12670uf;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ry.z0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9354z0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8354g[] f38376a = new InterfaceC8354g[0];

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7696a[] f38377b = new InterfaceC7696a[0];

    /* JADX INFO: renamed from: c */
    public static final Object f38378c = new Object();

    /* JADX INFO: renamed from: a */
    public static final C9294f0 m18514a(String str, InterfaceC7696a interfaceC7696a) {
        return new C9294f0(str, new C9297g0(interfaceC7696a));
    }

    /* JADX INFO: renamed from: b */
    public static final Set m18515b(InterfaceC8354g interfaceC8354g) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        if (interfaceC8354g instanceof InterfaceC9311l) {
            return ((InterfaceC9311l) interfaceC8354g).mo17481a();
        }
        HashSet hashSet = new HashSet(interfaceC8354g.mo17476j());
        int iMo17476j = interfaceC8354g.mo17476j();
        for (int i11 = 0; i11 < iMo17476j; i11++) {
            hashSet.add(interfaceC8354g.mo17477k(i11));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC8354g[] m18516c(List list) {
        InterfaceC8354g[] interfaceC8354gArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (interfaceC8354gArr = (InterfaceC8354g[]) list.toArray(new InterfaceC8354g[0])) == null) ? f38376a : interfaceC8354gArr;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC7696a m18517d(KClass kClass, InterfaceC7696a... args) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        InterfaceC7696a interfaceC7696a;
        Class<?> cls;
        Object obj2;
        InterfaceC7696a interfaceC7696aM18519f;
        Field field;
        AbstractC6405j.m14278f(kClass, "<this>");
        AbstractC6405j.m14278f(args, "args");
        Class clsM22192b = AbstractC12670uf.m22192b(kClass);
        InterfaceC7696a[] args2 = (InterfaceC7696a[]) Arrays.copyOf(args, args.length);
        AbstractC6405j.m14278f(args2, "args");
        if (clsM22192b.isEnum() && clsM22192b.getAnnotation(InterfaceC7702g.class) == null && clsM22192b.getAnnotation(InterfaceC7698c.class) == null) {
            Object[] enumConstants = clsM22192b.getEnumConstants();
            String canonicalName = clsM22192b.getCanonicalName();
            AbstractC6405j.m14277e(canonicalName, "getCanonicalName(...)");
            AbstractC6405j.m14276d(enumConstants, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>");
            return new C9350y(canonicalName, (Enum[]) enumConstants);
        }
        InterfaceC7696a[] interfaceC7696aArr = (InterfaceC7696a[]) Arrays.copyOf(args2, args2.length);
        C7699d c7699d = null;
        try {
            Field declaredField = clsM22192b.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Throwable unused) {
            obj = null;
        }
        InterfaceC7696a interfaceC7696aM18519f2 = obj == null ? null : m18519f(obj, (InterfaceC7696a[]) Arrays.copyOf(interfaceC7696aArr, interfaceC7696aArr.length));
        if (interfaceC7696aM18519f2 != null) {
            return interfaceC7696aM18519f2;
        }
        String canonicalName2 = clsM22192b.getCanonicalName();
        if (canonicalName2 == null || AbstractC12172v.m21694o(canonicalName2, "java.", false) || AbstractC12172v.m21694o(canonicalName2, "kotlin.", false)) {
            interfaceC7696a = null;
        } else {
            Field[] declaredFields = clsM22192b.getDeclaredFields();
            AbstractC6405j.m14277e(declaredFields, "getDeclaredFields(...)");
            int length = declaredFields.length;
            Field field2 = null;
            int i11 = 0;
            boolean z9 = false;
            while (true) {
                if (i11 >= length) {
                    if (!z9) {
                        break;
                    }
                    break;
                }
                Field field3 = declaredFields[i11];
                if (AbstractC6405j.m14274b(field3.getName(), "INSTANCE") && AbstractC6405j.m14274b(field3.getType(), clsM22192b) && Modifier.isStatic(field3.getModifiers())) {
                    if (!z9) {
                        z9 = true;
                        field2 = field3;
                    }
                }
                i11++;
                field2 = null;
                break;
            }
            if (field2 == null) {
                interfaceC7696a = null;
            } else {
                Object obj3 = field2.get(null);
                Method[] methods = clsM22192b.getMethods();
                AbstractC6405j.m14277e(methods, "getMethods(...)");
                int length2 = methods.length;
                Method method = null;
                int i12 = 0;
                boolean z11 = false;
                while (true) {
                    if (i12 >= length2) {
                        if (!z11) {
                            break;
                        }
                        break;
                    }
                    Method method2 = methods[i12];
                    if (AbstractC6405j.m14274b(method2.getName(), "serializer")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
                        if (parameterTypes.length == 0 && AbstractC6405j.m14274b(method2.getReturnType(), InterfaceC7696a.class)) {
                            if (!z11) {
                                z11 = true;
                                method = method2;
                            }
                        }
                    }
                    i12++;
                    method = null;
                    break;
                }
                if (method == null) {
                    interfaceC7696a = null;
                } else {
                    Object objInvoke = method.invoke(obj3, null);
                    if (objInvoke instanceof InterfaceC7696a) {
                        interfaceC7696a = (InterfaceC7696a) objInvoke;
                    } else {
                        interfaceC7696a = null;
                    }
                }
            }
        }
        if (interfaceC7696a != null) {
            return interfaceC7696a;
        }
        InterfaceC7696a[] interfaceC7696aArr2 = (InterfaceC7696a[]) Arrays.copyOf(args2, args2.length);
        Class<?>[] declaredClasses = clsM22192b.getDeclaredClasses();
        AbstractC6405j.m14277e(declaredClasses, "getDeclaredClasses(...)");
        int length3 = declaredClasses.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length3) {
                cls = null;
                break;
            }
            cls = declaredClasses[i13];
            if (cls.getAnnotation(InterfaceC9336t0.class) != null) {
                break;
            }
            i13++;
        }
        if (cls == null) {
            obj2 = null;
        } else {
            try {
                Field declaredField2 = clsM22192b.getDeclaredField(cls.getSimpleName());
                declaredField2.setAccessible(true);
                obj2 = declaredField2.get(null);
            } catch (Throwable unused2) {
                obj2 = null;
            }
        }
        if (obj2 == null || (interfaceC7696aM18519f = m18519f(obj2, (InterfaceC7696a[]) Arrays.copyOf(interfaceC7696aArr2, interfaceC7696aArr2.length))) == null) {
            try {
                Class<?>[] declaredClasses2 = clsM22192b.getDeclaredClasses();
                AbstractC6405j.m14277e(declaredClasses2, "getDeclaredClasses(...)");
                int length4 = declaredClasses2.length;
                Class<?> cls2 = null;
                int i14 = 0;
                boolean z12 = false;
                while (true) {
                    if (i14 < length4) {
                        Class<?> cls3 = declaredClasses2[i14];
                        if (cls3.getSimpleName().equals("$serializer")) {
                            if (!z12) {
                                z12 = true;
                                cls2 = cls3;
                            }
                        }
                        i14++;
                    } else if (!z12) {
                    }
                    cls2 = null;
                    break;
                }
                Object obj4 = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
                interfaceC7696aM18519f = obj4 instanceof InterfaceC7696a ? (InterfaceC7696a) obj4 : null;
            } catch (NoSuchFieldException unused3) {
            }
        }
        if (interfaceC7696aM18519f != null) {
            return interfaceC7696aM18519f;
        }
        if (clsM22192b.getAnnotation(InterfaceC7698c.class) == null) {
            InterfaceC7702g interfaceC7702g = (InterfaceC7702g) clsM22192b.getAnnotation(InterfaceC7702g.class);
            if (interfaceC7702g != null) {
                Class clsWith = interfaceC7702g.with();
                C6417v c6417v = AbstractC6416u.f28156a;
                if (c6417v.mo14287b(clsWith).equals(c6417v.mo14287b(C7699d.class))) {
                    c7699d = new C7699d(AbstractC12670uf.m22195e(clsM22192b));
                }
            }
        } else {
            c7699d = new C7699d(AbstractC12670uf.m22195e(clsM22192b));
        }
        return c7699d;
    }

    /* JADX INFO: renamed from: e */
    public static final int m18518e(InterfaceC8354g interfaceC8354g, InterfaceC8354g[] typeParams) {
        AbstractC6405j.m14278f(typeParams, "typeParams");
        int iHashCode = (interfaceC8354g.mo17473g().hashCode() * 31) + Arrays.hashCode(typeParams);
        int iMo17476j = interfaceC8354g.mo17476j();
        int i11 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iMo17476j > 0)) {
                break;
            }
            int i12 = iMo17476j - 1;
            int i13 = i11 * 31;
            String strMo17473g = interfaceC8354g.mo17479m(interfaceC8354g.mo17476j() - iMo17476j).mo17473g();
            if (strMo17473g != null) {
                iHashCode2 = strMo17473g.hashCode();
            }
            i11 = i13 + iHashCode2;
            iMo17476j = i12;
        }
        int iMo17476j2 = interfaceC8354g.mo17476j();
        int iHashCode3 = 1;
        while (true) {
            if (!(iMo17476j2 > 0)) {
                return (((iHashCode * 31) + i11) * 31) + iHashCode3;
            }
            int i14 = iMo17476j2 - 1;
            int i15 = iHashCode3 * 31;
            AbstractC11768j6 abstractC11768j6Mo17472f = interfaceC8354g.mo17479m(interfaceC8354g.mo17476j() - iMo17476j2).mo17472f();
            iHashCode3 = i15 + (abstractC11768j6Mo17472f != null ? abstractC11768j6Mo17472f.hashCode() : 0);
            iMo17476j2 = i14;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC7696a m18519f(Object obj, InterfaceC7696a... interfaceC7696aArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (interfaceC7696aArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = interfaceC7696aArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i11 = 0; i11 < length; i11++) {
                    clsArr2[i11] = InterfaceC7696a.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(interfaceC7696aArr, interfaceC7696aArr.length));
            if (objInvoke instanceof InterfaceC7696a) {
                return (InterfaceC7696a) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                throw e2;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e2.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m18520g(KClass kClass) {
        AbstractC6405j.m14278f(kClass, "<this>");
        return AbstractC12670uf.m22192b(kClass).isInterface();
    }

    /* JADX INFO: renamed from: h */
    public static final KClass m18521h(InterfaceC5857u interfaceC5857u) {
        InterfaceC5836d interfaceC5836dMo13406e = interfaceC5857u.mo13406e();
        if (interfaceC5836dMo13406e instanceof KClass) {
            return (KClass) interfaceC5836dMo13406e;
        }
        if (!(interfaceC5836dMo13406e instanceof InterfaceC5858v)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + interfaceC5836dMo13406e);
        }
        throw new IllegalArgumentException("Captured type parameter " + interfaceC5836dMo13406e + " from generic non-reified function. Such functionality cannot be supported because " + interfaceC5836dMo13406e + " is erased, either specify serializer explicitly or make calling function inline with reified " + interfaceC5836dMo13406e + '.');
    }

    /* JADX INFO: renamed from: i */
    public static final void m18522i(int i11, int i12, InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i13 = (~i11) & i12;
        for (int i14 = 0; i14 < 32; i14++) {
            if ((i13 & 1) != 0) {
                arrayList.add(descriptor.mo17477k(i14));
            }
            i13 >>>= 1;
        }
        String serialName = descriptor.mo17473g();
        AbstractC6405j.m14278f(serialName, "serialName");
        throw new C7697b(arrayList, arrayList.size() == 1 ? AbstractC0073a.m168t(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", serialName, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }

    /* JADX INFO: renamed from: j */
    public static final void m18523j(String str, KClass baseClass) {
        String string;
        AbstractC6405j.m14278f(baseClass, "baseClass");
        String str2 = "in the polymorphic scope of '" + baseClass.mo14268k() + '\'';
        if (str == null) {
            string = AbstractC0073a.m155g('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbM17555p = AbstractC8471a.m17555p("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            AbstractC0073a.m146B(sbM17555p, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbM17555p.append(baseClass.mo14268k());
            sbM17555p.append("' has to be sealed and '@Serializable'.");
            string = sbM17555p.toString();
        }
        throw new C7703h(string);
    }
}
