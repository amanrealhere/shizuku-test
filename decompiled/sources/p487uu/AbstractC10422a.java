package p487uu;

import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: uu.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10422a {

    /* JADX INFO: renamed from: a */
    public static final Method f41682a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        AbstractC6405j.m14275c(methods);
        int length = methods.length;
        int i11 = 0;
        while (true) {
            method = null;
            if (i11 >= length) {
                break;
            }
            Method method2 = methods[i11];
            if (AbstractC6405j.m14274b(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
                if (AbstractC6405j.m14274b(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i11++;
        }
        f41682a = method;
        int length2 = methods.length;
        for (int i12 = 0; i12 < length2 && !AbstractC6405j.m14274b(methods[i12].getName(), "getSuppressed"); i12++) {
        }
    }
}
