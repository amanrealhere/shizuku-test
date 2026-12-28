package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class ClassReflector {

    /* JADX INFO: renamed from: a */
    public final Object f13336a;

    /* JADX INFO: renamed from: b */
    public final Class f13337b;

    public ClassReflector(Object obj) {
        Class<?> cls;
        Constructor<?> declaredConstructor;
        if (TextUtils.isEmpty("android.view.IWindowManager")) {
            cls = null;
        } else {
            try {
                cls = Class.forName("android.view.IWindowManager");
            } catch (ClassNotFoundException unused) {
                Log.e("ClassReflector", "android.view.IWindowManager getClass ClassNotFoundException");
                cls = null;
            }
        }
        this.f13337b = cls;
        if (obj == null) {
            if (cls == null) {
                declaredConstructor = null;
            } else {
                try {
                    declaredConstructor = cls.getDeclaredConstructor(null);
                } catch (NoSuchMethodException unused2) {
                    Log.e("ClassReflector", cls + " getConstructor NoSuchMethodException");
                    declaredConstructor = null;
                }
            }
            if (declaredConstructor == null) {
                obj = null;
            } else {
                try {
                    obj = declaredConstructor.newInstance(null);
                } catch (IllegalAccessException e2) {
                    Log.e("ClassReflector", e2.toString());
                    obj = null;
                } catch (IllegalArgumentException e11) {
                    Log.e("ClassReflector", e11.toString());
                    obj = null;
                } catch (InstantiationException e12) {
                    Log.e("ClassReflector", e12.toString(), new RuntimeException());
                    obj = null;
                } catch (InvocationTargetException e13) {
                    Log.e("ClassReflector", e13.toString());
                    obj = null;
                }
            }
        }
        this.f13336a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x005c A[Catch: InvocationTargetException -> 0x0071, IllegalAccessException -> 0x0079, TryCatch #3 {IllegalAccessException -> 0x0079, InvocationTargetException -> 0x0071, blocks: (B:15:0x0033, B:17:0x005c, B:21:0x0073), top: B:28:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[Catch: InvocationTargetException -> 0x0071, IllegalAccessException -> 0x0079, TRY_LEAVE, TryCatch #3 {IllegalAccessException -> 0x0079, InvocationTargetException -> 0x0071, blocks: (B:15:0x0033, B:17:0x005c, B:21:0x0073), top: B:28:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x005c, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final Object m6572a(String str, Class[] clsArr, Object... objArr) {
        Method method;
        Object obj;
        Object objInvoke;
        Class cls = this.f13337b;
        if (cls != null) {
            try {
                method = cls.getMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
                Log.e("RefUtils", str.concat(" getMethod NoSuchMethodException"));
                method = null;
            }
            if (method == null) {
                Log.e("RefUtils", "method is null");
                return null;
            }
            obj = this.f13336a;
            if (obj == null) {
                Log.e("RefUtils", "callerInstance is null");
                return null;
            }
            try {
                objInvoke = method.invoke(obj, objArr);
                Log.e("RefUtils", method.getName() + " is called / return type: " + method.getReturnType().getSimpleName());
                if (objInvoke != null) {
                    Log.e("RefUtils", "result: " + objInvoke.getClass());
                } else {
                    Log.e("RefUtils", "result is null");
                }
                return objInvoke;
            } catch (IllegalAccessException unused2) {
                Log.e("RefUtils", method.getName() + " invoke IllegalAccessException");
                return null;
            } catch (InvocationTargetException e2) {
                Log.e("RefUtils", method.getName() + " invoke InvocationTargetException");
                e2.printStackTrace();
                return null;
            }
        }
        Log.e("RefUtils", "getMethod() className is null");
        method = null;
        if (method == null) {
            Log.e("RefUtils", "method is null");
            return null;
        }
        obj = this.f13336a;
        if (obj == null) {
            Log.e("RefUtils", "callerInstance is null");
            return null;
        }
        objInvoke = method.invoke(obj, objArr);
        Log.e("RefUtils", method.getName() + " is called / return type: " + method.getReturnType().getSimpleName());
        if (objInvoke != null) {
            Log.e("RefUtils", "result: " + objInvoke.getClass());
        } else {
            Log.e("RefUtils", "result is null");
        }
        return objInvoke;
    }
}
