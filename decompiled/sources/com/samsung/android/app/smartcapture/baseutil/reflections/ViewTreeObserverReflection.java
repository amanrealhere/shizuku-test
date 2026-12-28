package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.view.ViewTreeObserver;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ViewTreeObserverReflection extends AbstractBaseReflection {

    /* JADX INFO: renamed from: e */
    public Object f13345e;

    @Override // com.samsung.android.app.smartcapture.baseutil.reflections.AbstractBaseReflection
    /* JADX INFO: renamed from: b */
    public final String mo6567b() {
        return "android.view.ViewTreeObserver";
    }

    /* JADX INFO: renamed from: h */
    public final void m6602h(ViewTreeObserver viewTreeObserver, Object obj) {
        HashMap map = this.f13331d;
        Class clsM6565c = (Class) map.get("android.view.ViewTreeObserver$OnComputeInternalInsetsListener");
        if (clsM6565c == null && (clsM6565c = AbstractBaseReflection.m6565c("android.view.ViewTreeObserver$OnComputeInternalInsetsListener")) != null) {
            map.put("android.view.ViewTreeObserver$OnComputeInternalInsetsListener", clsM6565c);
        }
        this.f13345e = obj;
        m6570f(viewTreeObserver, "addOnComputeInternalInsetsListener", new Class[]{clsM6565c}, obj);
        Log.m6501a("ViewTreeObserverReflection", "addOnComputeInternalInsetsListener");
    }
}
