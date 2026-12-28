package com.samsung.android.app.smartcapture.baseutil.reflections;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBaseReflection {

    /* JADX INFO: renamed from: a */
    public Class f13328a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f13329b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f13330c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final HashMap f13331d = new HashMap();

    public AbstractBaseReflection() {
        this.f13328a = null;
        Class clsM6565c = m6565c(mo6567b());
        this.f13328a = clsM6565c;
        if (clsM6565c == null) {
            Log.m6501a("AbstractBaseReflection", "There's no class.");
        } else {
            mo6571g();
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class m6565c(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            Log.m6502b("AbstractBaseReflection", str + " Unable to load class " + e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6566a(String str, AccessibleObject accessibleObject) {
        synchronized (this.f13329b) {
            this.f13329b.add(str);
            this.f13330c.add(accessibleObject);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo6567b();

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    /* JADX INFO: renamed from: d */
    public final Object m6568d(Object obj, String str) {
        Field declaredField;
        if (obj == null || str.isEmpty()) {
            Log.m6501a("android.view.ViewTreeObserver$InternalInsetsInfo", "Cannot get value : ".concat(str));
            return null;
        }
        if (str.isEmpty()) {
            declaredField = null;
        } else {
            String strConcat = "FIELD_".concat(str);
            Object objM6569e = m6569e(strConcat);
            if (objM6569e != null) {
                declaredField = (Field) objM6569e;
            } else {
                Class cls = this.f13328a;
                if (cls == null) {
                    declaredField = null;
                } else {
                    try {
                        declaredField = cls.getField(str);
                        try {
                            m6566a(strConcat, declaredField);
                        } catch (NoSuchFieldException unused) {
                            try {
                                declaredField = this.f13328a.getDeclaredField(str);
                                declaredField.setAccessible(true);
                                m6566a(strConcat, declaredField);
                            } catch (NoSuchFieldException e2) {
                                Log.m6502b("AbstractBaseReflection", "android.view.ViewTreeObserver$InternalInsetsInfo No field " + e2);
                            }
                        }
                    } catch (NoSuchFieldException unused2) {
                        declaredField = null;
                    }
                }
            }
        }
        if (declaredField == null) {
            Log.m6501a("android.view.ViewTreeObserver$InternalInsetsInfo", "Cannot get value : ".concat(str));
            return null;
        }
        try {
            return declaredField.get(obj);
        } catch (IllegalAccessException e11) {
            Log.m6502b("AbstractBaseReflection", "android.view.ViewTreeObserver$InternalInsetsInfo IllegalAccessException encountered get " + str + e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m6569e(String str) {
        synchronized (this.f13329b) {
            try {
                if (str == null) {
                    return null;
                }
                int size = this.f13329b.size();
                for (int i11 = 0; i11 < size; i11++) {
                    String str2 = (String) this.f13329b.get(i11);
                    int length = str2.length();
                    if (length == str.length()) {
                        int i12 = length - 1;
                        char[] charArray = str2.toCharArray();
                        char[] charArray2 = str.toCharArray();
                        for (int i13 = 0; i13 < length; i13++) {
                            char c11 = charArray[i13];
                            if ((charArray2[i13] & c11) != c11) {
                                break;
                            }
                            if (i13 == i12) {
                                return this.f13330c.get(i11);
                            }
                        }
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final Object m6570f(Object obj, String str, Class[] clsArr, Object... objArr) {
        String string;
        Method declaredMethod;
        if (obj == null) {
            Log.m6501a(mo6567b(), "Cannot invoke ".concat(str));
            return null;
        }
        if (str.isEmpty()) {
            Log.m6501a(mo6567b(), "Cannot invoke ".concat(str));
            return null;
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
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
        Object objM6569e = m6569e(string);
        if (objM6569e != null) {
            declaredMethod = (Method) objM6569e;
        } else if (this.f13328a == null || str.isEmpty()) {
            declaredMethod = null;
        } else {
            if (clsArr == null) {
                clsArr = new Class[0];
            }
            try {
                try {
                    declaredMethod = this.f13328a.getMethod(str, clsArr);
                    m6566a(string, declaredMethod);
                } catch (NoSuchMethodException e2) {
                    Log.m6502b("AbstractBaseReflection", mo6567b() + " No method " + e2);
                    declaredMethod = null;
                }
            } catch (NoSuchMethodException unused) {
                declaredMethod = this.f13328a.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                m6566a(string, declaredMethod);
            }
        }
        if (declaredMethod == null) {
            Log.m6501a(mo6567b(), "Cannot invoke there's no method reflection : ".concat(str));
            return null;
        }
        try {
            return declaredMethod.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            Log.m6502b("AbstractBaseReflection", mo6567b() + " IllegalAccessException encountered invoking " + str + e11);
            return null;
        } catch (InvocationTargetException e12) {
            Log.m6502b("AbstractBaseReflection", mo6567b() + " InvocationTargetException encountered invoking " + str + e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo6571g() {
    }
}
