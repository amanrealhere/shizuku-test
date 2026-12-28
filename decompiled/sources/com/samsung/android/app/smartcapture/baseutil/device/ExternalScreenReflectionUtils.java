package com.samsung.android.app.smartcapture.baseutil.device;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/device/ExternalScreenReflectionUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ExternalScreenReflectionUtils {
    static {
        new ExternalScreenReflectionUtils();
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("ExternalScreenReflectionUtils");
    }

    private ExternalScreenReflectionUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final Constructor m6365a(Class... clsArr) {
        try {
            return Class.forName("com.android.internal.policy.PhoneWindow").getConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (Exception e2) {
            e2.printStackTrace();
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Field m6366b(String str, Class cls) {
        Field fieldM6366b;
        try {
            return cls.getDeclaredField(str);
        } catch (Exception unused) {
            Class superclass = cls.getSuperclass();
            if (superclass == null || (fieldM6366b = m6366b(str, superclass)) == null) {
                return null;
            }
            return fieldM6366b;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6367c(Object instance, String str, Class[] clsArr, Object... objArr) {
        AbstractC6405j.m14278f(instance, "instance");
        try {
            Method methodM6368d = m6368d(instance.getClass(), str, clsArr);
            if (methodM6368d == null) {
                return;
            }
            methodM6368d.setAccessible(true);
            methodM6368d.invoke(instance, objArr);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Method m6368d(Class cls, String str, Class[] clsArr) {
        Method methodM6368d;
        try {
            return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (Exception unused) {
            Class superclass = cls.getSuperclass();
            if (superclass == null || (methodM6368d = m6368d(superclass, str, clsArr)) == null) {
                return null;
            }
            return methodM6368d;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m6369e(Object obj, String str, Object targetObject) {
        AbstractC6405j.m14278f(targetObject, "targetObject");
        Field fieldM6366b = m6366b(str, obj.getClass());
        if (fieldM6366b != null) {
            fieldM6366b.setAccessible(true);
            fieldM6366b.set(obj, targetObject);
        }
    }
}
