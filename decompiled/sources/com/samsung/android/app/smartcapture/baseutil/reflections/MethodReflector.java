package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class MethodReflector {
    /* JADX INFO: renamed from: a */
    public static Object m6576a(String str, String str2, Class[] clsArr, Object... objArr) {
        Class<?> cls;
        Method method;
        if (TextUtils.isEmpty(str)) {
            cls = null;
        } else {
            try {
                cls = Class.forName(str);
            } catch (ClassNotFoundException unused) {
                Log.e("RefUtils", str.concat(" getClass ClassNotFoundException"));
                cls = null;
            }
        }
        try {
            method = cls.getMethod(str2, clsArr);
        } catch (NoSuchMethodException unused2) {
            Log.e("RefUtils", str2.concat(" getMethod NoSuchMethodException"));
            method = null;
        }
        if (method == null) {
            Log.e("RefUtils", "method is null");
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, objArr);
            Log.e("RefUtils", method.getName() + " is called / return type: " + method.getReturnType().getSimpleName());
            if (objInvoke != null) {
                Log.e("RefUtils", "result: " + objInvoke.getClass());
            } else {
                Log.e("RefUtils", "result is null");
            }
            return objInvoke;
        } catch (IllegalAccessException unused3) {
            Log.e("RefUtils", method.getName() + " invoke IllegalAccessException");
            return null;
        } catch (NullPointerException unused4) {
            Log.e("RefUtils", method.getName() + " invoke NullPointerException");
            return null;
        } catch (InvocationTargetException unused5) {
            Log.e("RefUtils", method.getName() + " invoke InvocationTargetException");
            return null;
        }
    }
}
