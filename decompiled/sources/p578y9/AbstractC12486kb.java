package p578y9;

import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.kb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12486kb {
    /* JADX INFO: renamed from: a */
    public static void m21994a(View view, Object obj) {
        Method methodM21106e = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "hidden_build", new Class[0]);
        if (methodM21106e != null) {
            methodM21106e.setAccessible(true);
            AbstractC12522mb.m22034e(view, AbstractC11804m6.m21109h(obj, methodM21106e, new Object[0]));
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m21995b(int i11) {
        Constructor constructorM21103b = AbstractC11804m6.m21103b("android.view.SemBlurInfo$Builder", Integer.TYPE);
        if (constructorM21103b == null) {
            return null;
        }
        try {
            return constructorM21103b.newInstance(Integer.valueOf(i11));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21996c(Object obj, float f11, float f12, float f13, float f14, float f15, float f16) {
        Class cls = Float.TYPE;
        Method methodM21106e = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "setColorCurve", cls, cls, cls, cls, cls, cls);
        if (methodM21106e != null) {
            methodM21106e.setAccessible(true);
            AbstractC11804m6.m21109h(obj, methodM21106e, Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15), Float.valueOf(f16));
        }
    }
}
