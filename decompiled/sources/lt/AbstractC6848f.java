package lt;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import lu.C6866o;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: lt.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6848f {

    /* JADX INFO: renamed from: a */
    public static final C6866o f29811a = AbstractC11248pe.m20529b(C6847e.f29810b);

    /* JADX INFO: renamed from: a */
    public static final void m15038a(Throwable th2, Throwable th3) throws IllegalAccessException, InvocationTargetException {
        Method method = (Method) f29811a.getValue();
        if (method != null) {
            method.invoke(th2, th3);
        }
    }
}
