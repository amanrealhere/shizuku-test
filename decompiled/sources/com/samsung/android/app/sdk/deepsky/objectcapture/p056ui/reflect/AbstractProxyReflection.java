package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.reflect;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import p422rc.C8948b;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractProxyReflection {
    protected static final String TAG = "ObjectCaptureReflection";
    protected Class<?> mBaseClass;
    protected String mClassName;
    protected Object mProxyInstance;

    public class InvocationHooker implements InvocationHandler {
        public InvocationHooker() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            return AbstractProxyReflection.this.invokeInternal(obj, method, objArr);
        }
    }

    public AbstractProxyReflection(String str) {
        this(str, new Class[0], new Object[0]);
    }

    public Class<?> getClassType() {
        return this.mBaseClass;
    }

    public Object getProxyInstance() {
        return this.mProxyInstance;
    }

    public Object invokeInternal(Object obj, Method method, Object[] objArr) {
        try {
            Map map = C8948b.f37240g;
            try {
                return obj.getClass().getMethod(C8948b.m18250c(method), method.getParameterTypes()).invoke(obj, objArr);
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Throwable th2) {
            Log.e(TAG, th2.toString());
            return null;
        }
    }

    public AbstractProxyReflection(String str, Class<?>[] clsArr, Object[] objArr) {
        this.mBaseClass = null;
        this.mProxyInstance = null;
        this.mClassName = str;
        try {
            this.mBaseClass = Class.forName(str);
        } catch (ClassNotFoundException e2) {
            Log.e(TAG, " Unable to instantiate class " + e2);
        }
        Class<?> cls = this.mBaseClass;
        if (cls == null) {
            Log.d(TAG, "There's no " + this.mClassName);
            return;
        }
        try {
            this.mProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{this.mBaseClass}, new InvocationHooker());
        } catch (Exception e11) {
            try {
                C8948b c8948b = new C8948b(this.mBaseClass);
                c8948b.f37247d = clsArr;
                c8948b.f37248e = objArr;
                c8948b.f37246c = new InvocationHooker();
                this.mProxyInstance = c8948b.m18251a();
            } catch (IOException e12) {
                Log.e(TAG, "Occur IOException during build proxy instance : " + e12);
                Log.e(TAG, e11.toString());
            }
        }
    }
}
