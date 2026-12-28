package com.samsung.android.app.smartcapture.baseutil.reflections;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Objects;
import p380pz.C8360a;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractProxyReflection {

    /* JADX INFO: renamed from: a */
    public String f13332a;

    /* JADX INFO: renamed from: b */
    public Class f13333b;

    /* JADX INFO: renamed from: c */
    public Object f13334c;

    public class InvocationHooker implements InvocationHandler {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ViewTreeObserverOnComputeInternalInsetsListenerReflection f13335g;

        public InvocationHooker(ViewTreeObserverOnComputeInternalInsetsListenerReflection viewTreeObserverOnComputeInternalInsetsListenerReflection) {
            this.f13335g = viewTreeObserverOnComputeInternalInsetsListenerReflection;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            boolean zEquals = "hashCode".equals(method.getName());
            ViewTreeObserverOnComputeInternalInsetsListenerReflection viewTreeObserverOnComputeInternalInsetsListenerReflection = this.f13335g;
            if (!zEquals) {
                if ("equals".equals(method.getName())) {
                    Log.m6501a("AbstractProxyReflection", "Equals method ");
                    return Boolean.TRUE;
                }
                if (!"onComputeInternalInsets".equals(method.getName())) {
                    return null;
                }
                viewTreeObserverOnComputeInternalInsetsListenerReflection.mo6601a(objArr[0]);
                return null;
            }
            Log.m6504d("AbstractProxyReflection", "Create reflection hash code : " + viewTreeObserverOnComputeInternalInsetsListenerReflection.f13332a);
            Object obj2 = viewTreeObserverOnComputeInternalInsetsListenerReflection.f13334c;
            String[] strArr = new String[0];
            ThreadLocal threadLocal = C8360a.f35411c;
            Objects.requireNonNull(obj2, "object");
            C8360a c8360a = new C8360a();
            Class<?> superclass = obj2.getClass();
            C8360a.m17482b(obj2, superclass, c8360a, strArr);
            while (superclass.getSuperclass() != null) {
                superclass = superclass.getSuperclass();
                C8360a.m17482b(obj2, superclass, c8360a, strArr);
            }
            return Integer.valueOf(c8360a.f35413b);
        }
    }
}
