package p522w9;

import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import lv.C6886c;
import mu.AbstractC7329l;
import p564xv.AbstractC12109d;

/* JADX INFO: renamed from: w9.ye */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11413ye {
    /* JADX INFO: renamed from: a */
    public static final String m20682a(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
        sb2.append(AbstractC7329l.m15671E(parameterTypes, "", "(", ")", C6886c.f29880V1, 24));
        Class<?> returnType = method.getReturnType();
        AbstractC6405j.m14277e(returnType, "getReturnType(...)");
        sb2.append(AbstractC12109d.m21543b(returnType));
        return sb2.toString();
    }
}
