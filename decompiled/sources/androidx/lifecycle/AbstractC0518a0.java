package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: androidx.lifecycle.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0518a0 {

    /* JADX INFO: renamed from: a */
    public static final HashMap f2113a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final HashMap f2114b = new HashMap();

    /* JADX INFO: renamed from: a */
    public static void m1484a(Constructor constructor, InterfaceC0569w interfaceC0569w) {
        try {
            AbstractC6405j.m14277e(constructor.newInstance(interfaceC0569w), "{\n            constructo…tance(`object`)\n        }");
            throw new ClassCastException();
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x0122  */
    /* JADX WARN: Code duplicated, block: B:68:0x0126  */
    /* JADX WARN: Code duplicated, block: B:71:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    /* JADX WARN: Code duplicated, block: B:86:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0145 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static int m1485b(Class cls) {
        Constructor<?> declaredConstructor;
        boolean zBooleanValue;
        Class<?>[] interfaces;
        int i11;
        boolean z9;
        HashMap map = f2113a;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i12 = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r5 = cls.getPackage();
                String name = cls.getCanonicalName();
                String fullPackage = r5 != null ? r5.getName() : "";
                AbstractC6405j.m14277e(fullPackage, "fullPackage");
                if (fullPackage.length() != 0) {
                    AbstractC6405j.m14277e(name, "name");
                    name = name.substring(fullPackage.length() + 1);
                    AbstractC6405j.m14277e(name, "this as java.lang.String).substring(startIndex)");
                }
                AbstractC6405j.m14277e(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String strConcat = AbstractC12172v.m21691l(name, ".", "_", false).concat("_LifecycleAdapter");
                if (fullPackage.length() != 0) {
                    strConcat = fullPackage + '.' + strConcat;
                }
                declaredConstructor = Class.forName(strConcat).getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                declaredConstructor = null;
            } catch (NoSuchMethodException e2) {
                throw new RuntimeException(e2);
            }
            HashMap map2 = f2114b;
            if (declaredConstructor != null) {
                map2.put(cls, AbstractC7333p.m15779i(declaredConstructor));
            } else {
                C0526d c0526d = C0526d.f2127c;
                HashMap map3 = c0526d.f2129b;
                Boolean bool = (Boolean) map3.get(cls);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                map3.put(cls, Boolean.FALSE);
                                zBooleanValue = false;
                                break;
                            }
                            if (((InterfaceC0539h0) declaredMethods[i13].getAnnotation(InterfaceC0539h0.class)) != null) {
                                c0526d.m1494a(cls, declaredMethods);
                                zBooleanValue = true;
                                break;
                            }
                            i13++;
                        }
                    } catch (NoClassDefFoundError e11) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e11);
                    }
                }
                if (!zBooleanValue) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && InterfaceC0569w.class.isAssignableFrom(superclass)) {
                        AbstractC6405j.m14277e(superclass, "superclass");
                        if (m1485b(superclass) != 1) {
                            Object obj = map2.get(superclass);
                            AbstractC6405j.m14275c(obj);
                            arrayList = new ArrayList((Collection) obj);
                            interfaces = cls.getInterfaces();
                            AbstractC6405j.m14277e(interfaces, "klass.interfaces");
                            for (Class<?> intrface : interfaces) {
                                if (intrface == null && InterfaceC0569w.class.isAssignableFrom(intrface)) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (!z9) {
                                    AbstractC6405j.m14277e(intrface, "intrface");
                                    if (m1485b(intrface) == 1) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        Object obj2 = map2.get(intrface);
                                        AbstractC6405j.m14275c(obj2);
                                        arrayList.addAll((Collection) obj2);
                                    }
                                }
                            }
                            if (arrayList != null) {
                                map2.put(cls, arrayList);
                            }
                        }
                    } else {
                        interfaces = cls.getInterfaces();
                        AbstractC6405j.m14277e(interfaces, "klass.interfaces");
                        while (i11 < r8) {
                            if (intrface == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (!z9) {
                                AbstractC6405j.m14277e(intrface, "intrface");
                                if (m1485b(intrface) == 1) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    Object obj3 = map2.get(intrface);
                                    AbstractC6405j.m14275c(obj3);
                                    arrayList.addAll((Collection) obj3);
                                }
                            }
                        }
                        if (arrayList != null) {
                            map2.put(cls, arrayList);
                        }
                    }
                }
            }
            i12 = 2;
        }
        map.put(cls, Integer.valueOf(i12));
        return i12;
    }
}
