package p545x9;

import android.media.AudioManager;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: x9.m6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11804m6 {
    /* JADX INFO: renamed from: a */
    public static Object m21102a(Object obj, Field field) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Constructor m21103b(String str, Class... clsArr) {
        try {
            return Class.forName(str).getDeclaredConstructor(clsArr);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Field m21104c(String str, Class cls) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                try {
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused) {
                    return declaredField;
                }
            }
            return declaredField;
        } catch (NoSuchFieldException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Method m21105d(Class cls, String str, Class... clsArr) {
        Method declaredMethod = null;
        if (cls != null) {
            try {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
            }
            return declaredMethod;
        }
        Log.d("SeslBaseReflector", "classT = " + cls + ", methodName = " + str);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static Method m21106e(String str, String str2, Class... clsArr) {
        Class<?> cls;
        Method declaredMethod = null;
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                declaredMethod = cls.getDeclaredMethod(str2, clsArr);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                }
            } catch (NoSuchMethodException unused2) {
            }
        }
        return declaredMethod;
    }

    /* JADX INFO: renamed from: f */
    public static Field m21107f(String str) {
        try {
            return AudioManager.class.getField(str);
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static Method m21108g(String str, String str2, Class... clsArr) {
        Class<?> cls;
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return cls.getMethod(str2, clsArr);
            } catch (NoSuchMethodException unused2) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static Object m21109h(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            return null;
        }
    }
}
