package p475ub;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p578y9.AbstractC12315b1;
import p578y9.AbstractC12508lf;

/* JADX INFO: renamed from: ub.o */
/* JADX INFO: loaded from: classes.dex */
public final class C10354o {

    /* JADX INFO: renamed from: e */
    public static final WeakHashMap f41520e = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final boolean f41521a;

    /* JADX INFO: renamed from: b */
    public final Field f41522b;

    /* JADX INFO: renamed from: c */
    public final Method[] f41523c;

    /* JADX INFO: renamed from: d */
    public final String f41524d;

    public C10354o(Field field, String str) {
        this.f41522b = field;
        this.f41524d = str == null ? null : str.intern();
        this.f41521a = AbstractC10347h.m19610d(field.getType());
        ArrayList arrayList = new ArrayList();
        for (Method method : field.getDeclaringClass().getDeclaredMethods()) {
            if (AbstractC12508lf.m22025b(method.getName()).equals("set" + AbstractC12508lf.m22025b(field.getName())) && method.getParameterTypes().length == 1) {
                arrayList.add(method);
            }
        }
        this.f41523c = (Method[]) arrayList.toArray(new Method[0]);
    }

    /* JADX INFO: renamed from: a */
    public static Object m19619a(Object obj, Field field) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C10354o m19620b(Enum r5) {
        try {
            C10354o c10354oM19621c = m19621c(r5.getClass().getField(r5.name()));
            AbstractC12315b1.m21845a(c10354oM19621c != null, "enum constant missing @Value or @NullValue annotation: %s", r5);
            return c10354oM19621c;
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C10354o m19621c(Field field) {
        String strValue = null;
        if (field == null) {
            return null;
        }
        WeakHashMap weakHashMap = f41520e;
        synchronized (weakHashMap) {
            try {
                C10354o c10354o = (C10354o) weakHashMap.get(field);
                boolean zIsEnumConstant = field.isEnumConstant();
                if (c10354o == null && (zIsEnumConstant || !Modifier.isStatic(field.getModifiers()))) {
                    if (zIsEnumConstant) {
                        InterfaceC10341b0 interfaceC10341b0 = (InterfaceC10341b0) field.getAnnotation(InterfaceC10341b0.class);
                        if (interfaceC10341b0 != null) {
                            strValue = interfaceC10341b0.value();
                        } else if (((InterfaceC10362w) field.getAnnotation(InterfaceC10362w.class)) == null) {
                            return null;
                        }
                    } else {
                        InterfaceC10359t interfaceC10359t = (InterfaceC10359t) field.getAnnotation(InterfaceC10359t.class);
                        if (interfaceC10359t == null) {
                            return null;
                        }
                        strValue = interfaceC10359t.value();
                        field.setAccessible(true);
                    }
                    if ("##default".equals(strValue)) {
                        strValue = field.getName();
                    }
                    c10354o = new C10354o(field, strValue);
                    weakHashMap.put(field, c10354o);
                }
                return c10354o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19622d(Field field, Object obj, Object obj2) {
        if (!Modifier.isFinal(field.getModifiers())) {
            try {
                field.set(obj, obj2);
                return;
            } catch (IllegalAccessException e2) {
                throw new IllegalArgumentException(e2);
            } catch (SecurityException e11) {
                throw new IllegalArgumentException(e11);
            }
        }
        Object objM19619a = m19619a(obj, field);
        if (obj2 == null) {
            if (objM19619a == null) {
                return;
            }
        } else if (obj2.equals(objM19619a)) {
            return;
        }
        throw new IllegalArgumentException("expected final value <" + objM19619a + "> but was <" + obj2 + "> on " + field.getName() + " field in " + obj.getClass().getName());
    }

    /* JADX INFO: renamed from: e */
    public final void m19623e(Object obj, Object obj2) {
        Method[] methodArr = this.f41523c;
        if (methodArr.length > 0) {
            for (Method method : methodArr) {
                if (obj2 == null || method.getParameterTypes()[0].isAssignableFrom(obj2.getClass())) {
                    try {
                        method.invoke(obj, obj2);
                        return;
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                        continue;
                    }
                }
            }
        }
        m19622d(this.f41522b, obj, obj2);
    }
}
