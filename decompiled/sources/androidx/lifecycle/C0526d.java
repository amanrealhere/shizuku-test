package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0526d {

    /* JADX INFO: renamed from: c */
    public static final C0526d f2127c = new C0526d();

    /* JADX INFO: renamed from: a */
    public final HashMap f2128a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f2129b = new HashMap();

    /* JADX INFO: renamed from: b */
    public static void m1493b(HashMap map, C0523c c0523c, EnumC0553o enumC0553o, Class cls) {
        EnumC0553o enumC0553o2 = (EnumC0553o) map.get(c0523c);
        if (enumC0553o2 == null || enumC0553o == enumC0553o2) {
            if (enumC0553o2 == null) {
                map.put(c0523c, enumC0553o);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0523c.f2123b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0553o2 + ", new value " + enumC0553o);
    }

    /* JADX INFO: renamed from: a */
    public final C0520b m1494a(Class cls, Method[] methodArr) {
        int i11;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f2128a;
        if (superclass != null) {
            C0520b c0520bM1494a = (C0520b) map2.get(superclass);
            if (c0520bM1494a == null) {
                c0520bM1494a = m1494a(superclass, null);
            }
            map.putAll(c0520bM1494a.f2120b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0520b c0520bM1494a2 = (C0520b) map2.get(cls2);
            if (c0520bM1494a2 == null) {
                c0520bM1494a2 = m1494a(cls2, null);
            }
            for (Map.Entry entry : c0520bM1494a2.f2120b.entrySet()) {
                m1493b(map, (C0523c) entry.getKey(), (EnumC0553o) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z9 = false;
        for (Method method : methodArr) {
            InterfaceC0539h0 interfaceC0539h0 = (InterfaceC0539h0) method.getAnnotation(InterfaceC0539h0.class);
            if (interfaceC0539h0 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i11 = 0;
                } else {
                    if (!LifecycleOwner.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i11 = 1;
                }
                EnumC0553o enumC0553oValue = interfaceC0539h0.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0553o.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0553oValue != EnumC0553o.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i11 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m1493b(map, new C0523c(method, i11), enumC0553oValue, cls);
                z9 = true;
            }
        }
        C0520b c0520b = new C0520b(map);
        map2.put(cls, c0520b);
        this.f2129b.put(cls, Boolean.valueOf(z9));
        return c0520b;
    }
}
