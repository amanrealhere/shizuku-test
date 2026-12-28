package p609zb;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: zb.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13087n {

    /* JADX INFO: renamed from: a */
    public static final Object f48271a;

    static {
        Object objInvoke;
        Method method = null;
        try {
            objInvoke = Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (Throwable th2) {
            if (th2.getClass().getName().equals("java.lang.ThreadDeath")) {
                throw th2;
            }
            objInvoke = null;
        }
        f48271a = objInvoke;
        if (objInvoke != null) {
            try {
                Class.forName("sun.misc.JavaLangAccess", false, null).getMethod("getStackTraceElement", Throwable.class, Integer.TYPE);
            } catch (Throwable th3) {
                if (th3.getClass().getName().equals("java.lang.ThreadDeath")) {
                    throw th3;
                }
            }
        }
        if (objInvoke == null) {
            return;
        }
        try {
            try {
                method = Class.forName("sun.misc.JavaLangAccess", false, null).getMethod("getStackTraceDepth", Throwable.class);
            } catch (Throwable th4) {
                if (th4.getClass().getName().equals("java.lang.ThreadDeath")) {
                    throw th4;
                }
            }
            if (method == null) {
                return;
            }
            method.invoke(objInvoke, new Throwable());
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m22561a(Throwable th2) {
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
    }
}
