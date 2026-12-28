package com.samsung.android.app.smartcapture.baseutil.reflections;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.IOException;
import java.lang.reflect.Proxy;
import p422rc.C8948b;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewTreeObserverOnComputeInternalInsetsListenerReflection extends AbstractProxyReflection {
    public ViewTreeObserverOnComputeInternalInsetsListenerReflection() {
        Class[] clsArr = new Class[0];
        Object[] objArr = new Object[0];
        this.f13332a = null;
        this.f13333b = null;
        this.f13334c = null;
        Log.m6501a("AbstractProxyReflection", "AbstractProxyReflection 2");
        this.f13332a = "android.view.ViewTreeObserver$OnComputeInternalInsetsListener";
        try {
            this.f13333b = Class.forName("android.view.ViewTreeObserver$OnComputeInternalInsetsListener");
        } catch (ClassNotFoundException e2) {
            Log.m6502b("AbstractProxyReflection", " Unable to instantiate class " + e2);
        }
        Class cls = this.f13333b;
        if (cls == null) {
            Log.m6501a("AbstractProxyReflection", "There's no " + this.f13332a);
        } else {
            try {
                this.f13334c = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{this.f13333b}, new AbstractProxyReflection.InvocationHooker(this));
                Log.m6504d("AbstractProxyReflection", "Create proxy instance for interface : " + this.f13332a);
            } catch (Exception e11) {
                try {
                    C8948b c8948b = new C8948b(this.f13333b);
                    c8948b.f37247d = clsArr;
                    c8948b.f37248e = objArr;
                    c8948b.f37246c = new AbstractProxyReflection.InvocationHooker(this);
                    this.f13334c = c8948b.m18251a();
                    Log.m6504d("AbstractProxyReflection", "Create proxy instance for concrete class : " + this.f13332a);
                } catch (IOException e12) {
                    Log.m6502b("AbstractProxyReflection", "Occur IOException during build proxy instance : " + e12);
                    Log.m6502b("AbstractProxyReflection", e11.toString());
                }
            }
        }
        Log.m6501a("AbstractProxyReflection", "AbstractProxyReflection 1");
        Log.m6501a("AbstractProxyReflection", "super(ORIGINAL_CLASS_NAME);");
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo6601a(Object obj);
}
