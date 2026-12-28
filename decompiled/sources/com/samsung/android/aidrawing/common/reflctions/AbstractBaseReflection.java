package com.samsung.android.aidrawing.common.reflctions;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBaseReflection {

    /* JADX INFO: renamed from: a */
    public final Class f8669a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f8670b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f8671c = new ArrayList();

    public AbstractBaseReflection() {
        Class<?> cls = null;
        this.f8669a = null;
        new HashMap();
        String strMo4856b = mo4856b();
        try {
            cls = Class.forName(strMo4856b);
        } catch (ClassNotFoundException e2) {
            Log.e(strMo4856b, " Unable to load class " + e2);
        }
        this.f8669a = cls;
        if (cls == null) {
            Log.d("AbstractBaseReflection", "There's no class.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4855a(String str, Method method) {
        synchronized (this.f8670b) {
            this.f8670b.add(str);
            this.f8671c.add(method);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo4856b();

    /* JADX INFO: renamed from: c */
    public final Object m4857c(Object obj, String str, Class[] clsArr, Object... objArr) {
        if (str.isEmpty()) {
            Log.d(mo4856b(), "Cannot invoke ".concat(str));
            return null;
        }
        Method methodM4858d = m4858d(str, clsArr);
        if (methodM4858d == null) {
            Log.d(mo4856b(), "Cannot invoke there's no method reflection : ".concat(str));
            return null;
        }
        try {
            return methodM4858d.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            Log.e(mo4856b(), " IllegalAccessException encountered invoking " + str + e2);
            return null;
        } catch (InvocationTargetException e11) {
            Log.e("AbstractBaseReflection", " invokeNormalMethod : e=" + e11);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final Method m4858d(String str, Class[] clsArr) {
        String string;
        Object obj;
        if (clsArr == null) {
            string = str;
        } else {
            StringBuilder sbM170v = AbstractC0073a.m170v(str);
            for (Class cls : clsArr) {
                if (cls != null) {
                    sbM170v.append(cls.getName());
                }
            }
            string = sbM170v.toString();
        }
        synchronized (this.f8670b) {
            try {
                if (string != null) {
                    int size = this.f8670b.size();
                    int i11 = 0;
                    loop0: while (true) {
                        if (i11 < size) {
                            String str2 = (String) this.f8670b.get(i11);
                            int length = str2.length();
                            if (length == string.length()) {
                                int i12 = length - 1;
                                char[] charArray = str2.toCharArray();
                                char[] charArray2 = string.toCharArray();
                                for (int i13 = 0; i13 < length; i13++) {
                                    char c11 = charArray[i13];
                                    if ((charArray2[i13] & c11) != c11) {
                                        break;
                                    }
                                    if (i13 == i12) {
                                        obj = this.f8671c.get(i11);
                                        break loop0;
                                    }
                                }
                            }
                            i11++;
                        }
                    }
                }
                obj = null;
                break;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj != null) {
            return (Method) obj;
        }
        if (this.f8669a != null && !str.isEmpty()) {
            if (clsArr == null) {
                clsArr = new Class[0];
            }
            try {
                try {
                    Method method = this.f8669a.getMethod(str, clsArr);
                    m4855a(string, method);
                    return method;
                } catch (NoSuchMethodException e2) {
                    Log.e(mo4856b(), " No method " + e2);
                }
            } catch (NoSuchMethodException unused) {
                Method declaredMethod = this.f8669a.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                m4855a(string, declaredMethod);
                return declaredMethod;
            }
        }
        return null;
    }
}
