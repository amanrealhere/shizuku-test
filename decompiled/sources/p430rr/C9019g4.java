package p430rr;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: rr.g4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9019g4 implements InterfaceC9010f2 {

    /* JADX INFO: renamed from: b */
    public static final Logger f37413b = Logger.getLogger(C9019g4.class.getName());

    /* JADX INFO: renamed from: c */
    public static final Constructor f37414c;

    /* JADX INFO: renamed from: d */
    public static final Method f37415d;

    /* JADX INFO: renamed from: e */
    public static final RuntimeException f37416e;

    /* JADX INFO: renamed from: f */
    public static final Object[] f37417f;

    /* JADX INFO: renamed from: a */
    public final Object f37418a;

    static {
        Method method;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", null);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        th = null;
                        constructor = null;
                        break;
                    } else {
                        constructor = constructors[i11];
                        if (constructor.getParameterTypes().length == 0) {
                            th = null;
                            break;
                        }
                        i11++;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                f37413b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                constructor = null;
            }
        } catch (Throwable th3) {
            th = th3;
            method = null;
        }
        if (th != null || constructor == null) {
            f37414c = null;
            f37415d = null;
            f37416e = new RuntimeException(th);
        } else {
            f37414c = constructor;
            f37415d = method;
            f37416e = null;
        }
        f37417f = new Object[]{1L};
    }

    public C9019g4() {
        RuntimeException runtimeException = f37416e;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.f37418a = f37414c.newInstance(null);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    @Override // p430rr.InterfaceC9010f2
    /* JADX INFO: renamed from: i */
    public final void mo17193i() {
        try {
            f37415d.invoke(this.f37418a, f37417f);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
