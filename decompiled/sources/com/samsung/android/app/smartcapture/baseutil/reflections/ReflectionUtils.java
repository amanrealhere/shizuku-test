package com.samsung.android.app.smartcapture.baseutil.reflections;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReflectionUtils {
    /* JADX INFO: renamed from: a */
    public static Object m6592a(Object obj, String str, String str2, Class[] clsArr, Object... objArr) throws NoSuchMethodException {
        Method method;
        Class<?> cls = obj == null ? Class.forName(str) : obj.getClass();
        try {
            method = cls.getMethod(str2, clsArr);
        } catch (NoSuchMethodException unused) {
            Method[] methods = cls.getMethods();
            int length = methods.length;
            int i11 = 0;
            loop0: while (true) {
                if (i11 >= length) {
                    method = null;
                    break;
                }
                Method method2 = methods[i11];
                if (str2.equals(method2.getName())) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    if (parameterTypes.length == objArr.length) {
                        int i12 = 0;
                        while (true) {
                            if (i12 >= parameterTypes.length) {
                                method = method2;
                                break loop0;
                            }
                            if (!parameterTypes[i12].isPrimitive()) {
                                Object obj2 = objArr[i12];
                                if (obj2 != null && !parameterTypes[i12].isInstance(obj2)) {
                                    break;
                                }
                                i12++;
                            } else {
                                if (!parameterTypes[i12].getName().equals(clsArr[i12].getName())) {
                                    break;
                                }
                                i12++;
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i11++;
            }
        }
        if (method != null) {
            return method.invoke(obj, objArr);
        }
        throw new NoSuchMethodException("Could not find " + cls.getName() + "." + str2 + "() method");
    }

    /* JADX INFO: renamed from: b */
    public static Object m6593b(Object obj, String str, String str2, Object... objArr) {
        Class<?> cls;
        Class[] clsArr = new Class[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj2 = objArr[i11];
            if (obj2 instanceof Integer) {
                cls = Integer.TYPE;
            } else if (obj2 instanceof Long) {
                cls = Long.TYPE;
            } else if (obj2 instanceof Short) {
                cls = Short.TYPE;
            } else if (obj2 instanceof Byte) {
                cls = Byte.TYPE;
            } else if (obj2 instanceof Character) {
                cls = Character.TYPE;
            } else if (obj2 instanceof Boolean) {
                cls = Boolean.TYPE;
            } else if (obj2 instanceof Float) {
                cls = Float.TYPE;
            } else {
                cls = obj2 instanceof Double ? Double.TYPE : obj2.getClass();
            }
            clsArr[i11] = cls;
        }
        return m6592a(obj, str, str2, clsArr, objArr);
    }
}
